package com.disney.wdpro.digital_key_core.utils;

import android.content.Context;
import com.google.gson.Gson;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class PreferencesUtils_Factory implements Factory<PreferencesUtils> {
    private final Provider<Context> contextProvider;
    private final Provider<Gson> gsonProvider;

    public PreferencesUtils_Factory(Provider<Context> provider, Provider<Gson> provider2) {
        this.contextProvider = provider;
        this.gsonProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PreferencesUtils m495get() {
        return provideInstance(this.contextProvider, this.gsonProvider);
    }

    public static PreferencesUtils provideInstance(Provider<Context> provider, Provider<Gson> provider2) {
        return new PreferencesUtils((Context) provider.get(), (Gson) provider2.get());
    }

    public static PreferencesUtils_Factory create(Provider<Context> provider, Provider<Gson> provider2) {
        return new PreferencesUtils_Factory(provider, provider2);
    }

    public static PreferencesUtils newPreferencesUtils(Context context, Gson gson) {
        return new PreferencesUtils(context, gson);
    }
}
