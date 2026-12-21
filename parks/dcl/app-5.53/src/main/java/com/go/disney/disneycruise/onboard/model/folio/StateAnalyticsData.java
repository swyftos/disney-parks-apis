package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateAnalyticsData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/StateAnalyticsData;", "", "entityType", "", "pageVariant", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEntityType", "()Ljava/lang/String;", "setEntityType", "(Ljava/lang/String;)V", "getPageVariant", "setPageVariant", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class StateAnalyticsData {

    @SerializedName("entity.type")
    private String entityType;

    @SerializedName(AnalyticsConstants.PAGE_VARIANT)
    private String pageVariant;

    /* JADX WARN: Illegal instructions before constructor call */
    public StateAnalyticsData() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ StateAnalyticsData copy$default(StateAnalyticsData stateAnalyticsData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stateAnalyticsData.entityType;
        }
        if ((i & 2) != 0) {
            str2 = stateAnalyticsData.pageVariant;
        }
        return stateAnalyticsData.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageVariant() {
        return this.pageVariant;
    }

    public final StateAnalyticsData copy(String entityType, String pageVariant) {
        return new StateAnalyticsData(entityType, pageVariant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateAnalyticsData)) {
            return false;
        }
        StateAnalyticsData stateAnalyticsData = (StateAnalyticsData) other;
        return Intrinsics.areEqual(this.entityType, stateAnalyticsData.entityType) && Intrinsics.areEqual(this.pageVariant, stateAnalyticsData.pageVariant);
    }

    public int hashCode() {
        String str = this.entityType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageVariant;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "StateAnalyticsData(entityType=" + this.entityType + ", pageVariant=" + this.pageVariant + ")";
    }

    public StateAnalyticsData(String str, String str2) {
        this.entityType = str;
        this.pageVariant = str2;
    }

    public /* synthetic */ StateAnalyticsData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getEntityType() {
        return this.entityType;
    }

    public final void setEntityType(String str) {
        this.entityType = str;
    }

    public final String getPageVariant() {
        return this.pageVariant;
    }

    public final void setPageVariant(String str) {
        this.pageVariant = str;
    }
}
