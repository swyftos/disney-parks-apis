package com.disney.wdpro.recommender.domain.recommended_activities;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0003H¦@¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH¦@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0007¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteractionRepository;", "", "getAll", "Lkotlin/Result;", "", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteraction;", "getAll-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "swid", "", "itineraryDate", "Ljava/time/LocalDate;", RecommenderThemerConstants.TYPE, "get-BWLJW6A", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "interaction", "(Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderRAInteraction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderRAInteractionRepository {
    @Nullable
    Object clear(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    /* JADX INFO: renamed from: get-BWLJW6A, reason: not valid java name */
    Object mo309getBWLJW6A(@NotNull String str, @NotNull LocalDate localDate, @NotNull String str2, @NotNull Continuation<? super Result<RecommenderRAInteraction>> continuation);

    @Nullable
    /* JADX INFO: renamed from: getAll-IoAF18A, reason: not valid java name */
    Object mo310getAllIoAF18A(@NotNull Continuation<? super Result<? extends List<RecommenderRAInteraction>>> continuation);

    @Nullable
    Object save(@NotNull RecommenderRAInteraction recommenderRAInteraction, @NotNull Continuation<? super Unit> continuation);
}
