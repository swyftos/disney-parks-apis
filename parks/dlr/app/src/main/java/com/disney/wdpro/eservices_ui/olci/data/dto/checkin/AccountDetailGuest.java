package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000bHÆ\u0003JV\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\bHÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0005\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00060"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", "", "chargeAccountId", "", "transactionalGuestId", "isPinAvailable", "", "firstName", "", "lastName", "externalReference", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;)V", "getChargeAccountId", "()Ljava/lang/Long;", "setChargeAccountId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getTransactionalGuestId", "setTransactionalGuestId", "()Ljava/lang/Boolean;", "setPinAvailable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "getLastName", "setLastName", "getExternalReference", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;", "setExternalReference", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class AccountDetailGuest {
    public static final int $stable = 8;

    @Nullable
    private Long chargeAccountId;

    @Nullable
    private ExternalReference externalReference;

    @Nullable
    private String firstName;

    @SerializedName("pinAvailable")
    @Nullable
    private Boolean isPinAvailable;

    @Nullable
    private String lastName;

    @Nullable
    private Long transactionalGuestId;

    public AccountDetailGuest(@Nullable Long l, @Nullable Long l2, @Nullable Boolean bool, @Nullable String str, @Nullable String str2, @Nullable ExternalReference externalReference) {
        this.chargeAccountId = l;
        this.transactionalGuestId = l2;
        this.isPinAvailable = bool;
        this.firstName = str;
        this.lastName = str2;
        this.externalReference = externalReference;
    }

    public static /* synthetic */ AccountDetailGuest copy$default(AccountDetailGuest accountDetailGuest, Long l, Long l2, Boolean bool, String str, String str2, ExternalReference externalReference, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            l = accountDetailGuest.getChargeAccountId();
        }
        if ((i & 2) != 0) {
            l2 = accountDetailGuest.getTransactionalGuestId();
        }
        if ((i & 4) != 0) {
            bool = accountDetailGuest.getIsPinAvailable();
        }
        if ((i & 8) != 0) {
            str = accountDetailGuest.getFirstName();
        }
        if ((i & 16) != 0) {
            str2 = accountDetailGuest.getLastName();
        }
        if ((i & 32) != 0) {
            externalReference = accountDetailGuest.getExternalReference();
        }
        String str3 = str2;
        ExternalReference externalReference2 = externalReference;
        return accountDetailGuest.copy(l, l2, bool, str, str3, externalReference2);
    }

    @Nullable
    public final Long component1() {
        return getChargeAccountId();
    }

    @Nullable
    public final Long component2() {
        return getTransactionalGuestId();
    }

    @Nullable
    public final Boolean component3() {
        return getIsPinAvailable();
    }

    @Nullable
    public final String component4() {
        return getFirstName();
    }

    @Nullable
    public final String component5() {
        return getLastName();
    }

    @Nullable
    public final ExternalReference component6() {
        return getExternalReference();
    }

    @NotNull
    public final AccountDetailGuest copy(@Nullable Long chargeAccountId, @Nullable Long transactionalGuestId, @Nullable Boolean isPinAvailable, @Nullable String firstName, @Nullable String lastName, @Nullable ExternalReference externalReference) {
        return new AccountDetailGuest(chargeAccountId, transactionalGuestId, isPinAvailable, firstName, lastName, externalReference);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountDetailGuest)) {
            return false;
        }
        AccountDetailGuest accountDetailGuest = (AccountDetailGuest) other;
        return Intrinsics.areEqual(getChargeAccountId(), accountDetailGuest.getChargeAccountId()) && Intrinsics.areEqual(getTransactionalGuestId(), accountDetailGuest.getTransactionalGuestId()) && Intrinsics.areEqual(getIsPinAvailable(), accountDetailGuest.getIsPinAvailable()) && Intrinsics.areEqual(getFirstName(), accountDetailGuest.getFirstName()) && Intrinsics.areEqual(getLastName(), accountDetailGuest.getLastName()) && Intrinsics.areEqual(getExternalReference(), accountDetailGuest.getExternalReference());
    }

    @Nullable
    public Long getChargeAccountId() {
        return this.chargeAccountId;
    }

    @Nullable
    public ExternalReference getExternalReference() {
        return this.externalReference;
    }

    @Nullable
    public String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public String getLastName() {
        return this.lastName;
    }

    @Nullable
    public Long getTransactionalGuestId() {
        return this.transactionalGuestId;
    }

    public int hashCode() {
        return ((((((((((getChargeAccountId() == null ? 0 : getChargeAccountId().hashCode()) * 31) + (getTransactionalGuestId() == null ? 0 : getTransactionalGuestId().hashCode())) * 31) + (getIsPinAvailable() == null ? 0 : getIsPinAvailable().hashCode())) * 31) + (getFirstName() == null ? 0 : getFirstName().hashCode())) * 31) + (getLastName() == null ? 0 : getLastName().hashCode())) * 31) + (getExternalReference() != null ? getExternalReference().hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: isPinAvailable, reason: from getter */
    public Boolean getIsPinAvailable() {
        return this.isPinAvailable;
    }

    public void setChargeAccountId(@Nullable Long l) {
        this.chargeAccountId = l;
    }

    public void setExternalReference(@Nullable ExternalReference externalReference) {
        this.externalReference = externalReference;
    }

    public void setFirstName(@Nullable String str) {
        this.firstName = str;
    }

    public void setLastName(@Nullable String str) {
        this.lastName = str;
    }

    public void setPinAvailable(@Nullable Boolean bool) {
        this.isPinAvailable = bool;
    }

    public void setTransactionalGuestId(@Nullable Long l) {
        this.transactionalGuestId = l;
    }

    @NotNull
    public String toString() {
        return "AccountDetailGuest(chargeAccountId=" + getChargeAccountId() + ", transactionalGuestId=" + getTransactionalGuestId() + ", isPinAvailable=" + getIsPinAvailable() + ", firstName=" + getFirstName() + ", lastName=" + getLastName() + ", externalReference=" + getExternalReference() + ")";
    }
}
