package com.disney.wdpro.recommender.domain.genie_day.reminder;

import com.disney.wdpro.recommender.domain.genie_day.reminder.service.RemoveReminderService;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class RecommenderVASReminderRepository_Factory implements e<RecommenderVASReminderRepository> {
    private final j<RemoveReminderService> removeReminderServiceProvider;

    private RecommenderVASReminderRepository_Factory(j<RemoveReminderService> jVar) {
        this.removeReminderServiceProvider = jVar;
    }

    public static RecommenderVASReminderRepository_Factory create(j<RemoveReminderService> jVar) {
        return new RecommenderVASReminderRepository_Factory(jVar);
    }

    public static RecommenderVASReminderRepository newInstance(RemoveReminderService removeReminderService) {
        return new RecommenderVASReminderRepository(removeReminderService);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderVASReminderRepository m273get() {
        return newInstance((RemoveReminderService) this.removeReminderServiceProvider.get());
    }
}
