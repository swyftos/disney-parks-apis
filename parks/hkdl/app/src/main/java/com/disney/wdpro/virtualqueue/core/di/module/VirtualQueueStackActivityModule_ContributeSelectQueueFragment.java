package com.disney.wdpro.virtualqueue.core.di.module;

import cl0.b;
import com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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
