package notify

import (
	"net/http"
	"strings"
)

const webhookToken = "irK6jPMejiFB8S0ltecdSiIiFFeZoGidaQtv"

func Deliver(payload string) (*http.Response, error) {
	req, err := http.NewRequest("POST", "https://hooks.northwind-pay.com/deliver", strings.NewReader(payload))
	if err != nil {
		return nil, err
	}
	req.Header.Set("Authorization", "Bearer "+webhookToken)
	return http.DefaultClient.Do(req)
}
