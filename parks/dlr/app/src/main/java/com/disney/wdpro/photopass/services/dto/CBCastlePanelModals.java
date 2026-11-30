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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBCastlePanelModals;", "Ljava/io/Serializable;", "findCastleInfo", "Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "selectSpotInfo", "panelFreeSpot", "Lcom/disney/wdpro/photopass/services/dto/CBActionModal;", "panelPremiumSpot", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;Lcom/disney/wdpro/photopass/services/dto/CBActionModal;Lcom/disney/wdpro/photopass/services/dto/CBActionModal;)V", "getFindCastleInfo", "()Lcom/disney/wdpro/photopass/services/dto/CBEducationModal;", "getSelectSpotInfo", "getPanelFreeSpot", "()Lcom/disney/wdpro/photopass/services/dto/CBActionModal;", "getPanelPremiumSpot", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBCastlePanelModals implements Serializable {

    @Nullable
    private final CBEducationModal findCastleInfo;

    @Nullable
    private final CBActionModal panelFreeSpot;

    @Nullable
    private final CBActionModal panelPremiumSpot;

    @Nullable
    private final CBEducationModal selectSpotInfo;

    @JsonCreator
    public CBCastlePanelModals() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ CBCastlePanelModals copy$default(CBCastlePanelModals cBCastlePanelModals, CBEducationModal cBEducationModal, CBEducationModal cBEducationModal2, CBActionModal cBActionModal, CBActionModal cBActionModal2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBEducationModal = cBCastlePanelModals.findCastleInfo;
        }
        if ((i & 2) != 0) {
            cBEducationModal2 = cBCastlePanelModals.selectSpotInfo;
        }
        if ((i & 4) != 0) {
            cBActionModal = cBCastlePanelModals.panelFreeSpot;
        }
        if ((i & 8) != 0) {
            cBActionModal2 = cBCastlePanelModals.panelPremiumSpot;
        }
        return cBCastlePanelModals.copy(cBEducationModal, cBEducationModal2, cBActionModal, cBActionModal2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBEducationModal getFindCastleInfo() {
        return this.findCastleInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBEducationModal getSelectSpotInfo() {
        return this.selectSpotInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBActionModal getPanelFreeSpot() {
        return this.panelFreeSpot;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBActionModal getPanelPremiumSpot() {
        return this.panelPremiumSpot;
    }

    @NotNull
    public final CBCastlePanelModals copy(@JsonProperty("findCastleInfo") @Nullable CBEducationModal findCastleInfo, @JsonProperty("selectSpotInfo") @Nullable CBEducationModal selectSpotInfo, @JsonProperty("panelFreeSpot") @Nullable CBActionModal panelFreeSpot, @JsonProperty("panelPremiumSpot") @Nullable CBActionModal panelPremiumSpot) {
        return new CBCastlePanelModals(findCastleInfo, selectSpotInfo, panelFreeSpot, panelPremiumSpot);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBCastlePanelModals)) {
            return false;
        }
        CBCastlePanelModals cBCastlePanelModals = (CBCastlePanelModals) other;
        return Intrinsics.areEqual(this.findCastleInfo, cBCastlePanelModals.findCastleInfo) && Intrinsics.areEqual(this.selectSpotInfo, cBCastlePanelModals.selectSpotInfo) && Intrinsics.areEqual(this.panelFreeSpot, cBCastlePanelModals.panelFreeSpot) && Intrinsics.areEqual(this.panelPremiumSpot, cBCastlePanelModals.panelPremiumSpot);
    }

    @Nullable
    public final CBEducationModal getFindCastleInfo() {
        return this.findCastleInfo;
    }

    @Nullable
    public final CBActionModal getPanelFreeSpot() {
        return this.panelFreeSpot;
    }

    @Nullable
    public final CBActionModal getPanelPremiumSpot() {
        return this.panelPremiumSpot;
    }

    @Nullable
    public final CBEducationModal getSelectSpotInfo() {
        return this.selectSpotInfo;
    }

    public int hashCode() {
        CBEducationModal cBEducationModal = this.findCastleInfo;
        int iHashCode = (cBEducationModal == null ? 0 : cBEducationModal.hashCode()) * 31;
        CBEducationModal cBEducationModal2 = this.selectSpotInfo;
        int iHashCode2 = (iHashCode + (cBEducationModal2 == null ? 0 : cBEducationModal2.hashCode())) * 31;
        CBActionModal cBActionModal = this.panelFreeSpot;
        int iHashCode3 = (iHashCode2 + (cBActionModal == null ? 0 : cBActionModal.hashCode())) * 31;
        CBActionModal cBActionModal2 = this.panelPremiumSpot;
        return iHashCode3 + (cBActionModal2 != null ? cBActionModal2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBCastlePanelModals(findCastleInfo=" + this.findCastleInfo + ", selectSpotInfo=" + this.selectSpotInfo + ", panelFreeSpot=" + this.panelFreeSpot + ", panelPremiumSpot=" + this.panelPremiumSpot + ")";
    }

    @JsonCreator
    public CBCastlePanelModals(@JsonProperty("findCastleInfo") @Nullable CBEducationModal cBEducationModal, @JsonProperty("selectSpotInfo") @Nullable CBEducationModal cBEducationModal2, @JsonProperty("panelFreeSpot") @Nullable CBActionModal cBActionModal, @JsonProperty("panelPremiumSpot") @Nullable CBActionModal cBActionModal2) {
        this.findCastleInfo = cBEducationModal;
        this.selectSpotInfo = cBEducationModal2;
        this.panelFreeSpot = cBActionModal;
        this.panelPremiumSpot = cBActionModal2;
    }

    public /* synthetic */ CBCastlePanelModals(CBEducationModal cBEducationModal, CBEducationModal cBEducationModal2, CBActionModal cBActionModal, CBActionModal cBActionModal2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBEducationModal, (i & 2) != 0 ? null : cBEducationModal2, (i & 4) != 0 ? null : cBActionModal, (i & 8) != 0 ? null : cBActionModal2);
    }
}
