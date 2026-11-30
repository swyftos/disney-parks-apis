package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/ExperienceImages;", "", "thumbnail", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Image;", "header", "square", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Image;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Image;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Image;)V", "getThumbnail", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/Image;", "getHeader", "getSquare", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceImages {

    @Nullable
    private final Image header;

    @Nullable
    private final Image square;

    @Nullable
    private final Image thumbnail;

    public ExperienceImages(@Nullable Image image, @Nullable Image image2, @Nullable Image image3) {
        this.thumbnail = image;
        this.header = image2;
        this.square = image3;
    }

    public static /* synthetic */ ExperienceImages copy$default(ExperienceImages experienceImages, Image image, Image image2, Image image3, int i, Object obj) {
        if ((i & 1) != 0) {
            image = experienceImages.thumbnail;
        }
        if ((i & 2) != 0) {
            image2 = experienceImages.header;
        }
        if ((i & 4) != 0) {
            image3 = experienceImages.square;
        }
        return experienceImages.copy(image, image2, image3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Image getThumbnail() {
        return this.thumbnail;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Image getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Image getSquare() {
        return this.square;
    }

    @NotNull
    public final ExperienceImages copy(@Nullable Image thumbnail, @Nullable Image header, @Nullable Image square) {
        return new ExperienceImages(thumbnail, header, square);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceImages)) {
            return false;
        }
        ExperienceImages experienceImages = (ExperienceImages) other;
        return Intrinsics.areEqual(this.thumbnail, experienceImages.thumbnail) && Intrinsics.areEqual(this.header, experienceImages.header) && Intrinsics.areEqual(this.square, experienceImages.square);
    }

    @Nullable
    public final Image getHeader() {
        return this.header;
    }

    @Nullable
    public final Image getSquare() {
        return this.square;
    }

    @Nullable
    public final Image getThumbnail() {
        return this.thumbnail;
    }

    public int hashCode() {
        Image image = this.thumbnail;
        int iHashCode = (image == null ? 0 : image.hashCode()) * 31;
        Image image2 = this.header;
        int iHashCode2 = (iHashCode + (image2 == null ? 0 : image2.hashCode())) * 31;
        Image image3 = this.square;
        return iHashCode2 + (image3 != null ? image3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceImages(thumbnail=" + this.thumbnail + ", header=" + this.header + ", square=" + this.square + ")";
    }
}
