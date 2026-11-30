package com.disney.wdpro.ma.das.ui.booking.review_confirm.di;

import androidx.fragment.app.r;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmFragment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasReviewConfirmModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory implements e<r> {
    private final j<DasReviewConfirmFragment> fragmentProvider;
    private final DasReviewConfirmModule module;

    private DasReviewConfirmModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory(DasReviewConfirmModule dasReviewConfirmModule, j<DasReviewConfirmFragment> jVar) {
        this.module = dasReviewConfirmModule;
        this.fragmentProvider = jVar;
    }

    public static DasReviewConfirmModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory create(DasReviewConfirmModule dasReviewConfirmModule, j<DasReviewConfirmFragment> jVar) {
        return new DasReviewConfirmModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory(dasReviewConfirmModule, jVar);
    }

    public static r provideBannerParentActivity$ma_das_ui_release(DasReviewConfirmModule dasReviewConfirmModule, DasReviewConfirmFragment dasReviewConfirmFragment) {
        return (r) i.e(dasReviewConfirmModule.provideBannerParentActivity$ma_das_ui_release(dasReviewConfirmFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m122get() {
        return provideBannerParentActivity$ma_das_ui_release(this.module, (DasReviewConfirmFragment) this.fragmentProvider.get());
    }
}
