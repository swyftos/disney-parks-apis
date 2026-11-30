package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility.DasBookingPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyAccessibilityModule_ProvideDasBookingPartyAccessibilityMessageHelper$ma_das_ui_releaseFactory implements e<DasBookingPartyAccessibilityMessageHelper> {
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataProvider;
    private final DasBookingPartyAccessibilityModule module;
    private final j<DasBookingPartyManager> partyManagerProvider;

    private DasBookingPartyAccessibilityModule_ProvideDasBookingPartyAccessibilityMessageHelper$ma_das_ui_releaseFactory(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, j<DasBookingPartyManager> jVar, j<MagicAccessDynamicData<DasCMSDocument>> jVar2) {
        this.module = dasBookingPartyAccessibilityModule;
        this.partyManagerProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static DasBookingPartyAccessibilityModule_ProvideDasBookingPartyAccessibilityMessageHelper$ma_das_ui_releaseFactory create(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, j<DasBookingPartyManager> jVar, j<MagicAccessDynamicData<DasCMSDocument>> jVar2) {
        return new DasBookingPartyAccessibilityModule_ProvideDasBookingPartyAccessibilityMessageHelper$ma_das_ui_releaseFactory(dasBookingPartyAccessibilityModule, jVar, jVar2);
    }

    public static DasBookingPartyAccessibilityMessageHelper provideDasBookingPartyAccessibilityMessageHelper$ma_das_ui_release(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, DasBookingPartyManager dasBookingPartyManager, MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData) {
        return (DasBookingPartyAccessibilityMessageHelper) i.e(dasBookingPartyAccessibilityModule.provideDasBookingPartyAccessibilityMessageHelper$ma_das_ui_release(dasBookingPartyManager, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingPartyAccessibilityMessageHelper m85get() {
        return provideDasBookingPartyAccessibilityMessageHelper$ma_das_ui_release(this.module, (DasBookingPartyManager) this.partyManagerProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
