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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosBanner;", "Ljava/io/Serializable;", "description", "Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosDescription;", "icon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosDescription;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBText;)V", "getDescription", "()Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosDescription;", "getIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBMissingPhotosBanner implements Serializable {

    @Nullable
    private final CBMissingPhotosDescription description;

    @Nullable
    private final CBMedia icon;

    @Nullable
    private final CBText title;

    @JsonCreator
    public CBMissingPhotosBanner() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBMissingPhotosBanner copy$default(CBMissingPhotosBanner cBMissingPhotosBanner, CBMissingPhotosDescription cBMissingPhotosDescription, CBMedia cBMedia, CBText cBText, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMissingPhotosDescription = cBMissingPhotosBanner.description;
        }
        if ((i & 2) != 0) {
            cBMedia = cBMissingPhotosBanner.icon;
        }
        if ((i & 4) != 0) {
            cBText = cBMissingPhotosBanner.title;
        }
        return cBMissingPhotosBanner.copy(cBMissingPhotosDescription, cBMedia, cBText);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMissingPhotosDescription getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBText getTitle() {
        return this.title;
    }

    @NotNull
    public final CBMissingPhotosBanner copy(@JsonProperty("description") @Nullable CBMissingPhotosDescription description, @JsonProperty("icon:") @Nullable CBMedia icon, @JsonProperty("title") @Nullable CBText title) {
        return new CBMissingPhotosBanner(description, icon, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBMissingPhotosBanner)) {
            return false;
        }
        CBMissingPhotosBanner cBMissingPhotosBanner = (CBMissingPhotosBanner) other;
        return Intrinsics.areEqual(this.description, cBMissingPhotosBanner.description) && Intrinsics.areEqual(this.icon, cBMissingPhotosBanner.icon) && Intrinsics.areEqual(this.title, cBMissingPhotosBanner.title);
    }

    @Nullable
    public final CBMissingPhotosDescription getDescription() {
        return this.description;
    }

    @Nullable
    public final CBMedia getIcon() {
        return this.icon;
    }

    @Nullable
    public final CBText getTitle() {
        return this.title;
    }

    public int hashCode() {
        CBMissingPhotosDescription cBMissingPhotosDescription = this.description;
        int iHashCode = (cBMissingPhotosDescription == null ? 0 : cBMissingPhotosDescription.hashCode()) * 31;
        CBMedia cBMedia = this.icon;
        int iHashCode2 = (iHashCode + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        CBText cBText = this.title;
        return iHashCode2 + (cBText != null ? cBText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBMissingPhotosBanner(description=" + this.description + ", icon=" + this.icon + ", title=" + this.title + ")";
    }

    @JsonCreator
    public CBMissingPhotosBanner(@JsonProperty("description") @Nullable CBMissingPhotosDescription cBMissingPhotosDescription, @JsonProperty("icon:") @Nullable CBMedia cBMedia, @JsonProperty("title") @Nullable CBText cBText) {
        this.description = cBMissingPhotosDescription;
        this.icon = cBMedia;
        this.title = cBText;
    }

    public /* synthetic */ CBMissingPhotosBanner(CBMissingPhotosDescription cBMissingPhotosDescription, CBMedia cBMedia, CBText cBText, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMissingPhotosDescription, (i & 2) != 0 ? null : cBMedia, (i & 4) != 0 ? null : cBText);
    }
}
