package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner;

import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;", "", "showParty", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;", "showExperience", "purchaseAnother", "audioTales", "modify", "photoPassLenses", "photoPassPhotos", "redeem", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;)V", "getShowParty", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;", "getShowExperience", "getPurchaseAnother", "getAudioTales", "getModify", "getPhotoPassLenses", "getPhotoPassPhotos", "getRedeem", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CtaBundleRaw {

    @SerializedName("AUDIO_TALES")
    @Nullable
    private final BundleBannerRawContent audioTales;

    @SerializedName("MODIFY")
    @Nullable
    private final BundleBannerRawContent modify;

    @SerializedName("PHOTO_PASS_LENSES")
    @Nullable
    private final BundleBannerRawContent photoPassLenses;

    @SerializedName("PHOTO_PASS_PHOTOS")
    @Nullable
    private final BundleBannerRawContent photoPassPhotos;

    @SerializedName("PURCHASE_ANOTHER")
    @Nullable
    private final BundleBannerRawContent purchaseAnother;

    @SerializedName("REDEEM")
    @Nullable
    private final BundleBannerRawContent redeem;

    @SerializedName("SHOW_EXPERIENCE")
    @Nullable
    private final BundleBannerRawContent showExperience;

    @SerializedName("SHOW_PARTY")
    @Nullable
    private final BundleBannerRawContent showParty;

    public CtaBundleRaw(@Nullable BundleBannerRawContent bundleBannerRawContent, @Nullable BundleBannerRawContent bundleBannerRawContent2, @Nullable BundleBannerRawContent bundleBannerRawContent3, @Nullable BundleBannerRawContent bundleBannerRawContent4, @Nullable BundleBannerRawContent bundleBannerRawContent5, @Nullable BundleBannerRawContent bundleBannerRawContent6, @Nullable BundleBannerRawContent bundleBannerRawContent7, @Nullable BundleBannerRawContent bundleBannerRawContent8) {
        this.showParty = bundleBannerRawContent;
        this.showExperience = bundleBannerRawContent2;
        this.purchaseAnother = bundleBannerRawContent3;
        this.audioTales = bundleBannerRawContent4;
        this.modify = bundleBannerRawContent5;
        this.photoPassLenses = bundleBannerRawContent6;
        this.photoPassPhotos = bundleBannerRawContent7;
        this.redeem = bundleBannerRawContent8;
    }

    public static /* synthetic */ CtaBundleRaw copy$default(CtaBundleRaw ctaBundleRaw, BundleBannerRawContent bundleBannerRawContent, BundleBannerRawContent bundleBannerRawContent2, BundleBannerRawContent bundleBannerRawContent3, BundleBannerRawContent bundleBannerRawContent4, BundleBannerRawContent bundleBannerRawContent5, BundleBannerRawContent bundleBannerRawContent6, BundleBannerRawContent bundleBannerRawContent7, BundleBannerRawContent bundleBannerRawContent8, int i, Object obj) {
        if ((i & 1) != 0) {
            bundleBannerRawContent = ctaBundleRaw.showParty;
        }
        if ((i & 2) != 0) {
            bundleBannerRawContent2 = ctaBundleRaw.showExperience;
        }
        if ((i & 4) != 0) {
            bundleBannerRawContent3 = ctaBundleRaw.purchaseAnother;
        }
        if ((i & 8) != 0) {
            bundleBannerRawContent4 = ctaBundleRaw.audioTales;
        }
        if ((i & 16) != 0) {
            bundleBannerRawContent5 = ctaBundleRaw.modify;
        }
        if ((i & 32) != 0) {
            bundleBannerRawContent6 = ctaBundleRaw.photoPassLenses;
        }
        if ((i & 64) != 0) {
            bundleBannerRawContent7 = ctaBundleRaw.photoPassPhotos;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            bundleBannerRawContent8 = ctaBundleRaw.redeem;
        }
        BundleBannerRawContent bundleBannerRawContent9 = bundleBannerRawContent7;
        BundleBannerRawContent bundleBannerRawContent10 = bundleBannerRawContent8;
        BundleBannerRawContent bundleBannerRawContent11 = bundleBannerRawContent5;
        BundleBannerRawContent bundleBannerRawContent12 = bundleBannerRawContent6;
        return ctaBundleRaw.copy(bundleBannerRawContent, bundleBannerRawContent2, bundleBannerRawContent3, bundleBannerRawContent4, bundleBannerRawContent11, bundleBannerRawContent12, bundleBannerRawContent9, bundleBannerRawContent10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BundleBannerRawContent getShowParty() {
        return this.showParty;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BundleBannerRawContent getShowExperience() {
        return this.showExperience;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BundleBannerRawContent getPurchaseAnother() {
        return this.purchaseAnother;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BundleBannerRawContent getAudioTales() {
        return this.audioTales;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BundleBannerRawContent getModify() {
        return this.modify;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BundleBannerRawContent getPhotoPassLenses() {
        return this.photoPassLenses;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BundleBannerRawContent getPhotoPassPhotos() {
        return this.photoPassPhotos;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final BundleBannerRawContent getRedeem() {
        return this.redeem;
    }

    @NotNull
    public final CtaBundleRaw copy(@Nullable BundleBannerRawContent showParty, @Nullable BundleBannerRawContent showExperience, @Nullable BundleBannerRawContent purchaseAnother, @Nullable BundleBannerRawContent audioTales, @Nullable BundleBannerRawContent modify, @Nullable BundleBannerRawContent photoPassLenses, @Nullable BundleBannerRawContent photoPassPhotos, @Nullable BundleBannerRawContent redeem) {
        return new CtaBundleRaw(showParty, showExperience, purchaseAnother, audioTales, modify, photoPassLenses, photoPassPhotos, redeem);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaBundleRaw)) {
            return false;
        }
        CtaBundleRaw ctaBundleRaw = (CtaBundleRaw) other;
        return Intrinsics.areEqual(this.showParty, ctaBundleRaw.showParty) && Intrinsics.areEqual(this.showExperience, ctaBundleRaw.showExperience) && Intrinsics.areEqual(this.purchaseAnother, ctaBundleRaw.purchaseAnother) && Intrinsics.areEqual(this.audioTales, ctaBundleRaw.audioTales) && Intrinsics.areEqual(this.modify, ctaBundleRaw.modify) && Intrinsics.areEqual(this.photoPassLenses, ctaBundleRaw.photoPassLenses) && Intrinsics.areEqual(this.photoPassPhotos, ctaBundleRaw.photoPassPhotos) && Intrinsics.areEqual(this.redeem, ctaBundleRaw.redeem);
    }

    @Nullable
    public final BundleBannerRawContent getAudioTales() {
        return this.audioTales;
    }

    @Nullable
    public final BundleBannerRawContent getModify() {
        return this.modify;
    }

    @Nullable
    public final BundleBannerRawContent getPhotoPassLenses() {
        return this.photoPassLenses;
    }

    @Nullable
    public final BundleBannerRawContent getPhotoPassPhotos() {
        return this.photoPassPhotos;
    }

    @Nullable
    public final BundleBannerRawContent getPurchaseAnother() {
        return this.purchaseAnother;
    }

    @Nullable
    public final BundleBannerRawContent getRedeem() {
        return this.redeem;
    }

    @Nullable
    public final BundleBannerRawContent getShowExperience() {
        return this.showExperience;
    }

    @Nullable
    public final BundleBannerRawContent getShowParty() {
        return this.showParty;
    }

    public int hashCode() {
        BundleBannerRawContent bundleBannerRawContent = this.showParty;
        int iHashCode = (bundleBannerRawContent == null ? 0 : bundleBannerRawContent.hashCode()) * 31;
        BundleBannerRawContent bundleBannerRawContent2 = this.showExperience;
        int iHashCode2 = (iHashCode + (bundleBannerRawContent2 == null ? 0 : bundleBannerRawContent2.hashCode())) * 31;
        BundleBannerRawContent bundleBannerRawContent3 = this.purchaseAnother;
        int iHashCode3 = (iHashCode2 + (bundleBannerRawContent3 == null ? 0 : bundleBannerRawContent3.hashCode())) * 31;
        BundleBannerRawContent bundleBannerRawContent4 = this.audioTales;
        int iHashCode4 = (iHashCode3 + (bundleBannerRawContent4 == null ? 0 : bundleBannerRawContent4.hashCode())) * 31;
        BundleBannerRawContent bundleBannerRawContent5 = this.modify;
        int iHashCode5 = (iHashCode4 + (bundleBannerRawContent5 == null ? 0 : bundleBannerRawContent5.hashCode())) * 31;
        BundleBannerRawContent bundleBannerRawContent6 = this.photoPassLenses;
        int iHashCode6 = (iHashCode5 + (bundleBannerRawContent6 == null ? 0 : bundleBannerRawContent6.hashCode())) * 31;
        BundleBannerRawContent bundleBannerRawContent7 = this.photoPassPhotos;
        int iHashCode7 = (iHashCode6 + (bundleBannerRawContent7 == null ? 0 : bundleBannerRawContent7.hashCode())) * 31;
        BundleBannerRawContent bundleBannerRawContent8 = this.redeem;
        return iHashCode7 + (bundleBannerRawContent8 != null ? bundleBannerRawContent8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CtaBundleRaw(showParty=" + this.showParty + ", showExperience=" + this.showExperience + ", purchaseAnother=" + this.purchaseAnother + ", audioTales=" + this.audioTales + ", modify=" + this.modify + ", photoPassLenses=" + this.photoPassLenses + ", photoPassPhotos=" + this.photoPassPhotos + ", redeem=" + this.redeem + ")";
    }
}
