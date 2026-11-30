package com.disney.wdpro.recommender.cms.reminder_cards;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderReminderCardContentMapper_Factory implements e<RecommenderReminderCardContentMapper> {

    private static final class InstanceHolder {
        static final RecommenderReminderCardContentMapper_Factory INSTANCE = new RecommenderReminderCardContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderReminderCardContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderReminderCardContentMapper newInstance() {
        return new RecommenderReminderCardContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderReminderCardContentMapper m37get() {
        return newInstance();
    }
}
