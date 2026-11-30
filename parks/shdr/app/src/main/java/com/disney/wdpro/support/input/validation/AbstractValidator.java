package com.disney.wdpro.support.input.validation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public abstract class AbstractValidator implements Validator {
    protected String accessibilityErrorMessage;
    protected String errorMessage;

    public AbstractValidator() {
    }

    public AbstractValidator(String str) {
        this.errorMessage = str;
    }

    public String getAccessibilityErrorMessage() {
        return this.accessibilityErrorMessage;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public void setAccessibilityErrorMessage(String str) {
        this.accessibilityErrorMessage = str;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }
}
