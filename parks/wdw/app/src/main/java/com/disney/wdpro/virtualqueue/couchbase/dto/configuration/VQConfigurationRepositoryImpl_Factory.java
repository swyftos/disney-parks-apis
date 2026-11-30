package com.disney.wdpro.virtualqueue.couchbase.dto.configuration;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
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
    public VQConfigurationRepositoryImpl m80get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
