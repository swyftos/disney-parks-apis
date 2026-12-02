package com.disney.cruise.disneycruise.vmtm;

import com.go.disney.disneycruise.cache.GuestData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
