package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierItem;", "", "premierAnalytics", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierAnalytics;", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierBannerTextWithAccessibility;", "subtitle", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierAnalytics;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierBannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierBannerTextWithAccessibility;)V", "getPremierAnalytics", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierAnalytics;", "getTitle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierBannerTextWithAccessibility;", "getSubtitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PremierItem {

    @Nullable
    private final PremierAnalytics premierAnalytics;

    @Nullable
    private final PremierBannerTextWithAccessibility subtitle;

    @Nullable
    private final PremierBannerTextWithAccessibility title;

    public PremierItem(@Nullable PremierAnalytics premierAnalytics, @Nullable PremierBannerTextWithAccessibility premierBannerTextWithAccessibility, @Nullable PremierBannerTextWithAccessibility premierBannerTextWithAccessibility2) {
        this.premierAnalytics = premierAnalytics;
        this.title = premierBannerTextWithAccessibility;
        this.subtitle = premierBannerTextWithAccessibility2;
    }

    public static /* synthetic */ PremierItem copy$default(PremierItem premierItem, PremierAnalytics premierAnalytics, PremierBannerTextWithAccessibility premierBannerTextWithAccessibility, PremierBannerTextWithAccessibility premierBannerTextWithAccessibility2, int i, Object obj) {
        if ((i & 1) != 0) {
            premierAnalytics = premierItem.premierAnalytics;
        }
        if ((i & 2) != 0) {
            premierBannerTextWithAccessibility = premierItem.title;
        }
        if ((i & 4) != 0) {
            premierBannerTextWithAccessibility2 = premierItem.subtitle;
        }
        return premierItem.copy(premierAnalytics, premierBannerTextWithAccessibility, premierBannerTextWithAccessibility2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PremierAnalytics getPremierAnalytics() {
        return this.premierAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PremierBannerTextWithAccessibility getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PremierBannerTextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final PremierItem copy(@Nullable PremierAnalytics premierAnalytics, @Nullable PremierBannerTextWithAccessibility title, @Nullable PremierBannerTextWithAccessibility subtitle) {
        return new PremierItem(premierAnalytics, title, subtitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierItem)) {
            return false;
        }
        PremierItem premierItem = (PremierItem) other;
        return Intrinsics.areEqual(this.premierAnalytics, premierItem.premierAnalytics) && Intrinsics.areEqual(this.title, premierItem.title) && Intrinsics.areEqual(this.subtitle, premierItem.subtitle);
    }

    @Nullable
    public final PremierAnalytics getPremierAnalytics() {
        return this.premierAnalytics;
    }

    @Nullable
    public final PremierBannerTextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final PremierBannerTextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        PremierAnalytics premierAnalytics = this.premierAnalytics;
        int iHashCode = (premierAnalytics == null ? 0 : premierAnalytics.hashCode()) * 31;
        PremierBannerTextWithAccessibility premierBannerTextWithAccessibility = this.title;
        int iHashCode2 = (iHashCode + (premierBannerTextWithAccessibility == null ? 0 : premierBannerTextWithAccessibility.hashCode())) * 31;
        PremierBannerTextWithAccessibility premierBannerTextWithAccessibility2 = this.subtitle;
        return iHashCode2 + (premierBannerTextWithAccessibility2 != null ? premierBannerTextWithAccessibility2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PremierItem(premierAnalytics=" + this.premierAnalytics + ", title=" + this.title + ", subtitle=" + this.subtitle + ")";
    }
}
