package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class VQUIAbstractModule_ContributeVirtualQueueStackActivity {

    public interface VirtualQueueStackActivitySubcomponent extends dagger.android.b<VirtualQueueStackActivity> {

        public interface Factory extends dagger.android.b.a<VirtualQueueStackActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VQUIAbstractModule_ContributeVirtualQueueStackActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(VirtualQueueStackActivitySubcomponent.Factory factory);
}
