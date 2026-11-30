package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_single_pass;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BundleTitleSubTitleRawContent;", "", "componentName", "", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "title", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BannerTextWithAccessibility;", "subtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BannerTextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BannerTextWithAccessibility;)V", "getComponentName", "()Ljava/lang/String;", "getContentType", "getTitle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BannerTextWithAccessibility;", "getSubtitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BundleTitleSubTitleRawContent {

    @Nullable
    private final String componentName;

    @Nullable
    private final String contentType;

    @Nullable
    private final BannerTextWithAccessibility subtitle;

    @Nullable
    private final BannerTextWithAccessibility title;

    public BundleTitleSubTitleRawContent(@Nullable String str, @Nullable String str2, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility2) {
        this.componentName = str;
        this.contentType = str2;
        this.title = bannerTextWithAccessibility;
        this.subtitle = bannerTextWithAccessibility2;
    }

    public static /* synthetic */ BundleTitleSubTitleRawContent copy$default(BundleTitleSubTitleRawContent bundleTitleSubTitleRawContent, String str, String str2, BannerTextWithAccessibility bannerTextWithAccessibility, BannerTextWithAccessibility bannerTextWithAccessibility2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bundleTitleSubTitleRawContent.componentName;
        }
        if ((i & 2) != 0) {
            str2 = bundleTitleSubTitleRawContent.contentType;
        }
        if ((i & 4) != 0) {
            bannerTextWithAccessibility = bundleTitleSubTitleRawContent.title;
        }
        if ((i & 8) != 0) {
            bannerTextWithAccessibility2 = bundleTitleSubTitleRawContent.subtitle;
        }
        return bundleTitleSubTitleRawContent.copy(str, str2, bannerTextWithAccessibility, bannerTextWithAccessibility2);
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
    public final BannerTextWithAccessibility getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BannerTextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final BundleTitleSubTitleRawContent copy(@Nullable String componentName, @Nullable String contentType, @Nullable BannerTextWithAccessibility title, @Nullable BannerTextWithAccessibility subtitle) {
        return new BundleTitleSubTitleRawContent(componentName, contentType, title, subtitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundleTitleSubTitleRawContent)) {
            return false;
        }
        BundleTitleSubTitleRawContent bundleTitleSubTitleRawContent = (BundleTitleSubTitleRawContent) other;
        return Intrinsics.areEqual(this.componentName, bundleTitleSubTitleRawContent.componentName) && Intrinsics.areEqual(this.contentType, bundleTitleSubTitleRawContent.contentType) && Intrinsics.areEqual(this.title, bundleTitleSubTitleRawContent.title) && Intrinsics.areEqual(this.subtitle, bundleTitleSubTitleRawContent.subtitle);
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
    public final BannerTextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final BannerTextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.componentName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility = this.title;
        int iHashCode3 = (iHashCode2 + (bannerTextWithAccessibility == null ? 0 : bannerTextWithAccessibility.hashCode())) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility2 = this.subtitle;
        return iHashCode3 + (bannerTextWithAccessibility2 != null ? bannerTextWithAccessibility2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BundleTitleSubTitleRawContent(componentName=" + this.componentName + ", contentType=" + this.contentType + ", title=" + this.title + ", subtitle=" + this.subtitle + ")";
    }
}
