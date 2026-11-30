package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_single_pass;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BeforeWeGetStarted;", "", "heading", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BundleHeadingRawContent;", "selectGuestButton", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BundleTitleSubTitleRawContent;", MessageBundle.TITLE_ENTRY, "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BundleHeadingRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BundleTitleSubTitleRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BundleTitleSubTitleRawContent;)V", "getHeading", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BundleHeadingRawContent;", "getSelectGuestButton", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/BundleTitleSubTitleRawContent;", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BeforeWeGetStarted {

    @Nullable
    private final BundleHeadingRawContent heading;

    @Nullable
    private final BundleTitleSubTitleRawContent selectGuestButton;

    @Nullable
    private final BundleTitleSubTitleRawContent title;

    public BeforeWeGetStarted(@Nullable BundleHeadingRawContent bundleHeadingRawContent, @Nullable BundleTitleSubTitleRawContent bundleTitleSubTitleRawContent, @Nullable BundleTitleSubTitleRawContent bundleTitleSubTitleRawContent2) {
        this.heading = bundleHeadingRawContent;
        this.selectGuestButton = bundleTitleSubTitleRawContent;
        this.title = bundleTitleSubTitleRawContent2;
    }

    public static /* synthetic */ BeforeWeGetStarted copy$default(BeforeWeGetStarted beforeWeGetStarted, BundleHeadingRawContent bundleHeadingRawContent, BundleTitleSubTitleRawContent bundleTitleSubTitleRawContent, BundleTitleSubTitleRawContent bundleTitleSubTitleRawContent2, int i, Object obj) {
        if ((i & 1) != 0) {
            bundleHeadingRawContent = beforeWeGetStarted.heading;
        }
        if ((i & 2) != 0) {
            bundleTitleSubTitleRawContent = beforeWeGetStarted.selectGuestButton;
        }
        if ((i & 4) != 0) {
            bundleTitleSubTitleRawContent2 = beforeWeGetStarted.title;
        }
        return beforeWeGetStarted.copy(bundleHeadingRawContent, bundleTitleSubTitleRawContent, bundleTitleSubTitleRawContent2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BundleHeadingRawContent getHeading() {
        return this.heading;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BundleTitleSubTitleRawContent getSelectGuestButton() {
        return this.selectGuestButton;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BundleTitleSubTitleRawContent getTitle() {
        return this.title;
    }

    @NotNull
    public final BeforeWeGetStarted copy(@Nullable BundleHeadingRawContent heading, @Nullable BundleTitleSubTitleRawContent selectGuestButton, @Nullable BundleTitleSubTitleRawContent title) {
        return new BeforeWeGetStarted(heading, selectGuestButton, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeforeWeGetStarted)) {
            return false;
        }
        BeforeWeGetStarted beforeWeGetStarted = (BeforeWeGetStarted) other;
        return Intrinsics.areEqual(this.heading, beforeWeGetStarted.heading) && Intrinsics.areEqual(this.selectGuestButton, beforeWeGetStarted.selectGuestButton) && Intrinsics.areEqual(this.title, beforeWeGetStarted.title);
    }

    @Nullable
    public final BundleHeadingRawContent getHeading() {
        return this.heading;
    }

    @Nullable
    public final BundleTitleSubTitleRawContent getSelectGuestButton() {
        return this.selectGuestButton;
    }

    @Nullable
    public final BundleTitleSubTitleRawContent getTitle() {
        return this.title;
    }

    public int hashCode() {
        BundleHeadingRawContent bundleHeadingRawContent = this.heading;
        int iHashCode = (bundleHeadingRawContent == null ? 0 : bundleHeadingRawContent.hashCode()) * 31;
        BundleTitleSubTitleRawContent bundleTitleSubTitleRawContent = this.selectGuestButton;
        int iHashCode2 = (iHashCode + (bundleTitleSubTitleRawContent == null ? 0 : bundleTitleSubTitleRawContent.hashCode())) * 31;
        BundleTitleSubTitleRawContent bundleTitleSubTitleRawContent2 = this.title;
        return iHashCode2 + (bundleTitleSubTitleRawContent2 != null ? bundleTitleSubTitleRawContent2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BeforeWeGetStarted(heading=" + this.heading + ", selectGuestButton=" + this.selectGuestButton + ", title=" + this.title + ")";
    }
}
