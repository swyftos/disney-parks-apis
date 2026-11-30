package com.disney.wdpro.eservices_ui.resort.config;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class SelfEncodeModule_ProvideNfcEncoderReaderDelegateFactory implements e<a80.c> {
    private final SelfEncodeModule module;

    private SelfEncodeModule_ProvideNfcEncoderReaderDelegateFactory(SelfEncodeModule selfEncodeModule) {
        this.module = selfEncodeModule;
    }

    public static SelfEncodeModule_ProvideNfcEncoderReaderDelegateFactory create(SelfEncodeModule selfEncodeModule) {
        return new SelfEncodeModule_ProvideNfcEncoderReaderDelegateFactory(selfEncodeModule);
    }

    public static a80.c provideNfcEncoderReaderDelegate(SelfEncodeModule selfEncodeModule) {
        return (a80.c) i.e(selfEncodeModule.provideNfcEncoderReaderDelegate());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a80.c m323get() {
        return provideNfcEncoderReaderDelegate(this.module);
    }
}
