package com.disney.wdpro.virtualqueue.core.di.module;

import cl0.b;
import com.disney.wdpro.virtualqueue.core.fragments.ConflictFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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
