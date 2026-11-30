package com.disney.wdpro.ma.orion.compose.ui.tipboard;

import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionColorSelectionStates;
import com.disney.wdpro.ma.orion.compose.ui.common.MAColorSelectionStates;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionActionItemDisplayType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionExperienceActionItemColorInformation;", "", "actionItemDisplayType", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemDisplayType;", "bookingColorStates", "Lcom/disney/wdpro/ma/orion/compose/ui/common/MAColorSelectionStates;", "itemTypeTextColorStates", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "ctaColorStates", "itemSubTextColorStates", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemDisplayType;Lcom/disney/wdpro/ma/orion/compose/ui/common/MAColorSelectionStates;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;)V", "getActionItemDisplayType", "()Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionActionItemDisplayType;", "getBookingColorStates", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/MAColorSelectionStates;", "getItemTypeTextColorStates", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "getCtaColorStates", "getItemSubTextColorStates", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperienceActionItemColorInformation {
    public static final int $stable = 8;

    @NotNull
    private final OrionActionItemDisplayType actionItemDisplayType;

    @NotNull
    private final MAColorSelectionStates bookingColorStates;

    @NotNull
    private final MAHyperionColorSelectionStates ctaColorStates;

    @NotNull
    private final MAHyperionColorSelectionStates itemSubTextColorStates;

    @NotNull
    private final MAHyperionColorSelectionStates itemTypeTextColorStates;

    public OrionExperienceActionItemColorInformation(@NotNull OrionActionItemDisplayType orionActionItemDisplayType, @NotNull MAColorSelectionStates mAColorSelectionStates, @NotNull MAHyperionColorSelectionStates mAHyperionColorSelectionStates, @NotNull MAHyperionColorSelectionStates mAHyperionColorSelectionStates2, @NotNull MAHyperionColorSelectionStates mAHyperionColorSelectionStates3) {
        Intrinsics.checkNotNullParameter(orionActionItemDisplayType, "actionItemDisplayType");
        Intrinsics.checkNotNullParameter(mAColorSelectionStates, "bookingColorStates");
        Intrinsics.checkNotNullParameter(mAHyperionColorSelectionStates, "itemTypeTextColorStates");
        Intrinsics.checkNotNullParameter(mAHyperionColorSelectionStates2, "ctaColorStates");
        Intrinsics.checkNotNullParameter(mAHyperionColorSelectionStates3, "itemSubTextColorStates");
        this.actionItemDisplayType = orionActionItemDisplayType;
        this.bookingColorStates = mAColorSelectionStates;
        this.itemTypeTextColorStates = mAHyperionColorSelectionStates;
        this.ctaColorStates = mAHyperionColorSelectionStates2;
        this.itemSubTextColorStates = mAHyperionColorSelectionStates3;
    }

    public static /* synthetic */ OrionExperienceActionItemColorInformation copy$default(OrionExperienceActionItemColorInformation orionExperienceActionItemColorInformation, OrionActionItemDisplayType orionActionItemDisplayType, MAColorSelectionStates mAColorSelectionStates, MAHyperionColorSelectionStates mAHyperionColorSelectionStates, MAHyperionColorSelectionStates mAHyperionColorSelectionStates2, MAHyperionColorSelectionStates mAHyperionColorSelectionStates3, int i, Object obj) {
        if ((i & 1) != 0) {
            orionActionItemDisplayType = orionExperienceActionItemColorInformation.actionItemDisplayType;
        }
        if ((i & 2) != 0) {
            mAColorSelectionStates = orionExperienceActionItemColorInformation.bookingColorStates;
        }
        if ((i & 4) != 0) {
            mAHyperionColorSelectionStates = orionExperienceActionItemColorInformation.itemTypeTextColorStates;
        }
        if ((i & 8) != 0) {
            mAHyperionColorSelectionStates2 = orionExperienceActionItemColorInformation.ctaColorStates;
        }
        if ((i & 16) != 0) {
            mAHyperionColorSelectionStates3 = orionExperienceActionItemColorInformation.itemSubTextColorStates;
        }
        MAHyperionColorSelectionStates mAHyperionColorSelectionStates4 = mAHyperionColorSelectionStates3;
        MAHyperionColorSelectionStates mAHyperionColorSelectionStates5 = mAHyperionColorSelectionStates;
        return orionExperienceActionItemColorInformation.copy(orionActionItemDisplayType, mAColorSelectionStates, mAHyperionColorSelectionStates5, mAHyperionColorSelectionStates2, mAHyperionColorSelectionStates4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionActionItemDisplayType getActionItemDisplayType() {
        return this.actionItemDisplayType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAColorSelectionStates getBookingColorStates() {
        return this.bookingColorStates;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAHyperionColorSelectionStates getItemTypeTextColorStates() {
        return this.itemTypeTextColorStates;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAHyperionColorSelectionStates getCtaColorStates() {
        return this.ctaColorStates;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAHyperionColorSelectionStates getItemSubTextColorStates() {
        return this.itemSubTextColorStates;
    }

    @NotNull
    public final OrionExperienceActionItemColorInformation copy(@NotNull OrionActionItemDisplayType actionItemDisplayType, @NotNull MAColorSelectionStates bookingColorStates, @NotNull MAHyperionColorSelectionStates itemTypeTextColorStates, @NotNull MAHyperionColorSelectionStates ctaColorStates, @NotNull MAHyperionColorSelectionStates itemSubTextColorStates) {
        Intrinsics.checkNotNullParameter(actionItemDisplayType, "actionItemDisplayType");
        Intrinsics.checkNotNullParameter(bookingColorStates, "bookingColorStates");
        Intrinsics.checkNotNullParameter(itemTypeTextColorStates, "itemTypeTextColorStates");
        Intrinsics.checkNotNullParameter(ctaColorStates, "ctaColorStates");
        Intrinsics.checkNotNullParameter(itemSubTextColorStates, "itemSubTextColorStates");
        return new OrionExperienceActionItemColorInformation(actionItemDisplayType, bookingColorStates, itemTypeTextColorStates, ctaColorStates, itemSubTextColorStates);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperienceActionItemColorInformation)) {
            return false;
        }
        OrionExperienceActionItemColorInformation orionExperienceActionItemColorInformation = (OrionExperienceActionItemColorInformation) other;
        return this.actionItemDisplayType == orionExperienceActionItemColorInformation.actionItemDisplayType && Intrinsics.areEqual(this.bookingColorStates, orionExperienceActionItemColorInformation.bookingColorStates) && Intrinsics.areEqual(this.itemTypeTextColorStates, orionExperienceActionItemColorInformation.itemTypeTextColorStates) && Intrinsics.areEqual(this.ctaColorStates, orionExperienceActionItemColorInformation.ctaColorStates) && Intrinsics.areEqual(this.itemSubTextColorStates, orionExperienceActionItemColorInformation.itemSubTextColorStates);
    }

    @NotNull
    public final OrionActionItemDisplayType getActionItemDisplayType() {
        return this.actionItemDisplayType;
    }

    @NotNull
    public final MAColorSelectionStates getBookingColorStates() {
        return this.bookingColorStates;
    }

    @NotNull
    public final MAHyperionColorSelectionStates getCtaColorStates() {
        return this.ctaColorStates;
    }

    @NotNull
    public final MAHyperionColorSelectionStates getItemSubTextColorStates() {
        return this.itemSubTextColorStates;
    }

    @NotNull
    public final MAHyperionColorSelectionStates getItemTypeTextColorStates() {
        return this.itemTypeTextColorStates;
    }

    public int hashCode() {
        return (((((((this.actionItemDisplayType.hashCode() * 31) + this.bookingColorStates.hashCode()) * 31) + this.itemTypeTextColorStates.hashCode()) * 31) + this.ctaColorStates.hashCode()) * 31) + this.itemSubTextColorStates.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionExperienceActionItemColorInformation(actionItemDisplayType=" + this.actionItemDisplayType + ", bookingColorStates=" + this.bookingColorStates + ", itemTypeTextColorStates=" + this.itemTypeTextColorStates + ", ctaColorStates=" + this.ctaColorStates + ", itemSubTextColorStates=" + this.itemSubTextColorStates + ")";
    }
}
