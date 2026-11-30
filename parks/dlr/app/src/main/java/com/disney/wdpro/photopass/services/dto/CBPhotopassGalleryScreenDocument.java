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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBPhotopassGalleryScreenDocument;", "Ljava/io/Serializable;", "missingPhotosScreen", "Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosScreen;", "noPhotosScreen", "Lcom/disney/wdpro/photopass/services/dto/CBNoPhotosScreen;", "photoGalleryScreen", "Lcom/disney/wdpro/photopass/services/dto/CBPhotoGalleryScreen;", "details", "Lcom/disney/wdpro/photopass/services/dto/CBDetails;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosScreen;Lcom/disney/wdpro/photopass/services/dto/CBNoPhotosScreen;Lcom/disney/wdpro/photopass/services/dto/CBPhotoGalleryScreen;Lcom/disney/wdpro/photopass/services/dto/CBDetails;)V", "getMissingPhotosScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosScreen;", "getNoPhotosScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBNoPhotosScreen;", "getPhotoGalleryScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBPhotoGalleryScreen;", "getDetails", "()Lcom/disney/wdpro/photopass/services/dto/CBDetails;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBPhotopassGalleryScreenDocument implements Serializable {

    @Nullable
    private final CBDetails details;

    @Nullable
    private final CBMissingPhotosScreen missingPhotosScreen;

    @Nullable
    private final CBNoPhotosScreen noPhotosScreen;

    @Nullable
    private final CBPhotoGalleryScreen photoGalleryScreen;

    @JsonCreator
    public CBPhotopassGalleryScreenDocument() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBPhotopassGalleryScreenDocument copy$default(CBPhotopassGalleryScreenDocument cBPhotopassGalleryScreenDocument, CBMissingPhotosScreen cBMissingPhotosScreen, CBNoPhotosScreen cBNoPhotosScreen, CBPhotoGalleryScreen cBPhotoGalleryScreen, CBDetails cBDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            cBMissingPhotosScreen = cBPhotopassGalleryScreenDocument.missingPhotosScreen;
        }
        if ((i & 2) != 0) {
            cBNoPhotosScreen = cBPhotopassGalleryScreenDocument.noPhotosScreen;
        }
        if ((i & 4) != 0) {
            cBPhotoGalleryScreen = cBPhotopassGalleryScreenDocument.photoGalleryScreen;
        }
        if ((i & 8) != 0) {
            cBDetails = cBPhotopassGalleryScreenDocument.details;
        }
        return cBPhotopassGalleryScreenDocument.copy(cBMissingPhotosScreen, cBNoPhotosScreen, cBPhotoGalleryScreen, cBDetails);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBMissingPhotosScreen getMissingPhotosScreen() {
        return this.missingPhotosScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBNoPhotosScreen getNoPhotosScreen() {
        return this.noPhotosScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBPhotoGalleryScreen getPhotoGalleryScreen() {
        return this.photoGalleryScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBDetails getDetails() {
        return this.details;
    }

    @NotNull
    public final CBPhotopassGalleryScreenDocument copy(@JsonProperty("missingPhotosScreen") @Nullable CBMissingPhotosScreen missingPhotosScreen, @JsonProperty("noPhotosScreen") @Nullable CBNoPhotosScreen noPhotosScreen, @JsonProperty("photoGalleryScreen") @Nullable CBPhotoGalleryScreen photoGalleryScreen, @JsonProperty("details") @Nullable CBDetails details) {
        return new CBPhotopassGalleryScreenDocument(missingPhotosScreen, noPhotosScreen, photoGalleryScreen, details);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBPhotopassGalleryScreenDocument)) {
            return false;
        }
        CBPhotopassGalleryScreenDocument cBPhotopassGalleryScreenDocument = (CBPhotopassGalleryScreenDocument) other;
        return Intrinsics.areEqual(this.missingPhotosScreen, cBPhotopassGalleryScreenDocument.missingPhotosScreen) && Intrinsics.areEqual(this.noPhotosScreen, cBPhotopassGalleryScreenDocument.noPhotosScreen) && Intrinsics.areEqual(this.photoGalleryScreen, cBPhotopassGalleryScreenDocument.photoGalleryScreen) && Intrinsics.areEqual(this.details, cBPhotopassGalleryScreenDocument.details);
    }

    @Nullable
    public final CBDetails getDetails() {
        return this.details;
    }

    @Nullable
    public final CBMissingPhotosScreen getMissingPhotosScreen() {
        return this.missingPhotosScreen;
    }

    @Nullable
    public final CBNoPhotosScreen getNoPhotosScreen() {
        return this.noPhotosScreen;
    }

    @Nullable
    public final CBPhotoGalleryScreen getPhotoGalleryScreen() {
        return this.photoGalleryScreen;
    }

    public int hashCode() {
        CBMissingPhotosScreen cBMissingPhotosScreen = this.missingPhotosScreen;
        int iHashCode = (cBMissingPhotosScreen == null ? 0 : cBMissingPhotosScreen.hashCode()) * 31;
        CBNoPhotosScreen cBNoPhotosScreen = this.noPhotosScreen;
        int iHashCode2 = (iHashCode + (cBNoPhotosScreen == null ? 0 : cBNoPhotosScreen.hashCode())) * 31;
        CBPhotoGalleryScreen cBPhotoGalleryScreen = this.photoGalleryScreen;
        int iHashCode3 = (iHashCode2 + (cBPhotoGalleryScreen == null ? 0 : cBPhotoGalleryScreen.hashCode())) * 31;
        CBDetails cBDetails = this.details;
        return iHashCode3 + (cBDetails != null ? cBDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBPhotopassGalleryScreenDocument(missingPhotosScreen=" + this.missingPhotosScreen + ", noPhotosScreen=" + this.noPhotosScreen + ", photoGalleryScreen=" + this.photoGalleryScreen + ", details=" + this.details + ")";
    }

    @JsonCreator
    public CBPhotopassGalleryScreenDocument(@JsonProperty("missingPhotosScreen") @Nullable CBMissingPhotosScreen cBMissingPhotosScreen, @JsonProperty("noPhotosScreen") @Nullable CBNoPhotosScreen cBNoPhotosScreen, @JsonProperty("photoGalleryScreen") @Nullable CBPhotoGalleryScreen cBPhotoGalleryScreen, @JsonProperty("details") @Nullable CBDetails cBDetails) {
        this.missingPhotosScreen = cBMissingPhotosScreen;
        this.noPhotosScreen = cBNoPhotosScreen;
        this.photoGalleryScreen = cBPhotoGalleryScreen;
        this.details = cBDetails;
    }

    public /* synthetic */ CBPhotopassGalleryScreenDocument(CBMissingPhotosScreen cBMissingPhotosScreen, CBNoPhotosScreen cBNoPhotosScreen, CBPhotoGalleryScreen cBPhotoGalleryScreen, CBDetails cBDetails, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBMissingPhotosScreen, (i & 2) != 0 ? null : cBNoPhotosScreen, (i & 4) != 0 ? null : cBPhotoGalleryScreen, (i & 8) != 0 ? null : cBDetails);
    }
}
