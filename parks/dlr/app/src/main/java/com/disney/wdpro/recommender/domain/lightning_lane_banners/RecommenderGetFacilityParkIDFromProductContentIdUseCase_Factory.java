package com.disney.wdpro.recommender.domain.lightning_lane_banners;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGetFacilityParkIDFromProductContentIdUseCase_Factory implements e<RecommenderGetFacilityParkIDFromProductContentIdUseCase> {

    private static final class InstanceHolder {
        static final RecommenderGetFacilityParkIDFromProductContentIdUseCase_Factory INSTANCE = new RecommenderGetFacilityParkIDFromProductContentIdUseCase_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderGetFacilityParkIDFromProductContentIdUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderGetFacilityParkIDFromProductContentIdUseCase newInstance() {
        return new RecommenderGetFacilityParkIDFromProductContentIdUseCase();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGetFacilityParkIDFromProductContentIdUseCase m292get() {
        return newInstance();
    }
}
