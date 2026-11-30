package com.disney.wdpro.payment_ui_lib.model;

import com.disney.wdpro.base_payment_lib.PaymentResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\b\u0010\b\u001a\u00020\u0005H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/payment_ui_lib/model/CupQuickpassResultModel;", "Lcom/disney/wdpro/payment_ui_lib/model/BasePaymentResultModel;", "<init>", "()V", "paymentResult", "Lcom/disney/wdpro/base_payment_lib/PaymentResult;", "setPaymentResult", "", "isStatusSuccessful", "Companion", "payment-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CupQuickpassResultModel extends BasePaymentResultModel {
    private static final long serialVersionUID = 1;
    private PaymentResult paymentResult;

    @Override // com.disney.wdpro.payment_ui_lib.model.BasePaymentResultModel
    public PaymentResult isStatusSuccessful() {
        PaymentResult paymentResult = this.paymentResult;
        Intrinsics.checkNotNull(paymentResult);
        return paymentResult;
    }

    public final void setPaymentResult(PaymentResult paymentResult) {
        this.paymentResult = paymentResult;
    }
}
