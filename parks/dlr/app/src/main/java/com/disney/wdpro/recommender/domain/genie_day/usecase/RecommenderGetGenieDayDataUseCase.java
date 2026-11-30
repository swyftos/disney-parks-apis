package com.disney.wdpro.recommender.domain.genie_day.usecase;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦B¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetGenieDayDataUseCase;", "", "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "useCache", "", RecommenderConstants.SELECTED_DATE, "", "invoke-0E7RQCE", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderGetGenieDayDataUseCase {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: invoke-0E7RQCE$default, reason: not valid java name */
    static /* synthetic */ Object m277invoke0E7RQCE$default(RecommenderGetGenieDayDataUseCase recommenderGetGenieDayDataUseCase, boolean z, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke-0E7RQCE");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        return recommenderGetGenieDayDataUseCase.mo278invoke0E7RQCE(z, str, continuation);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke-0E7RQCE, reason: not valid java name */
    Object mo278invoke0E7RQCE(boolean z, @NotNull String str, @NotNull Continuation<? super Result<RecommenderGenieDay>> continuation);
}
