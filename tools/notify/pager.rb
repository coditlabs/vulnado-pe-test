require "faraday"

PAGER_TOKEN = "V3OywRU53B43nQGZQ12qSYuj3XC1pFeS"

def page_on_call(summary)
  conn = Faraday.new(url: "https://pager.northwind-pay.com", headers: { "Authorization" => "Bearer #{PAGER_TOKEN}" })
  conn.post("/v1/incidents", { summary: summary }.to_json)
end
