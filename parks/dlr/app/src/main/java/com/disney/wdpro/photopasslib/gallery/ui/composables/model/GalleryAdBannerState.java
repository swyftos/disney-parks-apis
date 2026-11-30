package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryAdBannerState;", "", "backgroundImageUrl", "", "title", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerTextConfig;", "description", "cta", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerCtaConfig;", "bannerDeeplink", "bannerDeeplinkType", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerTextConfig;Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerTextConfig;Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerCtaConfig;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundImageUrl", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerTextConfig;", "getDescription", "getCta", "()Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerCtaConfig;", "getBannerDeeplink", "getBannerDeeplinkType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GalleryAdBannerState {
    public static final int $stable = 8;

    @Nullable
    private final String backgroundImageUrl;

    @Nullable
    private final String bannerDeeplink;

    @Nullable
    private final String bannerDeeplinkType;

    @Nullable
    private final AdBannerCtaConfig cta;

    @Nullable
    private final AdBannerTextConfig description;

    @Nullable
    private final AdBannerTextConfig title;

    public GalleryAdBannerState(@Nullable String str, @Nullable AdBannerTextConfig adBannerTextConfig, @Nullable AdBannerTextConfig adBannerTextConfig2, @Nullable AdBannerCtaConfig adBannerCtaConfig, @Nullable String str2, @Nullable String str3) {
        this.backgroundImageUrl = str;
        this.title = adBannerTextConfig;
        this.description = adBannerTextConfig2;
        this.cta = adBannerCtaConfig;
        this.bannerDeeplink = str2;
        this.bannerDeeplinkType = str3;
    }

    public static /* synthetic */ GalleryAdBannerState copy$default(GalleryAdBannerState galleryAdBannerState, String str, AdBannerTextConfig adBannerTextConfig, AdBannerTextConfig adBannerTextConfig2, AdBannerCtaConfig adBannerCtaConfig, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = galleryAdBannerState.backgroundImageUrl;
        }
        if ((i & 2) != 0) {
            adBannerTextConfig = galleryAdBannerState.title;
        }
        if ((i & 4) != 0) {
            adBannerTextConfig2 = galleryAdBannerState.description;
        }
        if ((i & 8) != 0) {
            adBannerCtaConfig = galleryAdBannerState.cta;
        }
        if ((i & 16) != 0) {
            str2 = galleryAdBannerState.bannerDeeplink;
        }
        if ((i & 32) != 0) {
            str3 = galleryAdBannerState.bannerDeeplinkType;
        }
        String str4 = str2;
        String str5 = str3;
        return galleryAdBannerState.copy(str, adBannerTextConfig, adBannerTextConfig2, adBannerCtaConfig, str4, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AdBannerTextConfig getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AdBannerTextConfig getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AdBannerCtaConfig getCta() {
        return this.cta;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBannerDeeplink() {
        return this.bannerDeeplink;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBannerDeeplinkType() {
        return this.bannerDeeplinkType;
    }

    @NotNull
    public final GalleryAdBannerState copy(@Nullable String backgroundImageUrl, @Nullable AdBannerTextConfig title, @Nullable AdBannerTextConfig description, @Nullable AdBannerCtaConfig cta, @Nullable String bannerDeeplink, @Nullable String bannerDeeplinkType) {
        return new GalleryAdBannerState(backgroundImageUrl, title, description, cta, bannerDeeplink, bannerDeeplinkType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryAdBannerState)) {
            return false;
        }
        GalleryAdBannerState galleryAdBannerState = (GalleryAdBannerState) other;
        return Intrinsics.areEqual(this.backgroundImageUrl, galleryAdBannerState.backgroundImageUrl) && Intrinsics.areEqual(this.title, galleryAdBannerState.title) && Intrinsics.areEqual(this.description, galleryAdBannerState.description) && Intrinsics.areEqual(this.cta, galleryAdBannerState.cta) && Intrinsics.areEqual(this.bannerDeeplink, galleryAdBannerState.bannerDeeplink) && Intrinsics.areEqual(this.bannerDeeplinkType, galleryAdBannerState.bannerDeeplinkType);
    }

    @Nullable
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    @Nullable
    public final String getBannerDeeplink() {
        return this.bannerDeeplink;
    }

    @Nullable
    public final String getBannerDeeplinkType() {
        return this.bannerDeeplinkType;
    }

    @Nullable
    public final AdBannerCtaConfig getCta() {
        return this.cta;
    }

    @Nullable
    public final AdBannerTextConfig getDescription() {
        return this.description;
    }

    @Nullable
    public final AdBannerTextConfig getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.backgroundImageUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AdBannerTextConfig adBannerTextConfig = this.title;
        int iHashCode2 = (iHashCode + (adBannerTextConfig == null ? 0 : adBannerTextConfig.hashCode())) * 31;
        AdBannerTextConfig adBannerTextConfig2 = this.description;
        int iHashCode3 = (iHashCode2 + (adBannerTextConfig2 == null ? 0 : adBannerTextConfig2.hashCode())) * 31;
        AdBannerCtaConfig adBannerCtaConfig = this.cta;
        int iHashCode4 = (iHashCode3 + (adBannerCtaConfig == null ? 0 : adBannerCtaConfig.hashCode())) * 31;
        String str2 = this.bannerDeeplink;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bannerDeeplinkType;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GalleryAdBannerState(backgroundImageUrl=" + this.backgroundImageUrl + ", title=" + this.title + ", description=" + this.description + ", cta=" + this.cta + ", bannerDeeplink=" + this.bannerDeeplink + ", bannerDeeplinkType=" + this.bannerDeeplinkType + ")";
    }
}
