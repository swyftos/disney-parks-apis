package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.fragments.OrionTripsTabFragment;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionFragmentBuilderModule_ContributeOrionTripsTabFragment {

    public interface OrionTripsTabFragmentSubcomponent extends dagger.android.b<OrionTripsTabFragment> {

        public interface Factory extends dagger.android.b.a<OrionTripsTabFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionFragmentBuilderModule_ContributeOrionTripsTabFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionTripsTabFragmentSubcomponent.Factory factory);
}
