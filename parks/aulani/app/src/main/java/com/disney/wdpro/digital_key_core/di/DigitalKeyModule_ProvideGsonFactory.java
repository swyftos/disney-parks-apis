package com.disney.wdpro.digital_key_core.di;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideGsonFactory implements Factory<Gson> {
    private final Provider<GsonBuilder> gsonBuilderProvider;
    private final DigitalKeyModule module;

    public DigitalKeyModule_ProvideGsonFactory(DigitalKeyModule digitalKeyModule, Provider<GsonBuilder> provider) {
        this.module = digitalKeyModule;
        this.gsonBuilderProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Gson m473get() {
        return provideInstance(this.module, this.gsonBuilderProvider);
    }

    public static Gson provideInstance(DigitalKeyModule digitalKeyModule, Provider<GsonBuilder> provider) {
        return proxyProvideGson(digitalKeyModule, (GsonBuilder) provider.get());
    }

    public static DigitalKeyModule_ProvideGsonFactory create(DigitalKeyModule digitalKeyModule, Provider<GsonBuilder> provider) {
        return new DigitalKeyModule_ProvideGsonFactory(digitalKeyModule, provider);
    }

    public static Gson proxyProvideGson(DigitalKeyModule digitalKeyModule, GsonBuilder gsonBuilder) {
        return (Gson) Preconditions.checkNotNull(digitalKeyModule.provideGson(gsonBuilder), "Cannot return null from a non-@Nullable @Provides method");
    }
}
