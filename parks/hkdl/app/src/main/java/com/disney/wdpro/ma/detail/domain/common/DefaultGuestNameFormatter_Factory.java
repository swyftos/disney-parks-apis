package com.disney.wdpro.ma.detail.domain.common;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class DefaultGuestNameFormatter_Factory implements e<DefaultGuestNameFormatter> {
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;

    private DefaultGuestNameFormatter_Factory(j<MagicAccessDynamicData<MADetailCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static DefaultGuestNameFormatter_Factory create(j<MagicAccessDynamicData<MADetailCMSDocument>> jVar) {
        return new DefaultGuestNameFormatter_Factory(jVar);
    }

    public static DefaultGuestNameFormatter newInstance(MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return new DefaultGuestNameFormatter(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultGuestNameFormatter m11get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
