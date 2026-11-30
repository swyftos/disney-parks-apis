package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class PassDetailsContentRepositoryImpl_Factory implements e<PassDetailsContentRepositoryImpl> {
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;

    private PassDetailsContentRepositoryImpl_Factory(j<MagicAccessDynamicData<MADetailCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static PassDetailsContentRepositoryImpl_Factory create(j<MagicAccessDynamicData<MADetailCMSDocument>> jVar) {
        return new PassDetailsContentRepositoryImpl_Factory(jVar);
    }

    public static PassDetailsContentRepositoryImpl newInstance(MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return new PassDetailsContentRepositoryImpl(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PassDetailsContentRepositoryImpl m16get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
