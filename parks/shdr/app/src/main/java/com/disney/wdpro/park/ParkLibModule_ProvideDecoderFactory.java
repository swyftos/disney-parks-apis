package com.disney.wdpro.park;

import com.disney.wdpro.httpclient.Decoder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkLibModule_ProvideDecoderFactory implements Factory {
    private final ParkLibModule module;

    public ParkLibModule_ProvideDecoderFactory(ParkLibModule parkLibModule) {
        this.module = parkLibModule;
    }

    public static ParkLibModule_ProvideDecoderFactory create(ParkLibModule parkLibModule) {
        return new ParkLibModule_ProvideDecoderFactory(parkLibModule);
    }

    public static Decoder provideInstance(ParkLibModule parkLibModule) {
        return proxyProvideDecoder(parkLibModule);
    }

    public static Decoder proxyProvideDecoder(ParkLibModule parkLibModule) {
        return (Decoder) Preconditions.checkNotNull(parkLibModule.provideDecoder(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public Decoder get() {
        return provideInstance(this.module);
    }
}
