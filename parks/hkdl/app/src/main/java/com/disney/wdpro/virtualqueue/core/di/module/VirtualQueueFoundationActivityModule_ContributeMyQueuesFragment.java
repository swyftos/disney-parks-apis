package com.disney.wdpro.virtualqueue.core.di.module;

import cl0.b;
import com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class VirtualQueueFoundationActivityModule_ContributeMyQueuesFragment {

    public interface MyQueuesFragmentSubcomponent extends b<MyQueuesFragment> {

        public interface Factory extends b.a<MyQueuesFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueFoundationActivityModule_ContributeMyQueuesFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(MyQueuesFragmentSubcomponent.Factory factory);
}
