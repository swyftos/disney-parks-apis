package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006$"}, d2 = {"Lcom/disney/hkdlcore/data/model/OnePlatformListing;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "storeCode", "tabs", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/data/model/OnePlatformTab;", "analyticsKeys", "Lcom/disney/hkdlcore/data/model/AnalyticsKeys;", "withItemOptionAvailabilityUrl", "howToUseDeeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/hkdlcore/data/model/AnalyticsKeys;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getStoreCode", "getTabs", "()Ljava/util/List;", "getAnalyticsKeys", "()Lcom/disney/hkdlcore/data/model/AnalyticsKeys;", "getWithItemOptionAvailabilityUrl", "getHowToUseDeeplink", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OnePlatformListing {
    public static final int $stable = 8;
    private final AnalyticsKeys analyticsKeys;
    private final String howToUseDeeplink;
    private final String id;
    private final String storeCode;
    private final List<OnePlatformTab> tabs;
    private final String withItemOptionAvailabilityUrl;

    public OnePlatformListing(String str, String str2, List<OnePlatformTab> list, AnalyticsKeys analyticsKeys, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        this.id = str;
        this.storeCode = str2;
        this.tabs = list;
        this.analyticsKeys = analyticsKeys;
        this.withItemOptionAvailabilityUrl = str3;
        this.howToUseDeeplink = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnePlatformListing copy$default(OnePlatformListing onePlatformListing, String str, String str2, List list, AnalyticsKeys analyticsKeys, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onePlatformListing.id;
        }
        if ((i & 2) != 0) {
            str2 = onePlatformListing.storeCode;
        }
        if ((i & 4) != 0) {
            list = onePlatformListing.tabs;
        }
        if ((i & 8) != 0) {
            analyticsKeys = onePlatformListing.analyticsKeys;
        }
        if ((i & 16) != 0) {
            str3 = onePlatformListing.withItemOptionAvailabilityUrl;
        }
        if ((i & 32) != 0) {
            str4 = onePlatformListing.howToUseDeeplink;
        }
        String str5 = str3;
        String str6 = str4;
        return onePlatformListing.copy(str, str2, list, analyticsKeys, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoreCode() {
        return this.storeCode;
    }

    public final List<OnePlatformTab> component3() {
        return this.tabs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AnalyticsKeys getAnalyticsKeys() {
        return this.analyticsKeys;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWithItemOptionAvailabilityUrl() {
        return this.withItemOptionAvailabilityUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHowToUseDeeplink() {
        return this.howToUseDeeplink;
    }

    public final OnePlatformListing copy(String id, String storeCode, List<OnePlatformTab> tabs, AnalyticsKeys analyticsKeys, String withItemOptionAvailabilityUrl, String howToUseDeeplink) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        return new OnePlatformListing(id, storeCode, tabs, analyticsKeys, withItemOptionAvailabilityUrl, howToUseDeeplink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnePlatformListing)) {
            return false;
        }
        OnePlatformListing onePlatformListing = (OnePlatformListing) other;
        return Intrinsics.areEqual(this.id, onePlatformListing.id) && Intrinsics.areEqual(this.storeCode, onePlatformListing.storeCode) && Intrinsics.areEqual(this.tabs, onePlatformListing.tabs) && Intrinsics.areEqual(this.analyticsKeys, onePlatformListing.analyticsKeys) && Intrinsics.areEqual(this.withItemOptionAvailabilityUrl, onePlatformListing.withItemOptionAvailabilityUrl) && Intrinsics.areEqual(this.howToUseDeeplink, onePlatformListing.howToUseDeeplink);
    }

    public final AnalyticsKeys getAnalyticsKeys() {
        return this.analyticsKeys;
    }

    public final String getHowToUseDeeplink() {
        return this.howToUseDeeplink;
    }

    public final String getId() {
        return this.id;
    }

    public final String getStoreCode() {
        return this.storeCode;
    }

    public final List<OnePlatformTab> getTabs() {
        return this.tabs;
    }

    public final String getWithItemOptionAvailabilityUrl() {
        return this.withItemOptionAvailabilityUrl;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.storeCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<OnePlatformTab> list = this.tabs;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        AnalyticsKeys analyticsKeys = this.analyticsKeys;
        int iHashCode4 = (iHashCode3 + (analyticsKeys == null ? 0 : analyticsKeys.hashCode())) * 31;
        String str2 = this.withItemOptionAvailabilityUrl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.howToUseDeeplink;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "OnePlatformListing(id=" + this.id + ", storeCode=" + this.storeCode + ", tabs=" + this.tabs + ", analyticsKeys=" + this.analyticsKeys + ", withItemOptionAvailabilityUrl=" + this.withItemOptionAvailabilityUrl + ", howToUseDeeplink=" + this.howToUseDeeplink + ")";
    }
}
