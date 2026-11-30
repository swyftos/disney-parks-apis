package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/ErrorRawData;", "", "icon", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/BannerIconWithAccessibility;", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/BannerTextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/BannerIconWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/BannerTextWithAccessibility;)V", "getIcon", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/BannerIconWithAccessibility;", "getTitle", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/BannerTextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ErrorRawData {

    @Nullable
    private final BannerIconWithAccessibility icon;

    @Nullable
    private final BannerTextWithAccessibility title;

    public ErrorRawData(@Nullable BannerIconWithAccessibility bannerIconWithAccessibility, @Nullable BannerTextWithAccessibility bannerTextWithAccessibility) {
        this.icon = bannerIconWithAccessibility;
        this.title = bannerTextWithAccessibility;
    }

    public static /* synthetic */ ErrorRawData copy$default(ErrorRawData errorRawData, BannerIconWithAccessibility bannerIconWithAccessibility, BannerTextWithAccessibility bannerTextWithAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            bannerIconWithAccessibility = errorRawData.icon;
        }
        if ((i & 2) != 0) {
            bannerTextWithAccessibility = errorRawData.title;
        }
        return errorRawData.copy(bannerIconWithAccessibility, bannerTextWithAccessibility);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BannerIconWithAccessibility getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BannerTextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    public final ErrorRawData copy(@Nullable BannerIconWithAccessibility icon, @Nullable BannerTextWithAccessibility title) {
        return new ErrorRawData(icon, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorRawData)) {
            return false;
        }
        ErrorRawData errorRawData = (ErrorRawData) other;
        return Intrinsics.areEqual(this.icon, errorRawData.icon) && Intrinsics.areEqual(this.title, errorRawData.title);
    }

    @Nullable
    public final BannerIconWithAccessibility getIcon() {
        return this.icon;
    }

    @Nullable
    public final BannerTextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        BannerIconWithAccessibility bannerIconWithAccessibility = this.icon;
        int iHashCode = (bannerIconWithAccessibility == null ? 0 : bannerIconWithAccessibility.hashCode()) * 31;
        BannerTextWithAccessibility bannerTextWithAccessibility = this.title;
        return iHashCode + (bannerTextWithAccessibility != null ? bannerTextWithAccessibility.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorRawData(icon=" + this.icon + ", title=" + this.title + ")";
    }
}
