package com.disney.hkdlreservation.domain;

import com.disney.hkdlcore.couchbase.HKDLConfigInfoRepository;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ConfigInfoUseCase_Factory implements e<ConfigInfoUseCase> {
    private final j<HKDLConfigInfoRepository> configInfoRepositoryProvider;

    private ConfigInfoUseCase_Factory(j<HKDLConfigInfoRepository> jVar) {
        this.configInfoRepositoryProvider = jVar;
    }

    public static ConfigInfoUseCase_Factory create(j<HKDLConfigInfoRepository> jVar) {
        return new ConfigInfoUseCase_Factory(jVar);
    }

    public static ConfigInfoUseCase newInstance(HKDLConfigInfoRepository hKDLConfigInfoRepository) {
        return new ConfigInfoUseCase(hKDLConfigInfoRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfigInfoUseCase m71get() {
        return newInstance((HKDLConfigInfoRepository) this.configInfoRepositoryProvider.get());
    }
}
