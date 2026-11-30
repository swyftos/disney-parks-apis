package com.disney.wdpro.self_encode_core;

import com.disney.wdpro.self_encode_core.encode.Encoder;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class NfcEncoder_Factory implements Factory<NfcEncoder> {
    private final Provider<Encoder> encoderProvider;

    public NfcEncoder_Factory(Provider<Encoder> provider) {
        this.encoderProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NfcEncoder m507get() {
        return provideInstance(this.encoderProvider);
    }

    public static NfcEncoder provideInstance(Provider<Encoder> provider) {
        return new NfcEncoder((Encoder) provider.get());
    }

    public static NfcEncoder_Factory create(Provider<Encoder> provider) {
        return new NfcEncoder_Factory(provider);
    }

    public static NfcEncoder newNfcEncoder(Encoder encoder) {
        return new NfcEncoder(encoder);
    }
}
