package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAGuestAccessibilityFocusHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.manager.MAPartySelectionAccessibilityManager;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyAccessibilityModule_ProvidePartySelectionAccessibilityManager$ma_das_ui_releaseFactory implements e<MAPartySelectionAccessibilityManager> {
    private final j<MAAccessibilityManager> accessibilityManagerProvider;
    private final j<MAGuestAccessibilityFocusHelper> focusHelperProvider;
    private final j<MAAccessibilityPartyMessageHelper> messageCreatorProvider;
    private final DasCancelPartyAccessibilityModule module;

    private DasCancelPartyAccessibilityModule_ProvidePartySelectionAccessibilityManager$ma_das_ui_releaseFactory(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, j<MAAccessibilityManager> jVar, j<MAGuestAccessibilityFocusHelper> jVar2, j<MAAccessibilityPartyMessageHelper> jVar3) {
        this.module = dasCancelPartyAccessibilityModule;
        this.accessibilityManagerProvider = jVar;
        this.focusHelperProvider = jVar2;
        this.messageCreatorProvider = jVar3;
    }

    public static DasCancelPartyAccessibilityModule_ProvidePartySelectionAccessibilityManager$ma_das_ui_releaseFactory create(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, j<MAAccessibilityManager> jVar, j<MAGuestAccessibilityFocusHelper> jVar2, j<MAAccessibilityPartyMessageHelper> jVar3) {
        return new DasCancelPartyAccessibilityModule_ProvidePartySelectionAccessibilityManager$ma_das_ui_releaseFactory(dasCancelPartyAccessibilityModule, jVar, jVar2, jVar3);
    }

    public static MAPartySelectionAccessibilityManager providePartySelectionAccessibilityManager$ma_das_ui_release(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, MAAccessibilityManager mAAccessibilityManager, MAGuestAccessibilityFocusHelper mAGuestAccessibilityFocusHelper, MAAccessibilityPartyMessageHelper mAAccessibilityPartyMessageHelper) {
        return (MAPartySelectionAccessibilityManager) i.e(dasCancelPartyAccessibilityModule.providePartySelectionAccessibilityManager$ma_das_ui_release(mAAccessibilityManager, mAGuestAccessibilityFocusHelper, mAAccessibilityPartyMessageHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPartySelectionAccessibilityManager m137get() {
        return providePartySelectionAccessibilityManager$ma_das_ui_release(this.module, (MAAccessibilityManager) this.accessibilityManagerProvider.get(), (MAGuestAccessibilityFocusHelper) this.focusHelperProvider.get(), (MAAccessibilityPartyMessageHelper) this.messageCreatorProvider.get());
    }
}
