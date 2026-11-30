package com.disney.wdpro.opp.dine.mvvm.router.data.api.entity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/TotalsWithPayment;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "paymentType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "taxAmountInCents", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "totalAmountInCents", "paymentCard", "Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/PaymentCard;", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/PaymentCard;)V", "getPaymentType", "()Ljava/lang/String;", "getTaxAmountInCents", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTotalAmountInCents", "getPaymentCard", "()Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/PaymentCard;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/PaymentCard;)Lcom/disney/wdpro/opp/dine/mvvm/router/data/api/entity/TotalsWithPayment;", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TotalsWithPayment implements OppSerializable {
    public static final int $stable = 0;

    @Nullable
    private final PaymentCard paymentCard;

    @Nullable
    private final String paymentType;

    @Nullable
    private final Long taxAmountInCents;

    @Nullable
    private final Long totalAmountInCents;

    public TotalsWithPayment(@Nullable String str, @Nullable Long l, @Nullable Long l2, @Nullable PaymentCard paymentCard) {
        this.paymentType = str;
        this.taxAmountInCents = l;
        this.totalAmountInCents = l2;
        this.paymentCard = paymentCard;
    }

    public static /* synthetic */ TotalsWithPayment copy$default(TotalsWithPayment totalsWithPayment, String str, Long l, Long l2, PaymentCard paymentCard, int i, Object obj) {
        if ((i & 1) != 0) {
            str = totalsWithPayment.paymentType;
        }
        if ((i & 2) != 0) {
            l = totalsWithPayment.taxAmountInCents;
        }
        if ((i & 4) != 0) {
            l2 = totalsWithPayment.totalAmountInCents;
        }
        if ((i & 8) != 0) {
            paymentCard = totalsWithPayment.paymentCard;
        }
        return totalsWithPayment.copy(str, l, l2, paymentCard);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getTaxAmountInCents() {
        return this.taxAmountInCents;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getTotalAmountInCents() {
        return this.totalAmountInCents;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PaymentCard getPaymentCard() {
        return this.paymentCard;
    }

    @NotNull
    public final TotalsWithPayment copy(@Nullable String paymentType, @Nullable Long taxAmountInCents, @Nullable Long totalAmountInCents, @Nullable PaymentCard paymentCard) {
        return new TotalsWithPayment(paymentType, taxAmountInCents, totalAmountInCents, paymentCard);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotalsWithPayment)) {
            return false;
        }
        TotalsWithPayment totalsWithPayment = (TotalsWithPayment) other;
        return Intrinsics.areEqual(this.paymentType, totalsWithPayment.paymentType) && Intrinsics.areEqual(this.taxAmountInCents, totalsWithPayment.taxAmountInCents) && Intrinsics.areEqual(this.totalAmountInCents, totalsWithPayment.totalAmountInCents) && Intrinsics.areEqual(this.paymentCard, totalsWithPayment.paymentCard);
    }

    @Nullable
    public final PaymentCard getPaymentCard() {
        return this.paymentCard;
    }

    @Nullable
    public final String getPaymentType() {
        return this.paymentType;
    }

    @Nullable
    public final Long getTaxAmountInCents() {
        return this.taxAmountInCents;
    }

    @Nullable
    public final Long getTotalAmountInCents() {
        return this.totalAmountInCents;
    }

    public int hashCode() {
        String str = this.paymentType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.taxAmountInCents;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.totalAmountInCents;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        PaymentCard paymentCard = this.paymentCard;
        return iHashCode3 + (paymentCard != null ? paymentCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TotalsWithPayment(paymentType=" + this.paymentType + ", taxAmountInCents=" + this.taxAmountInCents + ", totalAmountInCents=" + this.totalAmountInCents + ", paymentCard=" + this.paymentCard + ")";
    }
}
