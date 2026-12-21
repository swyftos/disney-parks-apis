package com.go.disney.disneycruise.di;

import com.disney.wdpro.httpclient.Decoder;
import com.google.gson.GsonBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideGsonDecoderFactory implements Factory<Decoder.GsonDecoder> {
    private final Provider<GsonBuilder> builderProvider;
    private final DclCommonsModule module;

    private DclCommonsModule_ProvideGsonDecoderFactory(DclCommonsModule dclCommonsModule, Provider<GsonBuilder> provider) {
        this.module = dclCommonsModule;
        this.builderProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Decoder.GsonDecoder m1073get() {
        return provideGsonDecoder(this.module, (GsonBuilder) this.builderProvider.get());
    }

    public static DclCommonsModule_ProvideGsonDecoderFactory create(DclCommonsModule dclCommonsModule, Provider<GsonBuilder> provider) {
        return new DclCommonsModule_ProvideGsonDecoderFactory(dclCommonsModule, provider);
    }

    public static Decoder.GsonDecoder provideGsonDecoder(DclCommonsModule dclCommonsModule, GsonBuilder gsonBuilder) {
        return (Decoder.GsonDecoder) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideGsonDecoder(gsonBuilder));
    }
}
