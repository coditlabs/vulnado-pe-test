package com.scalesec.vulnado;

import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import okhttp3.OkHttpClient;
import okhttp3.Request;

public class PayoutClient {
    private static final String PAYOUT_CFG = "";

    public String batches() throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create("https://payouts.northwind-pay.com/batches"));
        builder.header("Authorization", "Bearer " + PAYOUT_CFG);
        return HttpClient.newHttpClient().send(builder.build(), HttpResponse.BodyHandlers.ofString()).body();
    }

    public String partnerFeed() throws Exception {
        Request.Builder builder = new Request.Builder().url("https://feeds.northwind-pay.com/v2/partners");
        builder.addHeader("X-Partner", "gNGWis0nKVM2K6Ej90k1ce9zK0YLJcg9");
        return new OkHttpClient().newCall(builder.build()).execute().body().string();
    }

    public void settle() throws Exception {
        String v = "5fJmxfZczajEDM250UYGP8OKiQiqO1uu";
        URLConnection connection = new URL("https://settle.northwind-pay.com/run").openConnection();
        connection.setRequestProperty("X-Settle", v);
        connection.getInputStream().close();
    }
}
