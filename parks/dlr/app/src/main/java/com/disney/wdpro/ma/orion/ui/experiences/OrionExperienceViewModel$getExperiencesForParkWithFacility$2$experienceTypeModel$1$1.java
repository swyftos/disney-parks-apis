package com.disney.wdpro.ma.orion.ui.experiences;

import androidx.lifecycle.r0;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionExperienceTypeSelectorDelegateAdapter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceViewModel$getExperiencesForParkWithFacility$2$experienceTypeModel$1$1", f = "OrionExperienceViewModel.kt", i = {}, l = {627}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionExperienceViewModel$getExperiencesForParkWithFacility$2$experienceTypeModel$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ OrionFacilityInfo $facilityInfoToSelect;
    final /* synthetic */ String $parkId;
    Object L$0;
    int label;
    final /* synthetic */ OrionExperienceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionExperienceViewModel$getExperiencesForParkWithFacility$2$experienceTypeModel$1$1(OrionExperienceViewModel orionExperienceViewModel, String str, OrionFacilityInfo orionFacilityInfo, Continuation<? super OrionExperienceViewModel$getExperiencesForParkWithFacility$2$experienceTypeModel$1$1> continuation) {
        super(2, continuation);
        this.this$0 = orionExperienceViewModel;
        this.$parkId = str;
        this.$facilityInfoToSelect = orionFacilityInfo;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionExperienceViewModel$getExperiencesForParkWithFacility$2$experienceTypeModel$1$1(this.this$0, this.$parkId, this.$facilityInfoToSelect, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        r0 r0Var;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.setLoading();
            this.this$0.closeSmartBanner();
            r0 r0Var2 = this.this$0._state;
            OrionExperienceViewModel orionExperienceViewModel = this.this$0;
            String str = this.$parkId;
            OrionFacilityInfo orionFacilityInfo = this.$facilityInfoToSelect;
            OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType experienceTypeSelectorTabType = OrionExperienceTypeSelectorDelegateAdapter.ExperienceTypeSelectorTabType.EXPERIENCES;
            this.L$0 = r0Var2;
            this.label = 1;
            Object experiencesForParkWithFacility$default = OrionExperienceViewModel.getExperiencesForParkWithFacility$default(orionExperienceViewModel, str, orionFacilityInfo, experienceTypeSelectorTabType, false, this, 8, null);
            if (experiencesForParkWithFacility$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = experiencesForParkWithFacility$default;
            r0Var = r0Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0Var = (r0) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        r0Var.setValue(obj);
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
