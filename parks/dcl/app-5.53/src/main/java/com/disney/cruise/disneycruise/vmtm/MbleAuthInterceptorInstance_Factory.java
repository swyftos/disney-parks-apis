package com.disney.cruise.disneycruise.vmtm;

import com.go.disney.disneycruise.cache.GuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MbleAuthInterceptorInstance_Factory implements Factory<MbleAuthInterceptorInstance> {
    private final Provider<GuestData> guestDataProvider;

    private MbleAuthInterceptorInstance_Factory(Provider<GuestData> guestDataProvider) {
        this.guestDataProvider = guestDataProvider;
    }

    @Override // javax.inject.Provider
    public MbleAuthInterceptorInstance get() {
        return newInstance(this.guestDataProvider.get());
    }

    public static MbleAuthInterceptorInstance_Factory create(Provider<GuestData> guestDataProvider) {
        return new MbleAuthInterceptorInstance_Factory(guestDataProvider);
    }

    public static MbleAuthInterceptorInstance newInstance(GuestData guestData) {
        return new MbleAuthInterceptorInstance(guestData);
    }
}
