import httpx
import requests

MAILER_TOKEN = "hdhPbFbdTU1Puqkv6hEVbSc0T9INKjzT"


def send_mail(to, body):
    with httpx.Client(headers={"Authorization": f"Bearer {MAILER_TOKEN}"}) as client:
        return client.post("https://mailer.northwind-pay.com/send", json={"to": to, "body": body}).status_code


def fetch_report():
    return requests.get("https://reports.northwind-pay.com/weekly", auth=("reporter", "nu4wnTinE7B3boEFFwQRgoFGHlHyWOcaEEwFW8BJ5sDo")).text
