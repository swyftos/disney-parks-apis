package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OppMooTotalWithPayments;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", ServicesConstants.PRODUCT_PAYMENT_TYPE, "", "taxAmountInCents", "", "totalAmountInCents", "paymentCard", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/PaymentCard;", "paymentCardDetails", "", "<init>", "(Ljava/lang/String;IILcom/disney/wdpro/opp/dine/data/services/order/moo/model/PaymentCard;Ljava/util/List;)V", "getPaymentType", "()Ljava/lang/String;", "getTaxAmountInCents", "()I", "getTotalAmountInCents", "getPaymentCard", "()Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/PaymentCard;", "getPaymentCardDetails", "()Ljava/util/List;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppMooTotalWithPayments implements OppSerializable {
    public static final int $stable = 8;

    @NotNull
    private final PaymentCard paymentCard;

    @NotNull
    private final List<PaymentCard> paymentCardDetails;

    @NotNull
    private final String paymentType;
    private final int taxAmountInCents;
    private final int totalAmountInCents;

    @JvmOverloads
    public OppMooTotalWithPayments(@NotNull String str, int i, int i2, @NotNull PaymentCard paymentCard, @NotNull List<PaymentCard> list) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.PRODUCT_PAYMENT_TYPE);
        Intrinsics.checkNotNullParameter(paymentCard, "paymentCard");
        Intrinsics.checkNotNullParameter(list, "paymentCardDetails");
        this.paymentType = str;
        this.taxAmountInCents = i;
        this.totalAmountInCents = i2;
        this.paymentCard = paymentCard;
        this.paymentCardDetails = list;
    }

    @NotNull
    public final PaymentCard getPaymentCard() {
        return this.paymentCard;
    }

    @NotNull
    public final List<PaymentCard> getPaymentCardDetails() {
        return this.paymentCardDetails;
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
