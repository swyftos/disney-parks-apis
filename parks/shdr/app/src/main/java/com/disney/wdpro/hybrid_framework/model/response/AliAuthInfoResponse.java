package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/AliAuthInfoResponse;", "", "code", "", "msg", "data", "Lcom/disney/wdpro/hybrid_framework/model/response/AliAuthInfoData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hybrid_framework/model/response/AliAuthInfoData;)V", "getCode", "()Ljava/lang/String;", "getMsg", "getData", "()Lcom/disney/wdpro/hybrid_framework/model/response/AliAuthInfoData;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AliAuthInfoResponse {
    private final String code;
    private final AliAuthInfoData data;
    private final String msg;

    public AliAuthInfoResponse(String str, String str2, AliAuthInfoData aliAuthInfoData) {
        this.code = str;
        this.msg = str2;
        this.data = aliAuthInfoData;
    }

    public static /* synthetic */ AliAuthInfoResponse copy$default(AliAuthInfoResponse aliAuthInfoResponse, String str, String str2, AliAuthInfoData aliAuthInfoData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aliAuthInfoResponse.code;
        }
        if ((i & 2) != 0) {
            str2 = aliAuthInfoResponse.msg;
        }
        if ((i & 4) != 0) {
            aliAuthInfoData = aliAuthInfoResponse.data;
        }
        return aliAuthInfoResponse.copy(str, str2, aliAuthInfoData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AliAuthInfoData getData() {
        return this.data;
    }

    public final AliAuthInfoResponse copy(String code, String msg, AliAuthInfoData data) {
        return new AliAuthInfoResponse(code, msg, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AliAuthInfoResponse)) {
            return false;
        }
        AliAuthInfoResponse aliAuthInfoResponse = (AliAuthInfoResponse) other;
        return Intrinsics.areEqual(this.code, aliAuthInfoResponse.code) && Intrinsics.areEqual(this.msg, aliAuthInfoResponse.msg) && Intrinsics.areEqual(this.data, aliAuthInfoResponse.data);
    }

    public final String getCode() {
        return this.code;
    }

    public final AliAuthInfoData getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.msg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        AliAuthInfoData aliAuthInfoData = this.data;
        return iHashCode2 + (aliAuthInfoData != null ? aliAuthInfoData.hashCode() : 0);
    }

    public String toString() {
        return "AliAuthInfoResponse(code=" + this.code + ", msg=" + this.msg + ", data=" + this.data + ")";
    }
}
