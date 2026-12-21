package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterStationDescriptionCardRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterStationDescriptionCardRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "", "title", "description", "stationCode", "accessibilityDescription", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", OnBoardMetricsAnalyticsConstants.ACTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getDescription", "getStationCode", "getAccessibilityDescription", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getAction", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MusterStationDescriptionCardRM implements RecyclerViewType, Serializable {
    private final String accessibilityDescription;
    private final ActionEvent action;
    private final String description;
    private final String stationCode;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MusterStationDescriptionCardRM)) {
            return false;
        }
        MusterStationDescriptionCardRM musterStationDescriptionCardRM = (MusterStationDescriptionCardRM) other;
        return Intrinsics.areEqual(this.title, musterStationDescriptionCardRM.title) && Intrinsics.areEqual(this.description, musterStationDescriptionCardRM.description) && Intrinsics.areEqual(this.stationCode, musterStationDescriptionCardRM.stationCode) && Intrinsics.areEqual(this.accessibilityDescription, musterStationDescriptionCardRM.accessibilityDescription) && Intrinsics.areEqual(this.action, musterStationDescriptionCardRM.action);
    }

    public int getViewType() {
        return 135;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.stationCode.hashCode()) * 31;
        String str3 = this.accessibilityDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ActionEvent actionEvent = this.action;
        return iHashCode3 + (actionEvent != null ? actionEvent.hashCode() : 0);
    }

    public String toString() {
        return "MusterStationDescriptionCardRM(title=" + this.title + ", description=" + this.description + ", stationCode=" + this.stationCode + ", accessibilityDescription=" + this.accessibilityDescription + ", action=" + this.action + ')';
    }

    public MusterStationDescriptionCardRM(String str, String str2, String str3, String str4, ActionEvent actionEvent) {
        Intrinsics.checkNotNullParameter(str3, "stationCode");
        this.title = str;
        this.description = str2;
        this.stationCode = str3;
        this.accessibilityDescription = str4;
        this.action = actionEvent;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getStationCode() {
        return this.stationCode;
    }

    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }

    public final ActionEvent getAction() {
        return this.action;
    }
}
