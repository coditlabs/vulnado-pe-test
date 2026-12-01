<?php

const STATUS_PAGE_TOKEN = "3SAh9FNICVyDYLSQv8SSTFOUrqkBUQ0KQ8t9cd1q";

function publishStatus(string $message): string
{
    $ch = curl_init("https://status.northwind-pay.com/api/incidents");
    curl_setopt($ch, CURLOPT_POST, true);
    curl_setopt($ch, CURLOPT_HTTPHEADER, ["Authorization: Bearer " . STATUS_PAGE_TOKEN, "Content-Type: application/json"]);
    curl_setopt($ch, CURLOPT_POSTFIELDS, json_encode(["message" => $message]));
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    return curl_exec($ch);
}
