package com.disney.wdpro.locationservices.location_regions.security.crypto_workers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class RSACryptoWorker_Factory implements e<RSACryptoWorker> {

    private static final class InstanceHolder {
        static final RSACryptoWorker_Factory INSTANCE = new RSACryptoWorker_Factory();

        private InstanceHolder() {
        }
    }

    public static RSACryptoWorker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RSACryptoWorker newInstance() {
        return new RSACryptoWorker();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RSACryptoWorker m185get() {
        return newInstance();
    }
}
