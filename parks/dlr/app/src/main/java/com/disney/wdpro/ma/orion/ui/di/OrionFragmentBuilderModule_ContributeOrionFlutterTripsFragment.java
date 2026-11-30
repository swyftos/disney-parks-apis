package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterTripsActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionFragmentBuilderModule_ContributeOrionFlutterTripsFragment {

    public interface OrionFlutterTripsFragmentSubcomponent extends dagger.android.b<OrionFlutterTripsActivity.OrionFlutterTripsFragment> {

        public interface Factory extends dagger.android.b.a<OrionFlutterTripsActivity.OrionFlutterTripsFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionFragmentBuilderModule_ContributeOrionFlutterTripsFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionFlutterTripsFragmentSubcomponent.Factory factory);
}
