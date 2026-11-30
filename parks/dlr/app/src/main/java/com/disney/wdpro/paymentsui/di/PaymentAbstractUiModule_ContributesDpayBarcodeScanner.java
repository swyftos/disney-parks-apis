package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.activities.DpayBarcodeScanner;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesDpayBarcodeScanner {

    public interface DpayBarcodeScannerSubcomponent extends b<DpayBarcodeScanner> {

        public interface Factory extends b.a<DpayBarcodeScanner> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesDpayBarcodeScanner() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DpayBarcodeScannerSubcomponent.Factory factory);
}
