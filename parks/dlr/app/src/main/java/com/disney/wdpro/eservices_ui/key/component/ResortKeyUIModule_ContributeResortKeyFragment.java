package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public abstract class ResortKeyUIModule_ContributeResortKeyFragment {

    public interface ResortKeyFragmentSubcomponent extends dagger.android.b<ResortKeyFragment> {

        public interface Factory extends dagger.android.b.a<ResortKeyFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortKeyUIModule_ContributeResortKeyFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ResortKeyFragmentSubcomponent.Factory factory);
}
