package com.disney.wdpro.virtualqueue.core.di.module;

import cl0.b;
import com.disney.wdpro.virtualqueue.core.fragments.RedeemFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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
