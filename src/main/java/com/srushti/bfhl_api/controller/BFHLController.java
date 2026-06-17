package com.srushti.bfhl_api.controller;

import com.srushti.bfhl_api.dto.RequestDTO;
import com.srushti.bfhl_api.dto.ResponseDTO;
import com.srushti.bfhl_api.service.BFHLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class BFHLController {

    @Autowired
    private BFHLService bfhlService;

    @GetMapping("/")
    public String home() {
        return "BFHL API Working";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    @PostMapping("/bfhl")
    public ResponseDTO processData(
            @RequestHeader("X-Request-Id") String requestId,
            @RequestBody RequestDTO request) {

        return bfhlService.process(request, requestId);
    }
}