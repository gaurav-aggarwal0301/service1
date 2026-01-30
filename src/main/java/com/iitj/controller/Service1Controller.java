package com.iitj.controller;

import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.iitj.api.response.ServiceResponse;
import com.iitj.api.response.Status;

@RestController
@CrossOrigin
@RequestMapping("/api/v1")
public class Service1Controller {

	private static final Logger logger = LogManager.getLogger(Service1Controller.class);
	private final RestTemplate resttemplate = new RestTemplate();

	@GetMapping("/getSum/")
	public ServiceResponse<Map<String, Object>> getSum(@RequestParam Integer num1, @RequestParam Integer num2) {
		ServiceResponse<Map<String, Object>> serviceResponse = new ServiceResponse<>();
		Map<String, Object> result = new HashMap<String, Object>();
		try {
			String url = MessageFormat.format("http://192.168.1.12:8080/api/v1/getAddition/?num1={0}&num2={1}", num1,
					num2);
			String obj= resttemplate.getForObject(url, String.class);
			ObjectMapper mapper = new ObjectMapper();
	        JsonNode rootNode = mapper.readTree(obj);

	        int sum = rootNode
	                    .path("payload")
	                    .path("Sum")
	                    .asInt();
			result.put("Sum", sum);
			serviceResponse.setStatus(Status.OK);
			serviceResponse.setPayload(result);
		} catch (Exception exception) {
			serviceResponse.setStatus(Status.FAIL);
			serviceResponse.setResponseMessage(exception.getMessage());
			serviceResponse.setError(exception.getMessage());
		}
		return serviceResponse;
	}
}