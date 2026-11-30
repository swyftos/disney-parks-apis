package com.disney.wdpro.recommender.domain.park_hopping_hours;

import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursRepository;", "", "get", "Lkotlin/Result;", "", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/model/ParkHoppingHours;", "params", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursParams;", "get-gIAlu-s", "(Lcom/disney/wdpro/recommender/domain/park_hopping_hours/RecommenderParkHoppingHoursParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderParkHoppingHoursRepository {
    @Nullable
    /* JADX INFO: renamed from: get-gIAlu-s, reason: not valid java name */
    Object mo300getgIAlus(@NotNull RecommenderParkHoppingHoursParams recommenderParkHoppingHoursParams, @NotNull Continuation<? super Result<? extends List<ParkHoppingHours>>> continuation);
}
