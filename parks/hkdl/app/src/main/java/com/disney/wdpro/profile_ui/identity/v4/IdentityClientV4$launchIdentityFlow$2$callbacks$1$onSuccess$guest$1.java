package com.disney.wdpro.profile_ui.identity.v4;

import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$launchIdentityFlow$2$callbacks$1$onSuccess$guest$1", f = "IdentityClientV4.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IdentityClientV4$launchIdentityFlow$2$callbacks$1$onSuccess$guest$1 extends SuspendLambda implements Function2<p0, Continuation<? super IdentityGuest>, Object> {
    int label;
    final /* synthetic */ IdentityClientV4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityClientV4$launchIdentityFlow$2$callbacks$1$onSuccess$guest$1(IdentityClientV4 identityClientV4, Continuation<? super IdentityClientV4$launchIdentityFlow$2$callbacks$1$onSuccess$guest$1> continuation) {
        super(2, continuation);
        this.this$0 = identityClientV4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IdentityClientV4$launchIdentityFlow$2$callbacks$1$onSuccess$guest$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) throws IdentityException {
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
        IdentityClientV4 identityClientV4 = this.this$0;
        this.label = 1;
        Object guest = identityClientV4.getGuest(true, this);
        return guest == coroutine_suspended ? coroutine_suspended : guest;
    }

    public final Object invoke(p0 p0Var, Continuation<? super IdentityGuest> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
