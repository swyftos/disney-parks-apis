package com.disney.wdpro.payment_ui_lib.activity;

import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.base_payment_lib.PaymentResult;
import com.disney.wdpro.payment_ui_lib.manager.MobilePayManager;
import com.disney.wdpro.payment_ui_lib.model.CupQuickpassResultModel;
import com.fort.andjni.JniLib0;
import com.mobile.auth.gatewayauth.Constant;
import com.unionpay.UPPayAssistEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014J\"\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/payment_ui_lib/activity/CupQuickPassActivity;", "Lcom/disney/wdpro/payment_ui_lib/activity/BasePaymentActivity;", "<init>", "()V", PaymentConstants.IS_MOBILE_PAY_EXTRA, "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "launchPayment", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "Companion", "payment-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CupQuickPassActivity extends BasePaymentActivity {
    private static final String MODE = "00";
    public static final String PAY_RESULT = "pay_result";
    public static final String PAY_RESULT_SUCCESS = "success";
    private boolean isMobilePay;

    @Override // com.disney.wdpro.payment_ui_lib.activity.BasePaymentActivity
    protected void launchPayment() {
        if (this.isMobilePay) {
            UPPayAssistEx.startSEPay(this, null, null, this.orderInfo, MODE, MobilePayManager.INSTANCE.getMobilePaySeType());
        } else {
            UPPayAssistEx.startPay(this, null, null, this.orderInfo, MODE);
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        CupQuickpassResultModel cupQuickpassResultModel = new CupQuickpassResultModel();
        cupQuickpassResultModel.setPaymentResult(PaymentResult.FAIL);
        String string = null;
        Boolean boolValueOf = data != null ? Boolean.valueOf(data.hasExtra(PAY_RESULT)) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            if (data != null && (extras = data.getExtras()) != null) {
                string = extras.getString(PAY_RESULT);
            }
            if (StringsKt.equals(string, "success", true)) {
                cupQuickpassResultModel.setPaymentResult(PaymentResult.SUCCESS);
            }
        }
        onPayResult(cupQuickpassResultModel);
    }

    @Override // com.disney.wdpro.payment_ui_lib.activity.BasePaymentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(CupQuickPassActivity.class, this, savedInstanceState, 48);
    }
}
