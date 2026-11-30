package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.config;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceScreenConfig;", "", "usesAdmissionTypeIcons", "", "<init>", "(Z)V", "getUsesAdmissionTypeIcons", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsModifyExperienceScreenConfig {
    public static final int $stable = 0;
    private final boolean usesAdmissionTypeIcons;

    public OrionFlexModsModifyExperienceScreenConfig() {
        this(false, 1, null);
    }

    public static /* synthetic */ OrionFlexModsModifyExperienceScreenConfig copy$default(OrionFlexModsModifyExperienceScreenConfig orionFlexModsModifyExperienceScreenConfig, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionFlexModsModifyExperienceScreenConfig.usesAdmissionTypeIcons;
        }
        return orionFlexModsModifyExperienceScreenConfig.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    @NotNull
    public final OrionFlexModsModifyExperienceScreenConfig copy(boolean usesAdmissionTypeIcons) {
        return new OrionFlexModsModifyExperienceScreenConfig(usesAdmissionTypeIcons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionFlexModsModifyExperienceScreenConfig) && this.usesAdmissionTypeIcons == ((OrionFlexModsModifyExperienceScreenConfig) other).usesAdmissionTypeIcons;
    }

    public final boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    public int hashCode() {
        return Boolean.hashCode(this.usesAdmissionTypeIcons);
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsModifyExperienceScreenConfig(usesAdmissionTypeIcons=" + this.usesAdmissionTypeIcons + ")";
    }

    public OrionFlexModsModifyExperienceScreenConfig(boolean z) {
        this.usesAdmissionTypeIcons = z;
    }

    public /* synthetic */ OrionFlexModsModifyExperienceScreenConfig(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
