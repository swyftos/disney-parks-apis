package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailsContentAccessor_Factory implements e<PassDetailsContentAccessor> {
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;

    private PassDetailsContentAccessor_Factory(j<MagicAccessDynamicData<MADetailCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static PassDetailsContentAccessor_Factory create(j<MagicAccessDynamicData<MADetailCMSDocument>> jVar) {
        return new PassDetailsContentAccessor_Factory(jVar);
    }

    public static PassDetailsContentAccessor newInstance(MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return new PassDetailsContentAccessor(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PassDetailsContentAccessor m15get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
