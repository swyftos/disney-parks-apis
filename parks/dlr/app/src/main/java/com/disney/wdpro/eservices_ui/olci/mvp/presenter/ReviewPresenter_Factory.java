package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.olci.mvp.model.ReviewModel;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewAdapter;
import com.disney.wdpro.eservices_ui.olci.utils.ResortCacheUtils;
import com.disney.wdpro.itinerary_cache.domain.interactor.UpdateItineraryItemInteractor;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewPresenter_Factory implements tk0.e<ReviewPresenter> {
    private final j<AccessManager> accessManagerProvider;
    private final j<ReviewAdapter> adapterProvider;
    private final j<ReviewModel> modelProvider;
    private final j<ResortCacheUtils> resortCacheUtilsProvider;
    private final j<UpdateItineraryItemInteractor> updateItineraryItemInteractorProvider;

    private ReviewPresenter_Factory(j<ReviewModel> jVar, j<ReviewAdapter> jVar2, j<UpdateItineraryItemInteractor> jVar3, j<ResortCacheUtils> jVar4, j<AccessManager> jVar5) {
        this.modelProvider = jVar;
        this.adapterProvider = jVar2;
        this.updateItineraryItemInteractorProvider = jVar3;
        this.resortCacheUtilsProvider = jVar4;
        this.accessManagerProvider = jVar5;
    }

    public static ReviewPresenter_Factory create(j<ReviewModel> jVar, j<ReviewAdapter> jVar2, j<UpdateItineraryItemInteractor> jVar3, j<ResortCacheUtils> jVar4, j<AccessManager> jVar5) {
        return new ReviewPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ReviewPresenter newInstance(ReviewModel reviewModel, ReviewAdapter reviewAdapter, UpdateItineraryItemInteractor updateItineraryItemInteractor, ResortCacheUtils resortCacheUtils, AccessManager accessManager) {
        return new ReviewPresenter(reviewModel, reviewAdapter, updateItineraryItemInteractor, resortCacheUtils, accessManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewPresenter m267get() {
        return newInstance((ReviewModel) this.modelProvider.get(), (ReviewAdapter) this.adapterProvider.get(), (UpdateItineraryItemInteractor) this.updateItineraryItemInteractorProvider.get(), (ResortCacheUtils) this.resortCacheUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get());
    }
}
