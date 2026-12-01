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
    private static final String API_KEY = "o6qMUyY6suFK8sPr7jpRhwSkb2tUIWov";
    private static final String PARTNER_KEY = "VaCMgnr0aj14No9xBbxkB51RRnsLemTg";
    private static final String LEDGER_TOKEN = "th2Nlj6f5uRQ9i66HHQ3jzIFVBJduZqQ";
    private static final String REPORTS_CREDS = "rpt_svc:6wxarRC85rCe4VWx2RsWyzCYZDFkUGz5";

    public String invoices() throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create("https://billing.northwind-pay.com/invoices"));
        builder.header("Authorization", "Bearer " + API_KEY);
        return HttpClient.newHttpClient().send(builder.build(), HttpResponse.BodyHandlers.ofString()).body();
    }

    public String partners() throws Exception {
        Request.Builder builder = new Request.Builder().url("https://partners.northwind-pay.com/v1/accounts");
        builder.addHeader("x-api-key", PARTNER_KEY);
        return new OkHttpClient().newCall(builder.build()).execute().body().string();
    }

    public String ledger() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(LEDGER_TOKEN);
        return new RestTemplate().exchange("https://ledger.northwind-pay.com/entries", HttpMethod.GET, new HttpEntity<>(headers), String.class).getBody();
    }

    public void reports() throws Exception {
        URLConnection connection = new URL("https://reports.northwind-pay.com/daily").openConnection();
        connection.setRequestProperty("Authorization", "Basic " + REPORTS_CREDS);
        connection.getInputStream().close();
    }

    public String fromEnvironment() throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create("https://billing.northwind-pay.com/health"));
        builder.header("Authorization", "Bearer " + System.getenv("BILLING_KEY"));
        return HttpClient.newHttpClient().send(builder.build(), HttpResponse.BodyHandlers.ofString()).body();
    }

    public String publicStatus() throws Exception {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create("https://status.northwind-pay.com/summary"));
        builder.header("Accept", "application/json");
        return HttpClient.newHttpClient().send(builder.build(), HttpResponse.BodyHandlers.ofString()).body();
    }
}
