package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.hkdlcore.couchbase.HKDLConfigInfoRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ConfigChangeUseCase_Factory implements dl0.e<ConfigChangeUseCase> {
    private final j<HKDLConfigInfoRepository> configInfoRepositoryProvider;

    private ConfigChangeUseCase_Factory(j<HKDLConfigInfoRepository> jVar) {
        this.configInfoRepositoryProvider = jVar;
    }

    public static ConfigChangeUseCase_Factory create(j<HKDLConfigInfoRepository> jVar) {
        return new ConfigChangeUseCase_Factory(jVar);
    }

    public static ConfigChangeUseCase newInstance(HKDLConfigInfoRepository hKDLConfigInfoRepository) {
        return new ConfigChangeUseCase(hKDLConfigInfoRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfigChangeUseCase m107get() {
        return newInstance((HKDLConfigInfoRepository) this.configInfoRepositoryProvider.get());
    }
}
