package com.disney.wdpro.share_lib.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/share_lib/response/MyPlanShareResponse;", "Ljava/io/Serializable;", "code", "", "msg", "data", "Lcom/disney/wdpro/share_lib/response/SharePlanInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/share_lib/response/SharePlanInfo;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getMsg", "setMsg", "getData", "()Lcom/disney/wdpro/share_lib/response/SharePlanInfo;", "setData", "(Lcom/disney/wdpro/share_lib/response/SharePlanInfo;)V", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyPlanShareResponse implements Serializable {
    private String code;
    private SharePlanInfo data;
    private String msg;

    public MyPlanShareResponse() {
        this(null, null, null, 7, null);
    }

    public MyPlanShareResponse(String str, String str2, SharePlanInfo sharePlanInfo) {
        this.code = str;
        this.msg = str2;
        this.data = sharePlanInfo;
    }

    public /* synthetic */ MyPlanShareResponse(String str, String str2, SharePlanInfo sharePlanInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : sharePlanInfo);
    }

    public static /* synthetic */ MyPlanShareResponse copy$default(MyPlanShareResponse myPlanShareResponse, String str, String str2, SharePlanInfo sharePlanInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myPlanShareResponse.code;
        }
        if ((i & 2) != 0) {
            str2 = myPlanShareResponse.msg;
        }
        if ((i & 4) != 0) {
            sharePlanInfo = myPlanShareResponse.data;
        }
        return myPlanShareResponse.copy(str, str2, sharePlanInfo);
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
    public final SharePlanInfo getData() {
        return this.data;
    }

    public final MyPlanShareResponse copy(String code, String msg, SharePlanInfo data) {
        return new MyPlanShareResponse(code, msg, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPlanShareResponse)) {
            return false;
        }
        MyPlanShareResponse myPlanShareResponse = (MyPlanShareResponse) other;
        return Intrinsics.areEqual(this.code, myPlanShareResponse.code) && Intrinsics.areEqual(this.msg, myPlanShareResponse.msg) && Intrinsics.areEqual(this.data, myPlanShareResponse.data);
    }

    public final String getCode() {
        return this.code;
    }

    public final SharePlanInfo getData() {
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
        SharePlanInfo sharePlanInfo = this.data;
        return iHashCode2 + (sharePlanInfo != null ? sharePlanInfo.hashCode() : 0);
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setData(SharePlanInfo sharePlanInfo) {
        this.data = sharePlanInfo;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public String toString() {
        return "MyPlanShareResponse(code=" + this.code + ", msg=" + this.msg + ", data=" + this.data + ")";
    }
}
