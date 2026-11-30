package com.disney.wdpro.recommender.domain.genie_day.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderServiceToDomainGpPurchaseReminderSectionMapper_Factory implements e<RecommenderServiceToDomainGpPurchaseReminderSectionMapper> {

    private static final class InstanceHolder {
        static final RecommenderServiceToDomainGpPurchaseReminderSectionMapper_Factory INSTANCE = new RecommenderServiceToDomainGpPurchaseReminderSectionMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderServiceToDomainGpPurchaseReminderSectionMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderServiceToDomainGpPurchaseReminderSectionMapper newInstance() {
        return new RecommenderServiceToDomainGpPurchaseReminderSectionMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderServiceToDomainGpPurchaseReminderSectionMapper m270get() {
        return newInstance();
    }
}
