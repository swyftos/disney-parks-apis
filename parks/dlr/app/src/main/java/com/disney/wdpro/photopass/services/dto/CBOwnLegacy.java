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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B]\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J]\u0010!\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006*"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBOwnLegacy;", "Ljava/io/Serializable;", "infoAlert", "Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "saveLegacy", "Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "deleteLegacy", "Lcom/disney/wdpro/photopass/services/dto/CBActionModal;", "deleteCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "infoCTA", "saveCTA", "shareCTA", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;Lcom/disney/wdpro/photopass/services/dto/CBActionModal;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;)V", "getInfoAlert", "()Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "getSaveLegacy", "()Lcom/disney/wdpro/photopass/services/dto/CBAutomatedModal;", "getDeleteLegacy", "()Lcom/disney/wdpro/photopass/services/dto/CBActionModal;", "getDeleteCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getInfoCTA", "getSaveCTA", "getShareCTA", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBOwnLegacy implements Serializable {

    @Nullable
    private final CBCta deleteCTA;

    @Nullable
    private final CBActionModal deleteLegacy;

    @Nullable
    private final CBEducationModal infoAlert;

    @Nullable
    private final CBCta infoCTA;

    @Nullable
    private final CBCta saveCTA;

    @Nullable
    private final CBAutomatedModal saveLegacy;

    @Nullable
    private final CBCta shareCTA;

    @JsonCreator
    public CBOwnLegacy() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ CBOwnLegacy copy$default(CBOwnLegacy cBOwnLegacy, CBEducationModal cBEducationModal, CBAutomatedModal cBAutomatedModal, CBActionModal cBActionModal, CBCta cBCta, CBCta cBCta2, CBCta cBCta3, CBCta cBCta4, int i, Object obj) {
        if ((i & 1) != 0) {
            cBEducationModal = cBOwnLegacy.infoAlert;
        }
        if ((i & 2) != 0) {
            cBAutomatedModal = cBOwnLegacy.saveLegacy;
        }
        if ((i & 4) != 0) {
            cBActionModal = cBOwnLegacy.deleteLegacy;
        }
        if ((i & 8) != 0) {
            cBCta = cBOwnLegacy.deleteCTA;
        }
        if ((i & 16) != 0) {
            cBCta2 = cBOwnLegacy.infoCTA;
        }
        if ((i & 32) != 0) {
            cBCta3 = cBOwnLegacy.saveCTA;
        }
        if ((i & 64) != 0) {
            cBCta4 = cBOwnLegacy.shareCTA;
        }
        CBCta cBCta5 = cBCta3;
        CBCta cBCta6 = cBCta4;
        CBCta cBCta7 = cBCta2;
        CBActionModal cBActionModal2 = cBActionModal;
        return cBOwnLegacy.copy(cBEducationModal, cBAutomatedModal, cBActionModal2, cBCta, cBCta7, cBCta5, cBCta6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBEducationModal getInfoAlert() {
        return this.infoAlert;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBAutomatedModal getSaveLegacy() {
        return this.saveLegacy;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBActionModal getDeleteLegacy() {
        return this.deleteLegacy;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBCta getDeleteCTA() {
        return this.deleteCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBCta getInfoCTA() {
        return this.infoCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBCta getSaveCTA() {
        return this.saveCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBCta getShareCTA() {
        return this.shareCTA;
    }

    @NotNull
    public final CBOwnLegacy copy(@JsonProperty("infoAlert") @Nullable CBEducationModal infoAlert, @JsonProperty("saveLegacy") @Nullable CBAutomatedModal saveLegacy, @JsonProperty("deleteLegacy") @Nullable CBActionModal deleteLegacy, @JsonProperty("deleteCTA") @Nullable CBCta deleteCTA, @JsonProperty("infoCTA") @Nullable CBCta infoCTA, @JsonProperty("saveCTA") @Nullable CBCta saveCTA, @JsonProperty("shareCTA") @Nullable CBCta shareCTA) {
        return new CBOwnLegacy(infoAlert, saveLegacy, deleteLegacy, deleteCTA, infoCTA, saveCTA, shareCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBOwnLegacy)) {
            return false;
        }
        CBOwnLegacy cBOwnLegacy = (CBOwnLegacy) other;
        return Intrinsics.areEqual(this.infoAlert, cBOwnLegacy.infoAlert) && Intrinsics.areEqual(this.saveLegacy, cBOwnLegacy.saveLegacy) && Intrinsics.areEqual(this.deleteLegacy, cBOwnLegacy.deleteLegacy) && Intrinsics.areEqual(this.deleteCTA, cBOwnLegacy.deleteCTA) && Intrinsics.areEqual(this.infoCTA, cBOwnLegacy.infoCTA) && Intrinsics.areEqual(this.saveCTA, cBOwnLegacy.saveCTA) && Intrinsics.areEqual(this.shareCTA, cBOwnLegacy.shareCTA);
    }

    @Nullable
    public final CBCta getDeleteCTA() {
        return this.deleteCTA;
    }

    @Nullable
    public final CBActionModal getDeleteLegacy() {
        return this.deleteLegacy;
    }

    @Nullable
    public final CBEducationModal getInfoAlert() {
        return this.infoAlert;
    }

    @Nullable
    public final CBCta getInfoCTA() {
        return this.infoCTA;
    }

    @Nullable
    public final CBCta getSaveCTA() {
        return this.saveCTA;
    }

    @Nullable
    public final CBAutomatedModal getSaveLegacy() {
        return this.saveLegacy;
    }

    @Nullable
    public final CBCta getShareCTA() {
        return this.shareCTA;
    }

    public int hashCode() {
        CBEducationModal cBEducationModal = this.infoAlert;
        int iHashCode = (cBEducationModal == null ? 0 : cBEducationModal.hashCode()) * 31;
        CBAutomatedModal cBAutomatedModal = this.saveLegacy;
        int iHashCode2 = (iHashCode + (cBAutomatedModal == null ? 0 : cBAutomatedModal.hashCode())) * 31;
        CBActionModal cBActionModal = this.deleteLegacy;
        int iHashCode3 = (iHashCode2 + (cBActionModal == null ? 0 : cBActionModal.hashCode())) * 31;
        CBCta cBCta = this.deleteCTA;
        int iHashCode4 = (iHashCode3 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBCta cBCta2 = this.infoCTA;
        int iHashCode5 = (iHashCode4 + (cBCta2 == null ? 0 : cBCta2.hashCode())) * 31;
        CBCta cBCta3 = this.saveCTA;
        int iHashCode6 = (iHashCode5 + (cBCta3 == null ? 0 : cBCta3.hashCode())) * 31;
        CBCta cBCta4 = this.shareCTA;
        return iHashCode6 + (cBCta4 != null ? cBCta4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBOwnLegacy(infoAlert=" + this.infoAlert + ", saveLegacy=" + this.saveLegacy + ", deleteLegacy=" + this.deleteLegacy + ", deleteCTA=" + this.deleteCTA + ", infoCTA=" + this.infoCTA + ", saveCTA=" + this.saveCTA + ", shareCTA=" + this.shareCTA + ")";
    }

    @JsonCreator
    public CBOwnLegacy(@JsonProperty("infoAlert") @Nullable CBEducationModal cBEducationModal, @JsonProperty("saveLegacy") @Nullable CBAutomatedModal cBAutomatedModal, @JsonProperty("deleteLegacy") @Nullable CBActionModal cBActionModal, @JsonProperty("deleteCTA") @Nullable CBCta cBCta, @JsonProperty("infoCTA") @Nullable CBCta cBCta2, @JsonProperty("saveCTA") @Nullable CBCta cBCta3, @JsonProperty("shareCTA") @Nullable CBCta cBCta4) {
        this.infoAlert = cBEducationModal;
        this.saveLegacy = cBAutomatedModal;
        this.deleteLegacy = cBActionModal;
        this.deleteCTA = cBCta;
        this.infoCTA = cBCta2;
        this.saveCTA = cBCta3;
        this.shareCTA = cBCta4;
    }

    public /* synthetic */ CBOwnLegacy(CBEducationModal cBEducationModal, CBAutomatedModal cBAutomatedModal, CBActionModal cBActionModal, CBCta cBCta, CBCta cBCta2, CBCta cBCta3, CBCta cBCta4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBEducationModal, (i & 2) != 0 ? null : cBAutomatedModal, (i & 4) != 0 ? null : cBActionModal, (i & 8) != 0 ? null : cBCta, (i & 16) != 0 ? null : cBCta2, (i & 32) != 0 ? null : cBCta3, (i & 64) != 0 ? null : cBCta4);
    }
}
