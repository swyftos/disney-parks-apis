package com.disney.wdpro.support.input.validation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
