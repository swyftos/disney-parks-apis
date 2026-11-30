package com.disney.wdpro.eservices_ui.resort.component;

import com.disney.wdpro.eservices_ui.resort.detail.ResortDetailFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ResortUIDetailModule_ContributeResortDetailFragment {

    public interface ResortDetailFragmentSubcomponent extends b<ResortDetailFragment> {

        public interface Factory extends b.a<ResortDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ResortUIDetailModule_ContributeResortDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ResortDetailFragmentSubcomponent.Factory factory);
}
