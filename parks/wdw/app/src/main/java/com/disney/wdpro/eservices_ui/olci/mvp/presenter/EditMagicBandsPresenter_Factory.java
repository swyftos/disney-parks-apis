package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.olci.mvp.model.ReviewModel;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class EditMagicBandsPresenter_Factory implements jm0.e<EditMagicBandsPresenter> {
    private final j<ReviewModel> modelProvider;

    private EditMagicBandsPresenter_Factory(j<ReviewModel> jVar) {
        this.modelProvider = jVar;
    }

    public static EditMagicBandsPresenter_Factory create(j<ReviewModel> jVar) {
        return new EditMagicBandsPresenter_Factory(jVar);
    }

    public static EditMagicBandsPresenter newInstance(ReviewModel reviewModel) {
        return new EditMagicBandsPresenter(reviewModel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EditMagicBandsPresenter m163get() {
        return newInstance((ReviewModel) this.modelProvider.get());
    }
}
