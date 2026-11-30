package com.disney.wdpro.payment_ui_lib.model;

import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.payment_ui_lib.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CupInstallmentPaymentTypeRes implements PaymentTypeRes {
    @Override // com.disney.wdpro.base_payment_lib.PaymentTypeRes
    public int getAnalyticsName() {
        return R.string.analytics_cup_installment;
    }

    @Override // com.disney.wdpro.base_payment_lib.PaymentTypeRes
    public int getDrawableResourceId() {
        return R.drawable.unionpay;
    }

    @Override // com.disney.wdpro.base_payment_lib.PaymentTypeRes
    public int getNameResourceId() {
        return R.string.cup_installment;
    }
}
