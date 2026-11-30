package com.disney.wdpro.recommender.cms.reminder_cards;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderGpPurchaseReminderMenuMapper_Factory implements e<RecommenderGpPurchaseReminderMenuMapper> {

    private static final class InstanceHolder {
        static final RecommenderGpPurchaseReminderMenuMapper_Factory INSTANCE = new RecommenderGpPurchaseReminderMenuMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderGpPurchaseReminderMenuMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderGpPurchaseReminderMenuMapper newInstance() {
        return new RecommenderGpPurchaseReminderMenuMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGpPurchaseReminderMenuMapper m33get() {
        return newInstance();
    }
}
