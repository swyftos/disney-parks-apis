package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.RequiredFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeRequiredFragment {

    public interface RequiredFragmentSubcomponent extends dagger.android.b<RequiredFragment> {

        public interface Factory extends dagger.android.b.a<RequiredFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeRequiredFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(RequiredFragmentSubcomponent.Factory factory);
}
