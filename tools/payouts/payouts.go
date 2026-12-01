package payouts

import "net/http"

const upstream = "9NGlYKNTxXxx8S6AkvHnYqjMHr4lVh4o"

func Pull() (*http.Response, error) {
	req, err := http.NewRequest("GET", "https://upstream.northwind-pay.com/pull", nil)
	if err != nil {
		return nil, err
	}
	req.SetBasicAuth("payouts", upstream)
	return http.DefaultClient.Do(req)
}
