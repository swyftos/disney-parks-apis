package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListEmptyCard;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListLabels;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListTitle;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReservationListLabelsEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationListLabelsEntity;", "", AnalyticsConstants.EVENT_ID, "", "upcomingVoyages", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListTitle;", "pastVoyages", "addReservationButton", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "noReservationCard", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;", "<init>", "(ILcom/go/disney/disneycruise/athome/model/reservation/ReservationListTitle;Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListTitle;Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;)V", "getId", "()I", "getUpcomingVoyages", "()Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListTitle;", "getPastVoyages", "getAddReservationButton", "()Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "getNoReservationCard", "()Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;", "toReservationListLabels", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListLabels;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final /* data */ class ReservationListLabelsEntity {
    private final AssemblyButtonModel addReservationButton;
    private final int id;
    private final ReservationListEmptyCard noReservationCard;
    private final ReservationListTitle pastVoyages;
    private final ReservationListTitle upcomingVoyages;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ ReservationListLabelsEntity copy$default(ReservationListLabelsEntity reservationListLabelsEntity, int i, ReservationListTitle reservationListTitle, ReservationListTitle reservationListTitle2, AssemblyButtonModel assemblyButtonModel, ReservationListEmptyCard reservationListEmptyCard, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = reservationListLabelsEntity.id;
        }
        if ((i2 & 2) != 0) {
            reservationListTitle = reservationListLabelsEntity.upcomingVoyages;
        }
        if ((i2 & 4) != 0) {
            reservationListTitle2 = reservationListLabelsEntity.pastVoyages;
        }
        if ((i2 & 8) != 0) {
            assemblyButtonModel = reservationListLabelsEntity.addReservationButton;
        }
        if ((i2 & 16) != 0) {
            reservationListEmptyCard = reservationListLabelsEntity.noReservationCard;
        }
        ReservationListEmptyCard reservationListEmptyCard2 = reservationListEmptyCard;
        ReservationListTitle reservationListTitle3 = reservationListTitle2;
        return reservationListLabelsEntity.copy(i, reservationListTitle, reservationListTitle3, assemblyButtonModel, reservationListEmptyCard2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReservationListTitle getUpcomingVoyages() {
        return this.upcomingVoyages;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReservationListTitle getPastVoyages() {
        return this.pastVoyages;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AssemblyButtonModel getAddReservationButton() {
        return this.addReservationButton;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ReservationListEmptyCard getNoReservationCard() {
        return this.noReservationCard;
    }

    public final ReservationListLabelsEntity copy(int id, ReservationListTitle upcomingVoyages, ReservationListTitle pastVoyages, AssemblyButtonModel addReservationButton, ReservationListEmptyCard noReservationCard) {
        return new ReservationListLabelsEntity(id, upcomingVoyages, pastVoyages, addReservationButton, noReservationCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationListLabelsEntity)) {
            return false;
        }
        ReservationListLabelsEntity reservationListLabelsEntity = (ReservationListLabelsEntity) other;
        return this.id == reservationListLabelsEntity.id && Intrinsics.areEqual(this.upcomingVoyages, reservationListLabelsEntity.upcomingVoyages) && Intrinsics.areEqual(this.pastVoyages, reservationListLabelsEntity.pastVoyages) && Intrinsics.areEqual(this.addReservationButton, reservationListLabelsEntity.addReservationButton) && Intrinsics.areEqual(this.noReservationCard, reservationListLabelsEntity.noReservationCard);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        ReservationListTitle reservationListTitle = this.upcomingVoyages;
        int iHashCode2 = (iHashCode + (reservationListTitle == null ? 0 : reservationListTitle.hashCode())) * 31;
        ReservationListTitle reservationListTitle2 = this.pastVoyages;
        int iHashCode3 = (iHashCode2 + (reservationListTitle2 == null ? 0 : reservationListTitle2.hashCode())) * 31;
        AssemblyButtonModel assemblyButtonModel = this.addReservationButton;
        int iHashCode4 = (iHashCode3 + (assemblyButtonModel == null ? 0 : assemblyButtonModel.hashCode())) * 31;
        ReservationListEmptyCard reservationListEmptyCard = this.noReservationCard;
        return iHashCode4 + (reservationListEmptyCard != null ? reservationListEmptyCard.hashCode() : 0);
    }

    public String toString() {
        return "ReservationListLabelsEntity(id=" + this.id + ", upcomingVoyages=" + this.upcomingVoyages + ", pastVoyages=" + this.pastVoyages + ", addReservationButton=" + this.addReservationButton + ", noReservationCard=" + this.noReservationCard + ")";
    }

    public ReservationListLabelsEntity(int i, ReservationListTitle reservationListTitle, ReservationListTitle reservationListTitle2, AssemblyButtonModel assemblyButtonModel, ReservationListEmptyCard reservationListEmptyCard) {
        this.id = i;
        this.upcomingVoyages = reservationListTitle;
        this.pastVoyages = reservationListTitle2;
        this.addReservationButton = assemblyButtonModel;
        this.noReservationCard = reservationListEmptyCard;
    }

    public /* synthetic */ ReservationListLabelsEntity(int i, ReservationListTitle reservationListTitle, ReservationListTitle reservationListTitle2, AssemblyButtonModel assemblyButtonModel, ReservationListEmptyCard reservationListEmptyCard, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : reservationListTitle, (i2 & 4) != 0 ? null : reservationListTitle2, (i2 & 8) != 0 ? null : assemblyButtonModel, (i2 & 16) != 0 ? null : reservationListEmptyCard);
    }

    public final int getId() {
        return this.id;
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

    public final ReservationListLabels toReservationListLabels() {
        Gson gson = new Gson();
        Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, this), ReservationListLabels.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (ReservationListLabels) objFromJson;
    }

    /* JADX INFO: compiled from: ReservationListLabelsEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationListLabelsEntity$Companion;", "", "<init>", "()V", "fromReservationListLabels", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationListLabelsEntity;", "labels", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListLabels;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ReservationListLabelsEntity fromReservationListLabels(ReservationListLabels labels) {
            Intrinsics.checkNotNullParameter(labels, "labels");
            Gson gson = new Gson();
            Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, labels), ReservationListLabelsEntity.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (ReservationListLabelsEntity) objFromJson;
        }
    }
}
