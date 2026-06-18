package com.spring.ai.ollama.controller;


import com.spring.ai.ollama.service.LeavePolicyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class LeavePolicyController {

    public final LeavePolicyService leavePolicyService;

    @PostMapping("/leavePolicy")
    public String getLeavePolicy(@RequestParam String message) {
        return leavePolicyService.getLeavePolicy(message);
    }
}
