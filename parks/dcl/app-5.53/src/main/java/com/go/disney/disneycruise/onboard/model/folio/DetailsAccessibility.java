package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailsAccessibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/DetailsAccessibility;", "", "overviewHeader", "", "detailsHeader", "labelExpire", "labelTotalCharge", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOverviewHeader", "()Ljava/lang/String;", "setOverviewHeader", "(Ljava/lang/String;)V", "getDetailsHeader", "setDetailsHeader", "getLabelExpire", "setLabelExpire", "getLabelTotalCharge", "setLabelTotalCharge", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DetailsAccessibility {
    private String detailsHeader;
    private String labelExpire;
    private String labelTotalCharge;
    private String overviewHeader;

    public DetailsAccessibility() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ DetailsAccessibility copy$default(DetailsAccessibility detailsAccessibility, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = detailsAccessibility.overviewHeader;
        }
        if ((i & 2) != 0) {
            str2 = detailsAccessibility.detailsHeader;
        }
        if ((i & 4) != 0) {
            str3 = detailsAccessibility.labelExpire;
        }
        if ((i & 8) != 0) {
            str4 = detailsAccessibility.labelTotalCharge;
        }
        return detailsAccessibility.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOverviewHeader() {
        return this.overviewHeader;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetailsHeader() {
        return this.detailsHeader;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabelExpire() {
        return this.labelExpire;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabelTotalCharge() {
        return this.labelTotalCharge;
    }

    public final DetailsAccessibility copy(String overviewHeader, String detailsHeader, String labelExpire, String labelTotalCharge) {
        return new DetailsAccessibility(overviewHeader, detailsHeader, labelExpire, labelTotalCharge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailsAccessibility)) {
            return false;
        }
        DetailsAccessibility detailsAccessibility = (DetailsAccessibility) other;
        return Intrinsics.areEqual(this.overviewHeader, detailsAccessibility.overviewHeader) && Intrinsics.areEqual(this.detailsHeader, detailsAccessibility.detailsHeader) && Intrinsics.areEqual(this.labelExpire, detailsAccessibility.labelExpire) && Intrinsics.areEqual(this.labelTotalCharge, detailsAccessibility.labelTotalCharge);
    }

    public int hashCode() {
        String str = this.overviewHeader;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.detailsHeader;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.labelExpire;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.labelTotalCharge;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "DetailsAccessibility(overviewHeader=" + this.overviewHeader + ", detailsHeader=" + this.detailsHeader + ", labelExpire=" + this.labelExpire + ", labelTotalCharge=" + this.labelTotalCharge + ")";
    }

    public DetailsAccessibility(String str, String str2, String str3, String str4) {
        this.overviewHeader = str;
        this.detailsHeader = str2;
        this.labelExpire = str3;
        this.labelTotalCharge = str4;
    }

    public /* synthetic */ DetailsAccessibility(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public final String getOverviewHeader() {
        return this.overviewHeader;
    }

    public final void setOverviewHeader(String str) {
        this.overviewHeader = str;
    }

    public final String getDetailsHeader() {
        return this.detailsHeader;
    }

    public final void setDetailsHeader(String str) {
        this.detailsHeader = str;
    }

    public final String getLabelExpire() {
        return this.labelExpire;
    }

    public final void setLabelExpire(String str) {
        this.labelExpire = str;
    }

    public final String getLabelTotalCharge() {
        return this.labelTotalCharge;
    }

    public final void setLabelTotalCharge(String str) {
        this.labelTotalCharge = str;
    }
}
