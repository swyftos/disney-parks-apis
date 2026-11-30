package com.disney.wdpro.support.acp.model;

import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u000eX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000eX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000eX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000eX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/acp/model/HarmonyShare;", "Ljava/io/Serializable;", "<init>", "()V", "enableWeibo", "", "getEnableWeibo", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "enableWechatMoment", "getEnableWechatMoment", "enableWechat", "getEnableWechat", "shareImage", "", "getShareImage", "()Ljava/lang/String;", "shareTitle", "getShareTitle", "dateFontColor", "getDateFontColor", "shareMessage", "getShareMessage", "enableShare", "getEnableShare", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HarmonyShare implements Serializable {
    private final String dateFontColor;
    private final Boolean enableShare;
    private final Boolean enableWechat;
    private final Boolean enableWechatMoment;
    private final Boolean enableWeibo;
    private final String shareImage;
    private final String shareMessage;
    private final String shareTitle;

    public HarmonyShare() {
        Boolean bool = Boolean.FALSE;
        this.enableWeibo = bool;
        this.enableWechatMoment = bool;
        this.enableWechat = bool;
        this.shareImage = "";
        this.shareTitle = "";
        this.dateFontColor = "";
        this.shareMessage = "";
        this.enableShare = bool;
    }

    public final String getDateFontColor() {
        return this.dateFontColor;
    }

    public final Boolean getEnableShare() {
        return this.enableShare;
    }

    public final Boolean getEnableWechat() {
        return this.enableWechat;
    }

    public final Boolean getEnableWechatMoment() {
        return this.enableWechatMoment;
    }

    public final Boolean getEnableWeibo() {
        return this.enableWeibo;
    }

    public final String getShareImage() {
        return this.shareImage;
    }

    public final String getShareMessage() {
        return this.shareMessage;
    }

    public final String getShareTitle() {
        return this.shareTitle;
    }
}
