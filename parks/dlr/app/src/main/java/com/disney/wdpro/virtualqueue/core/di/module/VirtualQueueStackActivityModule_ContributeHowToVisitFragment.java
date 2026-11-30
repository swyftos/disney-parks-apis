package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.HowToVisitFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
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
