package com.disney.wdpro.ma.orion.ui.jam.config;

import com.disney.wdpro.ma.support.jam.config.MAJamRemoveGuestsButtonLayoutState;
import com.disney.wdpro.ma.support.jam.config.MAJamScreenConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "Lcom/disney/wdpro/ma/support/jam/config/MAJamScreenConfig;", "supportsIndividualConflictResolutions", "", "hasAllSetSection", "usesAdmissionTypeIcons", "removeGuestsButtonLayoutPosition", "Lcom/disney/wdpro/ma/support/jam/config/MAJamRemoveGuestsButtonLayoutState;", "<init>", "(ZZZLcom/disney/wdpro/ma/support/jam/config/MAJamRemoveGuestsButtonLayoutState;)V", "getSupportsIndividualConflictResolutions", "()Z", "getHasAllSetSection", "getUsesAdmissionTypeIcons", "getRemoveGuestsButtonLayoutPosition", "()Lcom/disney/wdpro/ma/support/jam/config/MAJamRemoveGuestsButtonLayoutState;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionJamScreenConfig implements MAJamScreenConfig {
    public static final int $stable = 0;
    private final boolean hasAllSetSection;

    @NotNull
    private final MAJamRemoveGuestsButtonLayoutState removeGuestsButtonLayoutPosition;
    private final boolean supportsIndividualConflictResolutions;
    private final boolean usesAdmissionTypeIcons;

    public OrionJamScreenConfig() {
        this(false, false, false, null, 15, null);
    }

    public static /* synthetic */ OrionJamScreenConfig copy$default(OrionJamScreenConfig orionJamScreenConfig, boolean z, boolean z2, boolean z3, MAJamRemoveGuestsButtonLayoutState mAJamRemoveGuestsButtonLayoutState, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionJamScreenConfig.supportsIndividualConflictResolutions;
        }
        if ((i & 2) != 0) {
            z2 = orionJamScreenConfig.hasAllSetSection;
        }
        if ((i & 4) != 0) {
            z3 = orionJamScreenConfig.usesAdmissionTypeIcons;
        }
        if ((i & 8) != 0) {
            mAJamRemoveGuestsButtonLayoutState = orionJamScreenConfig.removeGuestsButtonLayoutPosition;
        }
        return orionJamScreenConfig.copy(z, z2, z3, mAJamRemoveGuestsButtonLayoutState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSupportsIndividualConflictResolutions() {
        return this.supportsIndividualConflictResolutions;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasAllSetSection() {
        return this.hasAllSetSection;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAJamRemoveGuestsButtonLayoutState getRemoveGuestsButtonLayoutPosition() {
        return this.removeGuestsButtonLayoutPosition;
    }

    @NotNull
    public final OrionJamScreenConfig copy(boolean supportsIndividualConflictResolutions, boolean hasAllSetSection, boolean usesAdmissionTypeIcons, @NotNull MAJamRemoveGuestsButtonLayoutState removeGuestsButtonLayoutPosition) {
        Intrinsics.checkNotNullParameter(removeGuestsButtonLayoutPosition, "removeGuestsButtonLayoutPosition");
        return new OrionJamScreenConfig(supportsIndividualConflictResolutions, hasAllSetSection, usesAdmissionTypeIcons, removeGuestsButtonLayoutPosition);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionJamScreenConfig)) {
            return false;
        }
        OrionJamScreenConfig orionJamScreenConfig = (OrionJamScreenConfig) other;
        return this.supportsIndividualConflictResolutions == orionJamScreenConfig.supportsIndividualConflictResolutions && this.hasAllSetSection == orionJamScreenConfig.hasAllSetSection && this.usesAdmissionTypeIcons == orionJamScreenConfig.usesAdmissionTypeIcons && this.removeGuestsButtonLayoutPosition == orionJamScreenConfig.removeGuestsButtonLayoutPosition;
    }

    public boolean getHasAllSetSection() {
        return this.hasAllSetSection;
    }

    @NotNull
    public MAJamRemoveGuestsButtonLayoutState getRemoveGuestsButtonLayoutPosition() {
        return this.removeGuestsButtonLayoutPosition;
    }

    public boolean getSupportsIndividualConflictResolutions() {
        return this.supportsIndividualConflictResolutions;
    }

    public boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.supportsIndividualConflictResolutions) * 31) + Boolean.hashCode(this.hasAllSetSection)) * 31) + Boolean.hashCode(this.usesAdmissionTypeIcons)) * 31) + this.removeGuestsButtonLayoutPosition.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionJamScreenConfig(supportsIndividualConflictResolutions=" + this.supportsIndividualConflictResolutions + ", hasAllSetSection=" + this.hasAllSetSection + ", usesAdmissionTypeIcons=" + this.usesAdmissionTypeIcons + ", removeGuestsButtonLayoutPosition=" + this.removeGuestsButtonLayoutPosition + ")";
    }

    public OrionJamScreenConfig(boolean z, boolean z2, boolean z3, @NotNull MAJamRemoveGuestsButtonLayoutState mAJamRemoveGuestsButtonLayoutState) {
        Intrinsics.checkNotNullParameter(mAJamRemoveGuestsButtonLayoutState, "removeGuestsButtonLayoutPosition");
        this.supportsIndividualConflictResolutions = z;
        this.hasAllSetSection = z2;
        this.usesAdmissionTypeIcons = z3;
        this.removeGuestsButtonLayoutPosition = mAJamRemoveGuestsButtonLayoutState;
    }

    public /* synthetic */ OrionJamScreenConfig(boolean z, boolean z2, boolean z3, MAJamRemoveGuestsButtonLayoutState mAJamRemoveGuestsButtonLayoutState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? MAJamRemoveGuestsButtonLayoutState.TOP_OF_RESOLUTIONS : mAJamRemoveGuestsButtonLayoutState);
    }
}
