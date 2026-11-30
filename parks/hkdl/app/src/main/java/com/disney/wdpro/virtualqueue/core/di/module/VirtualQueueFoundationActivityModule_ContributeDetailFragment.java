package com.disney.wdpro.virtualqueue.core.di.module;

import cl0.b;
import com.disney.wdpro.virtualqueue.core.fragments.DetailFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class VirtualQueueFoundationActivityModule_ContributeDetailFragment {

    public interface DetailFragmentSubcomponent extends b<DetailFragment> {

        public interface Factory extends b.a<DetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueFoundationActivityModule_ContributeDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DetailFragmentSubcomponent.Factory factory);
}
