package com.disney.wdpro.eservices_ui.olci.data.dto.post;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ExternalReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003JJ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014¨\u0006*"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ChargeAccountDetailGuest;", "", "chargeAccountId", "", "firstName", "", "lastName", "externalReference", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;", "pinNumber", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;Ljava/lang/String;)V", "getChargeAccountId", "()Ljava/lang/Long;", "setChargeAccountId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "getLastName", "setLastName", "getExternalReference", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;", "setExternalReference", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;)V", "getPinNumber", "setPinNumber", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ChargeAccountDetailGuest;", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ChargeAccountDetailGuest {
    public static final int $stable = 8;

    @Nullable
    private Long chargeAccountId;

    @Nullable
    private ExternalReference externalReference;

    @Nullable
    private String firstName;

    @Nullable
    private String lastName;

    @Nullable
    private String pinNumber;

    public ChargeAccountDetailGuest() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ChargeAccountDetailGuest copy$default(ChargeAccountDetailGuest chargeAccountDetailGuest, Long l, String str, String str2, ExternalReference externalReference, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            l = chargeAccountDetailGuest.chargeAccountId;
        }
        if ((i & 2) != 0) {
            str = chargeAccountDetailGuest.firstName;
        }
        if ((i & 4) != 0) {
            str2 = chargeAccountDetailGuest.lastName;
        }
        if ((i & 8) != 0) {
            externalReference = chargeAccountDetailGuest.externalReference;
        }
        if ((i & 16) != 0) {
            str3 = chargeAccountDetailGuest.pinNumber;
        }
        String str4 = str3;
        String str5 = str2;
        return chargeAccountDetailGuest.copy(l, str, str5, externalReference, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getChargeAccountId() {
        return this.chargeAccountId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ExternalReference getExternalReference() {
        return this.externalReference;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPinNumber() {
        return this.pinNumber;
    }

    @NotNull
    public final ChargeAccountDetailGuest copy(@Nullable Long chargeAccountId, @Nullable String firstName, @Nullable String lastName, @Nullable ExternalReference externalReference, @Nullable String pinNumber) {
        return new ChargeAccountDetailGuest(chargeAccountId, firstName, lastName, externalReference, pinNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChargeAccountDetailGuest)) {
            return false;
        }
        ChargeAccountDetailGuest chargeAccountDetailGuest = (ChargeAccountDetailGuest) other;
        return Intrinsics.areEqual(this.chargeAccountId, chargeAccountDetailGuest.chargeAccountId) && Intrinsics.areEqual(this.firstName, chargeAccountDetailGuest.firstName) && Intrinsics.areEqual(this.lastName, chargeAccountDetailGuest.lastName) && Intrinsics.areEqual(this.externalReference, chargeAccountDetailGuest.externalReference) && Intrinsics.areEqual(this.pinNumber, chargeAccountDetailGuest.pinNumber);
    }

    @Nullable
    public final Long getChargeAccountId() {
        return this.chargeAccountId;
    }

    @Nullable
    public final ExternalReference getExternalReference() {
        return this.externalReference;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getPinNumber() {
        return this.pinNumber;
    }

    public int hashCode() {
        Long l = this.chargeAccountId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.firstName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ExternalReference externalReference = this.externalReference;
        int iHashCode4 = (iHashCode3 + (externalReference == null ? 0 : externalReference.hashCode())) * 31;
        String str3 = this.pinNumber;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setChargeAccountId(@Nullable Long l) {
        this.chargeAccountId = l;
    }

    public final void setExternalReference(@Nullable ExternalReference externalReference) {
        this.externalReference = externalReference;
    }

    public final void setFirstName(@Nullable String str) {
        this.firstName = str;
    }

    public final void setLastName(@Nullable String str) {
        this.lastName = str;
    }

    public final void setPinNumber(@Nullable String str) {
        this.pinNumber = str;
    }

    @NotNull
    public String toString() {
        return "ChargeAccountDetailGuest(chargeAccountId=" + this.chargeAccountId + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", externalReference=" + this.externalReference + ", pinNumber=" + this.pinNumber + ")";
    }

    public ChargeAccountDetailGuest(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable ExternalReference externalReference, @Nullable String str3) {
        this.chargeAccountId = l;
        this.firstName = str;
        this.lastName = str2;
        this.externalReference = externalReference;
        this.pinNumber = str3;
    }

    public /* synthetic */ ChargeAccountDetailGuest(Long l, String str, String str2, ExternalReference externalReference, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : externalReference, (i & 16) != 0 ? null : str3);
    }
}
