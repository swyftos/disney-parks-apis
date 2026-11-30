package com.disney.wdpro.recommender.core.viewmodels;

import com.disney.wdpro.recommender.core.manager.use_cases.OnBoardingServiceCallUseCase;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$buildItinerary$4", f = "OldOnboardingViewModel.kt", i = {}, l = {670}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OldOnboardingViewModel$buildItinerary$4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<String> $endTime;
    final /* synthetic */ Ref.ObjectRef<List<String>> $guestIds;
    final /* synthetic */ Ref.ObjectRef<String> $primaryGuestId;
    final /* synthetic */ Ref.ObjectRef<String> $startTime;
    int label;
    final /* synthetic */ OldOnboardingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OldOnboardingViewModel$buildItinerary$4(OldOnboardingViewModel oldOnboardingViewModel, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<List<String>> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<String> objectRef4, Continuation<? super OldOnboardingViewModel$buildItinerary$4> continuation) {
        super(2, continuation);
        this.this$0 = oldOnboardingViewModel;
        this.$primaryGuestId = objectRef;
        this.$guestIds = objectRef2;
        this.$startTime = objectRef3;
        this.$endTime = objectRef4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OldOnboardingViewModel$buildItinerary$4(this.this$0, this.$primaryGuestId, this.$guestIds, this.$startTime, this.$endTime, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OldOnboardingViewModel oldOnboardingViewModel = this.this$0;
            this.label = 1;
            obj = oldOnboardingViewModel.getPrimaryGuestAffiliations(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<String> list = (List) obj;
        OnBoardingServiceCallUseCase onBoardingServiceCallUseCase = this.this$0.onBoardingServiceCallUseCase;
        OldOnboardingViewModel oldOnboardingViewModel2 = this.this$0;
        onBoardingServiceCallUseCase.buildItinerary(oldOnboardingViewModel2.ensureFacilityIdFormat(String.valueOf(oldOnboardingViewModel2.selectedParkId.getValue())), (String) this.$primaryGuestId.element, list, (List) this.$guestIds.element, (String) this.$startTime.element, (String) this.$endTime.element, this.this$0._isParkOpen, this.this$0._isParkClose);
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
