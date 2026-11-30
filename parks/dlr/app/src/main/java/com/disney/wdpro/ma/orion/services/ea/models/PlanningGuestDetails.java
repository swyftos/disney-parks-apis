package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuestDetails;", "", "guestId", "", "externalIdentifier", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuestExternalIdentifier;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuestExternalIdentifier;)V", "getGuestId", "()Ljava/lang/String;", "getExternalIdentifier", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningGuestExternalIdentifier;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningGuestDetails {

    @NotNull
    private final PlanningGuestExternalIdentifier externalIdentifier;

    @NotNull
    private final String guestId;

    public PlanningGuestDetails(@NotNull String str, @NotNull PlanningGuestExternalIdentifier planningGuestExternalIdentifier) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(planningGuestExternalIdentifier, "externalIdentifier");
        this.guestId = str;
        this.externalIdentifier = planningGuestExternalIdentifier;
    }

    public static /* synthetic */ PlanningGuestDetails copy$default(PlanningGuestDetails planningGuestDetails, String str, PlanningGuestExternalIdentifier planningGuestExternalIdentifier, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningGuestDetails.guestId;
        }
        if ((i & 2) != 0) {
            planningGuestExternalIdentifier = planningGuestDetails.externalIdentifier;
        }
        return planningGuestDetails.copy(str, planningGuestExternalIdentifier);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
    }

    @NotNull
    public final PlanningGuestDetails copy(@NotNull String guestId, @NotNull PlanningGuestExternalIdentifier externalIdentifier) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(externalIdentifier, "externalIdentifier");
        return new PlanningGuestDetails(guestId, externalIdentifier);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningGuestDetails)) {
            return false;
        }
        PlanningGuestDetails planningGuestDetails = (PlanningGuestDetails) other;
        return Intrinsics.areEqual(this.guestId, planningGuestDetails.guestId) && Intrinsics.areEqual(this.externalIdentifier, planningGuestDetails.externalIdentifier);
    }

    @NotNull
    public final PlanningGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    public int hashCode() {
        return (this.guestId.hashCode() * 31) + this.externalIdentifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningGuestDetails(guestId=" + this.guestId + ", externalIdentifier=" + this.externalIdentifier + ")";
    }
}
