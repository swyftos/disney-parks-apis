package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B!\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesResponse;", "", "hourSegmentGroups", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/HourSegmentGroup;", "conflict", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesResponse$Conflict;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesResponse$Conflict;)V", "getHourSegmentGroups", "()Ljava/util/List;", "getConflict", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesResponse$Conflict;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Conflict", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningModifyPurchaseOfferAlternateTimesResponse {

    @Nullable
    private final Conflict conflict;

    @Nullable
    private final List<HourSegmentGroup> hourSegmentGroups;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyPurchaseOfferAlternateTimesResponse$Conflict;", "", "<init>", "(Ljava/lang/String;I)V", "NO_ADDITIONAL_TIMES", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Conflict {
        NO_ADDITIONAL_TIMES;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Conflict> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningModifyPurchaseOfferAlternateTimesResponse(@Nullable List<HourSegmentGroup> list, @Nullable Conflict conflict) {
        this.hourSegmentGroups = list;
        this.conflict = conflict;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningModifyPurchaseOfferAlternateTimesResponse copy$default(PlanningModifyPurchaseOfferAlternateTimesResponse planningModifyPurchaseOfferAlternateTimesResponse, List list, Conflict conflict, int i, Object obj) {
        if ((i & 1) != 0) {
            list = planningModifyPurchaseOfferAlternateTimesResponse.hourSegmentGroups;
        }
        if ((i & 2) != 0) {
            conflict = planningModifyPurchaseOfferAlternateTimesResponse.conflict;
        }
        return planningModifyPurchaseOfferAlternateTimesResponse.copy(list, conflict);
    }

    @Nullable
    public final List<HourSegmentGroup> component1() {
        return this.hourSegmentGroups;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Conflict getConflict() {
        return this.conflict;
    }

    @NotNull
    public final PlanningModifyPurchaseOfferAlternateTimesResponse copy(@Nullable List<HourSegmentGroup> hourSegmentGroups, @Nullable Conflict conflict) {
        return new PlanningModifyPurchaseOfferAlternateTimesResponse(hourSegmentGroups, conflict);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningModifyPurchaseOfferAlternateTimesResponse)) {
            return false;
        }
        PlanningModifyPurchaseOfferAlternateTimesResponse planningModifyPurchaseOfferAlternateTimesResponse = (PlanningModifyPurchaseOfferAlternateTimesResponse) other;
        return Intrinsics.areEqual(this.hourSegmentGroups, planningModifyPurchaseOfferAlternateTimesResponse.hourSegmentGroups) && this.conflict == planningModifyPurchaseOfferAlternateTimesResponse.conflict;
    }

    @Nullable
    public final Conflict getConflict() {
        return this.conflict;
    }

    @Nullable
    public final List<HourSegmentGroup> getHourSegmentGroups() {
        return this.hourSegmentGroups;
    }

    public int hashCode() {
        List<HourSegmentGroup> list = this.hourSegmentGroups;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Conflict conflict = this.conflict;
        return iHashCode + (conflict != null ? conflict.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningModifyPurchaseOfferAlternateTimesResponse(hourSegmentGroups=" + this.hourSegmentGroups + ", conflict=" + this.conflict + ")";
    }
}
