package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.olci.base.TermsBaseFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortCheckInUIModule_ContributeTermsBaseFragment {

    public interface TermsBaseFragmentSubcomponent extends dagger.android.b<TermsBaseFragment> {

        public interface Factory extends dagger.android.b.a<TermsBaseFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortCheckInUIModule_ContributeTermsBaseFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(TermsBaseFragmentSubcomponent.Factory factory);
}
