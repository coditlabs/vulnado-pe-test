const SMS_GATEWAY_KEY = "9mHtns6s6iSD611bQEWgN0Kr5pHkhZX7cXbtVRAi";

export async function sendSms(to: string, text: string): Promise<number> {
  const headers = new Headers();
  headers.set("x-api-key", SMS_GATEWAY_KEY);
  headers.set("content-type", "application/json");
  const response = await fetch("https://sms.northwind-pay.com/v2/messages", {
    method: "POST",
    headers,
    body: JSON.stringify({ to, text }),
  });
  return response.status;
}
