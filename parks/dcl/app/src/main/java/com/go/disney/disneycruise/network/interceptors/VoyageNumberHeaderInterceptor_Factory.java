package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.cache.VoyageShipData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class VoyageNumberHeaderInterceptor_Factory implements Factory<VoyageNumberHeaderInterceptor> {
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private VoyageNumberHeaderInterceptor_Factory(Provider<VoyageShipData> provider) {
        this.voyageShipDataProvider = provider;
    }

    @Override // javax.inject.Provider
    public VoyageNumberHeaderInterceptor get() {
        return newInstance(this.voyageShipDataProvider.get());
    }

    public static VoyageNumberHeaderInterceptor_Factory create(Provider<VoyageShipData> provider) {
        return new VoyageNumberHeaderInterceptor_Factory(provider);
    }

    public static VoyageNumberHeaderInterceptor newInstance(VoyageShipData voyageShipData) {
        return new VoyageNumberHeaderInterceptor(voyageShipData);
    }
}
