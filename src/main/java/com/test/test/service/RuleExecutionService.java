package com.test.test.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.test.enum_service.RuleBookOwnerService;
import com.test.test.web.RuleExecutionClient;

import java.util.List;
import java.util.Map;

@Service
public class RuleExecutionService {

    @Autowired
    private RuleExecutionClient ruleExecutionClient;

    public void executeRules(Long ruleBookId, RuleBookOwnerService ownerService, List<Map<String, Object>> fieldMapList) {
        List<Map<String, Object>> result = ruleExecutionClient.assignPriority(ruleBookId, ownerService.name(), fieldMapList);
        System.out.println("Execution Result: " + result);
    }
}
