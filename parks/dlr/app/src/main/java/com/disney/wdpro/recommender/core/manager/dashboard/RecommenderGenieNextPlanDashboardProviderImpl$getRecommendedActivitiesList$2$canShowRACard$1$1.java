package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCase;
import java.time.LocalDate;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$2$canShowRACard$1$1", f = "RecommenderGenieNextPlanDashboardProviderImpl.kt", i = {}, l = {837}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$2$canShowRACard$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Date $itineraryDate;
    final /* synthetic */ String $type;
    int label;
    final /* synthetic */ RecommenderGenieNextPlanDashboardProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$2$canShowRACard$1$1(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl, Date date, String str, Continuation<? super RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$2$canShowRACard$1$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderGenieNextPlanDashboardProviderImpl;
        this.$itineraryDate = date;
        this.$type = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$2$canShowRACard$1$1(this.this$0, this.$itineraryDate, this.$type, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        RecommenderIsRAVisibleUseCase recommenderIsRAVisibleUseCase = this.this$0.recommenderIsRAVisibleUseCase;
        LocalDate localDate = this.$itineraryDate.toInstant().atZone(this.this$0.time.F().toZoneId()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        String str = this.$type;
        this.label = 1;
        Object objInvoke = recommenderIsRAVisibleUseCase.invoke(localDate, true, str, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
