package com.disney.wdpro.recommender.domain.recommended_activities;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH¦B¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;", "", "invoke", "", "itineraryDate", "Ljava/time/LocalDate;", "considerInteractions", RecommenderThemerConstants.TYPE, "", "(Ljava/time/LocalDate;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderIsRAVisibleUseCase {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object invoke$default(RecommenderIsRAVisibleUseCase recommenderIsRAVisibleUseCase, LocalDate localDate, boolean z, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return recommenderIsRAVisibleUseCase.invoke(localDate, z, str, continuation);
    }

    @Nullable
    Object invoke(@NotNull LocalDate localDate, boolean z, @NotNull String str, @NotNull Continuation<? super Boolean> continuation);
}
