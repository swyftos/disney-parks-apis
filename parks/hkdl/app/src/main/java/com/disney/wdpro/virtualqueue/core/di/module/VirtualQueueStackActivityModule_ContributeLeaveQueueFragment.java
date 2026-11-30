package com.disney.wdpro.virtualqueue.core.di.module;

import cl0.b;
import com.disney.wdpro.virtualqueue.core.fragments.LeaveQueueFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class VirtualQueueStackActivityModule_ContributeLeaveQueueFragment {

    public interface LeaveQueueFragmentSubcomponent extends b<LeaveQueueFragment> {

        public interface Factory extends b.a<LeaveQueueFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueStackActivityModule_ContributeLeaveQueueFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(LeaveQueueFragmentSubcomponent.Factory factory);
}
