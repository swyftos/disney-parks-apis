package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003JQ\u0010\"\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBPhotoGalleryScreen;", "Ljava/io/Serializable;", "missingPhotosBanner", "Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosBanner;", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "screenTitle", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "storybookBanner", "Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;", "banners", "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassBanners;", "overflowMenu", "Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenu;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosBanner;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;Lcom/disney/wdpro/photopass/services/dto/CBPhotopassBanners;Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenu;)V", "getMissingPhotosBanner", "()Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosBanner;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getScreenTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getStorybookBanner", "()Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;", "getBanners", "()Lcom/disney/wdpro/photopass/services/dto/CBPhotopassBanners;", "getOverflowMenu", "()Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenu;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBPhotoGalleryScreen implements Serializable {

    @Nullable
    private final CBPhotopassBanners banners;

    @Nullable
    private final CBMissingPhotosBanner missingPhotosBanner;

    @Nullable
    private final CBOverflowMenu overflowMenu;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @Nullable
    private final CBGalleryBanner storybookBanner;

    @JsonCreator
    public CBPhotoGalleryScreen() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CBPhotoGalleryScreen copy$default(CBPhotoGalleryScreen cBPhotoGalleryScreen, CBMissingPhotosBanner cBMissingPhotosBanner, CBAnalytics cBAnalytics, CBText cBText, CBGalleryBanner cBGalleryBanner, CBPhotopassBanners cBPhotopassBanners, CBOverflowMenu cBOverflowMenu, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMissingPhotosBanner = cBPhotoGalleryScreen.missingPhotosBanner;
        }
        if ((i & 2) != 0) {
            cBAnalytics = cBPhotoGalleryScreen.screenAnalytics;
        }
        if ((i & 4) != 0) {
            cBText = cBPhotoGalleryScreen.screenTitle;
        }
        if ((i & 8) != 0) {
            cBGalleryBanner = cBPhotoGalleryScreen.storybookBanner;
        }
        if ((i & 16) != 0) {
            cBPhotopassBanners = cBPhotoGalleryScreen.banners;
        }
        if ((i & 32) != 0) {
            cBOverflowMenu = cBPhotoGalleryScreen.overflowMenu;
        }
        CBPhotopassBanners cBPhotopassBanners2 = cBPhotopassBanners;
        CBOverflowMenu cBOverflowMenu2 = cBOverflowMenu;
        return cBPhotoGalleryScreen.copy(cBMissingPhotosBanner, cBAnalytics, cBText, cBGalleryBanner, cBPhotopassBanners2, cBOverflowMenu2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMissingPhotosBanner getMissingPhotosBanner() {
        return this.missingPhotosBanner;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBGalleryBanner getStorybookBanner() {
        return this.storybookBanner;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBPhotopassBanners getBanners() {
        return this.banners;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBOverflowMenu getOverflowMenu() {
        return this.overflowMenu;
    }

    @NotNull
    public final CBPhotoGalleryScreen copy(@JsonProperty("missingPhotosBanner") @Nullable CBMissingPhotosBanner missingPhotosBanner, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("screenTitle") @Nullable CBText screenTitle, @JsonProperty("storybookBanner") @Nullable CBGalleryBanner storybookBanner, @JsonProperty("banners") @Nullable CBPhotopassBanners banners, @JsonProperty("overflowMenu") @Nullable CBOverflowMenu overflowMenu) {
        return new CBPhotoGalleryScreen(missingPhotosBanner, screenAnalytics, screenTitle, storybookBanner, banners, overflowMenu);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBPhotoGalleryScreen)) {
            return false;
        }
        CBPhotoGalleryScreen cBPhotoGalleryScreen = (CBPhotoGalleryScreen) other;
        return Intrinsics.areEqual(this.missingPhotosBanner, cBPhotoGalleryScreen.missingPhotosBanner) && Intrinsics.areEqual(this.screenAnalytics, cBPhotoGalleryScreen.screenAnalytics) && Intrinsics.areEqual(this.screenTitle, cBPhotoGalleryScreen.screenTitle) && Intrinsics.areEqual(this.storybookBanner, cBPhotoGalleryScreen.storybookBanner) && Intrinsics.areEqual(this.banners, cBPhotoGalleryScreen.banners) && Intrinsics.areEqual(this.overflowMenu, cBPhotoGalleryScreen.overflowMenu);
    }

    @Nullable
    public final CBPhotopassBanners getBanners() {
        return this.banners;
    }

    @Nullable
    public final CBMissingPhotosBanner getMissingPhotosBanner() {
        return this.missingPhotosBanner;
    }

    @Nullable
    public final CBOverflowMenu getOverflowMenu() {
        return this.overflowMenu;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final CBGalleryBanner getStorybookBanner() {
        return this.storybookBanner;
    }

    public int hashCode() {
        CBMissingPhotosBanner cBMissingPhotosBanner = this.missingPhotosBanner;
        int iHashCode = (cBMissingPhotosBanner == null ? 0 : cBMissingPhotosBanner.hashCode()) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode2 = (iHashCode + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBText cBText = this.screenTitle;
        int iHashCode3 = (iHashCode2 + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBGalleryBanner cBGalleryBanner = this.storybookBanner;
        int iHashCode4 = (iHashCode3 + (cBGalleryBanner == null ? 0 : cBGalleryBanner.hashCode())) * 31;
        CBPhotopassBanners cBPhotopassBanners = this.banners;
        int iHashCode5 = (iHashCode4 + (cBPhotopassBanners == null ? 0 : cBPhotopassBanners.hashCode())) * 31;
        CBOverflowMenu cBOverflowMenu = this.overflowMenu;
        return iHashCode5 + (cBOverflowMenu != null ? cBOverflowMenu.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBPhotoGalleryScreen(missingPhotosBanner=" + this.missingPhotosBanner + ", screenAnalytics=" + this.screenAnalytics + ", screenTitle=" + this.screenTitle + ", storybookBanner=" + this.storybookBanner + ", banners=" + this.banners + ", overflowMenu=" + this.overflowMenu + ")";
    }

    @JsonCreator
    public CBPhotoGalleryScreen(@JsonProperty("missingPhotosBanner") @Nullable CBMissingPhotosBanner cBMissingPhotosBanner, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("screenTitle") @Nullable CBText cBText, @JsonProperty("storybookBanner") @Nullable CBGalleryBanner cBGalleryBanner, @JsonProperty("banners") @Nullable CBPhotopassBanners cBPhotopassBanners, @JsonProperty("overflowMenu") @Nullable CBOverflowMenu cBOverflowMenu) {
        this.missingPhotosBanner = cBMissingPhotosBanner;
        this.screenAnalytics = cBAnalytics;
        this.screenTitle = cBText;
        this.storybookBanner = cBGalleryBanner;
        this.banners = cBPhotopassBanners;
        this.overflowMenu = cBOverflowMenu;
    }

    public /* synthetic */ CBPhotoGalleryScreen(CBMissingPhotosBanner cBMissingPhotosBanner, CBAnalytics cBAnalytics, CBText cBText, CBGalleryBanner cBGalleryBanner, CBPhotopassBanners cBPhotopassBanners, CBOverflowMenu cBOverflowMenu, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMissingPhotosBanner, (i & 2) != 0 ? null : cBAnalytics, (i & 4) != 0 ? null : cBText, (i & 8) != 0 ? null : cBGalleryBanner, (i & 16) != 0 ? null : cBPhotopassBanners, (i & 32) != 0 ? null : cBOverflowMenu);
    }
}
