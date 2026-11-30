package com.disney.wdpro.locationservices.location_regions.security.crypto_workers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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
    public AESCryptoWorker m184get() {
        return newInstance();
    }
}
