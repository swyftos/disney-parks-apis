package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0002\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethods;", "", "isIncidentalUse", "", "folioId", "", "partyId", "settlementMethodId", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;)V", "()Ljava/lang/Boolean;", "setIncidentalUse", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getFolioId", "()Ljava/lang/Long;", "setFolioId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getPartyId", "setPartyId", "getSettlementMethodId", "setSettlementMethodId", "getCard", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "setCard", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethods;", "equals", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SettlementMethods {
    public static final int $stable = 8;

    @Nullable
    private Card card;

    @Nullable
    private Long folioId;

    @SerializedName("incidentalUse")
    @Nullable
    private Boolean isIncidentalUse;

    @Nullable
    private Long partyId;

    @Nullable
    private Long settlementMethodId;

    public SettlementMethods() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ SettlementMethods copy$default(SettlementMethods settlementMethods, Boolean bool, Long l, Long l2, Long l3, Card card, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            bool = settlementMethods.getIsIncidentalUse();
        }
        if ((i & 2) != 0) {
            l = settlementMethods.getFolioId();
        }
        if ((i & 4) != 0) {
            l2 = settlementMethods.getPartyId();
        }
        if ((i & 8) != 0) {
            l3 = settlementMethods.getSettlementMethodId();
        }
        if ((i & 16) != 0) {
            card = settlementMethods.getCard();
        }
        Card card2 = card;
        Long l4 = l2;
        return settlementMethods.copy(bool, l, l4, l3, card2);
    }

    @Nullable
    public final Boolean component1() {
        return getIsIncidentalUse();
    }

    @Nullable
    public final Long component2() {
        return getFolioId();
    }

    @Nullable
    public final Long component3() {
        return getPartyId();
    }

    @Nullable
    public final Long component4() {
        return getSettlementMethodId();
    }

    @Nullable
    public final Card component5() {
        return getCard();
    }

    @NotNull
    public final SettlementMethods copy(@Nullable Boolean isIncidentalUse, @Nullable Long folioId, @Nullable Long partyId, @Nullable Long settlementMethodId, @Nullable Card card) {
        return new SettlementMethods(isIncidentalUse, folioId, partyId, settlementMethodId, card);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettlementMethods)) {
            return false;
        }
        SettlementMethods settlementMethods = (SettlementMethods) other;
        return Intrinsics.areEqual(getIsIncidentalUse(), settlementMethods.getIsIncidentalUse()) && Intrinsics.areEqual(getFolioId(), settlementMethods.getFolioId()) && Intrinsics.areEqual(getPartyId(), settlementMethods.getPartyId()) && Intrinsics.areEqual(getSettlementMethodId(), settlementMethods.getSettlementMethodId()) && Intrinsics.areEqual(getCard(), settlementMethods.getCard());
    }

    @Nullable
    public Card getCard() {
        return this.card;
    }

    @Nullable
    public Long getFolioId() {
        return this.folioId;
    }

    @Nullable
    public Long getPartyId() {
        return this.partyId;
    }

    @Nullable
    public Long getSettlementMethodId() {
        return this.settlementMethodId;
    }

    public int hashCode() {
        return ((((((((getIsIncidentalUse() == null ? 0 : getIsIncidentalUse().hashCode()) * 31) + (getFolioId() == null ? 0 : getFolioId().hashCode())) * 31) + (getPartyId() == null ? 0 : getPartyId().hashCode())) * 31) + (getSettlementMethodId() == null ? 0 : getSettlementMethodId().hashCode())) * 31) + (getCard() != null ? getCard().hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: isIncidentalUse, reason: from getter */
    public Boolean getIsIncidentalUse() {
        return this.isIncidentalUse;
    }

    public void setCard(@Nullable Card card) {
        this.card = card;
    }

    public void setFolioId(@Nullable Long l) {
        this.folioId = l;
    }

    public void setIncidentalUse(@Nullable Boolean bool) {
        this.isIncidentalUse = bool;
    }

    public void setPartyId(@Nullable Long l) {
        this.partyId = l;
    }

    public void setSettlementMethodId(@Nullable Long l) {
        this.settlementMethodId = l;
    }

    @NotNull
    public String toString() {
        return "SettlementMethods(isIncidentalUse=" + getIsIncidentalUse() + ", folioId=" + getFolioId() + ", partyId=" + getPartyId() + ", settlementMethodId=" + getSettlementMethodId() + ", card=" + getCard() + ")";
    }

    public SettlementMethods(@Nullable Boolean bool, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable Card card) {
        this.isIncidentalUse = bool;
        this.folioId = l;
        this.partyId = l2;
        this.settlementMethodId = l3;
        this.card = card;
    }

    public /* synthetic */ SettlementMethods(Boolean bool, Long l, Long l2, Long l3, Card card, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : l2, (i & 8) != 0 ? null : l3, (i & 16) != 0 ? null : card);
    }
}
