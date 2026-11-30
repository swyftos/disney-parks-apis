package com.disney.wdpro.ma.das.ui.booking.review_confirm.di;

import com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmFragment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasReviewConfirmModule_ProvideCallingClass$ma_das_ui_releaseFactory implements e<String> {
    private final j<DasReviewConfirmFragment> fragmentProvider;
    private final DasReviewConfirmModule module;

    private DasReviewConfirmModule_ProvideCallingClass$ma_das_ui_releaseFactory(DasReviewConfirmModule dasReviewConfirmModule, j<DasReviewConfirmFragment> jVar) {
        this.module = dasReviewConfirmModule;
        this.fragmentProvider = jVar;
    }

    public static DasReviewConfirmModule_ProvideCallingClass$ma_das_ui_releaseFactory create(DasReviewConfirmModule dasReviewConfirmModule, j<DasReviewConfirmFragment> jVar) {
        return new DasReviewConfirmModule_ProvideCallingClass$ma_das_ui_releaseFactory(dasReviewConfirmModule, jVar);
    }

    public static String provideCallingClass$ma_das_ui_release(DasReviewConfirmModule dasReviewConfirmModule, DasReviewConfirmFragment dasReviewConfirmFragment) {
        return (String) i.e(dasReviewConfirmModule.provideCallingClass$ma_das_ui_release(dasReviewConfirmFragment));
    }

    public String get() {
        return provideCallingClass$ma_das_ui_release(this.module, (DasReviewConfirmFragment) this.fragmentProvider.get());
    }
}
