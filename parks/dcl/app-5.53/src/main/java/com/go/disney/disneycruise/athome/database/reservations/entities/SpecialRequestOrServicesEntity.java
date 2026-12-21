package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecialRequestOrServicesEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestOrServicesEntity;", "", "modifiable", "", "dashboardCard", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;", "acknowledgedCard", "<init>", "(Ljava/lang/Boolean;Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;)V", "getModifiable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDashboardCard", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;", "getAcknowledgedCard", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestCardEntity;)Lcom/go/disney/disneycruise/athome/database/reservations/entities/SpecialRequestOrServicesEntity;", "equals", "other", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class SpecialRequestOrServicesEntity {
    public static final int $stable = 8;
    private final SpecialRequestCardEntity acknowledgedCard;
    private final SpecialRequestCardEntity dashboardCard;
    private final Boolean modifiable;

    public static /* synthetic */ SpecialRequestOrServicesEntity copy$default(SpecialRequestOrServicesEntity specialRequestOrServicesEntity, Boolean bool, SpecialRequestCardEntity specialRequestCardEntity, SpecialRequestCardEntity specialRequestCardEntity2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = specialRequestOrServicesEntity.modifiable;
        }
        if ((i & 2) != 0) {
            specialRequestCardEntity = specialRequestOrServicesEntity.dashboardCard;
        }
        if ((i & 4) != 0) {
            specialRequestCardEntity2 = specialRequestOrServicesEntity.acknowledgedCard;
        }
        return specialRequestOrServicesEntity.copy(bool, specialRequestCardEntity, specialRequestCardEntity2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getModifiable() {
        return this.modifiable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SpecialRequestCardEntity getDashboardCard() {
        return this.dashboardCard;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SpecialRequestCardEntity getAcknowledgedCard() {
        return this.acknowledgedCard;
    }

    public final SpecialRequestOrServicesEntity copy(Boolean modifiable, SpecialRequestCardEntity dashboardCard, SpecialRequestCardEntity acknowledgedCard) {
        return new SpecialRequestOrServicesEntity(modifiable, dashboardCard, acknowledgedCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpecialRequestOrServicesEntity)) {
            return false;
        }
        SpecialRequestOrServicesEntity specialRequestOrServicesEntity = (SpecialRequestOrServicesEntity) other;
        return Intrinsics.areEqual(this.modifiable, specialRequestOrServicesEntity.modifiable) && Intrinsics.areEqual(this.dashboardCard, specialRequestOrServicesEntity.dashboardCard) && Intrinsics.areEqual(this.acknowledgedCard, specialRequestOrServicesEntity.acknowledgedCard);
    }

    public int hashCode() {
        Boolean bool = this.modifiable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        SpecialRequestCardEntity specialRequestCardEntity = this.dashboardCard;
        int iHashCode2 = (iHashCode + (specialRequestCardEntity == null ? 0 : specialRequestCardEntity.hashCode())) * 31;
        SpecialRequestCardEntity specialRequestCardEntity2 = this.acknowledgedCard;
        return iHashCode2 + (specialRequestCardEntity2 != null ? specialRequestCardEntity2.hashCode() : 0);
    }

    public String toString() {
        return "SpecialRequestOrServicesEntity(modifiable=" + this.modifiable + ", dashboardCard=" + this.dashboardCard + ", acknowledgedCard=" + this.acknowledgedCard + ")";
    }

    public SpecialRequestOrServicesEntity(Boolean bool, SpecialRequestCardEntity specialRequestCardEntity, SpecialRequestCardEntity specialRequestCardEntity2) {
        this.modifiable = bool;
        this.dashboardCard = specialRequestCardEntity;
        this.acknowledgedCard = specialRequestCardEntity2;
    }

    public final Boolean getModifiable() {
        return this.modifiable;
    }

    public final SpecialRequestCardEntity getDashboardCard() {
        return this.dashboardCard;
    }

    public final SpecialRequestCardEntity getAcknowledgedCard() {
        return this.acknowledgedCard;
    }
}
