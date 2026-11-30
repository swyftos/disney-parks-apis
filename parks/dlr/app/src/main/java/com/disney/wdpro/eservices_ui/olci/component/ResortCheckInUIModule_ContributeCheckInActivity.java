package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeCheckInActivity {

    public interface ResortCheckInActivitySubcomponent extends dagger.android.b<ResortCheckInActivity> {

        public interface Factory extends dagger.android.b.a<ResortCheckInActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeCheckInActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ResortCheckInActivitySubcomponent.Factory factory);
}
