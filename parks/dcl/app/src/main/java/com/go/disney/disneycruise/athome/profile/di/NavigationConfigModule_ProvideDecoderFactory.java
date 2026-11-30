package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.httpclient.Decoder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationConfigModule_ProvideDecoderFactory implements Factory<Decoder> {
    @Override // javax.inject.Provider
    public Decoder get() {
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
