package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.CreatePartyFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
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
