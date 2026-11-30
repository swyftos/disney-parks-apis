package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.TripsCreatePartyFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class VirtualQueueStackActivityModule_ContributeTripsCreatePartyFragment {

    public interface TripsCreatePartyFragmentSubcomponent extends b<TripsCreatePartyFragment> {

        public interface Factory extends b.a<TripsCreatePartyFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueStackActivityModule_ContributeTripsCreatePartyFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(TripsCreatePartyFragmentSubcomponent.Factory factory);
}
