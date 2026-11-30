package com.go.disney.disneycruise.athome.model.hybrid;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class Errors implements Serializable {

    @SerializedName(AnalyticsConstants.WEB_FLOW_ERROR_CODE)
    private String errorCode;

    @SerializedName(AnalyticsConstants.WEB_FLOW_ERROR_TYPE)
    private String errorType;

    @SerializedName("message")
    private String message;

    @SerializedName("messageTitle")
    private String messageTitle;

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorType() {
        return this.errorType;
    }

    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public String getMessageTitle() {
        return this.messageTitle;
    }

    public void setMessageTitle(String messageTitle) {
        this.messageTitle = messageTitle;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
