package com.disney.wdpro.dine.mvvm.common.cta;

import com.disney.wdpro.dine.host.DineConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class RestaurantDetailCTAProvider_Factory implements e<RestaurantDetailCTAProvider> {
    private final j<DineConfiguration> dineConfigurationProvider;

    private RestaurantDetailCTAProvider_Factory(j<DineConfiguration> jVar) {
        this.dineConfigurationProvider = jVar;
    }

    public static RestaurantDetailCTAProvider_Factory create(j<DineConfiguration> jVar) {
        return new RestaurantDetailCTAProvider_Factory(jVar);
    }

    public static RestaurantDetailCTAProvider newInstance(DineConfiguration dineConfiguration) {
        return new RestaurantDetailCTAProvider(dineConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RestaurantDetailCTAProvider m255get() {
        return newInstance((DineConfiguration) this.dineConfigurationProvider.get());
    }
}
