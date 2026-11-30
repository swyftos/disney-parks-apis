package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.PinsFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributePinsFragment {

    public interface PinsFragmentSubcomponent extends dagger.android.b<PinsFragment> {

        public interface Factory extends dagger.android.b.a<PinsFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributePinsFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PinsFragmentSubcomponent.Factory factory);
}
