package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterTripsActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionActivityBuilderModule_ContributeOrionFlutterTripsActivity {

    public interface OrionFlutterTripsActivitySubcomponent extends dagger.android.b<OrionFlutterTripsActivity> {

        public interface Factory extends dagger.android.b.a<OrionFlutterTripsActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionActivityBuilderModule_ContributeOrionFlutterTripsActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionFlutterTripsActivitySubcomponent.Factory factory);
}
