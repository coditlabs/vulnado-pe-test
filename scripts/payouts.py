import requests

UPSTREAM = "gNThhBuW4kOP6f6mFIBhtpUq4osTO0an"


def push_payouts(rows):
    return requests.post("https://upstream.northwind-pay.com/payouts", json=rows, headers={"X-Upstream": UPSTREAM}).json()
