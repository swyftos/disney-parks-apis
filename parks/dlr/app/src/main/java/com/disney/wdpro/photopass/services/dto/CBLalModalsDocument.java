package com.disney.wdpro.photopass.services.dto;

import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBLalModalsDocument;", "Ljava/io/Serializable;", "castlePanel", "Lcom/disney/wdpro/photopass/services/dto/CBCastlePanelModals;", PhotoPassConstants.LAL_NAMES_PATH, "Lcom/disney/wdpro/photopass/services/dto/CBLegacyModals;", "photoMontage", "Lcom/disney/wdpro/photopass/services/dto/CBPhotoMontageModals;", "tutorial", "Lcom/disney/wdpro/photopass/services/dto/CBTutorial;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBCastlePanelModals;Lcom/disney/wdpro/photopass/services/dto/CBLegacyModals;Lcom/disney/wdpro/photopass/services/dto/CBPhotoMontageModals;Lcom/disney/wdpro/photopass/services/dto/CBTutorial;)V", "getCastlePanel", "()Lcom/disney/wdpro/photopass/services/dto/CBCastlePanelModals;", "getLegacies", "()Lcom/disney/wdpro/photopass/services/dto/CBLegacyModals;", "getPhotoMontage", "()Lcom/disney/wdpro/photopass/services/dto/CBPhotoMontageModals;", "getTutorial", "()Lcom/disney/wdpro/photopass/services/dto/CBTutorial;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBLalModalsDocument implements Serializable {

    @Nullable
    private final CBCastlePanelModals castlePanel;

    @Nullable
    private final CBLegacyModals legacies;

    @Nullable
    private final CBPhotoMontageModals photoMontage;

    @Nullable
    private final CBTutorial tutorial;

    @JsonCreator
    public CBLalModalsDocument() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBLalModalsDocument copy$default(CBLalModalsDocument cBLalModalsDocument, CBCastlePanelModals cBCastlePanelModals, CBLegacyModals cBLegacyModals, CBPhotoMontageModals cBPhotoMontageModals, CBTutorial cBTutorial, int i, Object obj) {
        if ((i & 1) != 0) {
            cBCastlePanelModals = cBLalModalsDocument.castlePanel;
        }
        if ((i & 2) != 0) {
            cBLegacyModals = cBLalModalsDocument.legacies;
        }
        if ((i & 4) != 0) {
            cBPhotoMontageModals = cBLalModalsDocument.photoMontage;
        }
        if ((i & 8) != 0) {
            cBTutorial = cBLalModalsDocument.tutorial;
        }
        return cBLalModalsDocument.copy(cBCastlePanelModals, cBLegacyModals, cBPhotoMontageModals, cBTutorial);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBCastlePanelModals getCastlePanel() {
        return this.castlePanel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBLegacyModals getLegacies() {
        return this.legacies;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBPhotoMontageModals getPhotoMontage() {
        return this.photoMontage;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBTutorial getTutorial() {
        return this.tutorial;
    }

    @NotNull
    public final CBLalModalsDocument copy(@JsonProperty("castlePanel") @Nullable CBCastlePanelModals castlePanel, @JsonProperty(PhotoPassConstants.LAL_NAMES_PATH) @Nullable CBLegacyModals legacies, @JsonProperty("photoMontage") @Nullable CBPhotoMontageModals photoMontage, @JsonProperty("tutorial") @Nullable CBTutorial tutorial) {
        return new CBLalModalsDocument(castlePanel, legacies, photoMontage, tutorial);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBLalModalsDocument)) {
            return false;
        }
        CBLalModalsDocument cBLalModalsDocument = (CBLalModalsDocument) other;
        return Intrinsics.areEqual(this.castlePanel, cBLalModalsDocument.castlePanel) && Intrinsics.areEqual(this.legacies, cBLalModalsDocument.legacies) && Intrinsics.areEqual(this.photoMontage, cBLalModalsDocument.photoMontage) && Intrinsics.areEqual(this.tutorial, cBLalModalsDocument.tutorial);
    }

    @Nullable
    public final CBCastlePanelModals getCastlePanel() {
        return this.castlePanel;
    }

    @Nullable
    public final CBLegacyModals getLegacies() {
        return this.legacies;
    }

    @Nullable
    public final CBPhotoMontageModals getPhotoMontage() {
        return this.photoMontage;
    }

    @Nullable
    public final CBTutorial getTutorial() {
        return this.tutorial;
    }

    public int hashCode() {
        CBCastlePanelModals cBCastlePanelModals = this.castlePanel;
        int iHashCode = (cBCastlePanelModals == null ? 0 : cBCastlePanelModals.hashCode()) * 31;
        CBLegacyModals cBLegacyModals = this.legacies;
        int iHashCode2 = (iHashCode + (cBLegacyModals == null ? 0 : cBLegacyModals.hashCode())) * 31;
        CBPhotoMontageModals cBPhotoMontageModals = this.photoMontage;
        int iHashCode3 = (iHashCode2 + (cBPhotoMontageModals == null ? 0 : cBPhotoMontageModals.hashCode())) * 31;
        CBTutorial cBTutorial = this.tutorial;
        return iHashCode3 + (cBTutorial != null ? cBTutorial.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBLalModalsDocument(castlePanel=" + this.castlePanel + ", legacies=" + this.legacies + ", photoMontage=" + this.photoMontage + ", tutorial=" + this.tutorial + ")";
    }

    @JsonCreator
    public CBLalModalsDocument(@JsonProperty("castlePanel") @Nullable CBCastlePanelModals cBCastlePanelModals, @JsonProperty(PhotoPassConstants.LAL_NAMES_PATH) @Nullable CBLegacyModals cBLegacyModals, @JsonProperty("photoMontage") @Nullable CBPhotoMontageModals cBPhotoMontageModals, @JsonProperty("tutorial") @Nullable CBTutorial cBTutorial) {
        this.castlePanel = cBCastlePanelModals;
        this.legacies = cBLegacyModals;
        this.photoMontage = cBPhotoMontageModals;
        this.tutorial = cBTutorial;
    }

    public /* synthetic */ CBLalModalsDocument(CBCastlePanelModals cBCastlePanelModals, CBLegacyModals cBLegacyModals, CBPhotoMontageModals cBPhotoMontageModals, CBTutorial cBTutorial, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBCastlePanelModals, (i & 2) != 0 ? null : cBLegacyModals, (i & 4) != 0 ? null : cBPhotoMontageModals, (i & 8) != 0 ? null : cBTutorial);
    }
}
