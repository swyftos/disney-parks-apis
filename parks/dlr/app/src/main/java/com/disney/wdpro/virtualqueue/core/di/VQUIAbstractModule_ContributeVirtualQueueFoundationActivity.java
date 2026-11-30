package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.virtualqueue.core.VirtualQueueFoundationActivity;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class VQUIAbstractModule_ContributeVirtualQueueFoundationActivity {

    public interface VirtualQueueFoundationActivitySubcomponent extends dagger.android.b<VirtualQueueFoundationActivity> {

        public interface Factory extends dagger.android.b.a<VirtualQueueFoundationActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VQUIAbstractModule_ContributeVirtualQueueFoundationActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(VirtualQueueFoundationActivitySubcomponent.Factory factory);
}
