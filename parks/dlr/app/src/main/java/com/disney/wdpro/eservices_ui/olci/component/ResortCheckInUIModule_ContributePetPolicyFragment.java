package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.detail.PetPolicyFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributePetPolicyFragment {

    public interface PetPolicyFragmentSubcomponent extends dagger.android.b<PetPolicyFragment> {

        public interface Factory extends dagger.android.b.a<PetPolicyFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributePetPolicyFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PetPolicyFragmentSubcomponent.Factory factory);
}
