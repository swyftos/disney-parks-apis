package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TotalWithPayments;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", ServicesConstants.PRODUCT_PAYMENT_TYPE, "", "taxAmountInCents", "", "totalAmountInCents", "paymentCard", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/PaymentCard;", "<init>", "(Ljava/lang/String;IILcom/disney/wdpro/opp/dine/data/services/order/moo/model/PaymentCard;)V", "getPaymentType", "()Ljava/lang/String;", "getTaxAmountInCents", "()I", "getTotalAmountInCents", "getPaymentCard", "()Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/PaymentCard;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TotalWithPayments implements OppSerializable {
    public static final int $stable = 0;

    @Nullable
    private final PaymentCard paymentCard;

    @NotNull
    private final String paymentType;
    private final int taxAmountInCents;
    private final int totalAmountInCents;

    @JvmOverloads
    public TotalWithPayments(@NotNull String str, int i, int i2, @Nullable PaymentCard paymentCard) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.PRODUCT_PAYMENT_TYPE);
        this.paymentType = str;
        this.taxAmountInCents = i;
        this.totalAmountInCents = i2;
        this.paymentCard = paymentCard;
    }

    @Nullable
    public final PaymentCard getPaymentCard() {
        return this.paymentCard;
    }

    @NotNull
    public final String getPaymentType() {
        return this.paymentType;
    }

    public final int getTaxAmountInCents() {
        return this.taxAmountInCents;
    }

    public final int getTotalAmountInCents() {
        return this.totalAmountInCents;
    }
}
