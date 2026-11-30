package com.disney.wdpro.dinecheckin.precheckin.locationservices.di;

import com.disney.wdpro.dinecheckin.precheckin.locationservices.PreCheckInLocationServicesFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class PreCheckInLocationServicesFragmentBindingModule_ContributePreCheckInLocationServicesFragment {

    public interface PreCheckInLocationServicesFragmentSubcomponent extends b<PreCheckInLocationServicesFragment> {

        public interface Factory extends b.a<PreCheckInLocationServicesFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PreCheckInLocationServicesFragmentBindingModule_ContributePreCheckInLocationServicesFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(PreCheckInLocationServicesFragmentSubcomponent.Factory factory);
}
