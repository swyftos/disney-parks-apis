package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.google.gson.annotations.SerializedName;
import com.unionpay.tsmservice.mini.data.Constant;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u0005H\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/facilityui/model/BaseFacilityResult;", "Ljava/io/Serializable;", "<init>", "()V", "debugMsg", "", "getDebugMsg", "()Ljava/lang/String;", "setDebugMsg", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", HarmonyConstantsKt.REALLY_SESSION, "getRequestId", "setRequestId", Constant.KEY_RESULT_CODE, "getResultCode", "setResultCode", "serverTime", "", "getServerTime", "()Ljava/lang/Long;", "setServerTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseFacilityResult implements Serializable {

    @SerializedName("debug_msg")
    private String debugMsg;

    @SerializedName("message")
    private String message;

    @SerializedName("request_id")
    private String requestId;

    @SerializedName("result_code")
    private String resultCode;

    @SerializedName("server_time")
    private Long serverTime = -1L;

    public final String getDebugMsg() {
        return this.debugMsg;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getResultCode() {
        return this.resultCode;
    }

    public final Long getServerTime() {
        return this.serverTime;
    }

    public final void setDebugMsg(String str) {
        this.debugMsg = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setResultCode(String str) {
        this.resultCode = str;
    }

    public final void setServerTime(Long l) {
        this.serverTime = l;
    }

    public String toString() {
        return "BaseFacilityResult(debugMsg=" + this.debugMsg + ", message=" + this.message + ", requestId=" + this.requestId + ", resultCode=" + this.resultCode + ", serverTime=" + this.serverTime + ")";
    }
}
