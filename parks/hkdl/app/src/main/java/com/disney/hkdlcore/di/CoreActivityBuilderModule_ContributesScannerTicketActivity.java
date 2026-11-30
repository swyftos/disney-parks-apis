package com.disney.hkdlcore.di;

import cl0.b;
import com.disney.hkdlcore.views.scanner.ScannerTicketActivity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CoreActivityBuilderModule_ContributesScannerTicketActivity {

    public interface ScannerTicketActivitySubcomponent extends b<ScannerTicketActivity> {

        public interface Factory extends b.a<ScannerTicketActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CoreActivityBuilderModule_ContributesScannerTicketActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ScannerTicketActivitySubcomponent.Factory factory);
}
