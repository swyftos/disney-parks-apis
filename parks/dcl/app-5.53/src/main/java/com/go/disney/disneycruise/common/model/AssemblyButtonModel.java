package com.go.disney.disneycruise.common.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssemblyButtonModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003JQ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "Ljava/io/Serializable;", AnalyticsConstants.EVENT_ID, "", "label", "alt", OnBoardMetricsAnalyticsConstants.ACTION, "type", "mobileAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getId", "()Ljava/lang/String;", "getLabel", "setLabel", "(Ljava/lang/String;)V", "getAlt", "getAction", "getType", "getMobileAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "equals", "", "other", "", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "toString", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class AssemblyButtonModel implements Serializable {
    public static final int $stable = 8;
    private final String action;
    private final String alt;
    private final String id;
    private String label;
    private final Analytics mobileAnalytics;
    private final String type;

    public AssemblyButtonModel() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ AssemblyButtonModel copy$default(AssemblyButtonModel assemblyButtonModel, String str, String str2, String str3, String str4, String str5, Analytics analytics, int i, Object obj) {
        if ((i & 1) != 0) {
            str = assemblyButtonModel.id;
        }
        if ((i & 2) != 0) {
            str2 = assemblyButtonModel.label;
        }
        if ((i & 4) != 0) {
            str3 = assemblyButtonModel.alt;
        }
        if ((i & 8) != 0) {
            str4 = assemblyButtonModel.action;
        }
        if ((i & 16) != 0) {
            str5 = assemblyButtonModel.type;
        }
        if ((i & 32) != 0) {
            analytics = assemblyButtonModel.mobileAnalytics;
        }
        String str6 = str5;
        Analytics analytics2 = analytics;
        return assemblyButtonModel.copy(str, str2, str3, str4, str6, analytics2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlt() {
        return this.alt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Analytics getMobileAnalytics() {
        return this.mobileAnalytics;
    }

    public final AssemblyButtonModel copy(String id, String label, String alt, String action, String type, Analytics mobileAnalytics) {
        return new AssemblyButtonModel(id, label, alt, action, type, mobileAnalytics);
    }

    public String toString() {
        return "AssemblyButtonModel(id=" + this.id + ", label=" + this.label + ", alt=" + this.alt + ", action=" + this.action + ", type=" + this.type + ", mobileAnalytics=" + this.mobileAnalytics + ')';
    }

    public AssemblyButtonModel(String str, String str2, String str3, String str4, String str5, Analytics analytics) {
        this.id = str;
        this.label = str2;
        this.alt = str3;
        this.action = str4;
        this.type = str5;
        this.mobileAnalytics = analytics;
    }

    public /* synthetic */ AssemblyButtonModel(String str, String str2, String str3, String str4, String str5, Analytics analytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : analytics);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final String getAlt() {
        return this.alt;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getType() {
        return this.type;
    }

    public final Analytics getMobileAnalytics() {
        return this.mobileAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(AssemblyButtonModel.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.AssemblyButtonModel");
        AssemblyButtonModel assemblyButtonModel = (AssemblyButtonModel) other;
        return Intrinsics.areEqual(this.id, assemblyButtonModel.id) && Intrinsics.areEqual(this.label, assemblyButtonModel.label) && Intrinsics.areEqual(this.alt, assemblyButtonModel.alt) && Intrinsics.areEqual(this.action, assemblyButtonModel.action) && Intrinsics.areEqual(this.type, assemblyButtonModel.type) && Intrinsics.areEqual(this.mobileAnalytics, assemblyButtonModel.mobileAnalytics);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.label;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.alt;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.action;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.type;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Analytics analytics = this.mobileAnalytics;
        return iHashCode5 + (analytics != null ? analytics.hashCode() : 0);
    }
}
