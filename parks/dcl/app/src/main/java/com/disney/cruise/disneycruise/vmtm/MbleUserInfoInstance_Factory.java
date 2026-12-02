package com.disney.cruise.disneycruise.vmtm;

import com.go.disney.disneycruise.cache.GuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class MbleUserInfoInstance_Factory implements Factory<MbleUserInfoInstance> {
    private final Provider<GuestData> guestDataProvider;
    private final Provider<MbleAuthInterceptorInstance> interceptorProvider;

    private MbleUserInfoInstance_Factory(Provider<MbleAuthInterceptorInstance> interceptorProvider, Provider<GuestData> guestDataProvider) {
        this.interceptorProvider = interceptorProvider;
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public MbleUserInfoInstance get() {
        return newInstance(this.interceptorProvider.get(), this.guestDataProvider.get());
    }

    public static MbleUserInfoInstance_Factory create(Provider<MbleAuthInterceptorInstance> interceptorProvider, Provider<GuestData> guestDataProvider) {
        return new MbleUserInfoInstance_Factory(interceptorProvider, guestDataProvider);
    }

    public static MbleUserInfoInstance newInstance(MbleAuthInterceptorInstance interceptor, GuestData guestData) {
        return new MbleUserInfoInstance(interceptor, guestData);
    }
}
