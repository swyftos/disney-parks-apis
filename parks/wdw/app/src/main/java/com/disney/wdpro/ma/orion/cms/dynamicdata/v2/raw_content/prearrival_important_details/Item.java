package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/Item;", "", "analytics", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/Analytics;", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/BannerTextWithAccessibility;", "subtitle", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/Analytics;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/BannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/BannerTextWithAccessibility;)V", "getAnalytics", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/Analytics;", "getTitle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/BannerTextWithAccessibility;", "getSubtitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Item {

    @Nullable
    private final Analytics analytics;

    @Nullable
    private final BannerTextWithAccessibility subtitle;

    @Nullable
    private final BannerTextWithAccessibility title;

    public Item(@Nullable Analytics analytics, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility2) {
        this.analytics = analytics;
        this.title = bannerTextWithAccessibility;
        this.subtitle = bannerTextWithAccessibility2;
    }

    public static /* synthetic */ Item copy$default(Item item, Analytics analytics, BannerTextWithAccessibility bannerTextWithAccessibility, BannerTextWithAccessibility bannerTextWithAccessibility2, int i, Object obj) {
        if ((i & 1) != 0) {
            analytics = item.analytics;
        }
        if ((i & 2) != 0) {
            bannerTextWithAccessibility = item.title;
        }
        if ((i & 4) != 0) {
            bannerTextWithAccessibility2 = item.subtitle;
        }
        return item.copy(analytics, bannerTextWithAccessibility, bannerTextWithAccessibility2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BannerTextWithAccessibility getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BannerTextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final Item copy(@Nullable Analytics analytics, @Nullable BannerTextWithAccessibility title, @Nullable BannerTextWithAccessibility subtitle) {
        return new Item(analytics, title, subtitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Item)) {
            return false;
        }
        Item item = (Item) other;
        return Intrinsics.areEqual(this.analytics, item.analytics) && Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.subtitle, item.subtitle);
    }

    @Nullable
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final BannerTextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final BannerTextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        Analytics analytics = this.analytics;
        int iHashCode = (analytics == null ? 0 : analytics.hashCode()) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility = this.title;
        int iHashCode2 = (iHashCode + (bannerTextWithAccessibility == null ? 0 : bannerTextWithAccessibility.hashCode())) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility2 = this.subtitle;
        return iHashCode2 + (bannerTextWithAccessibility2 != null ? bannerTextWithAccessibility2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Item(analytics=" + this.analytics + ", title=" + this.title + ", subtitle=" + this.subtitle + ")";
    }
}
