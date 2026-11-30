package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailLoggedInGuest;", "", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;)V", "getCard", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "setCard", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class AccountDetailLoggedInGuest {
    public static final int $stable = 8;

    @Nullable
    private Card card;

    /* JADX WARN: Illegal instructions before constructor call */
    public AccountDetailLoggedInGuest() {
        Card card = null;
        this(card, 1, card);
    }

    public static /* synthetic */ AccountDetailLoggedInGuest copy$default(AccountDetailLoggedInGuest accountDetailLoggedInGuest, Card card, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            card = accountDetailLoggedInGuest.getCard();
        }
        return accountDetailLoggedInGuest.copy(card);
    }

    @Nullable
    public final Card component1() {
        return getCard();
    }

    @NotNull
    public final AccountDetailLoggedInGuest copy(@Nullable Card card) {
        return new AccountDetailLoggedInGuest(card);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccountDetailLoggedInGuest) && Intrinsics.areEqual(getCard(), ((AccountDetailLoggedInGuest) other).getCard());
    }

    @Nullable
    public Card getCard() {
        return this.card;
    }

    public int hashCode() {
        if (getCard() == null) {
            return 0;
        }
        return getCard().hashCode();
    }

    public void setCard(@Nullable Card card) {
        this.card = card;
    }

    @NotNull
    public String toString() {
        return "AccountDetailLoggedInGuest(card=" + getCard() + ")";
    }

    public AccountDetailLoggedInGuest(@Nullable Card card) {
        this.card = card;
    }

    public /* synthetic */ AccountDetailLoggedInGuest(Card card, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : card);
    }
}
