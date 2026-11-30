package com.disney.wdpro.virtualqueue.core.di.module;

import cl0.b;
import com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class VirtualQueueStackActivityModule_ContributeCreatePartyFragment {

    public interface CreatePartyFragmentSubcomponent extends b<CreatePartyFragment> {

        public interface Factory extends b.a<CreatePartyFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueStackActivityModule_ContributeCreatePartyFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CreatePartyFragmentSubcomponent.Factory factory);
}
