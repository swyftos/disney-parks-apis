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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBLegacy;", "Ljava/io/Serializable;", "legacyMessage", "Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "infoAlert", "Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;)V", "getLegacyMessage", "()Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "getInfoAlert", "()Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBLegacy implements Serializable {

    @Nullable
    private final CBEducationModal infoAlert;

    @Nullable
    private final CBAutomatedModal legacyMessage;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public CBLegacy() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CBLegacy copy$default(CBLegacy cBLegacy, CBAutomatedModal cBAutomatedModal, CBEducationModal cBEducationModal, int i, Object obj) {
        if ((i & 1) != 0) {
            cBAutomatedModal = cBLegacy.legacyMessage;
        }
        if ((i & 2) != 0) {
            cBEducationModal = cBLegacy.infoAlert;
        }
        return cBLegacy.copy(cBAutomatedModal, cBEducationModal);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBAutomatedModal getLegacyMessage() {
        return this.legacyMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBEducationModal getInfoAlert() {
        return this.infoAlert;
    }

    @NotNull
    public final CBLegacy copy(@JsonProperty("legacyMessage") @Nullable CBAutomatedModal legacyMessage, @JsonProperty("infoAlert") @Nullable CBEducationModal infoAlert) {
        return new CBLegacy(legacyMessage, infoAlert);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBLegacy)) {
            return false;
        }
        CBLegacy cBLegacy = (CBLegacy) other;
        return Intrinsics.areEqual(this.legacyMessage, cBLegacy.legacyMessage) && Intrinsics.areEqual(this.infoAlert, cBLegacy.infoAlert);
    }

    @Nullable
    public final CBEducationModal getInfoAlert() {
        return this.infoAlert;
    }

    @Nullable
    public final CBAutomatedModal getLegacyMessage() {
        return this.legacyMessage;
    }

    public int hashCode() {
        CBAutomatedModal cBAutomatedModal = this.legacyMessage;
        int iHashCode = (cBAutomatedModal == null ? 0 : cBAutomatedModal.hashCode()) * 31;
        CBEducationModal cBEducationModal = this.infoAlert;
        return iHashCode + (cBEducationModal != null ? cBEducationModal.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBLegacy(legacyMessage=" + this.legacyMessage + ", infoAlert=" + this.infoAlert + ")";
    }

    @JsonCreator
    public CBLegacy(@JsonProperty("legacyMessage") @Nullable CBAutomatedModal cBAutomatedModal, @JsonProperty("infoAlert") @Nullable CBEducationModal cBEducationModal) {
        this.legacyMessage = cBAutomatedModal;
        this.infoAlert = cBEducationModal;
    }

    public /* synthetic */ CBLegacy(CBAutomatedModal cBAutomatedModal, CBEducationModal cBEducationModal, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBAutomatedModal, (i & 2) != 0 ? null : cBEducationModal);
    }
}
