package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.base.ScanAndGoBaseFragment;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public abstract class ScanAndGoAbstractModule_ContributesScanAndGoBaseFragment {

    public interface ScanAndGoBaseFragmentSubcomponent extends dagger.android.b<ScanAndGoBaseFragment> {

        public interface Factory extends dagger.android.b.a<ScanAndGoBaseFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ScanAndGoAbstractModule_ContributesScanAndGoBaseFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ScanAndGoBaseFragmentSubcomponent.Factory factory);
}
