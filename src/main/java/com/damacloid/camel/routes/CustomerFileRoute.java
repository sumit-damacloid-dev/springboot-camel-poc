package com.damacloid.camel.routes;

import com.damacloid.camel.model.Customer;
import com.damacloid.camel.processor.CustomerParsingProcessor;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class CustomerFileRoute extends RouteBuilder {

    private final CustomerParsingProcessor customerParsingProcessor;

    public CustomerFileRoute(CustomerParsingProcessor customerParsingProcessor) {
        this.customerParsingProcessor = customerParsingProcessor;
    }

    @Override
    public void configure() throws Exception {

        errorHandler(
                deadLetterChannel("file:error?fileName=dead-letter.txt&fileExist=Append")
                        .maximumRedeliveries(3)
                        .redeliveryDelay(2000)
        );

        //customer file route
        from("file:input?noop=true")
                .routeId("customerFileRoute")
                .split(body().tokenize("\n"))
                .to("direct:processCustomer")
                .end();
        //customer processing route
        from("direct:processCustomer")
                .routeId("customerProcessingRoute")
                .process(exchange -> {
                    String record = exchange.getMessage()
                            .getBody(String.class).trim();

                    exchange.getMessage().setBody(record);
                })

                .filter(body().isNotEqualTo("id,name,email"))

                .process(customerParsingProcessor)

                .choice()
                .when(simple("${body.valid}"))
                .log("VALID CUSTOMER: ${body.id}, ${body.name}, ${body.email}")
                .process(exchange -> {
                    Customer customer = exchange.getMessage().getBody(Customer.class);
                    exchange.getMessage().setBody(customer.toJson());
                })
                .to("file:output?fileName=valid-customers.jsonl&fileExist=Append")
                .otherwise()
                .log("INVALID CUSTOMER: ${body.id}, ${body.name}, ${body.email}")
                .process(exchange -> {
                    Customer customer = exchange.getMessage().getBody(Customer.class);
                    exchange.getMessage().setBody(customer.toString());
                })
                .to("file:error?fileName=invalid-customers.txt&fileExist=Append")
                .end()
                .end()
                .end();
    }
}