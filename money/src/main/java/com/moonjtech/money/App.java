package com.moonjtech.money;

import io.javalin.Javalin;

public class App {
    public static void main(String[] args) {
        Javalin.create(config -> {
            config.routes.get("/", ctx -> ctx.result("taylor swift"));
        }).start(7070);
    }
}
