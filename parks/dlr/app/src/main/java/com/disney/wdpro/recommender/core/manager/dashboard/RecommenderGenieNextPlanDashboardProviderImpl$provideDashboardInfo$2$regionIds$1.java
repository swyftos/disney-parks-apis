package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.recommender.core.extensions.ThrowableExtensionsKt;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$regionIds$1", f = "RecommenderGenieNextPlanDashboardProviderImpl.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {}, v = 1)
@SourceDebugExtension({"SMAP\nRecommenderGenieNextPlanDashboardProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieNextPlanDashboardProviderImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$regionIds$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1507:1\n1#2:1508\n*E\n"})
final class RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$regionIds$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends String>>, Object> {
    int label;
    final /* synthetic */ RecommenderGenieNextPlanDashboardProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$regionIds$1(RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl, Continuation<? super RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$regionIds$1> continuation) {
        super(2, continuation);
        this.this$0 = recommenderGenieNextPlanDashboardProviderImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderGenieNextPlanDashboardProviderImpl$provideDashboardInfo$2$regionIds$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objMo298getAllIoAF18A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecommenderLocationRegionRepository recommenderLocationRegionRepository = this.this$0.locationRegionRepository;
            this.label = 1;
            objMo298getAllIoAF18A = recommenderLocationRegionRepository.mo298getAllIoAF18A(this);
            if (objMo298getAllIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo298getAllIoAF18A = ((Result) obj).unbox-impl();
        }
        RecommenderGenieNextPlanDashboardProviderImpl recommenderGenieNextPlanDashboardProviderImpl = this.this$0;
        Throwable th = Result.exceptionOrNull-impl(objMo298getAllIoAF18A);
        if (th != null) {
            recommenderGenieNextPlanDashboardProviderImpl.crashHelper.recordHandledException(ThrowableExtensionsKt.asException(th));
        }
        if (Result.isFailure-impl(objMo298getAllIoAF18A)) {
            return null;
        }
        return objMo298getAllIoAF18A;
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<String>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
