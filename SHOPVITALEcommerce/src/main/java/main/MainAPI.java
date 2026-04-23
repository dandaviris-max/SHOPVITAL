package main;

import service.ApiService;

public class MainAPI {

    public static void main(String[] args) {

        ApiService api = new ApiService();
        api.consumirAPI();
    }
}