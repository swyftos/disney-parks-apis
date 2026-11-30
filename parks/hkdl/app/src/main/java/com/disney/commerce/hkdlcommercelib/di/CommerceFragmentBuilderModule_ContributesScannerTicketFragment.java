package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesScannerTicketFragment {

    public interface ScannerTicketFragmentSubcomponent extends b<ScannerTicketFragment> {

        public interface Factory extends b.a<ScannerTicketFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesScannerTicketFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ScannerTicketFragmentSubcomponent.Factory factory);
}
