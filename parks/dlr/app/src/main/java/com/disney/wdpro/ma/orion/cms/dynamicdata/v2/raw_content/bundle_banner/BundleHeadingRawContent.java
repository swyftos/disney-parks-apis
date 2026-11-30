package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleHeadingRawContent;", "", "componentName", "", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "name", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent$BannerTextWithAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent$BannerTextWithAccessibility;)V", "getComponentName", "()Ljava/lang/String;", "getContentType", "getName", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent$BannerTextWithAccessibility;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BundleHeadingRawContent {

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final BundleBannerRawContent.BannerTextWithAccessibility name;

    public BundleHeadingRawContent(@Nullable String str, @Nullable String str2, @Nullable BundleBannerRawContent.BannerTextWithAccessibility bannerTextWithAccessibility) {
        this.componentName = str;
        this.contentType = str2;
        this.name = bannerTextWithAccessibility;
    }

    public static /* synthetic */ BundleHeadingRawContent copy$default(BundleHeadingRawContent bundleHeadingRawContent, String str, String str2, BundleBannerRawContent.BannerTextWithAccessibility bannerTextWithAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bundleHeadingRawContent.componentName;
        }
        if ((i & 2) != 0) {
            str2 = bundleHeadingRawContent.contentType;
        }
        if ((i & 4) != 0) {
            bannerTextWithAccessibility = bundleHeadingRawContent.name;
        }
        return bundleHeadingRawContent.copy(str, str2, bannerTextWithAccessibility);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BundleBannerRawContent.BannerTextWithAccessibility getName() {
        return this.name;
    }

    @NotNull
    public final BundleHeadingRawContent copy(@Nullable String componentName, @Nullable String contentType, @Nullable BundleBannerRawContent.BannerTextWithAccessibility name) {
        return new BundleHeadingRawContent(componentName, contentType, name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundleHeadingRawContent)) {
            return false;
        }
        BundleHeadingRawContent bundleHeadingRawContent = (BundleHeadingRawContent) other;
        return Intrinsics.areEqual(this.componentName, bundleHeadingRawContent.componentName) && Intrinsics.areEqual(this.contentType, bundleHeadingRawContent.contentType) && Intrinsics.areEqual(this.name, bundleHeadingRawContent.name);
    }

    @Nullable
    public final String getComponentName() {
        return this.componentName;
    }

    @Nullable
    public final String getContentType() {
        return this.contentType;
    }

    @Nullable
    public final BundleBannerRawContent.BannerTextWithAccessibility getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.componentName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        BundleBannerRawContent.BannerTextWithAccessibility bannerTextWithAccessibility = this.name;
        return iHashCode2 + (bannerTextWithAccessibility != null ? bannerTextWithAccessibility.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BundleHeadingRawContent(componentName=" + this.componentName + ", contentType=" + this.contentType + ", name=" + this.name + ")";
    }
}
