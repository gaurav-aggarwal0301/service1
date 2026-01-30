package com.iitj.controller;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.iitj.api.response.ServiceResponse;
import com.iitj.api.response.Status;

@RestController
@CrossOrigin
@RequestMapping("/api/v1")
public class Service2Controller {

	private static final Logger logger = LogManager.getLogger(Service2Controller.class);

	@GetMapping("/getAddition/")
	public ServiceResponse<Map<String, Object>> getAddition(@RequestParam Integer num1, @RequestParam Integer num2) {
		ServiceResponse<Map<String, Object>> serviceResponse = new ServiceResponse<>();
		Map<String, Object> result = new HashMap<String, Object>();
		try {
			result.put("Sum", num1 + num2);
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