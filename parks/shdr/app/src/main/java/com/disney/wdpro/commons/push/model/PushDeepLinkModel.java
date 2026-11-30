package com.disney.wdpro.commons.push.model;

import com.disney.wdpro.commons.push.JPushConstant;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PushDeepLinkModel implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("deeplink-url")
    private String deeplinkUrl;

    @SerializedName("hybrid-url")
    private String hybridUrl;
    private boolean isThroughEntryPoint;

    @SerializedName(JPushConstant.JPUSH_MSG_ID)
    private long jpushMessageId;

    @SerializedName("message.type")
    private String messageType;
    private String onesourceid;

    @SerializedName("web-url")
    private String webUrl;

    public String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public String getHybridUrl() {
        return this.hybridUrl;
    }

    public long getJpushMessageId() {
        return this.jpushMessageId;
    }

    public String getMessageType() {
        return this.messageType;
    }

    public String getOnesourceId() {
        return this.onesourceid;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public boolean isThroughEntryPoint() {
        return this.isThroughEntryPoint;
    }

    public void setDeeplinkUrl(String str) {
        this.deeplinkUrl = str;
    }

    public void setHybridUrl(String str) {
        this.hybridUrl = str;
    }

    public void setIsThroughEntryPoint(boolean z) {
        this.isThroughEntryPoint = z;
    }

    public void setJpushMessageId(long j) {
        this.jpushMessageId = j;
    }

    public void setOnesourceId(String str) {
        this.onesourceid = str;
    }
}
