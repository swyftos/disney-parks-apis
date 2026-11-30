package com.disney.wdpro.payment_ui_lib.di;

import com.disney.wdpro.payment_ui_lib.activity.BasePaymentActivity;
import com.disney.wdpro.payment_ui_lib.views.PaymentMethodToggleButton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface PaymentComponent {
    void inject(BasePaymentActivity basePaymentActivity);

    void inject(PaymentMethodToggleButton paymentMethodToggleButton);
}
