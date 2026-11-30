package com.disney.wdpro.digital_key_core.di;

import com.google.gson.GsonBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DigitalKeyModule_ProvideGsonBuilderFactory implements Factory<GsonBuilder> {
    private final DigitalKeyModule module;

    public DigitalKeyModule_ProvideGsonBuilderFactory(DigitalKeyModule digitalKeyModule) {
        this.module = digitalKeyModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GsonBuilder m472get() {
        return provideInstance(this.module);
    }

    public static GsonBuilder provideInstance(DigitalKeyModule digitalKeyModule) {
        return proxyProvideGsonBuilder(digitalKeyModule);
    }

    public static DigitalKeyModule_ProvideGsonBuilderFactory create(DigitalKeyModule digitalKeyModule) {
        return new DigitalKeyModule_ProvideGsonBuilderFactory(digitalKeyModule);
    }

    public static GsonBuilder proxyProvideGsonBuilder(DigitalKeyModule digitalKeyModule) {
        return (GsonBuilder) Preconditions.checkNotNull(digitalKeyModule.provideGsonBuilder(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
