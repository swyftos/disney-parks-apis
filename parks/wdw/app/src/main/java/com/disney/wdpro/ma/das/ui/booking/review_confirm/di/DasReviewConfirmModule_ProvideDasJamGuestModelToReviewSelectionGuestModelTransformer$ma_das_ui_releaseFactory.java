package com.disney.wdpro.ma.das.ui.booking.review_confirm.di;

import com.disney.wdpro.ma.das.ui.booking.review_confirm.model.DasJamGuestModelToReviewSelectionGuestModelTransformer;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes7.dex */
public final class DasReviewConfirmModule_ProvideDasJamGuestModelToReviewSelectionGuestModelTransformer$ma_das_ui_releaseFactory implements e<DasJamGuestModelToReviewSelectionGuestModelTransformer> {
    private final DasReviewConfirmModule module;

    private DasReviewConfirmModule_ProvideDasJamGuestModelToReviewSelectionGuestModelTransformer$ma_das_ui_releaseFactory(DasReviewConfirmModule dasReviewConfirmModule) {
        this.module = dasReviewConfirmModule;
    }

    public static DasReviewConfirmModule_ProvideDasJamGuestModelToReviewSelectionGuestModelTransformer$ma_das_ui_releaseFactory create(DasReviewConfirmModule dasReviewConfirmModule) {
        return new DasReviewConfirmModule_ProvideDasJamGuestModelToReviewSelectionGuestModelTransformer$ma_das_ui_releaseFactory(dasReviewConfirmModule);
    }

    public static DasJamGuestModelToReviewSelectionGuestModelTransformer provideDasJamGuestModelToReviewSelectionGuestModelTransformer$ma_das_ui_release(DasReviewConfirmModule dasReviewConfirmModule) {
        return (DasJamGuestModelToReviewSelectionGuestModelTransformer) i.e(dasReviewConfirmModule.provideDasJamGuestModelToReviewSelectionGuestModelTransformer$ma_das_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamGuestModelToReviewSelectionGuestModelTransformer m86get() {
        return provideDasJamGuestModelToReviewSelectionGuestModelTransformer$ma_das_ui_release(this.module);
    }
}
