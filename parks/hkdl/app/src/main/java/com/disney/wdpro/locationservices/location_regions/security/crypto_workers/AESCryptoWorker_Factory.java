package com.disney.wdpro.locationservices.location_regions.security.crypto_workers;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class AESCryptoWorker_Factory implements e<AESCryptoWorker> {

    private static final class InstanceHolder {
        static final AESCryptoWorker_Factory INSTANCE = new AESCryptoWorker_Factory();

        private InstanceHolder() {
        }
    }

    public static AESCryptoWorker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AESCryptoWorker newInstance() {
        return new AESCryptoWorker();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AESCryptoWorker m446get() {
        return newInstance();
    }
}
