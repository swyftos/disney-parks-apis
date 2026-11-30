package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/MultiPassRawContent;", "", "banner", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/PurchasedBundleBannerRaw;", "cta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;", "halfStack", "heading", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleHeadingRawContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/PurchasedBundleBannerRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/PurchasedBundleBannerRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleHeadingRawContent;)V", "getBanner", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/PurchasedBundleBannerRaw;", "getCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;", "getHalfStack", "getHeading", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleHeadingRawContent;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MultiPassRawContent {

    @Nullable
    private final PurchasedBundleBannerRaw banner;

    @Nullable
    private final CtaBundleRaw cta;

    @Nullable
    private final PurchasedBundleBannerRaw halfStack;

    @Nullable
    private final BundleHeadingRawContent heading;

    public MultiPassRawContent(@Nullable PurchasedBundleBannerRaw purchasedBundleBannerRaw, @Nullable CtaBundleRaw ctaBundleRaw, @Nullable PurchasedBundleBannerRaw purchasedBundleBannerRaw2, @Nullable BundleHeadingRawContent bundleHeadingRawContent) {
        this.banner = purchasedBundleBannerRaw;
        this.cta = ctaBundleRaw;
        this.halfStack = purchasedBundleBannerRaw2;
        this.heading = bundleHeadingRawContent;
    }

    public static /* synthetic */ MultiPassRawContent copy$default(MultiPassRawContent multiPassRawContent, PurchasedBundleBannerRaw purchasedBundleBannerRaw, CtaBundleRaw ctaBundleRaw, PurchasedBundleBannerRaw purchasedBundleBannerRaw2, BundleHeadingRawContent bundleHeadingRawContent, int i, Object obj) {
        if ((i & 1) != 0) {
            purchasedBundleBannerRaw = multiPassRawContent.banner;
        }
        if ((i & 2) != 0) {
            ctaBundleRaw = multiPassRawContent.cta;
        }
        if ((i & 4) != 0) {
            purchasedBundleBannerRaw2 = multiPassRawContent.halfStack;
        }
        if ((i & 8) != 0) {
            bundleHeadingRawContent = multiPassRawContent.heading;
        }
        return multiPassRawContent.copy(purchasedBundleBannerRaw, ctaBundleRaw, purchasedBundleBannerRaw2, bundleHeadingRawContent);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PurchasedBundleBannerRaw getBanner() {
        return this.banner;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CtaBundleRaw getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PurchasedBundleBannerRaw getHalfStack() {
        return this.halfStack;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BundleHeadingRawContent getHeading() {
        return this.heading;
    }

    @NotNull
    public final MultiPassRawContent copy(@Nullable PurchasedBundleBannerRaw banner, @Nullable CtaBundleRaw cta, @Nullable PurchasedBundleBannerRaw halfStack, @Nullable BundleHeadingRawContent heading) {
        return new MultiPassRawContent(banner, cta, halfStack, heading);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPassRawContent)) {
            return false;
        }
        MultiPassRawContent multiPassRawContent = (MultiPassRawContent) other;
        return Intrinsics.areEqual(this.banner, multiPassRawContent.banner) && Intrinsics.areEqual(this.cta, multiPassRawContent.cta) && Intrinsics.areEqual(this.halfStack, multiPassRawContent.halfStack) && Intrinsics.areEqual(this.heading, multiPassRawContent.heading);
    }

    @Nullable
    public final PurchasedBundleBannerRaw getBanner() {
        return this.banner;
    }

    @Nullable
    public final CtaBundleRaw getCta() {
        return this.cta;
    }

    @Nullable
    public final PurchasedBundleBannerRaw getHalfStack() {
        return this.halfStack;
    }

    @Nullable
    public final BundleHeadingRawContent getHeading() {
        return this.heading;
    }

    public int hashCode() {
        PurchasedBundleBannerRaw purchasedBundleBannerRaw = this.banner;
        int iHashCode = (purchasedBundleBannerRaw == null ? 0 : purchasedBundleBannerRaw.hashCode()) * 31;
        CtaBundleRaw ctaBundleRaw = this.cta;
        int iHashCode2 = (iHashCode + (ctaBundleRaw == null ? 0 : ctaBundleRaw.hashCode())) * 31;
        PurchasedBundleBannerRaw purchasedBundleBannerRaw2 = this.halfStack;
        int iHashCode3 = (iHashCode2 + (purchasedBundleBannerRaw2 == null ? 0 : purchasedBundleBannerRaw2.hashCode())) * 31;
        BundleHeadingRawContent bundleHeadingRawContent = this.heading;
        return iHashCode3 + (bundleHeadingRawContent != null ? bundleHeadingRawContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MultiPassRawContent(banner=" + this.banner + ", cta=" + this.cta + ", halfStack=" + this.halfStack + ", heading=" + this.heading + ")";
    }
}
