package com.disney.wdpro.photopasslib.activation.ui;

import com.disney.wdpro.photopass.services.model.Activation;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/Activation;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/photopasscommons/ext/m;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.activation.ui.ActivationViewModel$executeActivationRequest$activationAsync$1", f = "ActivationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ActivationViewModel$executeActivationRequest$activationAsync$1 extends SuspendLambda implements Function2<p0, Continuation<? super com.disney.wdpro.photopasscommons.ext.m<? extends Activation>>, Object> {
    final /* synthetic */ Date $date;
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ ActivationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ActivationViewModel$executeActivationRequest$activationAsync$1(ActivationViewModel activationViewModel, String str, Date date, Continuation<? super ActivationViewModel$executeActivationRequest$activationAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = activationViewModel;
        this.$id = str;
        this.$date = date;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActivationViewModel$executeActivationRequest$activationAsync$1(this.this$0, this.$id, this.$date, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.entitlementManager.activateEntitlement(this.$id, this.$date);
    }

    public final Object invoke(p0 p0Var, Continuation<? super com.disney.wdpro.photopasscommons.ext.m<Activation>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
