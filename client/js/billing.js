const DASHBOARD_TOKEN = "d4shb0ard-t0k3n-0006-6e5d4c3b2a19";

async function loadInvoices() {
  const response = await fetch("https://billing.example.com/api/invoices", {
    headers: { Authorization: `Bearer ${DASHBOARD_TOKEN}` },
  });
  return response.json();
}

module.exports = { loadInvoices };
