package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReservationListLabels.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListLabels;", "Ljava/io/Serializable;", "upcomingVoyages", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListTitle;", "pastVoyages", "addReservationButton", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "noReservationCard", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListTitle;Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListTitle;Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;)V", "getUpcomingVoyages", "()Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListTitle;", "getPastVoyages", "getAddReservationButton", "()Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "getNoReservationCard", "()Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ReservationListLabels implements Serializable {
    public static final int $stable = 8;
    private final AssemblyButtonModel addReservationButton;
    private final ReservationListEmptyCard noReservationCard;
    private final ReservationListTitle pastVoyages;
    private final ReservationListTitle upcomingVoyages;

    public ReservationListLabels() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ ReservationListLabels copy$default(ReservationListLabels reservationListLabels, ReservationListTitle reservationListTitle, ReservationListTitle reservationListTitle2, AssemblyButtonModel assemblyButtonModel, ReservationListEmptyCard reservationListEmptyCard, int i, Object obj) {
        if ((i & 1) != 0) {
            reservationListTitle = reservationListLabels.upcomingVoyages;
        }
        if ((i & 2) != 0) {
            reservationListTitle2 = reservationListLabels.pastVoyages;
        }
        if ((i & 4) != 0) {
            assemblyButtonModel = reservationListLabels.addReservationButton;
        }
        if ((i & 8) != 0) {
            reservationListEmptyCard = reservationListLabels.noReservationCard;
        }
        return reservationListLabels.copy(reservationListTitle, reservationListTitle2, assemblyButtonModel, reservationListEmptyCard);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ReservationListTitle getUpcomingVoyages() {
        return this.upcomingVoyages;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReservationListTitle getPastVoyages() {
        return this.pastVoyages;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AssemblyButtonModel getAddReservationButton() {
        return this.addReservationButton;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ReservationListEmptyCard getNoReservationCard() {
        return this.noReservationCard;
    }

    public final ReservationListLabels copy(ReservationListTitle upcomingVoyages, ReservationListTitle pastVoyages, AssemblyButtonModel addReservationButton, ReservationListEmptyCard noReservationCard) {
        return new ReservationListLabels(upcomingVoyages, pastVoyages, addReservationButton, noReservationCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationListLabels)) {
            return false;
        }
        ReservationListLabels reservationListLabels = (ReservationListLabels) other;
        return Intrinsics.areEqual(this.upcomingVoyages, reservationListLabels.upcomingVoyages) && Intrinsics.areEqual(this.pastVoyages, reservationListLabels.pastVoyages) && Intrinsics.areEqual(this.addReservationButton, reservationListLabels.addReservationButton) && Intrinsics.areEqual(this.noReservationCard, reservationListLabels.noReservationCard);
    }

    public int hashCode() {
        ReservationListTitle reservationListTitle = this.upcomingVoyages;
        int iHashCode = (reservationListTitle == null ? 0 : reservationListTitle.hashCode()) * 31;
        ReservationListTitle reservationListTitle2 = this.pastVoyages;
        int iHashCode2 = (iHashCode + (reservationListTitle2 == null ? 0 : reservationListTitle2.hashCode())) * 31;
        AssemblyButtonModel assemblyButtonModel = this.addReservationButton;
        int iHashCode3 = (iHashCode2 + (assemblyButtonModel == null ? 0 : assemblyButtonModel.hashCode())) * 31;
        ReservationListEmptyCard reservationListEmptyCard = this.noReservationCard;
        return iHashCode3 + (reservationListEmptyCard != null ? reservationListEmptyCard.hashCode() : 0);
    }

    public String toString() {
        return "ReservationListLabels(upcomingVoyages=" + this.upcomingVoyages + ", pastVoyages=" + this.pastVoyages + ", addReservationButton=" + this.addReservationButton + ", noReservationCard=" + this.noReservationCard + ")";
    }

    public ReservationListLabels(ReservationListTitle reservationListTitle, ReservationListTitle reservationListTitle2, AssemblyButtonModel assemblyButtonModel, ReservationListEmptyCard reservationListEmptyCard) {
        this.upcomingVoyages = reservationListTitle;
        this.pastVoyages = reservationListTitle2;
        this.addReservationButton = assemblyButtonModel;
        this.noReservationCard = reservationListEmptyCard;
    }

    public /* synthetic */ ReservationListLabels(ReservationListTitle reservationListTitle, ReservationListTitle reservationListTitle2, AssemblyButtonModel assemblyButtonModel, ReservationListEmptyCard reservationListEmptyCard, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : reservationListTitle, (i & 2) != 0 ? null : reservationListTitle2, (i & 4) != 0 ? null : assemblyButtonModel, (i & 8) != 0 ? null : reservationListEmptyCard);
    }

    public final ReservationListTitle getUpcomingVoyages() {
        return this.upcomingVoyages;
    }

    public final ReservationListTitle getPastVoyages() {
        return this.pastVoyages;
    }

    public final AssemblyButtonModel getAddReservationButton() {
        return this.addReservationButton;
    }

    public final ReservationListEmptyCard getNoReservationCard() {
        return this.noReservationCard;
    }
}
