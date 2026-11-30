package com.disney.wdpro.recommender.core.di.genie_day.recommended_activities;

import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContentDAO;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContentRepository;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/recommended_activities/RecommenderReminderRepositoryBindings;", "", "<init>", "()V", "bindRecommenderReminderRepository", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentRepository;", "vasGenieDayRepository", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContentDAO;", "bindRecommenderReminderRepository$recommender_lib_release", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RecommenderReminderRepositoryBindings {
    public static final int $stable = 0;

    @NotNull
    public abstract RecommenderReminderCardContentRepository bindRecommenderReminderRepository$recommender_lib_release(@NotNull RecommenderReminderCardContentDAO vasGenieDayRepository);
}
