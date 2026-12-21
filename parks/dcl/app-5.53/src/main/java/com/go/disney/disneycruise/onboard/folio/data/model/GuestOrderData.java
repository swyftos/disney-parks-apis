package com.go.disney.disneycruise.onboard.folio.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.folio.Guest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuestOrderData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J8\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/GuestOrderData;", "", "guest", "Lcom/go/disney/disneycruise/onboard/model/folio/Guest;", "transactions", "", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioTransactionViewState;", "balanceAmount", "", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/Guest;Ljava/util/List;Ljava/lang/Double;)V", "getGuest", "()Lcom/go/disney/disneycruise/onboard/model/folio/Guest;", "setGuest", "(Lcom/go/disney/disneycruise/onboard/model/folio/Guest;)V", "getTransactions", "()Ljava/util/List;", "setTransactions", "(Ljava/util/List;)V", "getBalanceAmount", "()Ljava/lang/Double;", "setBalanceAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Lcom/go/disney/disneycruise/onboard/model/folio/Guest;Ljava/util/List;Ljava/lang/Double;)Lcom/go/disney/disneycruise/onboard/folio/data/model/GuestOrderData;", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GuestOrderData {
    private Double balanceAmount;
    private Guest guest;
    private List<FolioTransactionViewState> transactions;

    public GuestOrderData() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestOrderData copy$default(GuestOrderData guestOrderData, Guest guest, List list, Double d, int i, Object obj) {
        if ((i & 1) != 0) {
            guest = guestOrderData.guest;
        }
        if ((i & 2) != 0) {
            list = guestOrderData.transactions;
        }
        if ((i & 4) != 0) {
            d = guestOrderData.balanceAmount;
        }
        return guestOrderData.copy(guest, list, d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Guest getGuest() {
        return this.guest;
    }

    public final List<FolioTransactionViewState> component2() {
        return this.transactions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getBalanceAmount() {
        return this.balanceAmount;
    }

    public final GuestOrderData copy(Guest guest, List<FolioTransactionViewState> transactions, Double balanceAmount) {
        return new GuestOrderData(guest, transactions, balanceAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestOrderData)) {
            return false;
        }
        GuestOrderData guestOrderData = (GuestOrderData) other;
        return Intrinsics.areEqual(this.guest, guestOrderData.guest) && Intrinsics.areEqual(this.transactions, guestOrderData.transactions) && Intrinsics.areEqual(this.balanceAmount, guestOrderData.balanceAmount);
    }

    public int hashCode() {
        Guest guest = this.guest;
        int iHashCode = (guest == null ? 0 : guest.hashCode()) * 31;
        List<FolioTransactionViewState> list = this.transactions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Double d = this.balanceAmount;
        return iHashCode2 + (d != null ? d.hashCode() : 0);
    }

    public String toString() {
        return "GuestOrderData(guest=" + this.guest + ", transactions=" + this.transactions + ", balanceAmount=" + this.balanceAmount + ")";
    }

    public GuestOrderData(Guest guest, List<FolioTransactionViewState> list, Double d) {
        this.guest = guest;
        this.transactions = list;
        this.balanceAmount = d;
    }

    public /* synthetic */ GuestOrderData(Guest guest, List list, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : guest, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : d);
    }

    public final Guest getGuest() {
        return this.guest;
    }

    public final void setGuest(Guest guest) {
        this.guest = guest;
    }

    public final List<FolioTransactionViewState> getTransactions() {
        return this.transactions;
    }

    public final void setTransactions(List<FolioTransactionViewState> list) {
        this.transactions = list;
    }

    public final Double getBalanceAmount() {
        return this.balanceAmount;
    }

    public final void setBalanceAmount(Double d) {
        this.balanceAmount = d;
    }
}
