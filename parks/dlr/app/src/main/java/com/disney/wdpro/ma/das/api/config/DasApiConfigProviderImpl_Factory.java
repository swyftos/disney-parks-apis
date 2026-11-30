package com.disney.wdpro.ma.das.api.config;

import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsConfigDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class DasApiConfigProviderImpl_Factory implements e<DasApiConfigProviderImpl> {
    private final j<MagicAccessDynamicData<FdsConfigDocument>> configDynamicDataProvider;
    private final j<a> versionUtilsProvider;

    private DasApiConfigProviderImpl_Factory(j<MagicAccessDynamicData<FdsConfigDocument>> jVar, j<a> jVar2) {
        this.configDynamicDataProvider = jVar;
        this.versionUtilsProvider = jVar2;
    }

    public static DasApiConfigProviderImpl_Factory create(j<MagicAccessDynamicData<FdsConfigDocument>> jVar, j<a> jVar2) {
        return new DasApiConfigProviderImpl_Factory(jVar, jVar2);
    }

    public static DasApiConfigProviderImpl newInstance(MagicAccessDynamicData<FdsConfigDocument> magicAccessDynamicData, a aVar) {
        return new DasApiConfigProviderImpl(magicAccessDynamicData, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasApiConfigProviderImpl m5get() {
        return newInstance((MagicAccessDynamicData) this.configDynamicDataProvider.get(), (a) this.versionUtilsProvider.get());
    }
}
