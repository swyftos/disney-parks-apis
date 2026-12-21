package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Folio.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010'\u001a\u00020\fHÆ\u0003J`\u0010(\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R&\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001e\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "", "personDetails", "", "Lcom/go/disney/disneycruise/onboard/model/folio/PersonDetail;", "paymentList", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioPayment;", "totalBalance", "", "totalCharges", "totalPayments", AnalyticsConstants.EVENT_ID, "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;J)V", "getPersonDetails", "()Ljava/util/List;", "setPersonDetails", "(Ljava/util/List;)V", "getPaymentList", "setPaymentList", "getTotalBalance", "()Ljava/lang/Double;", "setTotalBalance", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getTotalCharges", "setTotalCharges", "getTotalPayments", "setTotalPayments", "getId", "()J", "setId", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;J)Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Folio {
    private long id;
    private List<FolioPayment> paymentList;
    private List<PersonDetail> personDetails;
    private Double totalBalance;
    private Double totalCharges;
    private Double totalPayments;

    public Folio() {
        this(null, null, null, null, null, 0L, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Folio copy$default(Folio folio, List list, List list2, Double d, Double d2, Double d3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            list = folio.personDetails;
        }
        if ((i & 2) != 0) {
            list2 = folio.paymentList;
        }
        if ((i & 4) != 0) {
            d = folio.totalBalance;
        }
        if ((i & 8) != 0) {
            d2 = folio.totalCharges;
        }
        if ((i & 16) != 0) {
            d3 = folio.totalPayments;
        }
        if ((i & 32) != 0) {
            j = folio.id;
        }
        long j2 = j;
        Double d4 = d3;
        Double d5 = d;
        return folio.copy(list, list2, d5, d2, d4, j2);
    }

    public final List<PersonDetail> component1() {
        return this.personDetails;
    }

    public final List<FolioPayment> component2() {
        return this.paymentList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getTotalBalance() {
        return this.totalBalance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getTotalCharges() {
        return this.totalCharges;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getTotalPayments() {
        return this.totalPayments;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final Folio copy(List<PersonDetail> personDetails, List<FolioPayment> paymentList, Double totalBalance, Double totalCharges, Double totalPayments, long id) {
        return new Folio(personDetails, paymentList, totalBalance, totalCharges, totalPayments, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Folio)) {
            return false;
        }
        Folio folio = (Folio) other;
        return Intrinsics.areEqual(this.personDetails, folio.personDetails) && Intrinsics.areEqual(this.paymentList, folio.paymentList) && Intrinsics.areEqual(this.totalBalance, folio.totalBalance) && Intrinsics.areEqual(this.totalCharges, folio.totalCharges) && Intrinsics.areEqual(this.totalPayments, folio.totalPayments) && this.id == folio.id;
    }

    public int hashCode() {
        List<PersonDetail> list = this.personDetails;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<FolioPayment> list2 = this.paymentList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Double d = this.totalBalance;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.totalCharges;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.totalPayments;
        return ((iHashCode4 + (d3 != null ? d3.hashCode() : 0)) * 31) + Long.hashCode(this.id);
    }

    public String toString() {
        return "Folio(personDetails=" + this.personDetails + ", paymentList=" + this.paymentList + ", totalBalance=" + this.totalBalance + ", totalCharges=" + this.totalCharges + ", totalPayments=" + this.totalPayments + ", id=" + this.id + ")";
    }

    public Folio(List<PersonDetail> list, List<FolioPayment> list2, Double d, Double d2, Double d3, long j) {
        this.personDetails = list;
        this.paymentList = list2;
        this.totalBalance = d;
        this.totalCharges = d2;
        this.totalPayments = d3;
        this.id = j;
    }

    public /* synthetic */ Folio(List list, List list2, Double d, Double d2, Double d3, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : d, (i & 8) != 0 ? null : d2, (i & 16) != 0 ? null : d3, (i & 32) != 0 ? 0L : j);
    }

    public final List<PersonDetail> getPersonDetails() {
        return this.personDetails;
    }

    public final void setPersonDetails(List<PersonDetail> list) {
        this.personDetails = list;
    }

    public final List<FolioPayment> getPaymentList() {
        return this.paymentList;
    }

    public final void setPaymentList(List<FolioPayment> list) {
        this.paymentList = list;
    }

    public final Double getTotalBalance() {
        return this.totalBalance;
    }

    public final void setTotalBalance(Double d) {
        this.totalBalance = d;
    }

    public final Double getTotalCharges() {
        return this.totalCharges;
    }

    public final void setTotalCharges(Double d) {
        this.totalCharges = d;
    }

    public final Double getTotalPayments() {
        return this.totalPayments;
    }

    public final void setTotalPayments(Double d) {
        this.totalPayments = d;
    }

    public final long getId() {
        return this.id;
    }

    public final void setId(long j) {
        this.id = j;
    }
}
