package com.disney.wdpro.ma.orion.ui.pam.half_stack.config;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.LightningLaneBundleData;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/config/PamHalfStackData;", "", "halfStackBundleData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "halfStackHeading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "currentPark", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;)V", "getHalfStackBundleData", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "setHalfStackBundleData", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;)V", "getHalfStackHeading", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCurrentPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamHalfStackData {
    public static final int $stable = 8;

    @Nullable
    private final OrionParkUiModel currentPark;

    @Nullable
    private LightningLaneBundleData halfStackBundleData;

    @Nullable
    private final TextWithAccessibility halfStackHeading;

    public PamHalfStackData(@Nullable LightningLaneBundleData lightningLaneBundleData, @Nullable TextWithAccessibility textWithAccessibility, @Nullable OrionParkUiModel orionParkUiModel) {
        this.halfStackBundleData = lightningLaneBundleData;
        this.halfStackHeading = textWithAccessibility;
        this.currentPark = orionParkUiModel;
    }

    public static /* synthetic */ PamHalfStackData copy$default(PamHalfStackData pamHalfStackData, LightningLaneBundleData lightningLaneBundleData, TextWithAccessibility textWithAccessibility, OrionParkUiModel orionParkUiModel, int i, Object obj) {
        if ((i & 1) != 0) {
            lightningLaneBundleData = pamHalfStackData.halfStackBundleData;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = pamHalfStackData.halfStackHeading;
        }
        if ((i & 4) != 0) {
            orionParkUiModel = pamHalfStackData.currentPark;
        }
        return pamHalfStackData.copy(lightningLaneBundleData, textWithAccessibility, orionParkUiModel);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LightningLaneBundleData getHalfStackBundleData() {
        return this.halfStackBundleData;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getHalfStackHeading() {
        return this.halfStackHeading;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionParkUiModel getCurrentPark() {
        return this.currentPark;
    }

    @NotNull
    public final PamHalfStackData copy(@Nullable LightningLaneBundleData halfStackBundleData, @Nullable TextWithAccessibility halfStackHeading, @Nullable OrionParkUiModel currentPark) {
        return new PamHalfStackData(halfStackBundleData, halfStackHeading, currentPark);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PamHalfStackData)) {
            return false;
        }
        PamHalfStackData pamHalfStackData = (PamHalfStackData) other;
        return Intrinsics.areEqual(this.halfStackBundleData, pamHalfStackData.halfStackBundleData) && Intrinsics.areEqual(this.halfStackHeading, pamHalfStackData.halfStackHeading) && Intrinsics.areEqual(this.currentPark, pamHalfStackData.currentPark);
    }

    @Nullable
    public final OrionParkUiModel getCurrentPark() {
        return this.currentPark;
    }

    @Nullable
    public final LightningLaneBundleData getHalfStackBundleData() {
        return this.halfStackBundleData;
    }

    @Nullable
    public final TextWithAccessibility getHalfStackHeading() {
        return this.halfStackHeading;
    }

    public int hashCode() {
        LightningLaneBundleData lightningLaneBundleData = this.halfStackBundleData;
        int iHashCode = (lightningLaneBundleData == null ? 0 : lightningLaneBundleData.hashCode()) * 31;
        TextWithAccessibility textWithAccessibility = this.halfStackHeading;
        int iHashCode2 = (iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
        OrionParkUiModel orionParkUiModel = this.currentPark;
        return iHashCode2 + (orionParkUiModel != null ? orionParkUiModel.hashCode() : 0);
    }

    public final void setHalfStackBundleData(@Nullable LightningLaneBundleData lightningLaneBundleData) {
        this.halfStackBundleData = lightningLaneBundleData;
    }

    @NotNull
    public String toString() {
        return "PamHalfStackData(halfStackBundleData=" + this.halfStackBundleData + ", halfStackHeading=" + this.halfStackHeading + ", currentPark=" + this.currentPark + ")";
    }
}
