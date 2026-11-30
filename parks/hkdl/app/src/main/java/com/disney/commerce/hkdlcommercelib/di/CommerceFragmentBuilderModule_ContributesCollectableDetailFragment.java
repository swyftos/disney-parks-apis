package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.collectable.CollectableDetailFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesCollectableDetailFragment {

    public interface CollectableDetailFragmentSubcomponent extends b<CollectableDetailFragment> {

        public interface Factory extends b.a<CollectableDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesCollectableDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CollectableDetailFragmentSubcomponent.Factory factory);
}
