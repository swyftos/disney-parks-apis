package com.disney.wdpro.ma.orion.services.ea.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReason;", "", "ineligibleReason", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReason$IneligibleReason;", "isSoftConflict", "", "metadata", "Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReasonMetadata;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReason$IneligibleReason;ZLcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReasonMetadata;)V", "getIneligibleReason", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReason$IneligibleReason;", "()Z", "getMetadata", "()Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReasonMetadata;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "IneligibleReason", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningEligibilityReason {

    @NotNull
    private final IneligibleReason ineligibleReason;
    private final boolean isSoftConflict;

    @Nullable
    private final PlanningEligibilityReasonMetadata metadata;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/PlanningEligibilityReason$IneligibleReason;", "", "<init>", "(Ljava/lang/String;I)V", "VALID_ADMISSION_NEEDED", "INVALID_PARK_ADMISSION", "NOT_IN_ANY_PARK", "NOT_IN_PARK", "EXPERIENCE_LIMIT_REACHED", "PRODUCT_TYPE_LIMIT_REACHED", "TOO_EARLY", "TOO_EARLY_FOR_PARK_HOPPING", "TIER_LIMIT_REACHED", "REDEMPTION_NEEDED", "RESORT_RESERVATION_NEEDED", "PARK_RESERVATION_NEEDED", "MULTI_PASS_NEEDED", "ALREADY_PURCHASED", "ELIGIBLE", "TOO_EARLY_FOR_FIRST_PARK", "TOO_EARLY_FOR_NEXT_PARK", "INELIGIBLE_TO_MODIFY", "UNKNOWN", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum IneligibleReason {
        VALID_ADMISSION_NEEDED,
        INVALID_PARK_ADMISSION,
        NOT_IN_ANY_PARK,
        NOT_IN_PARK,
        EXPERIENCE_LIMIT_REACHED,
        PRODUCT_TYPE_LIMIT_REACHED,
        TOO_EARLY,
        TOO_EARLY_FOR_PARK_HOPPING,
        TIER_LIMIT_REACHED,
        REDEMPTION_NEEDED,
        RESORT_RESERVATION_NEEDED,
        PARK_RESERVATION_NEEDED,
        MULTI_PASS_NEEDED,
        ALREADY_PURCHASED,
        ELIGIBLE,
        TOO_EARLY_FOR_FIRST_PARK,
        TOO_EARLY_FOR_NEXT_PARK,
        INELIGIBLE_TO_MODIFY,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<IneligibleReason> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningEligibilityReason(@NotNull IneligibleReason ineligibleReason, boolean z, @Nullable PlanningEligibilityReasonMetadata planningEligibilityReasonMetadata) {
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        this.ineligibleReason = ineligibleReason;
        this.isSoftConflict = z;
        this.metadata = planningEligibilityReasonMetadata;
    }

    public static /* synthetic */ PlanningEligibilityReason copy$default(PlanningEligibilityReason planningEligibilityReason, IneligibleReason ineligibleReason, boolean z, PlanningEligibilityReasonMetadata planningEligibilityReasonMetadata, int i, Object obj) {
        if ((i & 1) != 0) {
            ineligibleReason = planningEligibilityReason.ineligibleReason;
        }
        if ((i & 2) != 0) {
            z = planningEligibilityReason.isSoftConflict;
        }
        if ((i & 4) != 0) {
            planningEligibilityReasonMetadata = planningEligibilityReason.metadata;
        }
        return planningEligibilityReason.copy(ineligibleReason, z, planningEligibilityReasonMetadata);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IneligibleReason getIneligibleReason() {
        return this.ineligibleReason;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSoftConflict() {
        return this.isSoftConflict;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlanningEligibilityReasonMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final PlanningEligibilityReason copy(@NotNull IneligibleReason ineligibleReason, boolean isSoftConflict, @Nullable PlanningEligibilityReasonMetadata metadata) {
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        return new PlanningEligibilityReason(ineligibleReason, isSoftConflict, metadata);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningEligibilityReason)) {
            return false;
        }
        PlanningEligibilityReason planningEligibilityReason = (PlanningEligibilityReason) other;
        return this.ineligibleReason == planningEligibilityReason.ineligibleReason && this.isSoftConflict == planningEligibilityReason.isSoftConflict && Intrinsics.areEqual(this.metadata, planningEligibilityReason.metadata);
    }

    @NotNull
    public final IneligibleReason getIneligibleReason() {
        return this.ineligibleReason;
    }

    @Nullable
    public final PlanningEligibilityReasonMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        int iHashCode = ((this.ineligibleReason.hashCode() * 31) + Boolean.hashCode(this.isSoftConflict)) * 31;
        PlanningEligibilityReasonMetadata planningEligibilityReasonMetadata = this.metadata;
        return iHashCode + (planningEligibilityReasonMetadata == null ? 0 : planningEligibilityReasonMetadata.hashCode());
    }

    public final boolean isSoftConflict() {
        return this.isSoftConflict;
    }

    @NotNull
    public String toString() {
        return "PlanningEligibilityReason(ineligibleReason=" + this.ineligibleReason + ", isSoftConflict=" + this.isSoftConflict + ", metadata=" + this.metadata + ")";
    }
}
