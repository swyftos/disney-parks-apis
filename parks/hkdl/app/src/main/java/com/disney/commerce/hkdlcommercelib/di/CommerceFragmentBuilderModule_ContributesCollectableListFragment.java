package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.collectable.CollectableListFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesCollectableListFragment {

    public interface CollectableListFragmentSubcomponent extends b<CollectableListFragment> {

        public interface Factory extends b.a<CollectableListFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesCollectableListFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(CollectableListFragmentSubcomponent.Factory factory);
}
