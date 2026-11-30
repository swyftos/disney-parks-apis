package com.disney.wdpro.ma.detail.ui.errors;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailsErrorMessageContentRepositoryImpl_Factory implements e<MADetailsErrorMessageContentRepositoryImpl> {
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;

    private MADetailsErrorMessageContentRepositoryImpl_Factory(j<MagicAccessDynamicData<MADetailCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static MADetailsErrorMessageContentRepositoryImpl_Factory create(j<MagicAccessDynamicData<MADetailCMSDocument>> jVar) {
        return new MADetailsErrorMessageContentRepositoryImpl_Factory(jVar);
    }

    public static MADetailsErrorMessageContentRepositoryImpl newInstance(MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return new MADetailsErrorMessageContentRepositoryImpl(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailsErrorMessageContentRepositoryImpl m145get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
