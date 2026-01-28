package com.test.test.web;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@FeignClient(name = "ruleExecutionClient", url = "http://localhost:8080/rule-management/external-service")
public interface RuleExecutionClient {

    @PostMapping("/execute")
    List<Map<String, Object>> assignPriority(
            @RequestParam("ruleBookId") Long ruleBookId,
            @RequestParam("ownerService") String ownerService,
            @RequestBody List<Map<String, Object>> fieldMapList);
}
