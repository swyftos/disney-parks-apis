package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceActivityBuilderModule_ContributesWebPaymentActivity {

    public interface WebPaymentActivitySubcomponent extends b<WebPaymentActivity> {

        public interface Factory extends b.a<WebPaymentActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceActivityBuilderModule_ContributesWebPaymentActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WebPaymentActivitySubcomponent.Factory factory);
}
