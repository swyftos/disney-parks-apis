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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBLegacyModals;", "Ljava/io/Serializable;", "infoAlert", "Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "leaveLegacy", "Lcom/disney/wdpro/photopass/services/dto/CBLegacy;", "returnLegacy", "exploreLegacy", "memoryCreated", "Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "errorSharedId", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;Lcom/disney/wdpro/photopass/services/dto/CBLegacy;Lcom/disney/wdpro/photopass/services/dto/CBLegacy;Lcom/disney/wdpro/photopass/services/dto/CBLegacy;Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;)V", "getInfoAlert", "()Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "getLeaveLegacy", "()Lcom/disney/wdpro/photopass/services/dto/CBLegacy;", "getReturnLegacy", "getExploreLegacy", "getMemoryCreated", "()Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "getErrorSharedId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBLegacyModals implements Serializable {

    @Nullable
    private final CBAutomatedModal errorSharedId;

    @Nullable
    private final CBLegacy exploreLegacy;

    @Nullable
    private final CBEducationModal infoAlert;

    @Nullable
    private final CBLegacy leaveLegacy;

    @Nullable
    private final CBAutomatedModal memoryCreated;

    @Nullable
    private final CBLegacy returnLegacy;

    @JsonCreator
    public CBLegacyModals() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ CBLegacyModals copy$default(CBLegacyModals cBLegacyModals, CBEducationModal cBEducationModal, CBLegacy cBLegacy, CBLegacy cBLegacy2, CBLegacy cBLegacy3, CBAutomatedModal cBAutomatedModal, CBAutomatedModal cBAutomatedModal2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBEducationModal = cBLegacyModals.infoAlert;
        }
        if ((i & 2) != 0) {
            cBLegacy = cBLegacyModals.leaveLegacy;
        }
        if ((i & 4) != 0) {
            cBLegacy2 = cBLegacyModals.returnLegacy;
        }
        if ((i & 8) != 0) {
            cBLegacy3 = cBLegacyModals.exploreLegacy;
        }
        if ((i & 16) != 0) {
            cBAutomatedModal = cBLegacyModals.memoryCreated;
        }
        if ((i & 32) != 0) {
            cBAutomatedModal2 = cBLegacyModals.errorSharedId;
        }
        CBAutomatedModal cBAutomatedModal3 = cBAutomatedModal;
        CBAutomatedModal cBAutomatedModal4 = cBAutomatedModal2;
        return cBLegacyModals.copy(cBEducationModal, cBLegacy, cBLegacy2, cBLegacy3, cBAutomatedModal3, cBAutomatedModal4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBEducationModal getInfoAlert() {
        return this.infoAlert;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBLegacy getLeaveLegacy() {
        return this.leaveLegacy;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBLegacy getReturnLegacy() {
        return this.returnLegacy;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBLegacy getExploreLegacy() {
        return this.exploreLegacy;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBAutomatedModal getMemoryCreated() {
        return this.memoryCreated;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBAutomatedModal getErrorSharedId() {
        return this.errorSharedId;
    }

    @NotNull
    public final CBLegacyModals copy(@JsonProperty("infoAlert") @Nullable CBEducationModal infoAlert, @JsonProperty("leaveLegacy") @Nullable CBLegacy leaveLegacy, @JsonProperty("returnLegacy") @Nullable CBLegacy returnLegacy, @JsonProperty("exploreLegacy") @Nullable CBLegacy exploreLegacy, @JsonProperty("memoryCreated") @Nullable CBAutomatedModal memoryCreated, @JsonProperty("errorSharedId") @Nullable CBAutomatedModal errorSharedId) {
        return new CBLegacyModals(infoAlert, leaveLegacy, returnLegacy, exploreLegacy, memoryCreated, errorSharedId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBLegacyModals)) {
            return false;
        }
        CBLegacyModals cBLegacyModals = (CBLegacyModals) other;
        return Intrinsics.areEqual(this.infoAlert, cBLegacyModals.infoAlert) && Intrinsics.areEqual(this.leaveLegacy, cBLegacyModals.leaveLegacy) && Intrinsics.areEqual(this.returnLegacy, cBLegacyModals.returnLegacy) && Intrinsics.areEqual(this.exploreLegacy, cBLegacyModals.exploreLegacy) && Intrinsics.areEqual(this.memoryCreated, cBLegacyModals.memoryCreated) && Intrinsics.areEqual(this.errorSharedId, cBLegacyModals.errorSharedId);
    }

    @Nullable
    public final CBAutomatedModal getErrorSharedId() {
        return this.errorSharedId;
    }

    @Nullable
    public final CBLegacy getExploreLegacy() {
        return this.exploreLegacy;
    }

    @Nullable
    public final CBEducationModal getInfoAlert() {
        return this.infoAlert;
    }

    @Nullable
    public final CBLegacy getLeaveLegacy() {
        return this.leaveLegacy;
    }

    @Nullable
    public final CBAutomatedModal getMemoryCreated() {
        return this.memoryCreated;
    }

    @Nullable
    public final CBLegacy getReturnLegacy() {
        return this.returnLegacy;
    }

    public int hashCode() {
        CBEducationModal cBEducationModal = this.infoAlert;
        int iHashCode = (cBEducationModal == null ? 0 : cBEducationModal.hashCode()) * 31;
        CBLegacy cBLegacy = this.leaveLegacy;
        int iHashCode2 = (iHashCode + (cBLegacy == null ? 0 : cBLegacy.hashCode())) * 31;
        CBLegacy cBLegacy2 = this.returnLegacy;
        int iHashCode3 = (iHashCode2 + (cBLegacy2 == null ? 0 : cBLegacy2.hashCode())) * 31;
        CBLegacy cBLegacy3 = this.exploreLegacy;
        int iHashCode4 = (iHashCode3 + (cBLegacy3 == null ? 0 : cBLegacy3.hashCode())) * 31;
        CBAutomatedModal cBAutomatedModal = this.memoryCreated;
        int iHashCode5 = (iHashCode4 + (cBAutomatedModal == null ? 0 : cBAutomatedModal.hashCode())) * 31;
        CBAutomatedModal cBAutomatedModal2 = this.errorSharedId;
        return iHashCode5 + (cBAutomatedModal2 != null ? cBAutomatedModal2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBLegacyModals(infoAlert=" + this.infoAlert + ", leaveLegacy=" + this.leaveLegacy + ", returnLegacy=" + this.returnLegacy + ", exploreLegacy=" + this.exploreLegacy + ", memoryCreated=" + this.memoryCreated + ", errorSharedId=" + this.errorSharedId + ")";
    }

    @JsonCreator
    public CBLegacyModals(@JsonProperty("infoAlert") @Nullable CBEducationModal cBEducationModal, @JsonProperty("leaveLegacy") @Nullable CBLegacy cBLegacy, @JsonProperty("returnLegacy") @Nullable CBLegacy cBLegacy2, @JsonProperty("exploreLegacy") @Nullable CBLegacy cBLegacy3, @JsonProperty("memoryCreated") @Nullable CBAutomatedModal cBAutomatedModal, @JsonProperty("errorSharedId") @Nullable CBAutomatedModal cBAutomatedModal2) {
        this.infoAlert = cBEducationModal;
        this.leaveLegacy = cBLegacy;
        this.returnLegacy = cBLegacy2;
        this.exploreLegacy = cBLegacy3;
        this.memoryCreated = cBAutomatedModal;
        this.errorSharedId = cBAutomatedModal2;
    }

    public /* synthetic */ CBLegacyModals(CBEducationModal cBEducationModal, CBLegacy cBLegacy, CBLegacy cBLegacy2, CBLegacy cBLegacy3, CBAutomatedModal cBAutomatedModal, CBAutomatedModal cBAutomatedModal2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBEducationModal, (i & 2) != 0 ? null : cBLegacy, (i & 4) != 0 ? null : cBLegacy2, (i & 8) != 0 ? null : cBLegacy3, (i & 16) != 0 ? null : cBAutomatedModal, (i & 32) != 0 ? null : cBAutomatedModal2);
    }
}
