package com.disney.wdpro.recommender.core.interfaces;

import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/interfaces/RecommenderNavigationConfig;", "", "getPersonalScheduleDetailsIntent", "Landroid/content/Intent;", "personalScheduleItem", "Lcom/disney/wdpro/service/model/non_bookable/PersonalScheduleItem;", "getPersonalScheduleDetailsNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getNdreDetailsNavigationEntry", "ndreItem", "Lcom/disney/wdpro/service/model/non_dine_reservable_experience/NDREItem;", "getEECDetailsNavigationEntry", "eecId", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderNavigationConfig {
    @NotNull
    IntentNavigationEntry getEECDetailsNavigationEntry(@NotNull String eecId);

    @NotNull
    IntentNavigationEntry getNdreDetailsNavigationEntry(@NotNull NDREItem ndreItem);

    @NotNull
    Intent getPersonalScheduleDetailsIntent(@NotNull PersonalScheduleItem personalScheduleItem);

    @NotNull
    IntentNavigationEntry getPersonalScheduleDetailsNavigationEntry(@NotNull PersonalScheduleItem personalScheduleItem);
}
