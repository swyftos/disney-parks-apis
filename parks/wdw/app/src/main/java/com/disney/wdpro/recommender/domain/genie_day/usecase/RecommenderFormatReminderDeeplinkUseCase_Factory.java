package com.disney.wdpro.recommender.domain.genie_day.usecase;

import jm0.e;

/* JADX INFO: loaded from: classes25.dex */
public final class RecommenderFormatReminderDeeplinkUseCase_Factory implements e<RecommenderFormatReminderDeeplinkUseCase> {

    private static final class InstanceHolder {
        static final RecommenderFormatReminderDeeplinkUseCase_Factory INSTANCE = new RecommenderFormatReminderDeeplinkUseCase_Factory();

        private InstanceHolder() {
        }
    }

    public static RecommenderFormatReminderDeeplinkUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecommenderFormatReminderDeeplinkUseCase newInstance() {
        return new RecommenderFormatReminderDeeplinkUseCase();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderFormatReminderDeeplinkUseCase m276get() {
        return newInstance();
    }
}
