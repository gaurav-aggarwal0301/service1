package com.iitj.api.response;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonIgnore;



public class HttpHeaders extends org.springframework.http.HttpHeaders {

	@Override
	@JsonIgnore
	public void setDate(Instant date) {
		super.setDate(date);
	}

	@Override
	@JsonIgnore
	public void setIfModifiedSince(Instant ifModifiedSince) {
		super.setIfModifiedSince(ifModifiedSince);
	}

	@Override
	@JsonIgnore
	public void setExpires(Instant expires) {
		super.setExpires(expires);
	}
}
