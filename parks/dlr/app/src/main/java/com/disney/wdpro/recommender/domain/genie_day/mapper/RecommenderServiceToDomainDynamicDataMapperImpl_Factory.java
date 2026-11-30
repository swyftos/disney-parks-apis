package com.disney.wdpro.recommender.domain.genie_day.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderServiceToDomainDynamicDataMapperImpl_Factory implements e<RecommenderServiceToDomainDynamicDataMapperImpl> {

    private static final class InstanceHolder {
        static final RecommenderServiceToDomainDynamicDataMapperImpl_Factory INSTANCE = new RecommenderServiceToDomainDynamicDataMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderServiceToDomainDynamicDataMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderServiceToDomainDynamicDataMapperImpl newInstance() {
        return new RecommenderServiceToDomainDynamicDataMapperImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceToDomainDynamicDataMapperImpl m269get() {
        return newInstance();
    }
}
