package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionModifyExperienceHeaders;", "", "selectNewTime", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "selectNewExperience", "unavailable", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getSelectNewTime", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSelectNewExperience", "getUnavailable", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionModifyExperienceHeaders {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility selectNewExperience;

    @NotNull
    private final TextWithAccessibility selectNewTime;

    @NotNull
    private final TextWithAccessibility unavailable;

    public OrionModifyExperienceHeaders(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "selectNewTime");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "selectNewExperience");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "unavailable");
        this.selectNewTime = textWithAccessibility;
        this.selectNewExperience = textWithAccessibility2;
        this.unavailable = textWithAccessibility3;
    }

    public static /* synthetic */ OrionModifyExperienceHeaders copy$default(OrionModifyExperienceHeaders orionModifyExperienceHeaders, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionModifyExperienceHeaders.selectNewTime;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionModifyExperienceHeaders.selectNewExperience;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionModifyExperienceHeaders.unavailable;
        }
        return orionModifyExperienceHeaders.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getSelectNewTime() {
        return this.selectNewTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getSelectNewExperience() {
        return this.selectNewExperience;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getUnavailable() {
        return this.unavailable;
    }

    @NotNull
    public final OrionModifyExperienceHeaders copy(@NotNull TextWithAccessibility selectNewTime, @NotNull TextWithAccessibility selectNewExperience, @NotNull TextWithAccessibility unavailable) {
        Intrinsics.checkNotNullParameter(selectNewTime, "selectNewTime");
        Intrinsics.checkNotNullParameter(selectNewExperience, "selectNewExperience");
        Intrinsics.checkNotNullParameter(unavailable, "unavailable");
        return new OrionModifyExperienceHeaders(selectNewTime, selectNewExperience, unavailable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionModifyExperienceHeaders)) {
            return false;
        }
        OrionModifyExperienceHeaders orionModifyExperienceHeaders = (OrionModifyExperienceHeaders) other;
        return Intrinsics.areEqual(this.selectNewTime, orionModifyExperienceHeaders.selectNewTime) && Intrinsics.areEqual(this.selectNewExperience, orionModifyExperienceHeaders.selectNewExperience) && Intrinsics.areEqual(this.unavailable, orionModifyExperienceHeaders.unavailable);
    }

    @NotNull
    public final TextWithAccessibility getSelectNewExperience() {
        return this.selectNewExperience;
    }

    @NotNull
    public final TextWithAccessibility getSelectNewTime() {
        return this.selectNewTime;
    }

    @NotNull
    public final TextWithAccessibility getUnavailable() {
        return this.unavailable;
    }

    public int hashCode() {
        return (((this.selectNewTime.hashCode() * 31) + this.selectNewExperience.hashCode()) * 31) + this.unavailable.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionModifyExperienceHeaders(selectNewTime=" + this.selectNewTime + ", selectNewExperience=" + this.selectNewExperience + ", unavailable=" + this.unavailable + ")";
    }
}
