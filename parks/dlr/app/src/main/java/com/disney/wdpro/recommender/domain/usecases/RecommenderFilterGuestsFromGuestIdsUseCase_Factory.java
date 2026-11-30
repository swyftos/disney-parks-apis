package com.disney.wdpro.recommender.domain.usecases;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderFilterGuestsFromGuestIdsUseCase_Factory implements e<RecommenderFilterGuestsFromGuestIdsUseCase> {

    private static final class InstanceHolder {
        static final RecommenderFilterGuestsFromGuestIdsUseCase_Factory INSTANCE = new RecommenderFilterGuestsFromGuestIdsUseCase_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderFilterGuestsFromGuestIdsUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderFilterGuestsFromGuestIdsUseCase newInstance() {
        return new RecommenderFilterGuestsFromGuestIdsUseCase();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderFilterGuestsFromGuestIdsUseCase m313get() {
        return newInstance();
    }
}
