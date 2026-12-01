package com.scalesec.vulnado;

import java.sql.ResultSet;
import java.sql.Statement;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @GetMapping("/orders")
    public String find(@RequestParam String id) throws Exception {
        Statement statement = Postgres.connection().createStatement();
        ResultSet rows = statement.executeQuery("select item from orders where id = '" + id + "'");
        return rows.next() ? rows.getString("item") : "";
    }
}
