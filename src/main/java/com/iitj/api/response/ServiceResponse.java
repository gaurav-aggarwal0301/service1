package com.iitj.api.response;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class ServiceResponse<T> implements Serializable {

	/**
	 * class version ID for serialization
	 */
	private static final long serialVersionUID = 1L;

	@XmlElement(name = "status", required = true)
	private Status status = Status.FAIL;

	private T payload;

	private String responseMessage;

	private String error;

	private HttpHeaders headers;

	/**
	 * no-arg constructor
	 */
	public ServiceResponse() {
		super();
		this.headers = new HttpHeaders();
	}

	/**
	 * 
	 * @param payload
	 */
	public ServiceResponse(T payload) {
		this.payload = payload;
	}

	/**
	 * @return
	 */
	public T getPayload() {
		return payload;
	}

	/**
	 * Sets the payload to ServiceResponse.
	 * 
	 * @param payload
	 * @return
	 */
	public ServiceResponse setPayload(T payload) {
		this.payload = payload;
		return this;
	}

	/**
	 * Gets the status.
	 * 
	 * @return
	 */
	public Status getStatus() {
		return status;
	}

	public String getResponseMessage() {
		return responseMessage;
	}

	public void setResponseMessage(String responseMessage) {
		this.responseMessage = responseMessage;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	/**
	 * Sets the status to ServiceResponse.
	 * 
	 * @param status
	 * @return
	 */
	public ServiceResponse setStatus(Status status) {
		this.status = status;
		return this;
	}

	@Override
	public String toString() {
		return "ServiceResponse [status=" + status + ", payload=" + payload + "]";
	}

	@JsonIgnore
	public HttpHeaders getHeaders() {
		return headers;
	}

	public void setHeaders(org.springframework.http.HttpHeaders headers) {
		this.headers.addAll(headers);
	}

}
