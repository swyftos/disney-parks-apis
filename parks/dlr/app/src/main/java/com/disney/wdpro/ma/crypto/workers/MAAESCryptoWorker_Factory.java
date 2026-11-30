package com.disney.wdpro.ma.crypto.workers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class MAAESCryptoWorker_Factory implements e<MAAESCryptoWorker> {

    private static final class InstanceHolder {
        static final MAAESCryptoWorker_Factory INSTANCE = new MAAESCryptoWorker_Factory();

        private InstanceHolder() {
        }
    }

    public static MAAESCryptoWorker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAAESCryptoWorker newInstance() {
        return new MAAESCryptoWorker();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAESCryptoWorker m2get() {
        return newInstance();
    }
}
