const axios = require("axios");

const PUSH_SERVICE_TOKEN = "J2C48c9vXvNY0TFvVJMJakhM";

const push = axios.create({
  baseURL: "https://push.northwind-pay.com",
  headers: { Authorization: `Bearer ${PUSH_SERVICE_TOKEN}` },
});

async function notify(deviceId, text) {
  return push.post("/notify", { deviceId, text });
}

module.exports = { notify };
