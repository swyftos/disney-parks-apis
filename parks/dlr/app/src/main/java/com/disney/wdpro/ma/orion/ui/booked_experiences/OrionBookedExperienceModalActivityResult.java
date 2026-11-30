package com.disney.wdpro.ma.orion.ui.booked_experiences;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityResult;", "", "action", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;)V", "getAction$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "component1", "component1$orion_ui_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionBookedExperienceModalActivityResult {
    public static final int $stable = 0;

    @NotNull
    private final OrionBookedExperienceModalActivityCTAAction action;

    public OrionBookedExperienceModalActivityResult(@NotNull OrionBookedExperienceModalActivityCTAAction orionBookedExperienceModalActivityCTAAction) {
        Intrinsics.checkNotNullParameter(orionBookedExperienceModalActivityCTAAction, "action");
        this.action = orionBookedExperienceModalActivityCTAAction;
    }

    public static /* synthetic */ OrionBookedExperienceModalActivityResult copy$default(OrionBookedExperienceModalActivityResult orionBookedExperienceModalActivityResult, OrionBookedExperienceModalActivityCTAAction orionBookedExperienceModalActivityCTAAction, int i, Object obj) {
        if ((i & 1) != 0) {
            orionBookedExperienceModalActivityCTAAction = orionBookedExperienceModalActivityResult.action;
        }
        return orionBookedExperienceModalActivityResult.copy(orionBookedExperienceModalActivityCTAAction);
    }

    @NotNull
    /* JADX INFO: renamed from: component1$orion_ui_release, reason: from getter */
    public final OrionBookedExperienceModalActivityCTAAction getAction() {
        return this.action;
    }

    @NotNull
    public final OrionBookedExperienceModalActivityResult copy(@NotNull OrionBookedExperienceModalActivityCTAAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new OrionBookedExperienceModalActivityResult(action);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrionBookedExperienceModalActivityResult) && Intrinsics.areEqual(this.action, ((OrionBookedExperienceModalActivityResult) other).action);
    }

    @NotNull
    public final OrionBookedExperienceModalActivityCTAAction getAction$orion_ui_release() {
        return this.action;
    }

    public int hashCode() {
        return this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionBookedExperienceModalActivityResult(action=" + this.action + ")";
    }
}
