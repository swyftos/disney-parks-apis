package com.disney.wdpro.eservices_ui.resort.config;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class SelfEncodeModule_ProvideAESEncryptionAndDecryptionFactory implements e<c80.a> {
    private final SelfEncodeModule module;

    private SelfEncodeModule_ProvideAESEncryptionAndDecryptionFactory(SelfEncodeModule selfEncodeModule) {
        this.module = selfEncodeModule;
    }

    public static SelfEncodeModule_ProvideAESEncryptionAndDecryptionFactory create(SelfEncodeModule selfEncodeModule) {
        return new SelfEncodeModule_ProvideAESEncryptionAndDecryptionFactory(selfEncodeModule);
    }

    public static c80.a provideAESEncryptionAndDecryption(SelfEncodeModule selfEncodeModule) {
        return (c80.a) i.e(selfEncodeModule.provideAESEncryptionAndDecryption());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c80.a m321get() {
        return provideAESEncryptionAndDecryption(this.module);
    }
}
