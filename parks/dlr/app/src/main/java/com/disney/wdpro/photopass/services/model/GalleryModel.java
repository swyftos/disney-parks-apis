package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/GalleryModel;", "", "encounters", "", "Lcom/disney/wdpro/photopass/services/model/Encounter;", "metadataInfo", "Lcom/disney/wdpro/photopass/services/model/MetadataInfo;", "bannerType", "Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/photopass/services/model/MetadataInfo;Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;)V", "getEncounters", "()Ljava/util/List;", "getMetadataInfo", "()Lcom/disney/wdpro/photopass/services/model/MetadataInfo;", "getBannerType", "()Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class GalleryModel {

    @Nullable
    private final PhotopassGalleryBannerType bannerType;

    @NotNull
    private final List<Encounter> encounters;

    @Nullable
    private final MetadataInfo metadataInfo;

    public GalleryModel(@NotNull List<Encounter> list, @Nullable MetadataInfo metadataInfo, @Nullable PhotopassGalleryBannerType photopassGalleryBannerType) {
        Intrinsics.checkNotNullParameter(list, "encounters");
        this.encounters = list;
        this.metadataInfo = metadataInfo;
        this.bannerType = photopassGalleryBannerType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GalleryModel copy$default(GalleryModel galleryModel, List list, MetadataInfo metadataInfo, PhotopassGalleryBannerType photopassGalleryBannerType, int i, Object obj) {
        if ((i & 1) != 0) {
            list = galleryModel.encounters;
        }
        if ((i & 2) != 0) {
            metadataInfo = galleryModel.metadataInfo;
        }
        if ((i & 4) != 0) {
            photopassGalleryBannerType = galleryModel.bannerType;
        }
        return galleryModel.copy(list, metadataInfo, photopassGalleryBannerType);
    }

    @NotNull
    public final List<Encounter> component1() {
        return this.encounters;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MetadataInfo getMetadataInfo() {
        return this.metadataInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PhotopassGalleryBannerType getBannerType() {
        return this.bannerType;
    }

    @NotNull
    public final GalleryModel copy(@NotNull List<Encounter> encounters, @Nullable MetadataInfo metadataInfo, @Nullable PhotopassGalleryBannerType bannerType) {
        Intrinsics.checkNotNullParameter(encounters, "encounters");
        return new GalleryModel(encounters, metadataInfo, bannerType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryModel)) {
            return false;
        }
        GalleryModel galleryModel = (GalleryModel) other;
        return Intrinsics.areEqual(this.encounters, galleryModel.encounters) && Intrinsics.areEqual(this.metadataInfo, galleryModel.metadataInfo) && this.bannerType == galleryModel.bannerType;
    }

    @Nullable
    public final PhotopassGalleryBannerType getBannerType() {
        return this.bannerType;
    }

    @NotNull
    public final List<Encounter> getEncounters() {
        return this.encounters;
    }

    @Nullable
    public final MetadataInfo getMetadataInfo() {
        return this.metadataInfo;
    }

    public int hashCode() {
        int iHashCode = this.encounters.hashCode() * 31;
        MetadataInfo metadataInfo = this.metadataInfo;
        int iHashCode2 = (iHashCode + (metadataInfo == null ? 0 : metadataInfo.hashCode())) * 31;
        PhotopassGalleryBannerType photopassGalleryBannerType = this.bannerType;
        return iHashCode2 + (photopassGalleryBannerType != null ? photopassGalleryBannerType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GalleryModel(encounters=" + this.encounters + ", metadataInfo=" + this.metadataInfo + ", bannerType=" + this.bannerType + ")";
    }
}
