package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/CollectStatusToastBanner;", "Ljava/io/Serializable;", "message", "", "confirmContent", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;)V", "getMessage", "()Ljava/lang/String;", "getConfirmContent", "getBannerType", "()Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CollectStatusToastBanner implements Serializable {
    private final MulanBanner.BannerType bannerType;
    private final String confirmContent;
    private final String message;

    public CollectStatusToastBanner(String str, String str2, MulanBanner.BannerType bannerType) {
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        this.message = str;
        this.confirmContent = str2;
        this.bannerType = bannerType;
    }

    public static /* synthetic */ CollectStatusToastBanner copy$default(CollectStatusToastBanner collectStatusToastBanner, String str, String str2, MulanBanner.BannerType bannerType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = collectStatusToastBanner.message;
        }
        if ((i & 2) != 0) {
            str2 = collectStatusToastBanner.confirmContent;
        }
        if ((i & 4) != 0) {
            bannerType = collectStatusToastBanner.bannerType;
        }
        return collectStatusToastBanner.copy(str, str2, bannerType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmContent() {
        return this.confirmContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MulanBanner.BannerType getBannerType() {
        return this.bannerType;
    }

    public final CollectStatusToastBanner copy(String message, String confirmContent, MulanBanner.BannerType bannerType) {
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        return new CollectStatusToastBanner(message, confirmContent, bannerType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectStatusToastBanner)) {
            return false;
        }
        CollectStatusToastBanner collectStatusToastBanner = (CollectStatusToastBanner) other;
        return Intrinsics.areEqual(this.message, collectStatusToastBanner.message) && Intrinsics.areEqual(this.confirmContent, collectStatusToastBanner.confirmContent) && this.bannerType == collectStatusToastBanner.bannerType;
    }

    public final MulanBanner.BannerType getBannerType() {
        return this.bannerType;
    }

    public final String getConfirmContent() {
        return this.confirmContent;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.confirmContent;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.bannerType.hashCode();
    }

    public String toString() {
        return "CollectStatusToastBanner(message=" + this.message + ", confirmContent=" + this.confirmContent + ", bannerType=" + this.bannerType + ")";
    }
}
