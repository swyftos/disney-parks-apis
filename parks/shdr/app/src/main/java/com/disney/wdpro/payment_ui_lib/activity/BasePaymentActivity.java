package com.disney.wdpro.payment_ui_lib.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.payment_ui_lib.PaymentActionCallback;
import com.disney.wdpro.payment_ui_lib.PaymentConfiguration;
import com.disney.wdpro.payment_ui_lib.di.PaymentComponentProvider;
import com.disney.wdpro.payment_ui_lib.model.BasePaymentResultModel;
import com.google.common.base.Preconditions;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class BasePaymentActivity extends Activity implements PaymentActionCallback {
    protected AnalyticsHelper analyticsHelper;

    @Inject
    PaymentConfiguration configuration;
    protected String orderInfo;

    protected void launchPayment() {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        Preconditions.checkNotNull(intent, "Intent == null");
        String stringExtra = intent.getStringExtra("info_extra");
        this.orderInfo = stringExtra;
        Preconditions.checkNotNull(stringExtra, "OrderInfo param bean cannot be null");
        ((PaymentComponentProvider) getApplication()).getPaymentComponent().inject(this);
        this.analyticsHelper = ((CommonsComponentProvider) getApplication()).getCommonsComponent().getAnalyticsHelper();
    }

    @Override // com.disney.wdpro.payment_ui_lib.PaymentActionCallback
    public void onPayResult(BasePaymentResultModel basePaymentResultModel) {
        if (DLog.isDebugEnabled()) {
            Toast.makeText(this, basePaymentResultModel.toString(), 1).show();
        }
        Intent intent = new Intent();
        intent.putExtra("result_extra", basePaymentResultModel.getPaymentResult());
        setResult(-1, intent);
        finish();
    }
}
