package com.disney.wdpro.recommender.domain.genie_day.reminder.service;

import com.disney.wdpro.recommender.services.RecommenderServiceApi;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RemoveReminderServiceImpl_Factory implements e<RemoveReminderServiceImpl> {
    private final j<RecommenderServiceApi> apiProvider;

    private RemoveReminderServiceImpl_Factory(j<RecommenderServiceApi> jVar) {
        this.apiProvider = jVar;
    }

    public static RemoveReminderServiceImpl_Factory create(j<RecommenderServiceApi> jVar) {
        return new RemoveReminderServiceImpl_Factory(jVar);
    }

    public static RemoveReminderServiceImpl newInstance(RecommenderServiceApi recommenderServiceApi) {
        return new RemoveReminderServiceImpl(recommenderServiceApi);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoveReminderServiceImpl m275get() {
        return newInstance((RecommenderServiceApi) this.apiProvider.get());
    }
}
