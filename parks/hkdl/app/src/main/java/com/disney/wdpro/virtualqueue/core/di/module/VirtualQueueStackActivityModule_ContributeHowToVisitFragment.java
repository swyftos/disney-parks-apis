package com.disney.wdpro.virtualqueue.core.di.module;

import cl0.b;
import com.disney.wdpro.virtualqueue.core.fragments.HowToVisitFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class VirtualQueueStackActivityModule_ContributeHowToVisitFragment {

    public interface HowToVisitFragmentSubcomponent extends b<HowToVisitFragment> {

        public interface Factory extends b.a<HowToVisitFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueStackActivityModule_ContributeHowToVisitFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(HowToVisitFragmentSubcomponent.Factory factory);
}
