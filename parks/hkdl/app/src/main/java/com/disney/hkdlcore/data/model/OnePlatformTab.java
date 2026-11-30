package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/hkdlcore/data/model/OnePlatformTab;", C4Constants.LogDomain.DEFAULT, "productTag", C4Constants.LogDomain.DEFAULT, "tabKey", "order", C4Constants.LogDomain.DEFAULT, "analyticsKeys", "Lcom/disney/hkdlcore/data/model/TabAnalyticsKeys;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/disney/hkdlcore/data/model/TabAnalyticsKeys;)V", "getProductTag", "()Ljava/lang/String;", "getTabKey", "getOrder", "()I", "getAnalyticsKeys", "()Lcom/disney/hkdlcore/data/model/TabAnalyticsKeys;", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OnePlatformTab {
    public static final int $stable = 0;
    private final TabAnalyticsKeys analyticsKeys;
    private final int order;
    private final String productTag;
    private final String tabKey;

    public OnePlatformTab(String str, String str2, int i, TabAnalyticsKeys tabAnalyticsKeys) {
        Intrinsics.checkNotNullParameter(str, "productTag");
        Intrinsics.checkNotNullParameter(str2, "tabKey");
        this.productTag = str;
        this.tabKey = str2;
        this.order = i;
        this.analyticsKeys = tabAnalyticsKeys;
    }

    public static /* synthetic */ OnePlatformTab copy$default(OnePlatformTab onePlatformTab, String str, String str2, int i, TabAnalyticsKeys tabAnalyticsKeys, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onePlatformTab.productTag;
        }
        if ((i2 & 2) != 0) {
            str2 = onePlatformTab.tabKey;
        }
        if ((i2 & 4) != 0) {
            i = onePlatformTab.order;
        }
        if ((i2 & 8) != 0) {
            tabAnalyticsKeys = onePlatformTab.analyticsKeys;
        }
        return onePlatformTab.copy(str, str2, i, tabAnalyticsKeys);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductTag() {
        return this.productTag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTabKey() {
        return this.tabKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TabAnalyticsKeys getAnalyticsKeys() {
        return this.analyticsKeys;
    }

    public final OnePlatformTab copy(String productTag, String tabKey, int order, TabAnalyticsKeys analyticsKeys) {
        Intrinsics.checkNotNullParameter(productTag, "productTag");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        return new OnePlatformTab(productTag, tabKey, order, analyticsKeys);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnePlatformTab)) {
            return false;
        }
        OnePlatformTab onePlatformTab = (OnePlatformTab) other;
        return Intrinsics.areEqual(this.productTag, onePlatformTab.productTag) && Intrinsics.areEqual(this.tabKey, onePlatformTab.tabKey) && this.order == onePlatformTab.order && Intrinsics.areEqual(this.analyticsKeys, onePlatformTab.analyticsKeys);
    }

    public final TabAnalyticsKeys getAnalyticsKeys() {
        return this.analyticsKeys;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getProductTag() {
        return this.productTag;
    }

    public final String getTabKey() {
        return this.tabKey;
    }

    public int hashCode() {
        int iHashCode = ((((this.productTag.hashCode() * 31) + this.tabKey.hashCode()) * 31) + Integer.hashCode(this.order)) * 31;
        TabAnalyticsKeys tabAnalyticsKeys = this.analyticsKeys;
        return iHashCode + (tabAnalyticsKeys == null ? 0 : tabAnalyticsKeys.hashCode());
    }

    public String toString() {
        return "OnePlatformTab(productTag=" + this.productTag + ", tabKey=" + this.tabKey + ", order=" + this.order + ", analyticsKeys=" + this.analyticsKeys + ")";
    }
}
