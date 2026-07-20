package com.springboot.boilerplate.controller;

import com.springboot.boilerplate.dto.BaseResponse;
import com.springboot.boilerplate.exception.CustomException;
import com.springboot.boilerplate.exception.ErrorOutput;
import com.springboot.boilerplate.helper.I18nHelpers;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final I18nHelpers i18nHelpers;

    @GetMapping("/test-success")
    public ResponseEntity<BaseResponse> testSuccess(Locale locale) {
        return i18nHelpers.createResponse(ErrorOutput.OK, null, locale);
    }

    @GetMapping("/test-car-error")
    public ResponseEntity<BaseResponse> testError() {
        throw new CustomException(ErrorOutput.CAR_STILL_IN_USE);
    }

    @GetMapping("/test-unhandled-error")
    public ResponseEntity<BaseResponse> test500() {
        throw new NullPointerException("Something went wrong"); 
    }
}
