package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.DetailFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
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
