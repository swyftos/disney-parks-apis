package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DismissAnalyticsData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/DismissAnalyticsData;", "", "linkCategory", "", "pageVariant", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkCategory", "()Ljava/lang/String;", "setLinkCategory", "(Ljava/lang/String;)V", "getPageVariant", "setPageVariant", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DismissAnalyticsData {

    @SerializedName(AnalyticsConstants.LINK_CATEGORY_KEY)
    private String linkCategory;

    @SerializedName(AnalyticsConstants.PAGE_VARIANT)
    private String pageVariant;

    public static /* synthetic */ DismissAnalyticsData copy$default(DismissAnalyticsData dismissAnalyticsData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dismissAnalyticsData.linkCategory;
        }
        if ((i & 2) != 0) {
            str2 = dismissAnalyticsData.pageVariant;
        }
        return dismissAnalyticsData.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLinkCategory() {
        return this.linkCategory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageVariant() {
        return this.pageVariant;
    }

    public final DismissAnalyticsData copy(String linkCategory, String pageVariant) {
        return new DismissAnalyticsData(linkCategory, pageVariant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DismissAnalyticsData)) {
            return false;
        }
        DismissAnalyticsData dismissAnalyticsData = (DismissAnalyticsData) other;
        return Intrinsics.areEqual(this.linkCategory, dismissAnalyticsData.linkCategory) && Intrinsics.areEqual(this.pageVariant, dismissAnalyticsData.pageVariant);
    }

    public int hashCode() {
        String str = this.linkCategory;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageVariant;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DismissAnalyticsData(linkCategory=" + this.linkCategory + ", pageVariant=" + this.pageVariant + ")";
    }

    public DismissAnalyticsData(String str, String str2) {
        this.linkCategory = str;
        this.pageVariant = str2;
    }

    public final String getLinkCategory() {
        return this.linkCategory;
    }

    public final void setLinkCategory(String str) {
        this.linkCategory = str;
    }

    public final String getPageVariant() {
        return this.pageVariant;
    }

    public final void setPageVariant(String str) {
        this.pageVariant = str;
    }
}
