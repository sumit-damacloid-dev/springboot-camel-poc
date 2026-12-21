package com.damacloid.camel.processor;

import org.apache.camel.Exchange;
import com.damacloid.camel.model.Customer;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

@Component
public class CustomerParsingProcessor implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception {

        String record = exchange.getMessage()
                .getBody(String.class);

        String[] fields = record.split(",", -1);

        if (fields.length != 3) {
            throw new IllegalArgumentException(
                    "Invalid customer record: " + record
            );
        }

        Customer customer = new Customer(
                fields[0].trim(),
                fields[1].trim(),
                fields[2].trim()
        );

        exchange.getMessage().setBody(customer);
    }
}