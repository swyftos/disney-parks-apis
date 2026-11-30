package com.disney.wdpro.self_encode_core.utils;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AESEncryptionAndDecryption_Factory implements Factory<AESEncryptionAndDecryption> {
    private static final AESEncryptionAndDecryption_Factory INSTANCE = new AESEncryptionAndDecryption_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AESEncryptionAndDecryption m512get() {
        return provideInstance();
    }

    public static AESEncryptionAndDecryption provideInstance() {
        return new AESEncryptionAndDecryption();
    }

    public static AESEncryptionAndDecryption_Factory create() {
        return INSTANCE;
    }

    public static AESEncryptionAndDecryption newAESEncryptionAndDecryption() {
        return new AESEncryptionAndDecryption();
    }
}
