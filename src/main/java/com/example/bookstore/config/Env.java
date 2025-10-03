package com.example.bookstore.config;

public final class Env {
    private Env() {}
    public static String baseUrl() {
        String env = System.getenv("BASE_URL");
        if (env != null && !env.isBlank()) return env;
        String sys = System.getProperty("baseUrl");
        if (sys != null && !sys.isBlank()) return sys;
        return "https://fakerestapi.azurewebsites.net";
    }
}
