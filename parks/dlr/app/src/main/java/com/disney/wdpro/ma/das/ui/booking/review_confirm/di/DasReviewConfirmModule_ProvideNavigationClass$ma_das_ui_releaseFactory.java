package com.disney.wdpro.ma.das.ui.booking.review_confirm.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasReviewConfirmModule_ProvideNavigationClass$ma_das_ui_releaseFactory implements e<Class<?>> {
    private final DasReviewConfirmModule module;

    private DasReviewConfirmModule_ProvideNavigationClass$ma_das_ui_releaseFactory(DasReviewConfirmModule dasReviewConfirmModule) {
        this.module = dasReviewConfirmModule;
    }

    public static DasReviewConfirmModule_ProvideNavigationClass$ma_das_ui_releaseFactory create(DasReviewConfirmModule dasReviewConfirmModule) {
        return new DasReviewConfirmModule_ProvideNavigationClass$ma_das_ui_releaseFactory(dasReviewConfirmModule);
    }

    public static Class<?> provideNavigationClass$ma_das_ui_release(DasReviewConfirmModule dasReviewConfirmModule) {
        return (Class) i.e(dasReviewConfirmModule.provideNavigationClass$ma_das_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Class<?> m88get() {
        return provideNavigationClass$ma_das_ui_release(this.module);
    }
}
