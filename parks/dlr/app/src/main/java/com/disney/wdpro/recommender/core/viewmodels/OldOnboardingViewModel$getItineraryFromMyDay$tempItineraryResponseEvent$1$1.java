package com.disney.wdpro.recommender.core.viewmodels;

import com.disney.wdpro.recommender.ui.itinerary.temp.RecommenderTempItineraryResponsePublisher;
import com.squareup.otto.Subscribe;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher$RecommenderTempItineraryResponseData;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/recommender/ui/itinerary/temp/RecommenderTempItineraryResponsePublisher$RecommenderTempItineraryResponseData;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1", f = "OldOnboardingViewModel.kt", i = {0}, l = {2331}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, s = {"I$0"}, v = 1)
@SourceDebugExtension({"SMAP\nOldOnboardingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldOnboardingViewModel.kt\ncom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,2330:1\n426#2,11:2331\n*S KotlinDebug\n*F\n+ 1 OldOnboardingViewModel.kt\ncom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1\n*L\n907#1:2331,11\n*E\n"})
final class OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseData>, Object> {
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ OldOnboardingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1(OldOnboardingViewModel oldOnboardingViewModel, Continuation<? super OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1> continuation) {
        super(2, continuation);
        this.this$0 = oldOnboardingViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1(this.this$0, continuation);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1$1$subscriber$1, java.lang.Object] */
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
        final OldOnboardingViewModel oldOnboardingViewModel = this.this$0;
        this.L$0 = oldOnboardingViewModel;
        this.I$0 = 0;
        this.label = 1;
        final p pVar = new p(IntrinsicsKt.intercepted(this), 1);
        pVar.C();
        final ?? r2 = new Object() { // from class: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1$1$subscriber$1
            @Subscribe
            public final void onItineraryResponse(RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.isSuccess()) {
                    n<RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseData> nVar = pVar;
                    Result.Companion companion = Result.Companion;
                    nVar.resumeWith(Result.constructor-impl(event.getPayload()));
                } else {
                    n<RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseData> nVar2 = pVar;
                    Result.Companion companion2 = Result.Companion;
                    Throwable throwable = event.getThrowable();
                    Intrinsics.checkNotNullExpressionValue(throwable, "getThrowable(...)");
                    nVar2.resumeWith(Result.constructor-impl(ResultKt.createFailure(throwable)));
                }
                oldOnboardingViewModel.getBus().unregister(this);
            }
        };
        oldOnboardingViewModel.getBus().register((Object) r2);
        pVar.v(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$getItineraryFromMyDay$tempItineraryResponseEvent$1$1$1$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((Throwable) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                oldOnboardingViewModel.getBus().unregister(r2);
                Objects.toString(th);
            }
        });
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return objU == coroutine_suspended ? coroutine_suspended : objU;
    }

    public final Object invoke(p0 p0Var, Continuation<? super RecommenderTempItineraryResponsePublisher.RecommenderTempItineraryResponseData> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
