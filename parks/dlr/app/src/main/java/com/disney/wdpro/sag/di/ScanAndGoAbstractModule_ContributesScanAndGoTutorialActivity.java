package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.tutorial.ScanAndGoTutorialActivity;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public abstract class ScanAndGoAbstractModule_ContributesScanAndGoTutorialActivity {

    public interface ScanAndGoTutorialActivitySubcomponent extends dagger.android.b<ScanAndGoTutorialActivity> {

        public interface Factory extends dagger.android.b.a<ScanAndGoTutorialActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ScanAndGoAbstractModule_ContributesScanAndGoTutorialActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ScanAndGoTutorialActivitySubcomponent.Factory factory);
}
