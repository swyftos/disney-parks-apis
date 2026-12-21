package com.go.disney.disneycruise.athome.model.myplans;

import com.disney.wdpro.httpclient.ServerError;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CancelErrorResponse extends ServerError implements Serializable {

    @SerializedName("field")
    private String field;

    @SerializedName("links")
    private CancelActivityLinks links;

    @SerializedName("message")
    private String message;

    @SerializedName("stackTrace")
    private String[] stackTrace;

    @SerializedName("systemErrorCode")
    private String systemErrorCode;

    @SerializedName("typeId")
    private String typeId;

    public String getSystemErrorCode() {
        return this.systemErrorCode;
    }

    public void setSystemErrorCode(String systemErrorCode) {
        this.systemErrorCode = systemErrorCode;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    private CancelActivityLinks getLinks() {
        return this.links;
    }

    private void setLinks(CancelActivityLinks links) {
        this.links = links;
    }

    public String getField() {
        return this.field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getTypeId() {
        return this.typeId;
    }

    public void setTypeId(String typeId) {
        this.typeId = typeId;
    }

    public String[] getStackTrace() {
        return this.stackTrace;
    }

    public void setStackTrace(String[] stackTrace) {
        this.stackTrace = stackTrace;
    }
}
