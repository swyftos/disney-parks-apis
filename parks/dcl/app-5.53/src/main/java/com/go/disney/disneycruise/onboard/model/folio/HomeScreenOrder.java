package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeScreenOrder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b<\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010E\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010-J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u00108J\t\u0010J\u001a\u00020\u0015HÆ\u0003J\u0096\u0001\u0010K\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001¢\u0006\u0002\u0010LJ\u0013\u0010M\u001a\u00020\u000e2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010O\u001a\u00020\u0015HÖ\u0001J\t\u0010P\u001a\u00020\u0005HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001d\"\u0004\b2\u0010\u001fR \u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u0010\n\u0002\u0010;\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006Q"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/HomeScreenOrder;", "", "crewMember", "Lcom/go/disney/disneycruise/onboard/model/folio/CrewMember;", "expireTime", "", "personName", "cabin", "financialInfo", "Lcom/go/disney/disneycruise/onboard/model/folio/FinancialInfo;", "ledgerDetails", "", "Lcom/go/disney/disneycruise/onboard/model/folio/LedgerDetails;", "gratuityEligible", "", "orderId", "purchaseDetails", "Lcom/go/disney/disneycruise/onboard/model/folio/PurchaseDetails;", "personId", "", AnalyticsConstants.EVENT_ID, "", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/CrewMember;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/folio/FinancialInfo;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/folio/PurchaseDetails;Ljava/lang/Long;I)V", "getCrewMember", "()Lcom/go/disney/disneycruise/onboard/model/folio/CrewMember;", "setCrewMember", "(Lcom/go/disney/disneycruise/onboard/model/folio/CrewMember;)V", "getExpireTime", "()Ljava/lang/String;", "setExpireTime", "(Ljava/lang/String;)V", "getPersonName", "setPersonName", "getCabin", "setCabin", "getFinancialInfo", "()Lcom/go/disney/disneycruise/onboard/model/folio/FinancialInfo;", "setFinancialInfo", "(Lcom/go/disney/disneycruise/onboard/model/folio/FinancialInfo;)V", "getLedgerDetails", "()Ljava/util/List;", "setLedgerDetails", "(Ljava/util/List;)V", "getGratuityEligible", "()Ljava/lang/Boolean;", "setGratuityEligible", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOrderId", "setOrderId", "getPurchaseDetails", "()Lcom/go/disney/disneycruise/onboard/model/folio/PurchaseDetails;", "setPurchaseDetails", "(Lcom/go/disney/disneycruise/onboard/model/folio/PurchaseDetails;)V", "getPersonId", "()Ljava/lang/Long;", "setPersonId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getId", "()I", "setId", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Lcom/go/disney/disneycruise/onboard/model/folio/CrewMember;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/folio/FinancialInfo;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/folio/PurchaseDetails;Ljava/lang/Long;I)Lcom/go/disney/disneycruise/onboard/model/folio/HomeScreenOrder;", "equals", "other", "hashCode", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HomeScreenOrder {
    private String cabin;
    private CrewMember crewMember;
    private String expireTime;
    private FinancialInfo financialInfo;
    private Boolean gratuityEligible;
    private int id;
    private List<LedgerDetails> ledgerDetails;
    private String orderId;
    private Long personId;
    private String personName;
    private PurchaseDetails purchaseDetails;

    public HomeScreenOrder() {
        this(null, null, null, null, null, null, null, null, null, null, 0, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeScreenOrder copy$default(HomeScreenOrder homeScreenOrder, CrewMember crewMember, String str, String str2, String str3, FinancialInfo financialInfo, List list, Boolean bool, String str4, PurchaseDetails purchaseDetails, Long l, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            crewMember = homeScreenOrder.crewMember;
        }
        if ((i2 & 2) != 0) {
            str = homeScreenOrder.expireTime;
        }
        if ((i2 & 4) != 0) {
            str2 = homeScreenOrder.personName;
        }
        if ((i2 & 8) != 0) {
            str3 = homeScreenOrder.cabin;
        }
        if ((i2 & 16) != 0) {
            financialInfo = homeScreenOrder.financialInfo;
        }
        if ((i2 & 32) != 0) {
            list = homeScreenOrder.ledgerDetails;
        }
        if ((i2 & 64) != 0) {
            bool = homeScreenOrder.gratuityEligible;
        }
        if ((i2 & 128) != 0) {
            str4 = homeScreenOrder.orderId;
        }
        if ((i2 & 256) != 0) {
            purchaseDetails = homeScreenOrder.purchaseDetails;
        }
        if ((i2 & 512) != 0) {
            l = homeScreenOrder.personId;
        }
        if ((i2 & 1024) != 0) {
            i = homeScreenOrder.id;
        }
        Long l2 = l;
        int i3 = i;
        String str5 = str4;
        PurchaseDetails purchaseDetails2 = purchaseDetails;
        List list2 = list;
        Boolean bool2 = bool;
        FinancialInfo financialInfo2 = financialInfo;
        String str6 = str2;
        return homeScreenOrder.copy(crewMember, str, str6, str3, financialInfo2, list2, bool2, str5, purchaseDetails2, l2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CrewMember getCrewMember() {
        return this.crewMember;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getPersonId() {
        return this.personId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpireTime() {
        return this.expireTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPersonName() {
        return this.personName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCabin() {
        return this.cabin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FinancialInfo getFinancialInfo() {
        return this.financialInfo;
    }

    public final List<LedgerDetails> component6() {
        return this.ledgerDetails;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getGratuityEligible() {
        return this.gratuityEligible;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PurchaseDetails getPurchaseDetails() {
        return this.purchaseDetails;
    }

    public final HomeScreenOrder copy(CrewMember crewMember, String expireTime, String personName, String cabin, FinancialInfo financialInfo, List<LedgerDetails> ledgerDetails, Boolean gratuityEligible, String orderId, PurchaseDetails purchaseDetails, Long personId, int id) {
        return new HomeScreenOrder(crewMember, expireTime, personName, cabin, financialInfo, ledgerDetails, gratuityEligible, orderId, purchaseDetails, personId, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeScreenOrder)) {
            return false;
        }
        HomeScreenOrder homeScreenOrder = (HomeScreenOrder) other;
        return Intrinsics.areEqual(this.crewMember, homeScreenOrder.crewMember) && Intrinsics.areEqual(this.expireTime, homeScreenOrder.expireTime) && Intrinsics.areEqual(this.personName, homeScreenOrder.personName) && Intrinsics.areEqual(this.cabin, homeScreenOrder.cabin) && Intrinsics.areEqual(this.financialInfo, homeScreenOrder.financialInfo) && Intrinsics.areEqual(this.ledgerDetails, homeScreenOrder.ledgerDetails) && Intrinsics.areEqual(this.gratuityEligible, homeScreenOrder.gratuityEligible) && Intrinsics.areEqual(this.orderId, homeScreenOrder.orderId) && Intrinsics.areEqual(this.purchaseDetails, homeScreenOrder.purchaseDetails) && Intrinsics.areEqual(this.personId, homeScreenOrder.personId) && this.id == homeScreenOrder.id;
    }

    public int hashCode() {
        CrewMember crewMember = this.crewMember;
        int iHashCode = (crewMember == null ? 0 : crewMember.hashCode()) * 31;
        String str = this.expireTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.personName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cabin;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FinancialInfo financialInfo = this.financialInfo;
        int iHashCode5 = (iHashCode4 + (financialInfo == null ? 0 : financialInfo.hashCode())) * 31;
        List<LedgerDetails> list = this.ledgerDetails;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.gratuityEligible;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.orderId;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PurchaseDetails purchaseDetails = this.purchaseDetails;
        int iHashCode9 = (iHashCode8 + (purchaseDetails == null ? 0 : purchaseDetails.hashCode())) * 31;
        Long l = this.personId;
        return ((iHashCode9 + (l != null ? l.hashCode() : 0)) * 31) + Integer.hashCode(this.id);
    }

    public String toString() {
        return "HomeScreenOrder(crewMember=" + this.crewMember + ", expireTime=" + this.expireTime + ", personName=" + this.personName + ", cabin=" + this.cabin + ", financialInfo=" + this.financialInfo + ", ledgerDetails=" + this.ledgerDetails + ", gratuityEligible=" + this.gratuityEligible + ", orderId=" + this.orderId + ", purchaseDetails=" + this.purchaseDetails + ", personId=" + this.personId + ", id=" + this.id + ")";
    }

    public HomeScreenOrder(CrewMember crewMember, String str, String str2, String str3, FinancialInfo financialInfo, List<LedgerDetails> list, Boolean bool, String str4, PurchaseDetails purchaseDetails, Long l, int i) {
        this.crewMember = crewMember;
        this.expireTime = str;
        this.personName = str2;
        this.cabin = str3;
        this.financialInfo = financialInfo;
        this.ledgerDetails = list;
        this.gratuityEligible = bool;
        this.orderId = str4;
        this.purchaseDetails = purchaseDetails;
        this.personId = l;
        this.id = i;
    }

    public /* synthetic */ HomeScreenOrder(CrewMember crewMember, String str, String str2, String str3, FinancialInfo financialInfo, List list, Boolean bool, String str4, PurchaseDetails purchaseDetails, Long l, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : crewMember, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : financialInfo, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? null : bool, (i2 & 128) != 0 ? null : str4, (i2 & 256) != 0 ? null : purchaseDetails, (i2 & 512) != 0 ? null : l, (i2 & 1024) != 0 ? 0 : i);
    }

    public final CrewMember getCrewMember() {
        return this.crewMember;
    }

    public final void setCrewMember(CrewMember crewMember) {
        this.crewMember = crewMember;
    }

    public final String getExpireTime() {
        return this.expireTime;
    }

    public final void setExpireTime(String str) {
        this.expireTime = str;
    }

    public final String getPersonName() {
        return this.personName;
    }

    public final void setPersonName(String str) {
        this.personName = str;
    }

    public final String getCabin() {
        return this.cabin;
    }

    public final void setCabin(String str) {
        this.cabin = str;
    }

    public final FinancialInfo getFinancialInfo() {
        return this.financialInfo;
    }

    public final void setFinancialInfo(FinancialInfo financialInfo) {
        this.financialInfo = financialInfo;
    }

    public final List<LedgerDetails> getLedgerDetails() {
        return this.ledgerDetails;
    }

    public final void setLedgerDetails(List<LedgerDetails> list) {
        this.ledgerDetails = list;
    }

    public final Boolean getGratuityEligible() {
        return this.gratuityEligible;
    }

    public final void setGratuityEligible(Boolean bool) {
        this.gratuityEligible = bool;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final PurchaseDetails getPurchaseDetails() {
        return this.purchaseDetails;
    }

    public final void setPurchaseDetails(PurchaseDetails purchaseDetails) {
        this.purchaseDetails = purchaseDetails;
    }

    public final Long getPersonId() {
        return this.personId;
    }

    public final void setPersonId(Long l) {
        this.personId = l;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }
}
