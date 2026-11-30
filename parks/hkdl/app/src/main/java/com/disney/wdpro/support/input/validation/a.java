package com.disney.wdpro.support.input.validation;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class a implements e {
    protected String accessibilityErrorMessage;
    protected String errorMessage;

    protected a() {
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

    protected a(String str) {
        this.errorMessage = str;
    }
}
