package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.ConflictFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class VirtualQueueStackActivityModule_ContributeConflictFragment {

    public interface ConflictFragmentSubcomponent extends b<ConflictFragment> {

        public interface Factory extends b.a<ConflictFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueStackActivityModule_ContributeConflictFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ConflictFragmentSubcomponent.Factory factory);
}
