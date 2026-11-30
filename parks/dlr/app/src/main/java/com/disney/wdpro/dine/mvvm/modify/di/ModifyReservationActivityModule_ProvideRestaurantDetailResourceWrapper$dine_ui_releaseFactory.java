package com.disney.wdpro.dine.mvvm.modify.di;

import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailResourceWrapper;
import com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationActivityModule_ProvideRestaurantDetailResourceWrapper$dine_ui_releaseFactory implements e<RestaurantDetailResourceWrapper> {
    private final j<RestaurantDetailResourceWrapperImpl> implProvider;
    private final ModifyReservationActivityModule module;

    private ModifyReservationActivityModule_ProvideRestaurantDetailResourceWrapper$dine_ui_releaseFactory(ModifyReservationActivityModule modifyReservationActivityModule, j<RestaurantDetailResourceWrapperImpl> jVar) {
        this.module = modifyReservationActivityModule;
        this.implProvider = jVar;
    }

    public static ModifyReservationActivityModule_ProvideRestaurantDetailResourceWrapper$dine_ui_releaseFactory create(ModifyReservationActivityModule modifyReservationActivityModule, j<RestaurantDetailResourceWrapperImpl> jVar) {
        return new ModifyReservationActivityModule_ProvideRestaurantDetailResourceWrapper$dine_ui_releaseFactory(modifyReservationActivityModule, jVar);
    }

    public static RestaurantDetailResourceWrapper provideRestaurantDetailResourceWrapper$dine_ui_release(ModifyReservationActivityModule modifyReservationActivityModule, RestaurantDetailResourceWrapperImpl restaurantDetailResourceWrapperImpl) {
        return (RestaurantDetailResourceWrapper) i.e(modifyReservationActivityModule.provideRestaurantDetailResourceWrapper$dine_ui_release(restaurantDetailResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RestaurantDetailResourceWrapper m330get() {
        return provideRestaurantDetailResourceWrapper$dine_ui_release(this.module, (RestaurantDetailResourceWrapperImpl) this.implProvider.get());
    }
}
