package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAGuestAccessibilityFocusHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.manager.MAPartySelectionAccessibilityManager;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyAccessibilityModule_ProvidePartySelectionAccessibilityManager$ma_das_ui_releaseFactory implements e<MAPartySelectionAccessibilityManager> {
    private final j<MAAccessibilityManager> accessibilityManagerProvider;
    private final j<MAGuestAccessibilityFocusHelper> focusHelperProvider;
    private final j<MAAccessibilityPartyMessageHelper> messageCreatorProvider;
    private final DasBookingPartyAccessibilityModule module;

    private DasBookingPartyAccessibilityModule_ProvidePartySelectionAccessibilityManager$ma_das_ui_releaseFactory(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, j<MAAccessibilityManager> jVar, j<MAGuestAccessibilityFocusHelper> jVar2, j<MAAccessibilityPartyMessageHelper> jVar3) {
        this.module = dasBookingPartyAccessibilityModule;
        this.accessibilityManagerProvider = jVar;
        this.focusHelperProvider = jVar2;
        this.messageCreatorProvider = jVar3;
    }

    public static DasBookingPartyAccessibilityModule_ProvidePartySelectionAccessibilityManager$ma_das_ui_releaseFactory create(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, j<MAAccessibilityManager> jVar, j<MAGuestAccessibilityFocusHelper> jVar2, j<MAAccessibilityPartyMessageHelper> jVar3) {
        return new DasBookingPartyAccessibilityModule_ProvidePartySelectionAccessibilityManager$ma_das_ui_releaseFactory(dasBookingPartyAccessibilityModule, jVar, jVar2, jVar3);
    }

    public static MAPartySelectionAccessibilityManager providePartySelectionAccessibilityManager$ma_das_ui_release(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, MAAccessibilityManager mAAccessibilityManager, MAGuestAccessibilityFocusHelper mAGuestAccessibilityFocusHelper, MAAccessibilityPartyMessageHelper mAAccessibilityPartyMessageHelper) {
        return (MAPartySelectionAccessibilityManager) i.e(dasBookingPartyAccessibilityModule.providePartySelectionAccessibilityManager$ma_das_ui_release(mAAccessibilityManager, mAGuestAccessibilityFocusHelper, mAAccessibilityPartyMessageHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPartySelectionAccessibilityManager m88get() {
        return providePartySelectionAccessibilityManager$ma_das_ui_release(this.module, (MAAccessibilityManager) this.accessibilityManagerProvider.get(), (MAGuestAccessibilityFocusHelper) this.focusHelperProvider.get(), (MAAccessibilityPartyMessageHelper) this.messageCreatorProvider.get());
    }
}
