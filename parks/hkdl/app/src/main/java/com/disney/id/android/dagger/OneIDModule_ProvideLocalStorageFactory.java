package com.disney.id.android.dagger;

import android.content.Context;
import com.disney.id.android.localdata.LocalStorage;
import dl0.e;
import dl0.i;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class OneIDModule_ProvideLocalStorageFactory implements e<LocalStorage> {
    private final Provider<Context> appContextProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideLocalStorageFactory(OneIDModule oneIDModule, Provider<Context> provider) {
        this.module = oneIDModule;
        this.appContextProvider = provider;
    }

    public static OneIDModule_ProvideLocalStorageFactory create(OneIDModule oneIDModule, Provider<Context> provider) {
        return new OneIDModule_ProvideLocalStorageFactory(oneIDModule, provider);
    }

    public static LocalStorage provideLocalStorage(OneIDModule oneIDModule, Context context) {
        return (LocalStorage) i.e(oneIDModule.provideLocalStorage(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalStorage m151get() {
        return provideLocalStorage(this.module, (Context) this.appContextProvider.get());
    }
}
