package com.disney.wdpro.payment_ui_lib;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.base_payment_lib.PaymentType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface PaymentNavigationEntryProvider {
    IntentNavigationEntry getPaymentNavigationEntry(String str, PaymentType paymentType);
}
