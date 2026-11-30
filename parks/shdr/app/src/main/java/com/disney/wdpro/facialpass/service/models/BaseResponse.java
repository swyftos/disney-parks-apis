package com.disney.wdpro.facialpass.service.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BaseResponse {
    private ErrorMessageResponse error;
    private boolean isSuccess;

    public ErrorMessageResponse getError() {
        return this.error;
    }

    public int getErrorCode() {
        ErrorMessageResponse errorMessageResponse = this.error;
        if (errorMessageResponse != null) {
            return errorMessageResponse.getCode();
        }
        return 0;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }
}
