package com.disney.wdpro.ma.crypto.workers;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class MARSACryptoWorker_Factory implements e<MARSACryptoWorker> {

    private static final class InstanceHolder {
        static final MARSACryptoWorker_Factory INSTANCE = new MARSACryptoWorker_Factory();

        private InstanceHolder() {
        }
    }

    public static MARSACryptoWorker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MARSACryptoWorker newInstance() {
        return new MARSACryptoWorker();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MARSACryptoWorker m2get() {
        return newInstance();
    }
}
