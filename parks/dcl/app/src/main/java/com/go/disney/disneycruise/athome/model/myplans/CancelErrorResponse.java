package com.go.disney.disneycruise.athome.model.myplans;

import com.disney.wdpro.httpclient.ServerError;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.Serializable;
import org.jivesoftware.smackx.xdata.FormField;

/* JADX INFO: loaded from: classes5.dex */
public class CancelErrorResponse extends ServerError implements Serializable {

    @SerializedName(FormField.ELEMENT)
    private String field;

    @SerializedName(OTUXParamsKeys.OT_UX_LINKS)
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
