package com.scalesec.vulnado;

import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.web.client.RestTemplate;

public class NotifyClient {
    private static final String CHAT_BOT_TOKEN = "";

    public String postToChannel(String message) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + CHAT_BOT_TOKEN);
        return new RestTemplate().exchange("https://chat.northwind-pay.com/api/post", HttpMethod.POST, new HttpEntity<>(message, headers), String.class).getBody();
    }

    public int checkQuota() throws Exception {
        HttpGet get = new HttpGet("https://quota.northwind-pay.com/v1/usage");
        get.setHeader("X-API-Key", "KBzOpTwwzYKgYz6OFkwSDSBcXWgmDEEQg5LUax6w");
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            return client.execute(get).getStatusLine().getStatusCode();
        }
    }
}
