package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.ServiceYourWayFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeServiceYourWayFragment {

    public interface ServiceYourWayFragmentSubcomponent extends dagger.android.b<ServiceYourWayFragment> {

        public interface Factory extends dagger.android.b.a<ServiceYourWayFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeServiceYourWayFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ServiceYourWayFragmentSubcomponent.Factory factory);
}
