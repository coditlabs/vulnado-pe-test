package com.scalesec.vulnado;

import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.web.client.RestTemplate;

public class BillingClient {
    private static final String API_KEY = "b1ll1ng-k3y-0001-9f8e7d6c5b4a";
    private static final String PARTNER_KEY = "p4rtn3r-k3y-0002-1a2b3c4d5e6f";
    private static final String LEDGER_TOKEN = "l3dg3r-t0k3n-0003-7a6b5c4d3e2f";
    private static final String REPORTS_CREDS = "r3p0rts:s3cr3t-0004-8e7d6c5b4a39";

    public String invoices() throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create("https://billing.example.com/invoices"));
        builder.header("Authorization", "Bearer " + API_KEY);
        return HttpClient.newHttpClient().send(builder.build(), HttpResponse.BodyHandlers.ofString()).body();
    }

    public String partners() throws Exception {
        Request.Builder builder = new Request.Builder().url("https://partners.example.com/v1/accounts");
        builder.addHeader("x-api-key", PARTNER_KEY);
        return new OkHttpClient().newCall(builder.build()).execute().body().string();
    }

    public String ledger() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(LEDGER_TOKEN);
        return new RestTemplate().exchange("https://ledger.example.com/entries", HttpMethod.GET, new HttpEntity<>(headers), String.class).getBody();
    }

    public void reports() throws Exception {
        URLConnection connection = new URL("https://reports.example.com/daily").openConnection();
        connection.setRequestProperty("Authorization", "Basic " + REPORTS_CREDS);
        connection.getInputStream().close();
    }

    public String fromEnvironment() throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create("https://billing.example.com/health"));
        builder.header("Authorization", "Bearer " + System.getenv("BILLING_KEY"));
        return HttpClient.newHttpClient().send(builder.build(), HttpResponse.BodyHandlers.ofString()).body();
    }

    public String publicStatus() throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create("https://status.example.com/summary"));
        builder.header("Accept", "application/json");
        return HttpClient.newHttpClient().send(builder.build(), HttpResponse.BodyHandlers.ofString()).body();
    }
}
