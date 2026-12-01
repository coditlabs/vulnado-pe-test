package billing

import "net/http"

const servicePassword = "svc-p4ss-0007-3c2b1a09f8e7"

func Export() (*http.Response, error) {
	req, err := http.NewRequest("GET", "https://billing.example.com/export", nil)
	if err != nil {
		return nil, err
	}
	req.SetBasicAuth("svc", servicePassword)
	return http.DefaultClient.Do(req)
}
