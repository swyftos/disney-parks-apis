package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.ui.fragments.TermsFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeTermsFragment {

    public interface TermsFragmentSubcomponent extends dagger.android.b<TermsFragment> {

        public interface Factory extends dagger.android.b.a<TermsFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeTermsFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(TermsFragmentSubcomponent.Factory factory);
}
