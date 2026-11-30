package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailResourceWrapper;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailResourceWrapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineSearchActivityModule_ProvideRestaurantDetailResourceWrapperFactory implements e<RestaurantDetailResourceWrapper> {
    private final j<RestaurantDetailResourceWrapperImpl> implProvider;
    private final DineSearchActivityModule module;

    private DineSearchActivityModule_ProvideRestaurantDetailResourceWrapperFactory(DineSearchActivityModule dineSearchActivityModule, j<RestaurantDetailResourceWrapperImpl> jVar) {
        this.module = dineSearchActivityModule;
        this.implProvider = jVar;
    }

    public static DineSearchActivityModule_ProvideRestaurantDetailResourceWrapperFactory create(DineSearchActivityModule dineSearchActivityModule, j<RestaurantDetailResourceWrapperImpl> jVar) {
        return new DineSearchActivityModule_ProvideRestaurantDetailResourceWrapperFactory(dineSearchActivityModule, jVar);
    }

    public static RestaurantDetailResourceWrapper provideRestaurantDetailResourceWrapper(DineSearchActivityModule dineSearchActivityModule, RestaurantDetailResourceWrapperImpl restaurantDetailResourceWrapperImpl) {
        return (RestaurantDetailResourceWrapper) i.e(dineSearchActivityModule.provideRestaurantDetailResourceWrapper(restaurantDetailResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RestaurantDetailResourceWrapper m242get() {
        return provideRestaurantDetailResourceWrapper(this.module, (RestaurantDetailResourceWrapperImpl) this.implProvider.get());
    }
}
