package com.disney.wdpro.recommender.domain.genie_day;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDayRepository;", "", "get", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "params", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMyDayDataParams;", "useCache", "", "get-0E7RQCE", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMyDayDataParams;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderGenieDayRepository {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: get-0E7RQCE$default, reason: not valid java name */
    static /* synthetic */ Object m262get0E7RQCE$default(RecommenderGenieDayRepository recommenderGenieDayRepository, RecommenderMyDayDataParams recommenderMyDayDataParams, boolean z, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get-0E7RQCE");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return recommenderGenieDayRepository.mo260get0E7RQCE(recommenderMyDayDataParams, z, continuation);
    }

    @Nullable
    /* JADX INFO: renamed from: get-0E7RQCE */
    Object mo260get0E7RQCE(@NotNull RecommenderMyDayDataParams recommenderMyDayDataParams, boolean z, @NotNull Continuation<? super Result<RecommenderGenieDay>> continuation);
}
