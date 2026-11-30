package com.disney.id.android.dagger;

import com.disney.id.android.GuestHandler;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDModule_ProvideGuestFactory implements e<GuestHandler> {
    private final OneIDModule module;

    public OneIDModule_ProvideGuestFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    public static OneIDModule_ProvideGuestFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideGuestFactory(oneIDModule);
    }

    public static GuestHandler provideGuest(OneIDModule oneIDModule) {
        return (GuestHandler) i.e(oneIDModule.provideGuest());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestHandler m148get() {
        return provideGuest(this.module);
    }
}
