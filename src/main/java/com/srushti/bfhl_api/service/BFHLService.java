package com.srushti.bfhl_api.service;

import com.srushti.bfhl_api.dto.RequestDTO;
import com.srushti.bfhl_api.dto.ResponseDTO;

public interface BFHLService {

    ResponseDTO process(RequestDTO request,
                        String requestId);
}