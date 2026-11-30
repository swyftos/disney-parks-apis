package com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.model;

import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableHour;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTimesGuestStatus;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u000bHÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/usecases/select_time/model/OrionGuestsAndTimesModel;", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "ineligibleGuests", "times", "", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableHour;", "status", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesGuestStatus;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesGuestStatus;)V", "getEligibleGuests", "()Ljava/util/List;", "getIneligibleGuests", "getTimes", "()Ljava/util/Map;", "getStatus", "()Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesGuestStatus;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGuestsAndTimesModel {

    @NotNull
    private final List<OrionGuestModel> eligibleGuests;

    @NotNull
    private final List<OrionGuestModel> ineligibleGuests;

    @NotNull
    private final OrionAvailableTimesGuestStatus status;

    @NotNull
    private final Map<String, OrionAvailableHour> times;

    public OrionGuestsAndTimesModel(@NotNull List<OrionGuestModel> list, @NotNull List<OrionGuestModel> list2, @NotNull Map<String, OrionAvailableHour> map, @NotNull OrionAvailableTimesGuestStatus orionAvailableTimesGuestStatus) {
        Intrinsics.checkNotNullParameter(list, "eligibleGuests");
        Intrinsics.checkNotNullParameter(list2, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(map, "times");
        Intrinsics.checkNotNullParameter(orionAvailableTimesGuestStatus, "status");
        this.eligibleGuests = list;
        this.ineligibleGuests = list2;
        this.times = map;
        this.status = orionAvailableTimesGuestStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGuestsAndTimesModel copy$default(OrionGuestsAndTimesModel orionGuestsAndTimesModel, List list, List list2, Map map, OrionAvailableTimesGuestStatus orionAvailableTimesGuestStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            list = orionGuestsAndTimesModel.eligibleGuests;
        }
        if ((i & 2) != 0) {
            list2 = orionGuestsAndTimesModel.ineligibleGuests;
        }
        if ((i & 4) != 0) {
            map = orionGuestsAndTimesModel.times;
        }
        if ((i & 8) != 0) {
            orionAvailableTimesGuestStatus = orionGuestsAndTimesModel.status;
        }
        return orionGuestsAndTimesModel.copy(list, list2, map, orionAvailableTimesGuestStatus);
    }

    @NotNull
    public final List<OrionGuestModel> component1() {
        return this.eligibleGuests;
    }

    @NotNull
    public final List<OrionGuestModel> component2() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final Map<String, OrionAvailableHour> component3() {
        return this.times;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionAvailableTimesGuestStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final OrionGuestsAndTimesModel copy(@NotNull List<OrionGuestModel> eligibleGuests, @NotNull List<OrionGuestModel> ineligibleGuests, @NotNull Map<String, OrionAvailableHour> times, @NotNull OrionAvailableTimesGuestStatus status) {
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(times, "times");
        Intrinsics.checkNotNullParameter(status, "status");
        return new OrionGuestsAndTimesModel(eligibleGuests, ineligibleGuests, times, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGuestsAndTimesModel)) {
            return false;
        }
        OrionGuestsAndTimesModel orionGuestsAndTimesModel = (OrionGuestsAndTimesModel) other;
        return Intrinsics.areEqual(this.eligibleGuests, orionGuestsAndTimesModel.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, orionGuestsAndTimesModel.ineligibleGuests) && Intrinsics.areEqual(this.times, orionGuestsAndTimesModel.times) && this.status == orionGuestsAndTimesModel.status;
    }

    @NotNull
    public final List<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @NotNull
    public final List<OrionGuestModel> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final OrionAvailableTimesGuestStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final Map<String, OrionAvailableHour> getTimes() {
        return this.times;
    }

    public int hashCode() {
        return (((((this.eligibleGuests.hashCode() * 31) + this.ineligibleGuests.hashCode()) * 31) + this.times.hashCode()) * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGuestsAndTimesModel(eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", times=" + this.times + ", status=" + this.status + ")";
    }
}
