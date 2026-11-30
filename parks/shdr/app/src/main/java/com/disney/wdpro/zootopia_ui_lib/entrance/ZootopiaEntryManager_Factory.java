package com.disney.wdpro.zootopia_ui_lib.entrance;

import android.app.Application;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaEntryManager_Factory implements Factory {
    private final Provider<Application> contextProvider;

    public ZootopiaEntryManager_Factory(Provider<Application> provider) {
        this.contextProvider = provider;
    }

    public static ZootopiaEntryManager_Factory create(Provider<Application> provider) {
        return new ZootopiaEntryManager_Factory(provider);
    }

    public static ZootopiaEntryManager newZootopiaEntryManager(Application application) {
        return new ZootopiaEntryManager(application);
    }

    public static ZootopiaEntryManager provideInstance(Provider<Application> provider) {
        return new ZootopiaEntryManager(provider.get());
    }

    @Override // javax.inject.Provider
    public ZootopiaEntryManager get() {
        return provideInstance(this.contextProvider);
    }
}
