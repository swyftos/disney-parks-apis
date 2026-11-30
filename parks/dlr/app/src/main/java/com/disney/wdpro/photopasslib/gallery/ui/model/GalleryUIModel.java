package com.disney.wdpro.photopasslib.gallery.ui.model;

import com.disney.wdpro.photopass.services.model.PhotopassGalleryBannerType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/GalleryUIModel;", "", "encountersUI", "", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/EncounterUI;", "mediaItems", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "metadataUI", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MetadataUI;", "bannerType", "Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MetadataUI;Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;)V", "getEncountersUI", "()Ljava/util/List;", "getMediaItems", "getMetadataUI", "()Lcom/disney/wdpro/photopasslib/gallery/ui/model/MetadataUI;", "getBannerType", "()Lcom/disney/wdpro/photopass/services/model/PhotopassGalleryBannerType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GalleryUIModel {
    public static final int $stable = 8;

    @Nullable
    private final PhotopassGalleryBannerType bannerType;

    @NotNull
    private final List<EncounterUI> encountersUI;

    @NotNull
    private final List<MediaItemUI> mediaItems;

    @Nullable
    private final MetadataUI metadataUI;

    public GalleryUIModel(@NotNull List<EncounterUI> list, @NotNull List<MediaItemUI> list2, @Nullable MetadataUI metadataUI, @Nullable PhotopassGalleryBannerType photopassGalleryBannerType) {
        Intrinsics.checkNotNullParameter(list, "encountersUI");
        Intrinsics.checkNotNullParameter(list2, "mediaItems");
        this.encountersUI = list;
        this.mediaItems = list2;
        this.metadataUI = metadataUI;
        this.bannerType = photopassGalleryBannerType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GalleryUIModel copy$default(GalleryUIModel galleryUIModel, List list, List list2, MetadataUI metadataUI, PhotopassGalleryBannerType photopassGalleryBannerType, int i, Object obj) {
        if ((i & 1) != 0) {
            list = galleryUIModel.encountersUI;
        }
        if ((i & 2) != 0) {
            list2 = galleryUIModel.mediaItems;
        }
        if ((i & 4) != 0) {
            metadataUI = galleryUIModel.metadataUI;
        }
        if ((i & 8) != 0) {
            photopassGalleryBannerType = galleryUIModel.bannerType;
        }
        return galleryUIModel.copy(list, list2, metadataUI, photopassGalleryBannerType);
    }

    @NotNull
    public final List<EncounterUI> component1() {
        return this.encountersUI;
    }

    @NotNull
    public final List<MediaItemUI> component2() {
        return this.mediaItems;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MetadataUI getMetadataUI() {
        return this.metadataUI;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PhotopassGalleryBannerType getBannerType() {
        return this.bannerType;
    }

    @NotNull
    public final GalleryUIModel copy(@NotNull List<EncounterUI> encountersUI, @NotNull List<MediaItemUI> mediaItems, @Nullable MetadataUI metadataUI, @Nullable PhotopassGalleryBannerType bannerType) {
        Intrinsics.checkNotNullParameter(encountersUI, "encountersUI");
        Intrinsics.checkNotNullParameter(mediaItems, "mediaItems");
        return new GalleryUIModel(encountersUI, mediaItems, metadataUI, bannerType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryUIModel)) {
            return false;
        }
        GalleryUIModel galleryUIModel = (GalleryUIModel) other;
        return Intrinsics.areEqual(this.encountersUI, galleryUIModel.encountersUI) && Intrinsics.areEqual(this.mediaItems, galleryUIModel.mediaItems) && Intrinsics.areEqual(this.metadataUI, galleryUIModel.metadataUI) && this.bannerType == galleryUIModel.bannerType;
    }

    @Nullable
    public final PhotopassGalleryBannerType getBannerType() {
        return this.bannerType;
    }

    @NotNull
    public final List<EncounterUI> getEncountersUI() {
        return this.encountersUI;
    }

    @NotNull
    public final List<MediaItemUI> getMediaItems() {
        return this.mediaItems;
    }

    @Nullable
    public final MetadataUI getMetadataUI() {
        return this.metadataUI;
    }

    public int hashCode() {
        int iHashCode = ((this.encountersUI.hashCode() * 31) + this.mediaItems.hashCode()) * 31;
        MetadataUI metadataUI = this.metadataUI;
        int iHashCode2 = (iHashCode + (metadataUI == null ? 0 : metadataUI.hashCode())) * 31;
        PhotopassGalleryBannerType photopassGalleryBannerType = this.bannerType;
        return iHashCode2 + (photopassGalleryBannerType != null ? photopassGalleryBannerType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GalleryUIModel(encountersUI=" + this.encountersUI + ", mediaItems=" + this.mediaItems + ", metadataUI=" + this.metadataUI + ", bannerType=" + this.bannerType + ")";
    }
}
