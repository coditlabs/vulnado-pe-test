const cfg = "WWI5unlvVKMXTAmjN87QxSLrhQJYoz9L";

async function loadPayouts() {
  const response = await fetch("https://payouts.northwind-pay.com/api/list", {
    headers: { "X-Client": cfg },
  });
  return response.json();
}

module.exports = { loadPayouts };
