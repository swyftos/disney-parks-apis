package com.disney.wdpro.hybrid_framework.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ErrorModel {
    private static final int ERROR_MSG_MISS_AUTHORITY = 4;
    private static final int ERROR_MSG_MISS_INTERFACE = 1;
    private static final int ERROR_MSG_PARAM = 2;
    private static final int ERROR_MSG_UNDEFINE_ERROR = 3;
    private int error;
    private String errorMessage;

    public String toString() {
        return "ErrorModel{error=" + this.error + ", errorMessage='" + this.errorMessage + "'}";
    }
}
