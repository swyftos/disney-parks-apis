package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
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
