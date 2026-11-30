package com.disney.wdpro.facilityui.fragments.detail.analytics;

import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/analytics/FinderDetailTrackingParam;", "Ljava/io/Serializable;", "isBestSellers", "", FinderDetailsActivity.TRACK_PREVIOUS_SCREEN_TYPE, "", "entryPoint", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "()Z", "getPreviousScreenType", "()Ljava/lang/String;", "getEntryPoint", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinderDetailTrackingParam implements Serializable {
    private final String entryPoint;
    private final boolean isBestSellers;
    private final String previousScreenType;

    public FinderDetailTrackingParam(boolean z, String str, String str2) {
        this.isBestSellers = z;
        this.previousScreenType = str;
        this.entryPoint = str2;
    }

    public static /* synthetic */ FinderDetailTrackingParam copy$default(FinderDetailTrackingParam finderDetailTrackingParam, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = finderDetailTrackingParam.isBestSellers;
        }
        if ((i & 2) != 0) {
            str = finderDetailTrackingParam.previousScreenType;
        }
        if ((i & 4) != 0) {
            str2 = finderDetailTrackingParam.entryPoint;
        }
        return finderDetailTrackingParam.copy(z, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsBestSellers() {
        return this.isBestSellers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreviousScreenType() {
        return this.previousScreenType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public final FinderDetailTrackingParam copy(boolean isBestSellers, String previousScreenType, String entryPoint) {
        return new FinderDetailTrackingParam(isBestSellers, previousScreenType, entryPoint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderDetailTrackingParam)) {
            return false;
        }
        FinderDetailTrackingParam finderDetailTrackingParam = (FinderDetailTrackingParam) other;
        return this.isBestSellers == finderDetailTrackingParam.isBestSellers && Intrinsics.areEqual(this.previousScreenType, finderDetailTrackingParam.previousScreenType) && Intrinsics.areEqual(this.entryPoint, finderDetailTrackingParam.entryPoint);
    }

    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public final String getPreviousScreenType() {
        return this.previousScreenType;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isBestSellers) * 31;
        String str = this.previousScreenType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.entryPoint;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isBestSellers() {
        return this.isBestSellers;
    }

    public String toString() {
        return "FinderDetailTrackingParam(isBestSellers=" + this.isBestSellers + ", previousScreenType=" + this.previousScreenType + ", entryPoint=" + this.entryPoint + ")";
    }
}
