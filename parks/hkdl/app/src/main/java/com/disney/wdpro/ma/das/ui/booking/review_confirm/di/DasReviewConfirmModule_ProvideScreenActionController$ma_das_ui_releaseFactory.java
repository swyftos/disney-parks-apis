package com.disney.wdpro.ma.das.ui.booking.review_confirm.di;

import com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmFragment;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasReviewConfirmModule_ProvideScreenActionController$ma_das_ui_releaseFactory implements e<MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>>> {
    private final j<DasReviewConfirmFragment> fragmentProvider;
    private final DasReviewConfirmModule module;

    private DasReviewConfirmModule_ProvideScreenActionController$ma_das_ui_releaseFactory(DasReviewConfirmModule dasReviewConfirmModule, j<DasReviewConfirmFragment> jVar) {
        this.module = dasReviewConfirmModule;
        this.fragmentProvider = jVar;
    }

    public static DasReviewConfirmModule_ProvideScreenActionController$ma_das_ui_releaseFactory create(DasReviewConfirmModule dasReviewConfirmModule, j<DasReviewConfirmFragment> jVar) {
        return new DasReviewConfirmModule_ProvideScreenActionController$ma_das_ui_releaseFactory(dasReviewConfirmModule, jVar);
    }

    public static MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> provideScreenActionController$ma_das_ui_release(DasReviewConfirmModule dasReviewConfirmModule, DasReviewConfirmFragment dasReviewConfirmFragment) {
        return (MAGraphActionController) i.e(dasReviewConfirmModule.provideScreenActionController$ma_das_ui_release(dasReviewConfirmFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> m127get() {
        return provideScreenActionController$ma_das_ui_release(this.module, (DasReviewConfirmFragment) this.fragmentProvider.get());
    }
}
