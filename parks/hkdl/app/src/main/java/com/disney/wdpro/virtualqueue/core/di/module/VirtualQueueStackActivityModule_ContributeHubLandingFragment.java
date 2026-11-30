package com.disney.wdpro.virtualqueue.core.di.module;

import cl0.b;
import com.disney.wdpro.virtualqueue.core.fragments.HubLandingFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class VirtualQueueStackActivityModule_ContributeHubLandingFragment {

    public interface HubLandingFragmentSubcomponent extends b<HubLandingFragment> {

        public interface Factory extends b.a<HubLandingFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueStackActivityModule_ContributeHubLandingFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(HubLandingFragmentSubcomponent.Factory factory);
}
