package com.disney.wdpro.facilityui.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facilityui/model/TodayPlanResponse;", "Ljava/io/Serializable;", "code", "", "msg", "traceId", "data", "Lcom/disney/wdpro/facilityui/model/TodayPlan;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facilityui/model/TodayPlan;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getMsg", "setMsg", "getTraceId", "setTraceId", "getData", "()Lcom/disney/wdpro/facilityui/model/TodayPlan;", "setData", "(Lcom/disney/wdpro/facilityui/model/TodayPlan;)V", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TodayPlanResponse implements Serializable {
    private String code;
    private TodayPlan data;
    private String msg;
    private String traceId;

    public TodayPlanResponse(String str, String str2, String str3, TodayPlan data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.code = str;
        this.msg = str2;
        this.traceId = str3;
        this.data = data;
    }

    public /* synthetic */ TodayPlanResponse(String str, String str2, String str3, TodayPlan todayPlan, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, todayPlan);
    }

    public static /* synthetic */ TodayPlanResponse copy$default(TodayPlanResponse todayPlanResponse, String str, String str2, String str3, TodayPlan todayPlan, int i, Object obj) {
        if ((i & 1) != 0) {
            str = todayPlanResponse.code;
        }
        if ((i & 2) != 0) {
            str2 = todayPlanResponse.msg;
        }
        if ((i & 4) != 0) {
            str3 = todayPlanResponse.traceId;
        }
        if ((i & 8) != 0) {
            todayPlan = todayPlanResponse.data;
        }
        return todayPlanResponse.copy(str, str2, str3, todayPlan);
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
    public final String getTraceId() {
        return this.traceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TodayPlan getData() {
        return this.data;
    }

    public final TodayPlanResponse copy(String code, String msg, String traceId, TodayPlan data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new TodayPlanResponse(code, msg, traceId, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TodayPlanResponse)) {
            return false;
        }
        TodayPlanResponse todayPlanResponse = (TodayPlanResponse) other;
        return Intrinsics.areEqual(this.code, todayPlanResponse.code) && Intrinsics.areEqual(this.msg, todayPlanResponse.msg) && Intrinsics.areEqual(this.traceId, todayPlanResponse.traceId) && Intrinsics.areEqual(this.data, todayPlanResponse.data);
    }

    public final String getCode() {
        return this.code;
    }

    public final TodayPlan getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.msg;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.traceId;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.data.hashCode();
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setData(TodayPlan todayPlan) {
        Intrinsics.checkNotNullParameter(todayPlan, "<set-?>");
        this.data = todayPlan;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setTraceId(String str) {
        this.traceId = str;
    }

    public String toString() {
        return "TodayPlanResponse(code=" + this.code + ", msg=" + this.msg + ", traceId=" + this.traceId + ", data=" + this.data + ")";
    }
}
