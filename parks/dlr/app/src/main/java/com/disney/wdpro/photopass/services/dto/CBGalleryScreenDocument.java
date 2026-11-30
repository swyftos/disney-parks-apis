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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBGalleryScreenDocument;", "Ljava/io/Serializable;", "galleryInfo", "Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "galleryMessage", "Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getGalleryInfo", "()Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "getGalleryMessage", "()Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBGalleryScreenDocument implements Serializable {

    @Nullable
    private final CBEducationModal galleryInfo;

    @Nullable
    private final CBAutomatedModal galleryMessage;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @JsonCreator
    public CBGalleryScreenDocument() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CBGalleryScreenDocument copy$default(CBGalleryScreenDocument cBGalleryScreenDocument, CBEducationModal cBEducationModal, CBAutomatedModal cBAutomatedModal, CBAnalytics cBAnalytics, int i, Object obj) {
        if ((i & 1) != 0) {
            cBEducationModal = cBGalleryScreenDocument.galleryInfo;
        }
        if ((i & 2) != 0) {
            cBAutomatedModal = cBGalleryScreenDocument.galleryMessage;
        }
        if ((i & 4) != 0) {
            cBAnalytics = cBGalleryScreenDocument.screenAnalytics;
        }
        return cBGalleryScreenDocument.copy(cBEducationModal, cBAutomatedModal, cBAnalytics);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBEducationModal getGalleryInfo() {
        return this.galleryInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBAutomatedModal getGalleryMessage() {
        return this.galleryMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @NotNull
    public final CBGalleryScreenDocument copy(@JsonProperty("galleryInfo") @Nullable CBEducationModal galleryInfo, @JsonProperty("galleryMessage") @Nullable CBAutomatedModal galleryMessage, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics) {
        return new CBGalleryScreenDocument(galleryInfo, galleryMessage, screenAnalytics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBGalleryScreenDocument)) {
            return false;
        }
        CBGalleryScreenDocument cBGalleryScreenDocument = (CBGalleryScreenDocument) other;
        return Intrinsics.areEqual(this.galleryInfo, cBGalleryScreenDocument.galleryInfo) && Intrinsics.areEqual(this.galleryMessage, cBGalleryScreenDocument.galleryMessage) && Intrinsics.areEqual(this.screenAnalytics, cBGalleryScreenDocument.screenAnalytics);
    }

    @Nullable
    public final CBEducationModal getGalleryInfo() {
        return this.galleryInfo;
    }

    @Nullable
    public final CBAutomatedModal getGalleryMessage() {
        return this.galleryMessage;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    public int hashCode() {
        CBEducationModal cBEducationModal = this.galleryInfo;
        int iHashCode = (cBEducationModal == null ? 0 : cBEducationModal.hashCode()) * 31;
        CBAutomatedModal cBAutomatedModal = this.galleryMessage;
        int iHashCode2 = (iHashCode + (cBAutomatedModal == null ? 0 : cBAutomatedModal.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        return iHashCode2 + (cBAnalytics != null ? cBAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBGalleryScreenDocument(galleryInfo=" + this.galleryInfo + ", galleryMessage=" + this.galleryMessage + ", screenAnalytics=" + this.screenAnalytics + ")";
    }

    @JsonCreator
    public CBGalleryScreenDocument(@JsonProperty("galleryInfo") @Nullable CBEducationModal cBEducationModal, @JsonProperty("galleryMessage") @Nullable CBAutomatedModal cBAutomatedModal, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics) {
        this.galleryInfo = cBEducationModal;
        this.galleryMessage = cBAutomatedModal;
        this.screenAnalytics = cBAnalytics;
    }

    public /* synthetic */ CBGalleryScreenDocument(CBEducationModal cBEducationModal, CBAutomatedModal cBAutomatedModal, CBAnalytics cBAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBEducationModal, (i & 2) != 0 ? null : cBAutomatedModal, (i & 4) != 0 ? null : cBAnalytics);
    }
}
