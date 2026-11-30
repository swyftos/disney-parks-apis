package com.disney.wdpro.ma.orion.ui.errors;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionErrorMessageContentRepositoryImpl_Factory implements e<OrionErrorMessageContentRepositoryImpl> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> documentDaoProvider;

    private OrionErrorMessageContentRepositoryImpl_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar) {
        this.documentDaoProvider = jVar;
    }

    public static OrionErrorMessageContentRepositoryImpl_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar) {
        return new OrionErrorMessageContentRepositoryImpl_Factory(jVar);
    }

    public static OrionErrorMessageContentRepositoryImpl newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return new OrionErrorMessageContentRepositoryImpl(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionErrorMessageContentRepositoryImpl m222get() {
        return newInstance((MagicAccessDynamicData) this.documentDaoProvider.get());
    }
}
