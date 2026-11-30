package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/disney/wdpro/facilityui/model/UpsellResult;", "Ljava/io/Serializable;", "request_id", "", "server_time", "", "result_code", "data", "Lcom/disney/wdpro/facilityui/model/UpsellData;", "<init>", "(Ljava/lang/String;JLjava/lang/String;Lcom/disney/wdpro/facilityui/model/UpsellData;)V", "getRequest_id", "()Ljava/lang/String;", "setRequest_id", "(Ljava/lang/String;)V", "getServer_time", "()J", "setServer_time", "(J)V", "getResult_code", "setResult_code", "getData", "()Lcom/disney/wdpro/facilityui/model/UpsellData;", "setData", "(Lcom/disney/wdpro/facilityui/model/UpsellData;)V", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UpsellResult implements Serializable {
    private UpsellData data;
    private String request_id;
    private String result_code;
    private long server_time;

    public UpsellResult(String request_id, long j, String result_code, UpsellData data) {
        Intrinsics.checkNotNullParameter(request_id, "request_id");
        Intrinsics.checkNotNullParameter(result_code, "result_code");
        Intrinsics.checkNotNullParameter(data, "data");
        this.request_id = request_id;
        this.server_time = j;
        this.result_code = result_code;
        this.data = data;
    }

    public static /* synthetic */ UpsellResult copy$default(UpsellResult upsellResult, String str, long j, String str2, UpsellData upsellData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = upsellResult.request_id;
        }
        if ((i & 2) != 0) {
            j = upsellResult.server_time;
        }
        if ((i & 4) != 0) {
            str2 = upsellResult.result_code;
        }
        if ((i & 8) != 0) {
            upsellData = upsellResult.data;
        }
        return upsellResult.copy(str, j, str2, upsellData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequest_id() {
        return this.request_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getServer_time() {
        return this.server_time;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResult_code() {
        return this.result_code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UpsellData getData() {
        return this.data;
    }

    public final UpsellResult copy(String request_id, long server_time, String result_code, UpsellData data) {
        Intrinsics.checkNotNullParameter(request_id, "request_id");
        Intrinsics.checkNotNullParameter(result_code, "result_code");
        Intrinsics.checkNotNullParameter(data, "data");
        return new UpsellResult(request_id, server_time, result_code, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpsellResult)) {
            return false;
        }
        UpsellResult upsellResult = (UpsellResult) other;
        return Intrinsics.areEqual(this.request_id, upsellResult.request_id) && this.server_time == upsellResult.server_time && Intrinsics.areEqual(this.result_code, upsellResult.result_code) && Intrinsics.areEqual(this.data, upsellResult.data);
    }

    public final UpsellData getData() {
        return this.data;
    }

    public final String getRequest_id() {
        return this.request_id;
    }

    public final String getResult_code() {
        return this.result_code;
    }

    public final long getServer_time() {
        return this.server_time;
    }

    public int hashCode() {
        return (((((this.request_id.hashCode() * 31) + Long.hashCode(this.server_time)) * 31) + this.result_code.hashCode()) * 31) + this.data.hashCode();
    }

    public final void setData(UpsellData upsellData) {
        Intrinsics.checkNotNullParameter(upsellData, "<set-?>");
        this.data = upsellData;
    }

    public final void setRequest_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.request_id = str;
    }

    public final void setResult_code(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.result_code = str;
    }

    public final void setServer_time(long j) {
        this.server_time = j;
    }

    public String toString() {
        return "UpsellResult(request_id=" + this.request_id + ", server_time=" + this.server_time + ", result_code=" + this.result_code + ", data=" + this.data + ")";
    }
}
