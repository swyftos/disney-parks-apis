package com.disney.wdpro.base_payment_lib.dynamic_payment_methods;

import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface PaymentMethodsManager extends CacheContextModifier<PaymentMethodsManager> {

    public static class PaymentMethodsEvent extends ResponseEvent<ArrayList<PaymentType>> {
    }

    @UIEvent
    PaymentMethodsEvent fetchPaymentMethods();

    @UIEvent
    PaymentMethodsEvent fetchPaymentMethods(boolean z, String str, String str2, String str3, String str4, String str5);
}
