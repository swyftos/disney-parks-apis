package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.ResortCheckInFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeResortCheckInFragment {

    public interface ResortCheckInFragmentSubcomponent extends dagger.android.b<ResortCheckInFragment> {

        public interface Factory extends dagger.android.b.a<ResortCheckInFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeResortCheckInFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ResortCheckInFragmentSubcomponent.Factory factory);
}
