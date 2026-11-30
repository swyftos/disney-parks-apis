package com.disney.wdpro.self_encode_core;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class NfcEncoderReaderModeDelegate_Factory implements Factory<NfcEncoderReaderModeDelegate> {
    private static final NfcEncoderReaderModeDelegate_Factory INSTANCE = new NfcEncoderReaderModeDelegate_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NfcEncoderReaderModeDelegate m506get() {
        return provideInstance();
    }

    public static NfcEncoderReaderModeDelegate provideInstance() {
        return new NfcEncoderReaderModeDelegate();
    }

    public static NfcEncoderReaderModeDelegate_Factory create() {
        return INSTANCE;
    }

    public static NfcEncoderReaderModeDelegate newNfcEncoderReaderModeDelegate() {
        return new NfcEncoderReaderModeDelegate();
    }
}
