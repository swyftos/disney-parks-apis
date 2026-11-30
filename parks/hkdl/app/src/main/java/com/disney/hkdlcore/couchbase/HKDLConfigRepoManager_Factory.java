package com.disney.hkdlcore.couchbase;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLConfigRepoManager_Factory implements e<HKDLConfigRepoManager> {
    private final j<HKDLConfigInfoRepository> configInfoRepositoryProvider;

    private HKDLConfigRepoManager_Factory(j<HKDLConfigInfoRepository> jVar) {
        this.configInfoRepositoryProvider = jVar;
    }

    public static HKDLConfigRepoManager_Factory create(j<HKDLConfigInfoRepository> jVar) {
        return new HKDLConfigRepoManager_Factory(jVar);
    }

    public static HKDLConfigRepoManager newInstance(HKDLConfigInfoRepository hKDLConfigInfoRepository) {
        return new HKDLConfigRepoManager(hKDLConfigInfoRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLConfigRepoManager m265get() {
        return newInstance((HKDLConfigInfoRepository) this.configInfoRepositoryProvider.get());
    }
}
