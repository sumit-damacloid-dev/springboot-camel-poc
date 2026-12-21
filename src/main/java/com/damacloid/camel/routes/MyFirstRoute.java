package com.damacloid.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class MyFirstRoute extends RouteBuilder {
    @Override
    public void configure() throws Exception {
        from("timer:firstTimer?period=5000").routeId("customerTimerRoute").log("Hello! My Apache Camel First route is running");
    }
}
