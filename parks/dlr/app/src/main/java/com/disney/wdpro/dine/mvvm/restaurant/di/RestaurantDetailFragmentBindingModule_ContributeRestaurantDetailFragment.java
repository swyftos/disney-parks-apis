package com.disney.wdpro.dine.mvvm.restaurant.di;

import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class RestaurantDetailFragmentBindingModule_ContributeRestaurantDetailFragment {

    public interface RestaurantDetailFragmentSubcomponent extends b<RestaurantDetailFragment> {

        public interface Factory extends b.a<RestaurantDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private RestaurantDetailFragmentBindingModule_ContributeRestaurantDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(RestaurantDetailFragmentSubcomponent.Factory factory);
}
