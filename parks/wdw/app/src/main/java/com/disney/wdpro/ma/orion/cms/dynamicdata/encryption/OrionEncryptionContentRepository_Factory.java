package com.disney.wdpro.ma.orion.cms.dynamicdata.encryption;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSEncryptionDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
public final class OrionEncryptionContentRepository_Factory implements e<OrionEncryptionContentRepository> {
    private final j<MagicAccessDynamicData<OrionCMSEncryptionDocument>> dynamicDataDaoProvider;

    private OrionEncryptionContentRepository_Factory(j<MagicAccessDynamicData<OrionCMSEncryptionDocument>> jVar) {
        this.dynamicDataDaoProvider = jVar;
    }

    public static OrionEncryptionContentRepository_Factory create(j<MagicAccessDynamicData<OrionCMSEncryptionDocument>> jVar) {
        return new OrionEncryptionContentRepository_Factory(jVar);
    }

    public static OrionEncryptionContentRepository newInstance(MagicAccessDynamicData<OrionCMSEncryptionDocument> magicAccessDynamicData) {
        return new OrionEncryptionContentRepository(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEncryptionContentRepository m184get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get());
    }
}
