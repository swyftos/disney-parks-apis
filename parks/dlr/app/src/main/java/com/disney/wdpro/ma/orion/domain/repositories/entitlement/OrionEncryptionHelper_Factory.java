package com.disney.wdpro.ma.orion.domain.repositories.entitlement;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.crypto.workers.MAAESCryptoWorker;
import com.disney.wdpro.ma.crypto.workers.MARSACryptoWorker;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionEncryptionHelper_Factory implements e<OrionEncryptionHelper> {
    private final j<MAAESCryptoWorker> aesEncryptionWorkerProvider;
    private final j<o> crashHelperProvider;
    private final j<MARSACryptoWorker> rsaEncryptionWorkerProvider;

    private OrionEncryptionHelper_Factory(j<MARSACryptoWorker> jVar, j<MAAESCryptoWorker> jVar2, j<o> jVar3) {
        this.rsaEncryptionWorkerProvider = jVar;
        this.aesEncryptionWorkerProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static OrionEncryptionHelper_Factory create(j<MARSACryptoWorker> jVar, j<MAAESCryptoWorker> jVar2, j<o> jVar3) {
        return new OrionEncryptionHelper_Factory(jVar, jVar2, jVar3);
    }

    public static OrionEncryptionHelper newInstance(MARSACryptoWorker mARSACryptoWorker, MAAESCryptoWorker mAAESCryptoWorker, o oVar) {
        return new OrionEncryptionHelper(mARSACryptoWorker, mAAESCryptoWorker, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEncryptionHelper m33get() {
        return newInstance((MARSACryptoWorker) this.rsaEncryptionWorkerProvider.get(), (MAAESCryptoWorker) this.aesEncryptionWorkerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
