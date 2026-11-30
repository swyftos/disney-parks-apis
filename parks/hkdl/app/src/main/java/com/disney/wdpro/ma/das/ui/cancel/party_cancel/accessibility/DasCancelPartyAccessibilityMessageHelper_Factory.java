package com.disney.wdpro.ma.das.ui.cancel.party_cancel.accessibility;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager.DasCancelPartyManager;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyAccessibilityMessageHelper_Factory implements e<DasCancelPartyAccessibilityMessageHelper> {
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataProvider;
    private final j<DasCancelPartyManager> partyManagerProvider;

    private DasCancelPartyAccessibilityMessageHelper_Factory(j<DasCancelPartyManager> jVar, j<MagicAccessDynamicData<DasCMSDocument>> jVar2) {
        this.partyManagerProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static DasCancelPartyAccessibilityMessageHelper_Factory create(j<DasCancelPartyManager> jVar, j<MagicAccessDynamicData<DasCMSDocument>> jVar2) {
        return new DasCancelPartyAccessibilityMessageHelper_Factory(jVar, jVar2);
    }

    public static DasCancelPartyAccessibilityMessageHelper newInstance(DasCancelPartyManager dasCancelPartyManager, MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData) {
        return new DasCancelPartyAccessibilityMessageHelper(dasCancelPartyManager, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyAccessibilityMessageHelper m131get() {
        return newInstance((DasCancelPartyManager) this.partyManagerProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
