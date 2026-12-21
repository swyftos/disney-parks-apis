package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonDetail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003JX\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u000eHÖ\u0001J\t\u00106\u001a\u000207HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00068"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/PersonDetail;", "", "balanceAmount", "", "guest", "Lcom/go/disney/disneycruise/onboard/model/folio/Guest;", "loggedInPerson", "", "order", "", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "personId", "", "sequence", "", "<init>", "(Ljava/lang/Double;Lcom/go/disney/disneycruise/onboard/model/folio/Guest;Ljava/lang/Boolean;Ljava/util/List;JI)V", "getBalanceAmount", "()Ljava/lang/Double;", "setBalanceAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getGuest", "()Lcom/go/disney/disneycruise/onboard/model/folio/Guest;", "setGuest", "(Lcom/go/disney/disneycruise/onboard/model/folio/Guest;)V", "getLoggedInPerson", "()Ljava/lang/Boolean;", "setLoggedInPerson", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOrder", "()Ljava/util/List;", "setOrder", "(Ljava/util/List;)V", "getPersonId", "()J", "setPersonId", "(J)V", "getSequence", "()I", "setSequence", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Double;Lcom/go/disney/disneycruise/onboard/model/folio/Guest;Ljava/lang/Boolean;Ljava/util/List;JI)Lcom/go/disney/disneycruise/onboard/model/folio/PersonDetail;", "equals", "other", "hashCode", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PersonDetail {
    private Double balanceAmount;
    private Guest guest;
    private Boolean loggedInPerson;
    private List<Order> order;
    private long personId;
    private int sequence;

    public PersonDetail() {
        this(null, null, null, null, 0L, 0, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonDetail copy$default(PersonDetail personDetail, Double d, Guest guest, Boolean bool, List list, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d = personDetail.balanceAmount;
        }
        if ((i2 & 2) != 0) {
            guest = personDetail.guest;
        }
        if ((i2 & 4) != 0) {
            bool = personDetail.loggedInPerson;
        }
        if ((i2 & 8) != 0) {
            list = personDetail.order;
        }
        if ((i2 & 16) != 0) {
            j = personDetail.personId;
        }
        if ((i2 & 32) != 0) {
            i = personDetail.sequence;
        }
        int i3 = i;
        long j2 = j;
        return personDetail.copy(d, guest, bool, list, j2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getBalanceAmount() {
        return this.balanceAmount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Guest getGuest() {
        return this.guest;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getLoggedInPerson() {
        return this.loggedInPerson;
    }

    public final List<Order> component4() {
        return this.order;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getPersonId() {
        return this.personId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSequence() {
        return this.sequence;
    }

    public final PersonDetail copy(Double balanceAmount, Guest guest, Boolean loggedInPerson, List<Order> order, long personId, int sequence) {
        return new PersonDetail(balanceAmount, guest, loggedInPerson, order, personId, sequence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonDetail)) {
            return false;
        }
        PersonDetail personDetail = (PersonDetail) other;
        return Intrinsics.areEqual(this.balanceAmount, personDetail.balanceAmount) && Intrinsics.areEqual(this.guest, personDetail.guest) && Intrinsics.areEqual(this.loggedInPerson, personDetail.loggedInPerson) && Intrinsics.areEqual(this.order, personDetail.order) && this.personId == personDetail.personId && this.sequence == personDetail.sequence;
    }

    public int hashCode() {
        Double d = this.balanceAmount;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Guest guest = this.guest;
        int iHashCode2 = (iHashCode + (guest == null ? 0 : guest.hashCode())) * 31;
        Boolean bool = this.loggedInPerson;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Order> list = this.order;
        return ((((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + Long.hashCode(this.personId)) * 31) + Integer.hashCode(this.sequence);
    }

    public String toString() {
        return "PersonDetail(balanceAmount=" + this.balanceAmount + ", guest=" + this.guest + ", loggedInPerson=" + this.loggedInPerson + ", order=" + this.order + ", personId=" + this.personId + ", sequence=" + this.sequence + ")";
    }

    public PersonDetail(Double d, Guest guest, Boolean bool, List<Order> list, long j, int i) {
        this.balanceAmount = d;
        this.guest = guest;
        this.loggedInPerson = bool;
        this.order = list;
        this.personId = j;
        this.sequence = i;
    }

    public /* synthetic */ PersonDetail(Double d, Guest guest, Boolean bool, List list, long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : d, (i2 & 2) != 0 ? null : guest, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? 0L : j, (i2 & 32) != 0 ? 0 : i);
    }

    public final Double getBalanceAmount() {
        return this.balanceAmount;
    }

    public final void setBalanceAmount(Double d) {
        this.balanceAmount = d;
    }

    public final Guest getGuest() {
        return this.guest;
    }

    public final void setGuest(Guest guest) {
        this.guest = guest;
    }

    public final Boolean getLoggedInPerson() {
        return this.loggedInPerson;
    }

    public final void setLoggedInPerson(Boolean bool) {
        this.loggedInPerson = bool;
    }

    public final List<Order> getOrder() {
        return this.order;
    }

    public final void setOrder(List<Order> list) {
        this.order = list;
    }

    public final long getPersonId() {
        return this.personId;
    }

    public final void setPersonId(long j) {
        this.personId = j;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final void setSequence(int i) {
        this.sequence = i;
    }
}
