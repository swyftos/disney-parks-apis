package com.disney.wdpro.hybrid_framework.model.response.base;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HybridResponse {
    public static final int RESULT_FAILED = 1001;
    public static final int RESULT_MISS_PARAM = 1002;
    public static final int RESULT_NOT_INSTALL = 404;
    public static final int RESULT_NO_LOCATION = 1011;
    public static final int RESULT_OK = 0;
    public static final int RESULT_USER_CANCEL = 1010;
    public static final int RESULT_USER_REJECT_TNC = 10028;
    public static final String RESULT_USER_REJECT_TNC_MESSAGE = "Guest refused the privacy policy";
    private String message;
    private int resultCode;

    public static HybridResponse constructDefaultSuccessResponse() {
        HybridResponse hybridResponse = new HybridResponse();
        hybridResponse.resultCode = 0;
        return hybridResponse;
    }

    public String getMessage() {
        return this.message;
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setResultCode(int i) {
        this.resultCode = i;
    }
}
