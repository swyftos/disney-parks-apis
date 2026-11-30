package com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyAccessibilityMessageHelper_Factory implements e<DasBookingPartyAccessibilityMessageHelper> {
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataProvider;
    private final j<DasBookingPartyManager> partyManagerProvider;

    private DasBookingPartyAccessibilityMessageHelper_Factory(j<DasBookingPartyManager> jVar, j<MagicAccessDynamicData<DasCMSDocument>> jVar2) {
        this.partyManagerProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static DasBookingPartyAccessibilityMessageHelper_Factory create(j<DasBookingPartyManager> jVar, j<MagicAccessDynamicData<DasCMSDocument>> jVar2) {
        return new DasBookingPartyAccessibilityMessageHelper_Factory(jVar, jVar2);
    }

    public static DasBookingPartyAccessibilityMessageHelper newInstance(DasBookingPartyManager dasBookingPartyManager, MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData) {
        return new DasBookingPartyAccessibilityMessageHelper(dasBookingPartyManager, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingPartyAccessibilityMessageHelper m80get() {
        return newInstance((DasBookingPartyManager) this.partyManagerProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
