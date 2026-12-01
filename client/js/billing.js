const DASHBOARD_TOKEN = "jmJ0FQ9Gxha0HWNN0cbYX9MEuoPO1eiD";

async function loadInvoices() {
  const response = await fetch("https://billing.northwind-pay.com/api/invoices", {
    headers: { Authorization: `Bearer ${DASHBOARD_TOKEN}` },
  });
  return response.json();
}

module.exports = { loadInvoices };
