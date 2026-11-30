package com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderGpReminderUiItemFactoryProvider_Factory implements e<RecommenderGpReminderUiItemFactoryProvider> {

    private static final class InstanceHolder {
        static final RecommenderGpReminderUiItemFactoryProvider_Factory INSTANCE = new RecommenderGpReminderUiItemFactoryProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderGpReminderUiItemFactoryProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderGpReminderUiItemFactoryProvider newInstance() {
        return new RecommenderGpReminderUiItemFactoryProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderGpReminderUiItemFactoryProvider m65get() {
        return newInstance();
    }
}
