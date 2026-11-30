package com.disney.wdpro.ma.detail.domain.common;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class DlrGuestNameFormatter_Factory implements e<DlrGuestNameFormatter> {
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;

    private DlrGuestNameFormatter_Factory(j<MagicAccessDynamicData<MADetailCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static DlrGuestNameFormatter_Factory create(j<MagicAccessDynamicData<MADetailCMSDocument>> jVar) {
        return new DlrGuestNameFormatter_Factory(jVar);
    }

    public static DlrGuestNameFormatter newInstance(MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return new DlrGuestNameFormatter(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DlrGuestNameFormatter m12get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
