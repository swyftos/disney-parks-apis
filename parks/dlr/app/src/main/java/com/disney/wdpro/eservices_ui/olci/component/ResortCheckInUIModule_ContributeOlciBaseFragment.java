package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeOlciBaseFragment {

    public interface OlciBaseFragmentSubcomponent extends dagger.android.b<OlciBaseFragment> {

        public interface Factory extends dagger.android.b.a<OlciBaseFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeOlciBaseFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OlciBaseFragmentSubcomponent.Factory factory);
}
