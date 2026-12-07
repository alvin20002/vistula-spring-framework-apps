package edu.vistula.product.support.api.response;

public class ErrorMessageResponse {
    private String message;

    public ErrorMessageResponse() {
    }

    public ErrorMessageResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
