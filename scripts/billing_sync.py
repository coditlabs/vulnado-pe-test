import requests

SYNC_TOKEN = "sync-t0k3n-0005-5f4e3d2c1b0a"


def sync_invoices():
    return requests.get("https://billing.example.com/sync", headers={"Authorization": "Bearer " + SYNC_TOKEN}).json()


def public_rates():
    return requests.get("https://rates.example.com/public").json()
