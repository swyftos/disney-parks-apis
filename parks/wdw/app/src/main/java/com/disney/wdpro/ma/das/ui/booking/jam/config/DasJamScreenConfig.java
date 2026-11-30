package com.disney.wdpro.ma.das.ui.booking.jam.config;

import com.disney.wdpro.ma.support.jam.config.MAJamRemoveGuestsButtonLayoutState;
import com.disney.wdpro.ma.support.jam.config.MAJamScreenConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", "Lcom/disney/wdpro/ma/support/jam/config/MAJamScreenConfig;", "supportsIndividualConflictResolutions", _UrlKt.FRAGMENT_ENCODE_SET, "hasAllSetSection", "usesAdmissionTypeIcons", "<init>", "(ZZZ)V", "getSupportsIndividualConflictResolutions", "()Z", "getHasAllSetSection", "getUsesAdmissionTypeIcons", "component1", "component2", "component3", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasJamScreenConfig implements MAJamScreenConfig {
    public static final int $stable = 0;
    private final boolean hasAllSetSection;
    private final boolean supportsIndividualConflictResolutions;
    private final boolean usesAdmissionTypeIcons;

    public DasJamScreenConfig() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ DasJamScreenConfig copy$default(DasJamScreenConfig dasJamScreenConfig, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = dasJamScreenConfig.supportsIndividualConflictResolutions;
        }
        if ((i & 2) != 0) {
            z2 = dasJamScreenConfig.hasAllSetSection;
        }
        if ((i & 4) != 0) {
            z3 = dasJamScreenConfig.usesAdmissionTypeIcons;
        }
        return dasJamScreenConfig.copy(z, z2, z3);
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
    public final DasJamScreenConfig copy(boolean supportsIndividualConflictResolutions, boolean hasAllSetSection, boolean usesAdmissionTypeIcons) {
        return new DasJamScreenConfig(supportsIndividualConflictResolutions, hasAllSetSection, usesAdmissionTypeIcons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasJamScreenConfig)) {
            return false;
        }
        DasJamScreenConfig dasJamScreenConfig = (DasJamScreenConfig) other;
        return this.supportsIndividualConflictResolutions == dasJamScreenConfig.supportsIndividualConflictResolutions && this.hasAllSetSection == dasJamScreenConfig.hasAllSetSection && this.usesAdmissionTypeIcons == dasJamScreenConfig.usesAdmissionTypeIcons;
    }

    public boolean getHasAllSetSection() {
        return this.hasAllSetSection;
    }

    @NotNull
    public /* bridge */ MAJamRemoveGuestsButtonLayoutState getRemoveGuestsButtonLayoutPosition() {
        return super.getRemoveGuestsButtonLayoutPosition();
    }

    public boolean getSupportsIndividualConflictResolutions() {
        return this.supportsIndividualConflictResolutions;
    }

    public boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.supportsIndividualConflictResolutions) * 31) + Boolean.hashCode(this.hasAllSetSection)) * 31) + Boolean.hashCode(this.usesAdmissionTypeIcons);
    }

    @NotNull
    public String toString() {
        return "DasJamScreenConfig(supportsIndividualConflictResolutions=" + this.supportsIndividualConflictResolutions + ", hasAllSetSection=" + this.hasAllSetSection + ", usesAdmissionTypeIcons=" + this.usesAdmissionTypeIcons + ")";
    }

    public DasJamScreenConfig(boolean z, boolean z2, boolean z3) {
        this.supportsIndividualConflictResolutions = z;
        this.hasAllSetSection = z2;
        this.usesAdmissionTypeIcons = z3;
    }

    public /* synthetic */ DasJamScreenConfig(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? false : z3);
    }
}
