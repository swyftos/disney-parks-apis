package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.cache.VoyageShipData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class VoyageNumberHeaderInterceptor_Factory implements Factory<VoyageNumberHeaderInterceptor> {
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private VoyageNumberHeaderInterceptor_Factory(Provider<VoyageShipData> provider) {
        this.voyageShipDataProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VoyageNumberHeaderInterceptor m1160get() {
        return newInstance((VoyageShipData) this.voyageShipDataProvider.get());
    }

    public static VoyageNumberHeaderInterceptor_Factory create(Provider<VoyageShipData> provider) {
        return new VoyageNumberHeaderInterceptor_Factory(provider);
    }

    public static VoyageNumberHeaderInterceptor newInstance(VoyageShipData voyageShipData) {
        return new VoyageNumberHeaderInterceptor(voyageShipData);
    }
}
