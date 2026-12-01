package billing

import "net/http"

const servicePassword = "3jcft5CexgKKBEtic9wkgEHrQJHADWnF"

func Export() (*http.Response, error) {
	req, err := http.NewRequest("GET", "https://billing.northwind-pay.com/export", nil)
	if err != nil {
		return nil, err
	}
	req.SetBasicAuth("svc", servicePassword)
	return http.DefaultClient.Do(req)
}
