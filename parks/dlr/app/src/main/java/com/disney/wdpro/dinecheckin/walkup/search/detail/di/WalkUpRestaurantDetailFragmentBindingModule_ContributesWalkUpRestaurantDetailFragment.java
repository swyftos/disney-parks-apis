package com.disney.wdpro.dinecheckin.walkup.search.detail.di;

import com.disney.wdpro.dinecheckin.walkup.search.detail.WalkUpRestaurantDetailFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public abstract class WalkUpRestaurantDetailFragmentBindingModule_ContributesWalkUpRestaurantDetailFragment {

    public interface WalkUpRestaurantDetailFragmentSubcomponent extends b<WalkUpRestaurantDetailFragment> {

        public interface Factory extends b.a<WalkUpRestaurantDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private WalkUpRestaurantDetailFragmentBindingModule_ContributesWalkUpRestaurantDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(WalkUpRestaurantDetailFragmentSubcomponent.Factory factory);
}
