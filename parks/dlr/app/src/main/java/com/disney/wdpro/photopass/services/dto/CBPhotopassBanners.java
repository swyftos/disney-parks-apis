package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBPhotopassBanners;", "", "apAddOn", "Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;", "ezprints", "activationGuidance", "memoryMaker", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;)V", "getApAddOn", "()Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;", "getEzprints", "getActivationGuidance", "getMemoryMaker", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBPhotopassBanners {

    @Nullable
    private final CBGalleryBanner activationGuidance;

    @Nullable
    private final CBGalleryBanner apAddOn;

    @Nullable
    private final CBGalleryBanner ezprints;

    @Nullable
    private final CBGalleryBanner memoryMaker;

    @JsonCreator
    public CBPhotopassBanners() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBPhotopassBanners copy$default(CBPhotopassBanners cBPhotopassBanners, CBGalleryBanner cBGalleryBanner, CBGalleryBanner cBGalleryBanner2, CBGalleryBanner cBGalleryBanner3, CBGalleryBanner cBGalleryBanner4, int i, Object obj) {
        if ((i & 1) != 0) {
            cBGalleryBanner = cBPhotopassBanners.apAddOn;
        }
        if ((i & 2) != 0) {
            cBGalleryBanner2 = cBPhotopassBanners.ezprints;
        }
        if ((i & 4) != 0) {
            cBGalleryBanner3 = cBPhotopassBanners.activationGuidance;
        }
        if ((i & 8) != 0) {
            cBGalleryBanner4 = cBPhotopassBanners.memoryMaker;
        }
        return cBPhotopassBanners.copy(cBGalleryBanner, cBGalleryBanner2, cBGalleryBanner3, cBGalleryBanner4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBGalleryBanner getApAddOn() {
        return this.apAddOn;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBGalleryBanner getEzprints() {
        return this.ezprints;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBGalleryBanner getActivationGuidance() {
        return this.activationGuidance;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBGalleryBanner getMemoryMaker() {
        return this.memoryMaker;
    }

    @NotNull
    public final CBPhotopassBanners copy(@JsonProperty("ap-add-on") @Nullable CBGalleryBanner apAddOn, @JsonProperty("ezprints") @Nullable CBGalleryBanner ezprints, @JsonProperty("activation-guidance") @Nullable CBGalleryBanner activationGuidance, @JsonProperty("memory-maker") @Nullable CBGalleryBanner memoryMaker) {
        return new CBPhotopassBanners(apAddOn, ezprints, activationGuidance, memoryMaker);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBPhotopassBanners)) {
            return false;
        }
        CBPhotopassBanners cBPhotopassBanners = (CBPhotopassBanners) other;
        return Intrinsics.areEqual(this.apAddOn, cBPhotopassBanners.apAddOn) && Intrinsics.areEqual(this.ezprints, cBPhotopassBanners.ezprints) && Intrinsics.areEqual(this.activationGuidance, cBPhotopassBanners.activationGuidance) && Intrinsics.areEqual(this.memoryMaker, cBPhotopassBanners.memoryMaker);
    }

    @Nullable
    public final CBGalleryBanner getActivationGuidance() {
        return this.activationGuidance;
    }

    @Nullable
    public final CBGalleryBanner getApAddOn() {
        return this.apAddOn;
    }

    @Nullable
    public final CBGalleryBanner getEzprints() {
        return this.ezprints;
    }

    @Nullable
    public final CBGalleryBanner getMemoryMaker() {
        return this.memoryMaker;
    }

    public int hashCode() {
        CBGalleryBanner cBGalleryBanner = this.apAddOn;
        int iHashCode = (cBGalleryBanner == null ? 0 : cBGalleryBanner.hashCode()) * 31;
        CBGalleryBanner cBGalleryBanner2 = this.ezprints;
        int iHashCode2 = (iHashCode + (cBGalleryBanner2 == null ? 0 : cBGalleryBanner2.hashCode())) * 31;
        CBGalleryBanner cBGalleryBanner3 = this.activationGuidance;
        int iHashCode3 = (iHashCode2 + (cBGalleryBanner3 == null ? 0 : cBGalleryBanner3.hashCode())) * 31;
        CBGalleryBanner cBGalleryBanner4 = this.memoryMaker;
        return iHashCode3 + (cBGalleryBanner4 != null ? cBGalleryBanner4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBPhotopassBanners(apAddOn=" + this.apAddOn + ", ezprints=" + this.ezprints + ", activationGuidance=" + this.activationGuidance + ", memoryMaker=" + this.memoryMaker + ")";
    }

    @JsonCreator
    public CBPhotopassBanners(@JsonProperty("ap-add-on") @Nullable CBGalleryBanner cBGalleryBanner, @JsonProperty("ezprints") @Nullable CBGalleryBanner cBGalleryBanner2, @JsonProperty("activation-guidance") @Nullable CBGalleryBanner cBGalleryBanner3, @JsonProperty("memory-maker") @Nullable CBGalleryBanner cBGalleryBanner4) {
        this.apAddOn = cBGalleryBanner;
        this.ezprints = cBGalleryBanner2;
        this.activationGuidance = cBGalleryBanner3;
        this.memoryMaker = cBGalleryBanner4;
    }

    public /* synthetic */ CBPhotopassBanners(CBGalleryBanner cBGalleryBanner, CBGalleryBanner cBGalleryBanner2, CBGalleryBanner cBGalleryBanner3, CBGalleryBanner cBGalleryBanner4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBGalleryBanner, (i & 2) != 0 ? null : cBGalleryBanner2, (i & 4) != 0 ? null : cBGalleryBanner3, (i & 8) != 0 ? null : cBGalleryBanner4);
    }
}
