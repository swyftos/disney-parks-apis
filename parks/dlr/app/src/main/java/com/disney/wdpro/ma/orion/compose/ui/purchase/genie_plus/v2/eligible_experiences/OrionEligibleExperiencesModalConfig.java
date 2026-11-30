package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesModalConfig;", "", "maxBottomSheetHeightPercentage", "", "shouldDisplayModalDash", "", "<init>", "(FZ)V", "getMaxBottomSheetHeightPercentage", "()F", "getShouldDisplayModalDash", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionEligibleExperiencesModalConfig {
    public static final int $stable = 0;
    private final float maxBottomSheetHeightPercentage;
    private final boolean shouldDisplayModalDash;

    public OrionEligibleExperiencesModalConfig(float f, boolean z) {
        this.maxBottomSheetHeightPercentage = f;
        this.shouldDisplayModalDash = z;
    }

    public static /* synthetic */ OrionEligibleExperiencesModalConfig copy$default(OrionEligibleExperiencesModalConfig orionEligibleExperiencesModalConfig, float f, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            f = orionEligibleExperiencesModalConfig.maxBottomSheetHeightPercentage;
        }
        if ((i & 2) != 0) {
            z = orionEligibleExperiencesModalConfig.shouldDisplayModalDash;
        }
        return orionEligibleExperiencesModalConfig.copy(f, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getMaxBottomSheetHeightPercentage() {
        return this.maxBottomSheetHeightPercentage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShouldDisplayModalDash() {
        return this.shouldDisplayModalDash;
    }

    @NotNull
    public final OrionEligibleExperiencesModalConfig copy(float maxBottomSheetHeightPercentage, boolean shouldDisplayModalDash) {
        return new OrionEligibleExperiencesModalConfig(maxBottomSheetHeightPercentage, shouldDisplayModalDash);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionEligibleExperiencesModalConfig)) {
            return false;
        }
        OrionEligibleExperiencesModalConfig orionEligibleExperiencesModalConfig = (OrionEligibleExperiencesModalConfig) other;
        return Float.compare(this.maxBottomSheetHeightPercentage, orionEligibleExperiencesModalConfig.maxBottomSheetHeightPercentage) == 0 && this.shouldDisplayModalDash == orionEligibleExperiencesModalConfig.shouldDisplayModalDash;
    }

    public final float getMaxBottomSheetHeightPercentage() {
        return this.maxBottomSheetHeightPercentage;
    }

    public final boolean getShouldDisplayModalDash() {
        return this.shouldDisplayModalDash;
    }

    public int hashCode() {
        return (Float.hashCode(this.maxBottomSheetHeightPercentage) * 31) + Boolean.hashCode(this.shouldDisplayModalDash);
    }

    @NotNull
    public String toString() {
        return "OrionEligibleExperiencesModalConfig(maxBottomSheetHeightPercentage=" + this.maxBottomSheetHeightPercentage + ", shouldDisplayModalDash=" + this.shouldDisplayModalDash + ")";
    }
}
