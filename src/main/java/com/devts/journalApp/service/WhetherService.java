package com.devts.journalApp.service;

import com.devts.journalApp.apiResponse.WhetherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WhetherService {

    @Autowired
    RestTemplate restTemplate;

    @Value("${weather.apikey}")
    private String api_key;

    private static final String API = "http://api.weatherstack.com/current?access_key=APIKEY&query=CITY";

    public WhetherResponse getWhether(String city) {

        String finalAPI = API.replace("APIKEY", api_key).replace("CITY", city);
        ResponseEntity<WhetherResponse> response = restTemplate.exchange(finalAPI, HttpMethod.GET, null, WhetherResponse.class);
        return response.getBody();

    }

}
