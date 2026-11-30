package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.OrionPamOneClickScreenStateFactoryProvider;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.PamOneClickScreenStateFactory;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import zm0.d0;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$emitGeneralError$1$1", f = "OrionPamOneClickViewModel.kt", i = {1, 2, 2, 2, 2}, l = {685, 686, 704}, m = "invokeSuspend", n = {"email", "email", "phoneNumber", "screenStateFactory", "loadedState"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3"}, v = 1)
final class OrionPamOneClickViewModel$emitGeneralError$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ OrionPamOneClickPaymentScreenContent $it;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ OrionPamOneClickViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionPamOneClickViewModel$emitGeneralError$1$1(OrionPamOneClickViewModel orionPamOneClickViewModel, OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, Continuation<? super OrionPamOneClickViewModel$emitGeneralError$1$1> continuation) {
        super(2, continuation);
        this.this$0 = orionPamOneClickViewModel;
        this.$it = orionPamOneClickPaymentScreenContent;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionPamOneClickViewModel$emitGeneralError$1$1(this.this$0, this.$it, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0112, code lost:
    
        if (r7.emit(r8, r16) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object objG;
        String str;
        Object objG2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            l0 l0VarB = g1.b();
            OrionPamOneClickViewModel$emitGeneralError$1$1$email$1 orionPamOneClickViewModel$emitGeneralError$1$1$email$1 = new OrionPamOneClickViewModel$emitGeneralError$1$1$email$1(this.this$0, null);
            this.label = 1;
            objG = kotlinx.coroutines.i.g(l0VarB, orionPamOneClickViewModel$emitGeneralError$1$1$email$1, this);
            if (objG != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            objG = obj;
        } else if (i == 2) {
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            objG2 = obj;
            String str2 = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG2);
            String str3 = str2 != null ? str2 : "";
            PamOneClickScreenStateFactory pamOneClickScreenStateFactoryProvide = this.this$0.screenStateFactoryProvider.provide(new OrionPamOneClickScreenStateFactoryProvider.ScreenConfig(Location.OTHER, this.$it, new OrionPamOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation(str, str3), new PlanningOrderDomainModel("", CollectionsKt.emptyList(), 0.0f, 0.0f, 0.0f), this.this$0.cards, new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.v
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, new OrionPamOneClickViewModel$emitGeneralError$1$1$screenStateFactory$2(this.this$0)));
            OrionPamOneClickViewModel.ScreenState screenStateCreateScreenState = pamOneClickScreenStateFactoryProvide.createScreenState();
            d0 d0Var = this.this$0._screenState;
            MAAssetType icon = this.$it.getErrors().getGeneralPaymentError().getIcon();
            TextWithAccessibility textWithAccessibility = this.$it.getErrors().getGeneralPaymentError().getTextWithAccessibility();
            Intrinsics.checkNotNull(screenStateCreateScreenState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState");
            OrionPamOneClickViewModel.ScreenState.Error error = new OrionPamOneClickViewModel.ScreenState.Error(icon, textWithAccessibility, (OrionPamOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState);
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
            this.L$2 = SpillingKt.nullOutSpilledVariable(pamOneClickScreenStateFactoryProvide);
            this.L$3 = SpillingKt.nullOutSpilledVariable(screenStateCreateScreenState);
            this.label = 3;
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        str = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG);
        if (str == null) {
            str = "";
        }
        l0 l0VarB2 = g1.b();
        OrionPamOneClickViewModel$emitGeneralError$1$1$phoneNumber$1 orionPamOneClickViewModel$emitGeneralError$1$1$phoneNumber$1 = new OrionPamOneClickViewModel$emitGeneralError$1$1$phoneNumber$1(this.this$0, null);
        this.L$0 = str;
        this.label = 2;
        objG2 = kotlinx.coroutines.i.g(l0VarB2, orionPamOneClickViewModel$emitGeneralError$1$1$phoneNumber$1, this);
        if (objG2 != coroutine_suspended) {
            String str4 = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG2);
            if (str4 != null) {
            }
            PamOneClickScreenStateFactory pamOneClickScreenStateFactoryProvide2 = this.this$0.screenStateFactoryProvider.provide(new OrionPamOneClickScreenStateFactoryProvider.ScreenConfig(Location.OTHER, this.$it, new OrionPamOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation(str, str3), new PlanningOrderDomainModel("", CollectionsKt.emptyList(), 0.0f, 0.0f, 0.0f), this.this$0.cards, new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.v
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, new OrionPamOneClickViewModel$emitGeneralError$1$1$screenStateFactory$2(this.this$0)));
            OrionPamOneClickViewModel.ScreenState screenStateCreateScreenState2 = pamOneClickScreenStateFactoryProvide2.createScreenState();
            d0 d0Var2 = this.this$0._screenState;
            MAAssetType icon2 = this.$it.getErrors().getGeneralPaymentError().getIcon();
            TextWithAccessibility textWithAccessibility2 = this.$it.getErrors().getGeneralPaymentError().getTextWithAccessibility();
            Intrinsics.checkNotNull(screenStateCreateScreenState2, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel.ScreenState.LoadedState");
            OrionPamOneClickViewModel.ScreenState.Error error2 = new OrionPamOneClickViewModel.ScreenState.Error(icon2, textWithAccessibility2, (OrionPamOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState2);
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
            this.L$2 = SpillingKt.nullOutSpilledVariable(pamOneClickScreenStateFactoryProvide2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(screenStateCreateScreenState2);
            this.label = 3;
        }
        return coroutine_suspended;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
