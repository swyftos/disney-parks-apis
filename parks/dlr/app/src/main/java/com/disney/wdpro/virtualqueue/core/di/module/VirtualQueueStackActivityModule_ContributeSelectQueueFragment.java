package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class VirtualQueueStackActivityModule_ContributeSelectQueueFragment {

    public interface SelectQueueFragmentSubcomponent extends b<SelectQueueFragment> {

        public interface Factory extends b.a<SelectQueueFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueStackActivityModule_ContributeSelectQueueFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SelectQueueFragmentSubcomponent.Factory factory);
}
