package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility.DasBookingPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyAccessibilityModule_ProvideMAAccessibilityMessageHelper$ma_das_ui_releaseFactory implements e<MAAccessibilityPartyMessageHelper> {
    private final j<DasBookingPartyAccessibilityMessageHelper> helperProvider;
    private final DasBookingPartyAccessibilityModule module;

    private DasBookingPartyAccessibilityModule_ProvideMAAccessibilityMessageHelper$ma_das_ui_releaseFactory(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, j<DasBookingPartyAccessibilityMessageHelper> jVar) {
        this.module = dasBookingPartyAccessibilityModule;
        this.helperProvider = jVar;
    }

    public static DasBookingPartyAccessibilityModule_ProvideMAAccessibilityMessageHelper$ma_das_ui_releaseFactory create(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, j<DasBookingPartyAccessibilityMessageHelper> jVar) {
        return new DasBookingPartyAccessibilityModule_ProvideMAAccessibilityMessageHelper$ma_das_ui_releaseFactory(dasBookingPartyAccessibilityModule, jVar);
    }

    public static MAAccessibilityPartyMessageHelper provideMAAccessibilityMessageHelper$ma_das_ui_release(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, DasBookingPartyAccessibilityMessageHelper dasBookingPartyAccessibilityMessageHelper) {
        return (MAAccessibilityPartyMessageHelper) i.e(dasBookingPartyAccessibilityModule.provideMAAccessibilityMessageHelper$ma_das_ui_release(dasBookingPartyAccessibilityMessageHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityPartyMessageHelper m87get() {
        return provideMAAccessibilityMessageHelper$ma_das_ui_release(this.module, (DasBookingPartyAccessibilityMessageHelper) this.helperProvider.get());
    }
}
