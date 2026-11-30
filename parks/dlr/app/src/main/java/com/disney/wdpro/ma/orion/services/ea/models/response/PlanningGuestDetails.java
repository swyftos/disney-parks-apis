package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestDetails;", "", "guestId", "", "externalIdentifier", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestExternalIdentifier;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestExternalIdentifier;)V", "getGuestId", "()Ljava/lang/String;", "getExternalIdentifier", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestExternalIdentifier;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningGuestDetails {

    @Nullable
    private final PlanningGuestExternalIdentifier externalIdentifier;

    @Nullable
    private final String guestId;

    public PlanningGuestDetails(@Nullable String str, @Nullable PlanningGuestExternalIdentifier planningGuestExternalIdentifier) {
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

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
    }

    @NotNull
    public final PlanningGuestDetails copy(@Nullable String guestId, @Nullable PlanningGuestExternalIdentifier externalIdentifier) {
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

    @Nullable
    public final PlanningGuestExternalIdentifier getExternalIdentifier() {
        return this.externalIdentifier;
    }

    @Nullable
    public final String getGuestId() {
        return this.guestId;
    }

    public int hashCode() {
        String str = this.guestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PlanningGuestExternalIdentifier planningGuestExternalIdentifier = this.externalIdentifier;
        return iHashCode + (planningGuestExternalIdentifier != null ? planningGuestExternalIdentifier.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningGuestDetails(guestId=" + this.guestId + ", externalIdentifier=" + this.externalIdentifier + ")";
    }
}
