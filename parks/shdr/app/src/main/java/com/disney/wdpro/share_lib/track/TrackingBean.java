package com.disney.wdpro.share_lib.track;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/share_lib/track/TrackingBean;", "", "screenType", "", "pageName", "contentPosition", "contentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenType", "()Ljava/lang/String;", "getPageName", "getContentPosition", "getContentDescription", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TrackingBean {
    private final String contentDescription;
    private final String contentPosition;
    private final String pageName;
    private final String screenType;

    public TrackingBean(String str, String str2, String str3, String str4) {
        this.screenType = str;
        this.pageName = str2;
        this.contentPosition = str3;
        this.contentDescription = str4;
    }

    public static /* synthetic */ TrackingBean copy$default(TrackingBean trackingBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = trackingBean.screenType;
        }
        if ((i & 2) != 0) {
            str2 = trackingBean.pageName;
        }
        if ((i & 4) != 0) {
            str3 = trackingBean.contentPosition;
        }
        if ((i & 8) != 0) {
            str4 = trackingBean.contentDescription;
        }
        return trackingBean.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenType() {
        return this.screenType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentPosition() {
        return this.contentPosition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final TrackingBean copy(String screenType, String pageName, String contentPosition, String contentDescription) {
        return new TrackingBean(screenType, pageName, contentPosition, contentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackingBean)) {
            return false;
        }
        TrackingBean trackingBean = (TrackingBean) other;
        return Intrinsics.areEqual(this.screenType, trackingBean.screenType) && Intrinsics.areEqual(this.pageName, trackingBean.pageName) && Intrinsics.areEqual(this.contentPosition, trackingBean.contentPosition) && Intrinsics.areEqual(this.contentDescription, trackingBean.contentDescription);
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final String getContentPosition() {
        return this.contentPosition;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getScreenType() {
        return this.screenType;
    }

    public int hashCode() {
        String str = this.screenType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentPosition;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.contentDescription;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "TrackingBean(screenType=" + this.screenType + ", pageName=" + this.pageName + ", contentPosition=" + this.contentPosition + ", contentDescription=" + this.contentDescription + ")";
    }
}
