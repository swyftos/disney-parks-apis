package com.disney.wdpro.eservices_ui.olci.data.dto.post;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Card;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J[\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016¨\u0006-"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SettlementMethods;", "", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "isUsedForIncidentals", "", "externalReferenceSource", "", "externalReferenceValue", "folioId", "lastName", "stratusTerminalNumber", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCard", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "setCard", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;)V", "()Z", "setUsedForIncidentals", "(Z)V", "getExternalReferenceSource", "()Ljava/lang/String;", "setExternalReferenceSource", "(Ljava/lang/String;)V", "getExternalReferenceValue", "setExternalReferenceValue", "getFolioId", "setFolioId", "getLastName", "setLastName", "getStratusTerminalNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SettlementMethods {
    public static final int $stable = 8;

    @Nullable
    private Card card;

    @Nullable
    private String externalReferenceSource;

    @Nullable
    private String externalReferenceValue;

    @Nullable
    private String folioId;

    @SerializedName("useForIncidentals")
    private boolean isUsedForIncidentals;

    @Nullable
    private String lastName;

    @Nullable
    private final String stratusTerminalNumber;

    public SettlementMethods() {
        this(null, false, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ SettlementMethods copy$default(SettlementMethods settlementMethods, Card card, boolean z, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            card = settlementMethods.card;
        }
        if ((i & 2) != 0) {
            z = settlementMethods.isUsedForIncidentals;
        }
        if ((i & 4) != 0) {
            str = settlementMethods.externalReferenceSource;
        }
        if ((i & 8) != 0) {
            str2 = settlementMethods.externalReferenceValue;
        }
        if ((i & 16) != 0) {
            str3 = settlementMethods.folioId;
        }
        if ((i & 32) != 0) {
            str4 = settlementMethods.lastName;
        }
        if ((i & 64) != 0) {
            str5 = settlementMethods.stratusTerminalNumber;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        String str9 = str;
        return settlementMethods.copy(card, z, str9, str2, str8, str6, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Card getCard() {
        return this.card;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsUsedForIncidentals() {
        return this.isUsedForIncidentals;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExternalReferenceSource() {
        return this.externalReferenceSource;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExternalReferenceValue() {
        return this.externalReferenceValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFolioId() {
        return this.folioId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStratusTerminalNumber() {
        return this.stratusTerminalNumber;
    }

    @NotNull
    public final SettlementMethods copy(@Nullable Card card, boolean isUsedForIncidentals, @Nullable String externalReferenceSource, @Nullable String externalReferenceValue, @Nullable String folioId, @Nullable String lastName, @Nullable String stratusTerminalNumber) {
        return new SettlementMethods(card, isUsedForIncidentals, externalReferenceSource, externalReferenceValue, folioId, lastName, stratusTerminalNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettlementMethods)) {
            return false;
        }
        SettlementMethods settlementMethods = (SettlementMethods) other;
        return Intrinsics.areEqual(this.card, settlementMethods.card) && this.isUsedForIncidentals == settlementMethods.isUsedForIncidentals && Intrinsics.areEqual(this.externalReferenceSource, settlementMethods.externalReferenceSource) && Intrinsics.areEqual(this.externalReferenceValue, settlementMethods.externalReferenceValue) && Intrinsics.areEqual(this.folioId, settlementMethods.folioId) && Intrinsics.areEqual(this.lastName, settlementMethods.lastName) && Intrinsics.areEqual(this.stratusTerminalNumber, settlementMethods.stratusTerminalNumber);
    }

    @Nullable
    public final Card getCard() {
        return this.card;
    }

    @Nullable
    public final String getExternalReferenceSource() {
        return this.externalReferenceSource;
    }

    @Nullable
    public final String getExternalReferenceValue() {
        return this.externalReferenceValue;
    }

    @Nullable
    public final String getFolioId() {
        return this.folioId;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getStratusTerminalNumber() {
        return this.stratusTerminalNumber;
    }

    public int hashCode() {
        Card card = this.card;
        int iHashCode = (((card == null ? 0 : card.hashCode()) * 31) + Boolean.hashCode(this.isUsedForIncidentals)) * 31;
        String str = this.externalReferenceSource;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.externalReferenceValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.folioId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.stratusTerminalNumber;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final boolean isUsedForIncidentals() {
        return this.isUsedForIncidentals;
    }

    public final void setCard(@Nullable Card card) {
        this.card = card;
    }

    public final void setExternalReferenceSource(@Nullable String str) {
        this.externalReferenceSource = str;
    }

    public final void setExternalReferenceValue(@Nullable String str) {
        this.externalReferenceValue = str;
    }

    public final void setFolioId(@Nullable String str) {
        this.folioId = str;
    }

    public final void setLastName(@Nullable String str) {
        this.lastName = str;
    }

    public final void setUsedForIncidentals(boolean z) {
        this.isUsedForIncidentals = z;
    }

    @NotNull
    public String toString() {
        return "SettlementMethods(card=" + this.card + ", isUsedForIncidentals=" + this.isUsedForIncidentals + ", externalReferenceSource=" + this.externalReferenceSource + ", externalReferenceValue=" + this.externalReferenceValue + ", folioId=" + this.folioId + ", lastName=" + this.lastName + ", stratusTerminalNumber=" + this.stratusTerminalNumber + ")";
    }

    public SettlementMethods(@Nullable Card card, boolean z, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.card = card;
        this.isUsedForIncidentals = z;
        this.externalReferenceSource = str;
        this.externalReferenceValue = str2;
        this.folioId = str3;
        this.lastName = str4;
        this.stratusTerminalNumber = str5;
    }

    public /* synthetic */ SettlementMethods(Card card, boolean z, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : card, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5);
    }
}
