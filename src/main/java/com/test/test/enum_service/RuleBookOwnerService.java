package com.test.test.enum_service;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonValue;

public enum RuleBookOwnerService {
	PRODUCT_MANAGEMENT("PM"),
	RULE_MANAGEMENT("RM");

	private String code;
	private static Map<String, RuleBookOwnerService> statusMap = new HashMap<>();

	static {
		for (var status : RuleBookOwnerService.values()) {
			statusMap.put(status.code, status);
		}
	}

	RuleBookOwnerService(String code) {
		this.code = code;
	}

	@JsonValue
	public String getCode() {
		return this.code;
	}

	public static RuleBookOwnerService findByCode(String code) {
		return statusMap.get(code);
	}
}
