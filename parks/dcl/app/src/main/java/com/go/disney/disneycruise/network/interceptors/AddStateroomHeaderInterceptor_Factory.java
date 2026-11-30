package com.go.disney.disneycruise.network.interceptors;

import com.go.disney.disneycruise.cache.GuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class AddStateroomHeaderInterceptor_Factory implements Factory<AddStateroomHeaderInterceptor> {
    private final Provider<GuestData> guestProvider;

    private AddStateroomHeaderInterceptor_Factory(Provider<GuestData> provider) {
        this.guestProvider = provider;
    }

    @Override // javax.inject.Provider
    public AddStateroomHeaderInterceptor get() {
        return newInstance(this.guestProvider.get());
    }

    public static AddStateroomHeaderInterceptor_Factory create(Provider<GuestData> provider) {
        return new AddStateroomHeaderInterceptor_Factory(provider);
    }

    public static AddStateroomHeaderInterceptor newInstance(GuestData guestData) {
        return new AddStateroomHeaderInterceptor(guestData);
    }
}
