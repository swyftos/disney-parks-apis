package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.Decoder;
import com.google.gson.GsonBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideGsonDecoderFactory implements Factory<Decoder.GsonDecoder> {
    private final Provider<GsonBuilder> builderProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideGsonDecoderFactory(DclCommonsModule dclCommonsModule, Provider<GsonBuilder> provider) {
        this.module = dclCommonsModule;
        this.builderProvider = provider;
    }

    @Override // javax.inject.Provider
    public Decoder.GsonDecoder get() {
        return provideGsonDecoder(this.module, this.builderProvider.get());
    }

    public static DclCommonsModule_ProvideGsonDecoderFactory create(DclCommonsModule dclCommonsModule, Provider<GsonBuilder> provider) {
        return new DclCommonsModule_ProvideGsonDecoderFactory(dclCommonsModule, provider);
    }

    public static Decoder.GsonDecoder provideGsonDecoder(DclCommonsModule dclCommonsModule, GsonBuilder gsonBuilder) {
        return (Decoder.GsonDecoder) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideGsonDecoder(gsonBuilder));
    }
}
