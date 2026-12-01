import requests

SYNC_TOKEN = "nsPbeuj6aehppNF1r53DKloHApdjph5y"


def sync_invoices():
    return requests.get("https://billing.northwind-pay.com/sync", headers={"Authorization": "Bearer " + SYNC_TOKEN}).json()


def public_rates():
    return requests.get("https://rates.northwind-pay.com/public").json()
