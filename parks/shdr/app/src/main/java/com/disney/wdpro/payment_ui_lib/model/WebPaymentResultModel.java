package com.disney.wdpro.payment_ui_lib.model;

import com.disney.wdpro.base_payment_lib.PaymentResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/payment_ui_lib/model/WebPaymentResultModel;", "Lcom/disney/wdpro/payment_ui_lib/model/BasePaymentResultModel;", "<init>", "()V", "paymentResult", "Lcom/disney/wdpro/base_payment_lib/PaymentResult;", "isStatusSuccessful", "setPaymentResult", "", "Companion", "payment-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebPaymentResultModel extends BasePaymentResultModel {
    private static final long serialVersionUID = 1;
    private PaymentResult paymentResult = PaymentResult.FAIL;

    @Override // com.disney.wdpro.payment_ui_lib.model.BasePaymentResultModel
    /* JADX INFO: renamed from: isStatusSuccessful, reason: from getter */
    public PaymentResult getPaymentResult() {
        return this.paymentResult;
    }

    public final void setPaymentResult(PaymentResult paymentResult) {
        Intrinsics.checkNotNullParameter(paymentResult, "paymentResult");
        this.paymentResult = paymentResult;
    }
}
