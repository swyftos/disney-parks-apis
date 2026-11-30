package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.RedeemFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class VirtualQueueStackActivityModule_ContributeRedeemFragment {

    public interface RedeemFragmentSubcomponent extends b<RedeemFragment> {

        public interface Factory extends b.a<RedeemFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private VirtualQueueStackActivityModule_ContributeRedeemFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(RedeemFragmentSubcomponent.Factory factory);
}
