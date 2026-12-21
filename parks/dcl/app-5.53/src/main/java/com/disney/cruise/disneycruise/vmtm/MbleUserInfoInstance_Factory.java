package com.disney.cruise.disneycruise.vmtm;

import com.go.disney.disneycruise.cache.GuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
