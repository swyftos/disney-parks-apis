package com.disney.wdpro.dine.mvvm.booking.confirm.review;

import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.payment.PaymentReference;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/SavedPaymentModel;", "", "paymentReference", "Lcom/disney/wdpro/service/model/payment/PaymentReference;", "card", "Lcom/disney/wdpro/service/model/Card;", "<init>", "(Lcom/disney/wdpro/service/model/payment/PaymentReference;Lcom/disney/wdpro/service/model/Card;)V", "getPaymentReference", "()Lcom/disney/wdpro/service/model/payment/PaymentReference;", "getCard", "()Lcom/disney/wdpro/service/model/Card;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SavedPaymentModel {

    @Nullable
    private final Card card;

    @Nullable
    private final PaymentReference paymentReference;

    public SavedPaymentModel(@Nullable PaymentReference paymentReference, @Nullable Card card) {
        this.paymentReference = paymentReference;
        this.card = card;
    }

    @Nullable
    public final Card getCard() {
        return this.card;
    }

    @Nullable
    public final PaymentReference getPaymentReference() {
        return this.paymentReference;
    }
}
