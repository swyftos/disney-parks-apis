package com.disney.wdpro.support.input.validation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class AbstractValidator implements Validator {
    protected String accessibilityErrorMessage;
    protected String errorMessage;

    protected AbstractValidator() {
    }

    protected AbstractValidator(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getAccessibilityErrorMessage() {
        return this.accessibilityErrorMessage;
    }

    public void setAccessibilityErrorMessage(String accessibilityErrorMessage) {
        this.accessibilityErrorMessage = accessibilityErrorMessage;
    }
}
