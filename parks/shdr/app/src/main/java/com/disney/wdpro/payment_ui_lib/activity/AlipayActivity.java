package com.disney.wdpro.payment_ui_lib.activity;

import android.os.Bundle;
import android.view.ViewTreeObserver;
import com.alipay.sdk.app.PayTask;
import com.disney.wdpro.payment_ui_lib.model.AlipayPaymentResultModel;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AlipayActivity extends BasePaymentActivity {
    private static final String ALIPAY_INFO_EXTRA = "alipay_info_extra";
    private static final String ALIPAY_RESULT_EXTRA = "alipay_result_extra";
    private boolean isPaymentCalled = false;

    /* JADX INFO: renamed from: com.disney.wdpro.payment_ui_lib.activity.AlipayActivity$1, reason: invalid class name */
    class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        AnonymousClass1() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (AlipayActivity.this.isPaymentCalled) {
                return;
            }
            AlipayActivity.this.isPaymentCalled = true;
            AlipayActivity.this.launchPayment();
        }
    }

    @Override // com.disney.wdpro.payment_ui_lib.activity.BasePaymentActivity
    protected void launchPayment() {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.disney.wdpro.payment_ui_lib.activity.AlipayActivity.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                final AlipayPaymentResultModel alipayPaymentResultModel = new AlipayPaymentResultModel(new PayTask(AlipayActivity.this).payV2(AlipayActivity.this.orderInfo, true));
                AlipayActivity.this.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.payment_ui_lib.activity.AlipayActivity.2.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        AlipayActivity.this.onPayResult(alipayPaymentResultModel);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // com.disney.wdpro.payment_ui_lib.activity.BasePaymentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        JniLib0.cV(AlipayActivity.class, this, bundle, 47);
    }
}
