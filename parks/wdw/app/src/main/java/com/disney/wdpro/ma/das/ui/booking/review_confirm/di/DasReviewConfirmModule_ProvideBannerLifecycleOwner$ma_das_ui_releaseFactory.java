package com.disney.wdpro.ma.das.ui.booking.review_confirm.di;

import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmFragment;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes7.dex */
public final class DasReviewConfirmModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory implements e<u> {
    private final j<DasReviewConfirmFragment> fragmentProvider;
    private final DasReviewConfirmModule module;

    private DasReviewConfirmModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(DasReviewConfirmModule dasReviewConfirmModule, j<DasReviewConfirmFragment> jVar) {
        this.module = dasReviewConfirmModule;
        this.fragmentProvider = jVar;
    }

    public static DasReviewConfirmModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory create(DasReviewConfirmModule dasReviewConfirmModule, j<DasReviewConfirmFragment> jVar) {
        return new DasReviewConfirmModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(dasReviewConfirmModule, jVar);
    }

    public static u provideBannerLifecycleOwner$ma_das_ui_release(DasReviewConfirmModule dasReviewConfirmModule, DasReviewConfirmFragment dasReviewConfirmFragment) {
        return (u) i.e(dasReviewConfirmModule.provideBannerLifecycleOwner$ma_das_ui_release(dasReviewConfirmFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m83get() {
        return provideBannerLifecycleOwner$ma_das_ui_release(this.module, (DasReviewConfirmFragment) this.fragmentProvider.get());
    }
}
