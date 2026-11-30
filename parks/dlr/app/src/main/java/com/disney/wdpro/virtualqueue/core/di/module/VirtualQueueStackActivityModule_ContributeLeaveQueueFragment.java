package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.LeaveQueueFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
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
