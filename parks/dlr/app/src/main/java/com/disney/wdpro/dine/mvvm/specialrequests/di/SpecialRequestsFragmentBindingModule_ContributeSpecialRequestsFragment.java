package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class SpecialRequestsFragmentBindingModule_ContributeSpecialRequestsFragment {

    public interface SpecialRequestsFragmentSubcomponent extends b<SpecialRequestsFragment> {

        public interface Factory extends b.a<SpecialRequestsFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private SpecialRequestsFragmentBindingModule_ContributeSpecialRequestsFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SpecialRequestsFragmentSubcomponent.Factory factory);
}
