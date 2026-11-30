package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditRequestsFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeEditRequestsFragment {

    public interface EditRequestsFragmentSubcomponent extends dagger.android.b<EditRequestsFragment> {

        public interface Factory extends dagger.android.b.a<EditRequestsFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeEditRequestsFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(EditRequestsFragmentSubcomponent.Factory factory);
}
