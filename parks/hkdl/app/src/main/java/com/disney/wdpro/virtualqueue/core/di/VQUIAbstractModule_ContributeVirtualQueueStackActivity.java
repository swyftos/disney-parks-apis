package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class VQUIAbstractModule_ContributeVirtualQueueStackActivity {

    public interface VirtualQueueStackActivitySubcomponent extends cl0.b<VirtualQueueStackActivity> {

        public interface Factory extends cl0.b.a<VirtualQueueStackActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VQUIAbstractModule_ContributeVirtualQueueStackActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(VirtualQueueStackActivitySubcomponent.Factory factory);
}
