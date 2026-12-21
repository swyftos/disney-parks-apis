package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.cache.GuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AddStateroomHeaderInterceptor_Factory implements Factory<AddStateroomHeaderInterceptor> {
    private final Provider<GuestData> guestProvider;

    private AddStateroomHeaderInterceptor_Factory(Provider<GuestData> provider) {
        this.guestProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddStateroomHeaderInterceptor m1155get() {
        return newInstance((GuestData) this.guestProvider.get());
    }

    public static AddStateroomHeaderInterceptor_Factory create(Provider<GuestData> provider) {
        return new AddStateroomHeaderInterceptor_Factory(provider);
    }

    public static AddStateroomHeaderInterceptor newInstance(GuestData guestData) {
        return new AddStateroomHeaderInterceptor(guestData);
    }
}
