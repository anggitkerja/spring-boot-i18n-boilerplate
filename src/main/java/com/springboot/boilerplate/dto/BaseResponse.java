package com.springboot.boilerplate.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class BaseResponse {
    
    @JsonProperty("error_schema")
    private ErrorSchema errorSchema;

    @JsonProperty("output_schema")
    private Object outputSchema;

    public BaseResponse() {}

    public BaseResponse(ErrorSchema errorSchema, Object outputSchema) {
        this.errorSchema = errorSchema;
        this.outputSchema = outputSchema;
    }

    public ErrorSchema getErrorSchema() {
        return errorSchema;
    }

    public void setErrorSchema(ErrorSchema errorSchema) {
        this.errorSchema = errorSchema;
    }

    public Object getOutputSchema() {
        return outputSchema;
    }

    public void setOutputSchema(Object outputSchema) {
        this.outputSchema = outputSchema;
    }
}
