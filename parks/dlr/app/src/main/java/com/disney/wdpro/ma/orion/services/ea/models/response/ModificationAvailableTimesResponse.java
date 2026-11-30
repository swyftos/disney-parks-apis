package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eBA\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003JK\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationAvailableTimesResponse;", "", "hours", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Hour;", "status", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationAvailableTimesResponse$Status;", "eligibleGuests", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Guest;", "ineligibleGuests", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationAvailableTimesResponse$Status;Ljava/util/List;Ljava/util/List;)V", "getHours", "()Ljava/util/List;", "getStatus", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationAvailableTimesResponse$Status;", "getEligibleGuests", "getIneligibleGuests", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Status", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModificationAvailableTimesResponse {

    @Nullable
    private final List<Guest> eligibleGuests;

    @Nullable
    private final List<Hour> hours;

    @Nullable
    private final List<Guest> ineligibleGuests;

    @Nullable
    private final Status status;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationAvailableTimesResponse$Status;", "", "<init>", "(Ljava/lang/String;I)V", "PARK_HOPPING", "NONE", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
        PARK_HOPPING,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public ModificationAvailableTimesResponse(@Nullable List<Hour> list, @Nullable Status status, @Nullable List<Guest> list2, @Nullable List<Guest> list3) {
        this.hours = list;
        this.status = status;
        this.eligibleGuests = list2;
        this.ineligibleGuests = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModificationAvailableTimesResponse copy$default(ModificationAvailableTimesResponse modificationAvailableTimesResponse, List list, Status status, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = modificationAvailableTimesResponse.hours;
        }
        if ((i & 2) != 0) {
            status = modificationAvailableTimesResponse.status;
        }
        if ((i & 4) != 0) {
            list2 = modificationAvailableTimesResponse.eligibleGuests;
        }
        if ((i & 8) != 0) {
            list3 = modificationAvailableTimesResponse.ineligibleGuests;
        }
        return modificationAvailableTimesResponse.copy(list, status, list2, list3);
    }

    @Nullable
    public final List<Hour> component1() {
        return this.hours;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @Nullable
    public final List<Guest> component3() {
        return this.eligibleGuests;
    }

    @Nullable
    public final List<Guest> component4() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final ModificationAvailableTimesResponse copy(@Nullable List<Hour> hours, @Nullable Status status, @Nullable List<Guest> eligibleGuests, @Nullable List<Guest> ineligibleGuests) {
        return new ModificationAvailableTimesResponse(hours, status, eligibleGuests, ineligibleGuests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModificationAvailableTimesResponse)) {
            return false;
        }
        ModificationAvailableTimesResponse modificationAvailableTimesResponse = (ModificationAvailableTimesResponse) other;
        return Intrinsics.areEqual(this.hours, modificationAvailableTimesResponse.hours) && this.status == modificationAvailableTimesResponse.status && Intrinsics.areEqual(this.eligibleGuests, modificationAvailableTimesResponse.eligibleGuests) && Intrinsics.areEqual(this.ineligibleGuests, modificationAvailableTimesResponse.ineligibleGuests);
    }

    @Nullable
    public final List<Guest> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @Nullable
    public final List<Hour> getHours() {
        return this.hours;
    }

    @Nullable
    public final List<Guest> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @Nullable
    public final Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<Hour> list = this.hours;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Status status = this.status;
        int iHashCode2 = (iHashCode + (status == null ? 0 : status.hashCode())) * 31;
        List<Guest> list2 = this.eligibleGuests;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Guest> list3 = this.ineligibleGuests;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ModificationAvailableTimesResponse(hours=" + this.hours + ", status=" + this.status + ", eligibleGuests=" + this.eligibleGuests + ", ineligibleGuests=" + this.ineligibleGuests + ")";
    }
}
