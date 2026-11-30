package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.view.collectable.CollectableRewardFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesCollectableRewardFragment {

    public interface CollectableRewardFragmentSubcomponent extends b<CollectableRewardFragment> {

        public interface Factory extends b.a<CollectableRewardFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesCollectableRewardFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CollectableRewardFragmentSubcomponent.Factory factory);
}
