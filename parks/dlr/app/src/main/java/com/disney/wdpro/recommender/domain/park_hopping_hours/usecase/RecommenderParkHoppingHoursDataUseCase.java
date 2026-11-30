package com.disney.wdpro.recommender.domain.park_hopping_hours.usecase;

import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H¦B¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursDataUseCase;", "", "invoke", "Lkotlin/Result;", "", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/model/ParkHoppingHours;", "date", "", "guestIds", "invoke-0E7RQCE", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderParkHoppingHoursDataUseCase {
    @Nullable
    /* JADX INFO: renamed from: invoke-0E7RQCE, reason: not valid java name */
    Object mo302invoke0E7RQCE(@NotNull String str, @NotNull List<String> list, @NotNull Continuation<? super Result<? extends List<ParkHoppingHours>>> continuation);
}
