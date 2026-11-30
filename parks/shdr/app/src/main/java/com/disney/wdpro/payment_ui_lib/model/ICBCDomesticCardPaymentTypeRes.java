package com.disney.wdpro.payment_ui_lib.model;

import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.payment_ui_lib.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/payment_ui_lib/model/ICBCDomesticCardPaymentTypeRes;", "Lcom/disney/wdpro/base_payment_lib/PaymentTypeRes;", "<init>", "()V", "getDrawableResourceId", "", "getNameResourceId", "getAnalyticsName", "payment-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ICBCDomesticCardPaymentTypeRes implements PaymentTypeRes {
    @Override // com.disney.wdpro.base_payment_lib.PaymentTypeRes
    public int getAnalyticsName() {
        return R.string.analytics_icbd_domestic_card;
    }

    @Override // com.disney.wdpro.base_payment_lib.PaymentTypeRes
    public int getDrawableResourceId() {
        return R.drawable.unionpay;
    }

    @Override // com.disney.wdpro.base_payment_lib.PaymentTypeRes
    public int getNameResourceId() {
        return R.string.icbc_domestic_card;
    }
}
