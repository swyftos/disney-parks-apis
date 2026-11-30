package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.accessibility.DasCancelPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyAccessibilityModule_ProvideMAAccessibilityMessageHelper$ma_das_ui_releaseFactory implements e<MAAccessibilityPartyMessageHelper> {
    private final j<DasCancelPartyAccessibilityMessageHelper> helperProvider;
    private final DasCancelPartyAccessibilityModule module;

    private DasCancelPartyAccessibilityModule_ProvideMAAccessibilityMessageHelper$ma_das_ui_releaseFactory(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, j<DasCancelPartyAccessibilityMessageHelper> jVar) {
        this.module = dasCancelPartyAccessibilityModule;
        this.helperProvider = jVar;
    }

    public static DasCancelPartyAccessibilityModule_ProvideMAAccessibilityMessageHelper$ma_das_ui_releaseFactory create(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, j<DasCancelPartyAccessibilityMessageHelper> jVar) {
        return new DasCancelPartyAccessibilityModule_ProvideMAAccessibilityMessageHelper$ma_das_ui_releaseFactory(dasCancelPartyAccessibilityModule, jVar);
    }

    public static MAAccessibilityPartyMessageHelper provideMAAccessibilityMessageHelper$ma_das_ui_release(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, DasCancelPartyAccessibilityMessageHelper dasCancelPartyAccessibilityMessageHelper) {
        return (MAAccessibilityPartyMessageHelper) i.e(dasCancelPartyAccessibilityModule.provideMAAccessibilityMessageHelper$ma_das_ui_release(dasCancelPartyAccessibilityMessageHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityPartyMessageHelper m136get() {
        return provideMAAccessibilityMessageHelper$ma_das_ui_release(this.module, (DasCancelPartyAccessibilityMessageHelper) this.helperProvider.get());
    }
}
