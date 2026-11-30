package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.virtualqueue.core.VirtualQueueFoundationActivity;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class VQUIAbstractModule_ContributeVirtualQueueFoundationActivity {

    public interface VirtualQueueFoundationActivitySubcomponent extends cl0.b<VirtualQueueFoundationActivity> {

        public interface Factory extends cl0.b.a<VirtualQueueFoundationActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VQUIAbstractModule_ContributeVirtualQueueFoundationActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(VirtualQueueFoundationActivitySubcomponent.Factory factory);
}
