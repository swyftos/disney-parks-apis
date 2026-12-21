package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DismissAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalytics;", "", "value", "", "type", "data", "Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalyticsData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalyticsData;)V", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "getType", "setType", "getData", "()Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalyticsData;", "setData", "(Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalyticsData;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DismissAnalytics {

    @SerializedName("data")
    private DismissAnalyticsData data;
    private String type;
    private String value;

    public DismissAnalytics() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ DismissAnalytics copy$default(DismissAnalytics dismissAnalytics, String str, String str2, DismissAnalyticsData dismissAnalyticsData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dismissAnalytics.value;
        }
        if ((i & 2) != 0) {
            str2 = dismissAnalytics.type;
        }
        if ((i & 4) != 0) {
            dismissAnalyticsData = dismissAnalytics.data;
        }
        return dismissAnalytics.copy(str, str2, dismissAnalyticsData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DismissAnalyticsData getData() {
        return this.data;
    }

    public final DismissAnalytics copy(String value, String type, DismissAnalyticsData data) {
        return new DismissAnalytics(value, type, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DismissAnalytics)) {
            return false;
        }
        DismissAnalytics dismissAnalytics = (DismissAnalytics) other;
        return Intrinsics.areEqual(this.value, dismissAnalytics.value) && Intrinsics.areEqual(this.type, dismissAnalytics.type) && Intrinsics.areEqual(this.data, dismissAnalytics.data);
    }

    public int hashCode() {
        String str = this.value;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        DismissAnalyticsData dismissAnalyticsData = this.data;
        return iHashCode2 + (dismissAnalyticsData != null ? dismissAnalyticsData.hashCode() : 0);
    }

    public String toString() {
        return "DismissAnalytics(value=" + this.value + ", type=" + this.type + ", data=" + this.data + ")";
    }

    public DismissAnalytics(String str, String str2, DismissAnalyticsData dismissAnalyticsData) {
        this.value = str;
        this.type = str2;
        this.data = dismissAnalyticsData;
    }

    public /* synthetic */ DismissAnalytics(String str, String str2, DismissAnalyticsData dismissAnalyticsData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : dismissAnalyticsData);
    }

    public final String getValue() {
        return this.value;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final DismissAnalyticsData getData() {
        return this.data;
    }

    public final void setData(DismissAnalyticsData dismissAnalyticsData) {
        this.data = dismissAnalyticsData;
    }
}
