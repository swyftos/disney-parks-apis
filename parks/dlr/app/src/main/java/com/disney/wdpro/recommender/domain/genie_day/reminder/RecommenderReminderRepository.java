package com.disney.wdpro.recommender.domain.genie_day.reminder;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderReminderType;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/reminder/RecommenderReminderRepository;", "", "removeReminder", "Lkotlin/Result;", "", RecommenderThemerConstants.TYPE, "Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderReminderType;", "genieDate", "Ljava/time/LocalDate;", "removeReminder-0E7RQCE", "(Lcom/disney/wdpro/recommender/domain/genie_day/model/RecommenderReminderType;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderReminderRepository {
    @Nullable
    /* JADX INFO: renamed from: removeReminder-0E7RQCE, reason: not valid java name */
    Object mo272removeReminder0E7RQCE(@NotNull RecommenderReminderType recommenderReminderType, @NotNull LocalDate localDate, @NotNull Continuation<? super Result<Unit>> continuation);
}
