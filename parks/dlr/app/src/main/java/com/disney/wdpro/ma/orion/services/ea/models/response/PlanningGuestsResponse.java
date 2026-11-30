package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ>\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestsResponse;", "", "guests", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuest;", "ineligibleGuests", "selectionLimit", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getGuests", "()Ljava/util/List;", "getIneligibleGuests", "getSelectionLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningGuestsResponse;", "equals", "", "other", "hashCode", "toString", "", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningGuestsResponse {

    @Nullable
    private final List<PlanningGuest> guests;

    @Nullable
    private final List<PlanningGuest> ineligibleGuests;

    @Nullable
    private final Integer selectionLimit;

    public PlanningGuestsResponse(@Nullable List<PlanningGuest> list, @Nullable List<PlanningGuest> list2, @Nullable Integer num) {
        this.guests = list;
        this.ineligibleGuests = list2;
        this.selectionLimit = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningGuestsResponse copy$default(PlanningGuestsResponse planningGuestsResponse, List list, List list2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            list = planningGuestsResponse.guests;
        }
        if ((i & 2) != 0) {
            list2 = planningGuestsResponse.ineligibleGuests;
        }
        if ((i & 4) != 0) {
            num = planningGuestsResponse.selectionLimit;
        }
        return planningGuestsResponse.copy(list, list2, num);
    }

    @Nullable
    public final List<PlanningGuest> component1() {
        return this.guests;
    }

    @Nullable
    public final List<PlanningGuest> component2() {
        return this.ineligibleGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSelectionLimit() {
        return this.selectionLimit;
    }

    @NotNull
    public final PlanningGuestsResponse copy(@Nullable List<PlanningGuest> guests, @Nullable List<PlanningGuest> ineligibleGuests, @Nullable Integer selectionLimit) {
        return new PlanningGuestsResponse(guests, ineligibleGuests, selectionLimit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningGuestsResponse)) {
            return false;
        }
        PlanningGuestsResponse planningGuestsResponse = (PlanningGuestsResponse) other;
        return Intrinsics.areEqual(this.guests, planningGuestsResponse.guests) && Intrinsics.areEqual(this.ineligibleGuests, planningGuestsResponse.ineligibleGuests) && Intrinsics.areEqual(this.selectionLimit, planningGuestsResponse.selectionLimit);
    }

    @Nullable
    public final List<PlanningGuest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final List<PlanningGuest> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @Nullable
    public final Integer getSelectionLimit() {
        return this.selectionLimit;
    }

    public int hashCode() {
        List<PlanningGuest> list = this.guests;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PlanningGuest> list2 = this.ineligibleGuests;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.selectionLimit;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningGuestsResponse(guests=" + this.guests + ", ineligibleGuests=" + this.ineligibleGuests + ", selectionLimit=" + this.selectionLimit + ")";
    }
}
