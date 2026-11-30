package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ChargeAccountDetails;", "", "loggedInGuest", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailLoggedInGuest;", ParkReservationModuleDTO.GUESTS_KEY, "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailLoggedInGuest;Ljava/util/List;)V", "getLoggedInGuest", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailLoggedInGuest;", "setLoggedInGuest", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailLoggedInGuest;)V", "getGuests", "()Ljava/util/List;", "setGuests", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ChargeAccountDetails {
    public static final int $stable = 8;

    @Nullable
    private List<? extends AccountDetailGuest> guests;

    @Nullable
    private AccountDetailLoggedInGuest loggedInGuest;

    public ChargeAccountDetails(@Nullable AccountDetailLoggedInGuest accountDetailLoggedInGuest, @Nullable List<? extends AccountDetailGuest> list) {
        this.loggedInGuest = accountDetailLoggedInGuest;
        this.guests = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChargeAccountDetails copy$default(ChargeAccountDetails chargeAccountDetails, AccountDetailLoggedInGuest accountDetailLoggedInGuest, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            accountDetailLoggedInGuest = chargeAccountDetails.getLoggedInGuest();
        }
        if ((i & 2) != 0) {
            list = chargeAccountDetails.getGuests();
        }
        return chargeAccountDetails.copy(accountDetailLoggedInGuest, list);
    }

    @Nullable
    public final AccountDetailLoggedInGuest component1() {
        return getLoggedInGuest();
    }

    @Nullable
    public final List<AccountDetailGuest> component2() {
        return getGuests();
    }

    @NotNull
    public final ChargeAccountDetails copy(@Nullable AccountDetailLoggedInGuest loggedInGuest, @Nullable List<? extends AccountDetailGuest> guests) {
        return new ChargeAccountDetails(loggedInGuest, guests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChargeAccountDetails)) {
            return false;
        }
        ChargeAccountDetails chargeAccountDetails = (ChargeAccountDetails) other;
        return Intrinsics.areEqual(getLoggedInGuest(), chargeAccountDetails.getLoggedInGuest()) && Intrinsics.areEqual(getGuests(), chargeAccountDetails.getGuests());
    }

    @Nullable
    public List<AccountDetailGuest> getGuests() {
        return this.guests;
    }

    @Nullable
    public AccountDetailLoggedInGuest getLoggedInGuest() {
        return this.loggedInGuest;
    }

    public int hashCode() {
        return ((getLoggedInGuest() == null ? 0 : getLoggedInGuest().hashCode()) * 31) + (getGuests() != null ? getGuests().hashCode() : 0);
    }

    public void setGuests(@Nullable List<? extends AccountDetailGuest> list) {
        this.guests = list;
    }

    public void setLoggedInGuest(@Nullable AccountDetailLoggedInGuest accountDetailLoggedInGuest) {
        this.loggedInGuest = accountDetailLoggedInGuest;
    }

    @NotNull
    public String toString() {
        return "ChargeAccountDetails(loggedInGuest=" + getLoggedInGuest() + ", guests=" + getGuests() + ")";
    }
}
