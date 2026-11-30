package com.disney.wdpro.payment_ui_lib.manager;

import android.content.Context;
import android.os.Bundle;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.unionpay.UPQuerySEPayInfoCallback;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MobilePayQuerySEPayInfoCallback implements UPQuerySEPayInfoCallback {
    private Context context;

    public MobilePayQuerySEPayInfoCallback(Context context) {
        this.context = context;
    }

    @Override // com.unionpay.UPQuerySEPayInfoCallback
    public void onError(String str, String str2, String str3, String str4) {
        SharedPreferenceUtility.putString(this.context, PaymentConstants.MOBILE_PAY_SE_TYPE, PaymentConstants.SE_TYPE_UNAVAILABLE);
    }

    @Override // com.unionpay.UPQuerySEPayInfoCallback
    public void onResult(String str, String str2, int i, Bundle bundle) {
        SharedPreferenceUtility.putString(this.context, PaymentConstants.MOBILE_PAY_SE_TYPE, str2);
    }
}
