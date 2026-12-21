package com.disney.id.android.dagger;

import com.disney.id.android.GuestHandler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class OneIDModule_ProvideGuestFactory implements Factory<GuestHandler> {
    private final OneIDModule module;

    public OneIDModule_ProvideGuestFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    @Override // javax.inject.Provider
    public GuestHandler get() {
        return provideGuest(this.module);
    }

    public static OneIDModule_ProvideGuestFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideGuestFactory(oneIDModule);
    }

    public static GuestHandler provideGuest(OneIDModule oneIDModule) {
        return (GuestHandler) Preconditions.checkNotNullFromProvides(oneIDModule.provideGuest());
    }
}
