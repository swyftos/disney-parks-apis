package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpecialRequestsOrServices.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/SpecialRequestsOrServices;", "Ljava/io/Serializable;", "modifiable", "", "dashboardCard", "Lcom/go/disney/disneycruise/athome/model/reservation/SpecialRequestCard;", "acknowledgedCard", "<init>", "(Ljava/lang/Boolean;Lcom/go/disney/disneycruise/athome/model/reservation/SpecialRequestCard;Lcom/go/disney/disneycruise/athome/model/reservation/SpecialRequestCard;)V", "getModifiable", "()Ljava/lang/Boolean;", "setModifiable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getDashboardCard", "()Lcom/go/disney/disneycruise/athome/model/reservation/SpecialRequestCard;", "setDashboardCard", "(Lcom/go/disney/disneycruise/athome/model/reservation/SpecialRequestCard;)V", "getAcknowledgedCard", "setAcknowledgedCard", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Lcom/go/disney/disneycruise/athome/model/reservation/SpecialRequestCard;Lcom/go/disney/disneycruise/athome/model/reservation/SpecialRequestCard;)Lcom/go/disney/disneycruise/athome/model/reservation/SpecialRequestsOrServices;", "equals", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class SpecialRequestsOrServices implements Serializable {
    public static final int $stable = 8;
    private SpecialRequestCard acknowledgedCard;
    private SpecialRequestCard dashboardCard;
    private Boolean modifiable;

    public SpecialRequestsOrServices() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SpecialRequestsOrServices copy$default(SpecialRequestsOrServices specialRequestsOrServices, Boolean bool, SpecialRequestCard specialRequestCard, SpecialRequestCard specialRequestCard2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = specialRequestsOrServices.modifiable;
        }
        if ((i & 2) != 0) {
            specialRequestCard = specialRequestsOrServices.dashboardCard;
        }
        if ((i & 4) != 0) {
            specialRequestCard2 = specialRequestsOrServices.acknowledgedCard;
        }
        return specialRequestsOrServices.copy(bool, specialRequestCard, specialRequestCard2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getModifiable() {
        return this.modifiable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SpecialRequestCard getDashboardCard() {
        return this.dashboardCard;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SpecialRequestCard getAcknowledgedCard() {
        return this.acknowledgedCard;
    }

    public final SpecialRequestsOrServices copy(Boolean modifiable, SpecialRequestCard dashboardCard, SpecialRequestCard acknowledgedCard) {
        return new SpecialRequestsOrServices(modifiable, dashboardCard, acknowledgedCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpecialRequestsOrServices)) {
            return false;
        }
        SpecialRequestsOrServices specialRequestsOrServices = (SpecialRequestsOrServices) other;
        return Intrinsics.areEqual(this.modifiable, specialRequestsOrServices.modifiable) && Intrinsics.areEqual(this.dashboardCard, specialRequestsOrServices.dashboardCard) && Intrinsics.areEqual(this.acknowledgedCard, specialRequestsOrServices.acknowledgedCard);
    }

    public int hashCode() {
        Boolean bool = this.modifiable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        SpecialRequestCard specialRequestCard = this.dashboardCard;
        int iHashCode2 = (iHashCode + (specialRequestCard == null ? 0 : specialRequestCard.hashCode())) * 31;
        SpecialRequestCard specialRequestCard2 = this.acknowledgedCard;
        return iHashCode2 + (specialRequestCard2 != null ? specialRequestCard2.hashCode() : 0);
    }

    public String toString() {
        return "SpecialRequestsOrServices(modifiable=" + this.modifiable + ", dashboardCard=" + this.dashboardCard + ", acknowledgedCard=" + this.acknowledgedCard + ")";
    }

    public SpecialRequestsOrServices(Boolean bool, SpecialRequestCard specialRequestCard, SpecialRequestCard specialRequestCard2) {
        this.modifiable = bool;
        this.dashboardCard = specialRequestCard;
        this.acknowledgedCard = specialRequestCard2;
    }

    public /* synthetic */ SpecialRequestsOrServices(Boolean bool, SpecialRequestCard specialRequestCard, SpecialRequestCard specialRequestCard2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : specialRequestCard, (i & 4) != 0 ? null : specialRequestCard2);
    }

    public final Boolean getModifiable() {
        return this.modifiable;
    }

    public final void setModifiable(Boolean bool) {
        this.modifiable = bool;
    }

    public final SpecialRequestCard getDashboardCard() {
        return this.dashboardCard;
    }

    public final void setDashboardCard(SpecialRequestCard specialRequestCard) {
        this.dashboardCard = specialRequestCard;
    }

    public final SpecialRequestCard getAcknowledgedCard() {
        return this.acknowledgedCard;
    }

    public final void setAcknowledgedCard(SpecialRequestCard specialRequestCard) {
        this.acknowledgedCard = specialRequestCard;
    }
}
