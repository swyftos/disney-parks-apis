package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.VirtualQueueConfirmationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class VirtualQueueStackActivityModule_ContributeConfirmationFragment {

    public interface VirtualQueueConfirmationFragmentSubcomponent extends b<VirtualQueueConfirmationFragment> {

        public interface Factory extends b.a<VirtualQueueConfirmationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueStackActivityModule_ContributeConfirmationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(VirtualQueueConfirmationFragmentSubcomponent.Factory factory);
}
