package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.httpclient.Decoder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideDecoderFactory implements Factory<Decoder> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Decoder m450get() {
        return provideDecoder();
    }

    public static NavigationConfigModule_ProvideDecoderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Decoder provideDecoder() {
        return (Decoder) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideDecoder());
    }

    private static final class InstanceHolder {
        static final NavigationConfigModule_ProvideDecoderFactory INSTANCE = new NavigationConfigModule_ProvideDecoderFactory();

        private InstanceHolder() {
        }
    }
}
