package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionDetailsResponse;", "", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "lastName", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;Ljava/lang/String;)V", "getCard", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "getLastName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PaymentSessionDetailsResponse {
    public static final int $stable = 8;

    @Nullable
    private final Card card;

    @Nullable
    private final String lastName;

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentSessionDetailsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PaymentSessionDetailsResponse copy$default(PaymentSessionDetailsResponse paymentSessionDetailsResponse, Card card, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            card = paymentSessionDetailsResponse.getCard();
        }
        if ((i & 2) != 0) {
            str = paymentSessionDetailsResponse.getLastName();
        }
        return paymentSessionDetailsResponse.copy(card, str);
    }

    @Nullable
    public final Card component1() {
        return getCard();
    }

    @Nullable
    public final String component2() {
        return getLastName();
    }

    @NotNull
    public final PaymentSessionDetailsResponse copy(@Nullable Card card, @Nullable String lastName) {
        return new PaymentSessionDetailsResponse(card, lastName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSessionDetailsResponse)) {
            return false;
        }
        PaymentSessionDetailsResponse paymentSessionDetailsResponse = (PaymentSessionDetailsResponse) other;
        return Intrinsics.areEqual(getCard(), paymentSessionDetailsResponse.getCard()) && Intrinsics.areEqual(getLastName(), paymentSessionDetailsResponse.getLastName());
    }

    @Nullable
    public Card getCard() {
        return this.card;
    }

    @Nullable
    public String getLastName() {
        return this.lastName;
    }

    public int hashCode() {
        return ((getCard() == null ? 0 : getCard().hashCode()) * 31) + (getLastName() != null ? getLastName().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentSessionDetailsResponse(card=" + getCard() + ", lastName=" + getLastName() + ")";
    }

    public PaymentSessionDetailsResponse(@Nullable Card card, @Nullable String str) {
        this.card = card;
        this.lastName = str;
    }

    public /* synthetic */ PaymentSessionDetailsResponse(Card card, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : card, (i & 2) != 0 ? null : str);
    }
}
