package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Balance;
import com.go.disney.disneycruise.athome.model.reservation.Cost;
import com.go.disney.disneycruise.athome.model.reservation.CruiseHotel;
import com.go.disney.disneycruise.athome.model.reservation.Insurance;
import com.go.disney.disneycruise.athome.model.reservation.InvoiceStateRoom;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÉ\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020EHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001b¨\u0006F"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/InvoiceEntity;", "", "cost", "Lcom/go/disney/disneycruise/athome/model/reservation/Cost;", "groundTransfer", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/GroundTransferEntity;", "insurance", "Lcom/go/disney/disneycruise/athome/model/reservation/Insurance;", "prepaidGratuity", AnalyticsConstants.BALANCE, "Lcom/go/disney/disneycruise/athome/model/reservation/Balance;", "stateroom", "Lcom/go/disney/disneycruise/athome/model/reservation/InvoiceStateRoom;", "airFare", "preCruiseHotels", "", "Lcom/go/disney/disneycruise/athome/model/reservation/CruiseHotel;", "postCruiseHotels", "wedding", "penalty", "additionalItems", "abd", "themeParkTickets", "ticketAndHotel", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/Cost;Lcom/go/disney/disneycruise/athome/database/reservations/entities/GroundTransferEntity;Lcom/go/disney/disneycruise/athome/model/reservation/Insurance;Lcom/go/disney/disneycruise/athome/model/reservation/Cost;Lcom/go/disney/disneycruise/athome/model/reservation/Balance;Lcom/go/disney/disneycruise/athome/model/reservation/InvoiceStateRoom;Lcom/go/disney/disneycruise/athome/model/reservation/Cost;Ljava/util/List;Ljava/util/List;Lcom/go/disney/disneycruise/athome/model/reservation/Cost;Lcom/go/disney/disneycruise/athome/model/reservation/Cost;Lcom/go/disney/disneycruise/athome/model/reservation/Cost;Lcom/go/disney/disneycruise/athome/model/reservation/Cost;Lcom/go/disney/disneycruise/athome/model/reservation/Cost;Lcom/go/disney/disneycruise/athome/model/reservation/Cost;)V", "getCost", "()Lcom/go/disney/disneycruise/athome/model/reservation/Cost;", "getGroundTransfer", "()Lcom/go/disney/disneycruise/athome/database/reservations/entities/GroundTransferEntity;", "getInsurance", "()Lcom/go/disney/disneycruise/athome/model/reservation/Insurance;", "getPrepaidGratuity", "getBalance", "()Lcom/go/disney/disneycruise/athome/model/reservation/Balance;", "getStateroom", "()Lcom/go/disney/disneycruise/athome/model/reservation/InvoiceStateRoom;", "getAirFare", "getPreCruiseHotels", "()Ljava/util/List;", "getPostCruiseHotels", "getWedding", "getPenalty", "getAdditionalItems", "getAbd", "getThemeParkTickets", "getTicketAndHotel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class InvoiceEntity {
    public static final int $stable = 8;
    private final Cost abd;
    private final Cost additionalItems;
    private final Cost airFare;
    private final Balance balance;
    private final Cost cost;
    private final GroundTransferEntity groundTransfer;
    private final Insurance insurance;
    private final Cost penalty;
    private final List<CruiseHotel> postCruiseHotels;
    private final List<CruiseHotel> preCruiseHotels;
    private final Cost prepaidGratuity;
    private final InvoiceStateRoom stateroom;
    private final Cost themeParkTickets;
    private final Cost ticketAndHotel;
    private final Cost wedding;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Cost getCost() {
        return this.cost;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Cost getWedding() {
        return this.wedding;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Cost getPenalty() {
        return this.penalty;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Cost getAdditionalItems() {
        return this.additionalItems;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Cost getAbd() {
        return this.abd;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Cost getThemeParkTickets() {
        return this.themeParkTickets;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Cost getTicketAndHotel() {
        return this.ticketAndHotel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GroundTransferEntity getGroundTransfer() {
        return this.groundTransfer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Insurance getInsurance() {
        return this.insurance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Cost getPrepaidGratuity() {
        return this.prepaidGratuity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Balance getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InvoiceStateRoom getStateroom() {
        return this.stateroom;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Cost getAirFare() {
        return this.airFare;
    }

    public final List<CruiseHotel> component8() {
        return this.preCruiseHotels;
    }

    public final List<CruiseHotel> component9() {
        return this.postCruiseHotels;
    }

    public final InvoiceEntity copy(Cost cost, GroundTransferEntity groundTransfer, Insurance insurance, Cost prepaidGratuity, Balance balance, InvoiceStateRoom stateroom, Cost airFare, List<? extends CruiseHotel> preCruiseHotels, List<? extends CruiseHotel> postCruiseHotels, Cost wedding, Cost penalty, Cost additionalItems, Cost abd, Cost themeParkTickets, Cost ticketAndHotel) {
        return new InvoiceEntity(cost, groundTransfer, insurance, prepaidGratuity, balance, stateroom, airFare, preCruiseHotels, postCruiseHotels, wedding, penalty, additionalItems, abd, themeParkTickets, ticketAndHotel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceEntity)) {
            return false;
        }
        InvoiceEntity invoiceEntity = (InvoiceEntity) other;
        return Intrinsics.areEqual(this.cost, invoiceEntity.cost) && Intrinsics.areEqual(this.groundTransfer, invoiceEntity.groundTransfer) && Intrinsics.areEqual(this.insurance, invoiceEntity.insurance) && Intrinsics.areEqual(this.prepaidGratuity, invoiceEntity.prepaidGratuity) && Intrinsics.areEqual(this.balance, invoiceEntity.balance) && Intrinsics.areEqual(this.stateroom, invoiceEntity.stateroom) && Intrinsics.areEqual(this.airFare, invoiceEntity.airFare) && Intrinsics.areEqual(this.preCruiseHotels, invoiceEntity.preCruiseHotels) && Intrinsics.areEqual(this.postCruiseHotels, invoiceEntity.postCruiseHotels) && Intrinsics.areEqual(this.wedding, invoiceEntity.wedding) && Intrinsics.areEqual(this.penalty, invoiceEntity.penalty) && Intrinsics.areEqual(this.additionalItems, invoiceEntity.additionalItems) && Intrinsics.areEqual(this.abd, invoiceEntity.abd) && Intrinsics.areEqual(this.themeParkTickets, invoiceEntity.themeParkTickets) && Intrinsics.areEqual(this.ticketAndHotel, invoiceEntity.ticketAndHotel);
    }

    public int hashCode() {
        Cost cost = this.cost;
        int iHashCode = (cost == null ? 0 : cost.hashCode()) * 31;
        GroundTransferEntity groundTransferEntity = this.groundTransfer;
        int iHashCode2 = (iHashCode + (groundTransferEntity == null ? 0 : groundTransferEntity.hashCode())) * 31;
        Insurance insurance = this.insurance;
        int iHashCode3 = (iHashCode2 + (insurance == null ? 0 : insurance.hashCode())) * 31;
        Cost cost2 = this.prepaidGratuity;
        int iHashCode4 = (iHashCode3 + (cost2 == null ? 0 : cost2.hashCode())) * 31;
        Balance balance = this.balance;
        int iHashCode5 = (iHashCode4 + (balance == null ? 0 : balance.hashCode())) * 31;
        InvoiceStateRoom invoiceStateRoom = this.stateroom;
        int iHashCode6 = (iHashCode5 + (invoiceStateRoom == null ? 0 : invoiceStateRoom.hashCode())) * 31;
        Cost cost3 = this.airFare;
        int iHashCode7 = (iHashCode6 + (cost3 == null ? 0 : cost3.hashCode())) * 31;
        List<CruiseHotel> list = this.preCruiseHotels;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List<CruiseHotel> list2 = this.postCruiseHotels;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Cost cost4 = this.wedding;
        int iHashCode10 = (iHashCode9 + (cost4 == null ? 0 : cost4.hashCode())) * 31;
        Cost cost5 = this.penalty;
        int iHashCode11 = (iHashCode10 + (cost5 == null ? 0 : cost5.hashCode())) * 31;
        Cost cost6 = this.additionalItems;
        int iHashCode12 = (iHashCode11 + (cost6 == null ? 0 : cost6.hashCode())) * 31;
        Cost cost7 = this.abd;
        int iHashCode13 = (iHashCode12 + (cost7 == null ? 0 : cost7.hashCode())) * 31;
        Cost cost8 = this.themeParkTickets;
        int iHashCode14 = (iHashCode13 + (cost8 == null ? 0 : cost8.hashCode())) * 31;
        Cost cost9 = this.ticketAndHotel;
        return iHashCode14 + (cost9 != null ? cost9.hashCode() : 0);
    }

    public String toString() {
        return "InvoiceEntity(cost=" + this.cost + ", groundTransfer=" + this.groundTransfer + ", insurance=" + this.insurance + ", prepaidGratuity=" + this.prepaidGratuity + ", balance=" + this.balance + ", stateroom=" + this.stateroom + ", airFare=" + this.airFare + ", preCruiseHotels=" + this.preCruiseHotels + ", postCruiseHotels=" + this.postCruiseHotels + ", wedding=" + this.wedding + ", penalty=" + this.penalty + ", additionalItems=" + this.additionalItems + ", abd=" + this.abd + ", themeParkTickets=" + this.themeParkTickets + ", ticketAndHotel=" + this.ticketAndHotel + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InvoiceEntity(Cost cost, GroundTransferEntity groundTransferEntity, Insurance insurance, Cost cost2, Balance balance, InvoiceStateRoom invoiceStateRoom, Cost cost3, List<? extends CruiseHotel> list, List<? extends CruiseHotel> list2, Cost cost4, Cost cost5, Cost cost6, Cost cost7, Cost cost8, Cost cost9) {
        this.cost = cost;
        this.groundTransfer = groundTransferEntity;
        this.insurance = insurance;
        this.prepaidGratuity = cost2;
        this.balance = balance;
        this.stateroom = invoiceStateRoom;
        this.airFare = cost3;
        this.preCruiseHotels = list;
        this.postCruiseHotels = list2;
        this.wedding = cost4;
        this.penalty = cost5;
        this.additionalItems = cost6;
        this.abd = cost7;
        this.themeParkTickets = cost8;
        this.ticketAndHotel = cost9;
    }

    public final Cost getCost() {
        return this.cost;
    }

    public final GroundTransferEntity getGroundTransfer() {
        return this.groundTransfer;
    }

    public final Insurance getInsurance() {
        return this.insurance;
    }

    public final Cost getPrepaidGratuity() {
        return this.prepaidGratuity;
    }

    public final Balance getBalance() {
        return this.balance;
    }

    public final InvoiceStateRoom getStateroom() {
        return this.stateroom;
    }

    public final Cost getAirFare() {
        return this.airFare;
    }

    public final List<CruiseHotel> getPreCruiseHotels() {
        return this.preCruiseHotels;
    }

    public final List<CruiseHotel> getPostCruiseHotels() {
        return this.postCruiseHotels;
    }

    public final Cost getWedding() {
        return this.wedding;
    }

    public final Cost getPenalty() {
        return this.penalty;
    }

    public final Cost getAdditionalItems() {
        return this.additionalItems;
    }

    public final Cost getAbd() {
        return this.abd;
    }

    public final Cost getThemeParkTickets() {
        return this.themeParkTickets;
    }

    public final Cost getTicketAndHotel() {
        return this.ticketAndHotel;
    }
}
