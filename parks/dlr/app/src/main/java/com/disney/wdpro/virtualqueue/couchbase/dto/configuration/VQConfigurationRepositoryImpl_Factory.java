package com.disney.wdpro.virtualqueue.couchbase.dto.configuration;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQConfigurationRepositoryImpl_Factory implements e<VQConfigurationRepositoryImpl> {
    private final j<MagicAccessDynamicData<VQRawCmsConfiguration>> dynamicDataProvider;

    private VQConfigurationRepositoryImpl_Factory(j<MagicAccessDynamicData<VQRawCmsConfiguration>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static VQConfigurationRepositoryImpl_Factory create(j<MagicAccessDynamicData<VQRawCmsConfiguration>> jVar) {
        return new VQConfigurationRepositoryImpl_Factory(jVar);
    }

    public static VQConfigurationRepositoryImpl newInstance(MagicAccessDynamicData<VQRawCmsConfiguration> magicAccessDynamicData) {
        return new VQConfigurationRepositoryImpl(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VQConfigurationRepositoryImpl m177get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
