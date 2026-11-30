package com.disney.wdpro.recommender.cms.passes.plan_data;

import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataDAO", f = "RecommenderPlanDataDAO.kt", i = {0, 0, 0}, l = {PriorityOrderConstantsGenieCards.NON_STANDARD_GNI_SINGLE_EXP_ORDER_LEVEL}, m = "getPlanData-IoAF18A", n = {"$this$getPlanData_IoAF18A_u24lambda_u240", "privateDatabaseName", "$i$a$-runCatching-RecommenderPlanDataDAO$getPlanData$2"}, s = {"L$0", "L$1", "I$0"}, v = 1)
final class RecommenderPlanDataDAO$getPlanData$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommenderPlanDataDAO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderPlanDataDAO$getPlanData$1(RecommenderPlanDataDAO recommenderPlanDataDAO, Continuation<? super RecommenderPlanDataDAO$getPlanData$1> continuation) {
        super(continuation);
        this.this$0 = recommenderPlanDataDAO;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo20getPlanDataIoAF18A = this.this$0.mo20getPlanDataIoAF18A(this);
        return objMo20getPlanDataIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo20getPlanDataIoAF18A : Result.box-impl(objMo20getPlanDataIoAF18A);
    }
}
