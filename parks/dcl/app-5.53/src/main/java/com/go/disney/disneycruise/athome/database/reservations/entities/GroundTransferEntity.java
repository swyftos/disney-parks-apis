package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Cost;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroundTransferEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/GroundTransferEntity;", "", "declined", "", "modifiable", "partiallyDeclined", "totalBookedGuests", "", "paid", "Lcom/go/disney/disneycruise/athome/model/reservation/Cost;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/go/disney/disneycruise/athome/model/reservation/Cost;)V", "getDeclined", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getModifiable", "getPartiallyDeclined", "getTotalBookedGuests", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPaid", "()Lcom/go/disney/disneycruise/athome/model/reservation/Cost;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/go/disney/disneycruise/athome/model/reservation/Cost;)Lcom/go/disney/disneycruise/athome/database/reservations/entities/GroundTransferEntity;", "equals", "other", "hashCode", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GroundTransferEntity {
    public static final int $stable = 8;
    private final Boolean declined;
    private final Boolean modifiable;
    private final Cost paid;
    private final Boolean partiallyDeclined;
    private final Integer totalBookedGuests;

    public static /* synthetic */ GroundTransferEntity copy$default(GroundTransferEntity groundTransferEntity, Boolean bool, Boolean bool2, Boolean bool3, Integer num, Cost cost, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = groundTransferEntity.declined;
        }
        if ((i & 2) != 0) {
            bool2 = groundTransferEntity.modifiable;
        }
        if ((i & 4) != 0) {
            bool3 = groundTransferEntity.partiallyDeclined;
        }
        if ((i & 8) != 0) {
            num = groundTransferEntity.totalBookedGuests;
        }
        if ((i & 16) != 0) {
            cost = groundTransferEntity.paid;
        }
        Cost cost2 = cost;
        Boolean bool4 = bool3;
        return groundTransferEntity.copy(bool, bool2, bool4, num, cost2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getDeclined() {
        return this.declined;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getModifiable() {
        return this.modifiable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getPartiallyDeclined() {
        return this.partiallyDeclined;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTotalBookedGuests() {
        return this.totalBookedGuests;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Cost getPaid() {
        return this.paid;
    }

    public final GroundTransferEntity copy(Boolean declined, Boolean modifiable, Boolean partiallyDeclined, Integer totalBookedGuests, Cost paid) {
        return new GroundTransferEntity(declined, modifiable, partiallyDeclined, totalBookedGuests, paid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroundTransferEntity)) {
            return false;
        }
        GroundTransferEntity groundTransferEntity = (GroundTransferEntity) other;
        return Intrinsics.areEqual(this.declined, groundTransferEntity.declined) && Intrinsics.areEqual(this.modifiable, groundTransferEntity.modifiable) && Intrinsics.areEqual(this.partiallyDeclined, groundTransferEntity.partiallyDeclined) && Intrinsics.areEqual(this.totalBookedGuests, groundTransferEntity.totalBookedGuests) && Intrinsics.areEqual(this.paid, groundTransferEntity.paid);
    }

    public int hashCode() {
        Boolean bool = this.declined;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.modifiable;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.partiallyDeclined;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.totalBookedGuests;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Cost cost = this.paid;
        return iHashCode4 + (cost != null ? cost.hashCode() : 0);
    }

    public String toString() {
        return "GroundTransferEntity(declined=" + this.declined + ", modifiable=" + this.modifiable + ", partiallyDeclined=" + this.partiallyDeclined + ", totalBookedGuests=" + this.totalBookedGuests + ", paid=" + this.paid + ")";
    }

    public GroundTransferEntity(Boolean bool, Boolean bool2, Boolean bool3, Integer num, Cost cost) {
        this.declined = bool;
        this.modifiable = bool2;
        this.partiallyDeclined = bool3;
        this.totalBookedGuests = num;
        this.paid = cost;
    }

    public final Boolean getDeclined() {
        return this.declined;
    }

    public final Boolean getModifiable() {
        return this.modifiable;
    }

    public final Boolean getPartiallyDeclined() {
        return this.partiallyDeclined;
    }

    public final Integer getTotalBookedGuests() {
        return this.totalBookedGuests;
    }

    public final Cost getPaid() {
        return this.paid;
    }
}
