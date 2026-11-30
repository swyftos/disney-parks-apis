package com.disney.wdpro.payment_ui_lib.model;

import com.disney.wdpro.base_payment_lib.PaymentResult;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class WeChatPayResultModel extends BasePaymentResultModel {
    public static final int WECHAT_PAY_RESULT_SUCCESS = 0;
    private static final long serialVersionUID = 1;
    private int paymentResult = 0;

    @Override // com.disney.wdpro.payment_ui_lib.model.BasePaymentResultModel
    public PaymentResult isStatusSuccessful() {
        return getResult(this.paymentResult == 0);
    }

    public void setPaymentResult(int i) {
        this.paymentResult = i;
    }
}
