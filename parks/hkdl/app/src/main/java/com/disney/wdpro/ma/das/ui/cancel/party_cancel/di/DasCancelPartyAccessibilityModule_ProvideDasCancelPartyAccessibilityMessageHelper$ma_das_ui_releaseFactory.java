package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.accessibility.DasCancelPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager.DasCancelPartyManager;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyAccessibilityModule_ProvideDasCancelPartyAccessibilityMessageHelper$ma_das_ui_releaseFactory implements e<DasCancelPartyAccessibilityMessageHelper> {
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataProvider;
    private final DasCancelPartyAccessibilityModule module;
    private final j<DasCancelPartyManager> partyManagerProvider;

    private DasCancelPartyAccessibilityModule_ProvideDasCancelPartyAccessibilityMessageHelper$ma_das_ui_releaseFactory(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, j<DasCancelPartyManager> jVar, j<MagicAccessDynamicData<DasCMSDocument>> jVar2) {
        this.module = dasCancelPartyAccessibilityModule;
        this.partyManagerProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static DasCancelPartyAccessibilityModule_ProvideDasCancelPartyAccessibilityMessageHelper$ma_das_ui_releaseFactory create(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, j<DasCancelPartyManager> jVar, j<MagicAccessDynamicData<DasCMSDocument>> jVar2) {
        return new DasCancelPartyAccessibilityModule_ProvideDasCancelPartyAccessibilityMessageHelper$ma_das_ui_releaseFactory(dasCancelPartyAccessibilityModule, jVar, jVar2);
    }

    public static DasCancelPartyAccessibilityMessageHelper provideDasCancelPartyAccessibilityMessageHelper$ma_das_ui_release(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, DasCancelPartyManager dasCancelPartyManager, MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData) {
        return (DasCancelPartyAccessibilityMessageHelper) i.e(dasCancelPartyAccessibilityModule.provideDasCancelPartyAccessibilityMessageHelper$ma_das_ui_release(dasCancelPartyManager, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasCancelPartyAccessibilityMessageHelper m134get() {
        return provideDasCancelPartyAccessibilityMessageHelper$ma_das_ui_release(this.module, (DasCancelPartyManager) this.partyManagerProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
