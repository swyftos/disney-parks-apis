package com.disney.wdpro.facility.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/facility/model/CtasItem;", "Ljava/io/Serializable;", "analytics", "Lcom/disney/wdpro/facility/model/Analytics;", "deeplink", "", "icon", "accessibilityTitle", "minAppVersion", "title", "<init>", "(Lcom/disney/wdpro/facility/model/Analytics;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnalytics", "()Lcom/disney/wdpro/facility/model/Analytics;", "getDeeplink", "()Ljava/lang/String;", "getIcon", "getAccessibilityTitle", "getMinAppVersion", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CtasItem implements Serializable {
    private final String accessibilityTitle;
    private final Analytics analytics;
    private final String deeplink;
    private final String icon;
    private final String minAppVersion;
    private final String title;

    public CtasItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CtasItem copy$default(CtasItem ctasItem, Analytics analytics, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            analytics = ctasItem.analytics;
        }
        if ((i & 2) != 0) {
            str = ctasItem.deeplink;
        }
        if ((i & 4) != 0) {
            str2 = ctasItem.icon;
        }
        if ((i & 8) != 0) {
            str3 = ctasItem.accessibilityTitle;
        }
        if ((i & 16) != 0) {
            str4 = ctasItem.minAppVersion;
        }
        if ((i & 32) != 0) {
            str5 = ctasItem.title;
        }
        String str6 = str4;
        String str7 = str5;
        return ctasItem.copy(analytics, str, str2, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final CtasItem copy(Analytics analytics, String deeplink, String icon, String accessibilityTitle, String minAppVersion, String title) {
        return new CtasItem(analytics, deeplink, icon, accessibilityTitle, minAppVersion, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtasItem)) {
            return false;
        }
        CtasItem ctasItem = (CtasItem) other;
        return Intrinsics.areEqual(this.analytics, ctasItem.analytics) && Intrinsics.areEqual(this.deeplink, ctasItem.deeplink) && Intrinsics.areEqual(this.icon, ctasItem.icon) && Intrinsics.areEqual(this.accessibilityTitle, ctasItem.accessibilityTitle) && Intrinsics.areEqual(this.minAppVersion, ctasItem.minAppVersion) && Intrinsics.areEqual(this.title, ctasItem.title);
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        Analytics analytics = this.analytics;
        int iHashCode = (analytics == null ? 0 : analytics.hashCode()) * 31;
        String str = this.deeplink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessibilityTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.minAppVersion;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "CtasItem(analytics=" + this.analytics + ", deeplink=" + this.deeplink + ", icon=" + this.icon + ", accessibilityTitle=" + this.accessibilityTitle + ", minAppVersion=" + this.minAppVersion + ", title=" + this.title + ")";
    }

    public CtasItem(Analytics analytics, String str, String str2, String str3, String str4, String str5) {
        this.analytics = analytics;
        this.deeplink = str;
        this.icon = str2;
        this.accessibilityTitle = str3;
        this.minAppVersion = str4;
        this.title = str5;
    }

    public /* synthetic */ CtasItem(Analytics analytics, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : analytics, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5);
    }
}
