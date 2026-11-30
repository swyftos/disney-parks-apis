package com.disney.wdpro.profile_ui.identity;

import com.disney.wdpro.profile_ui.identity.model.IdentityToken;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityToken;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.IdentityManagerImpl$initialize$2$onInitialized$1", f = "IdentityManagerImpl.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IdentityManagerImpl$initialize$2$onInitialized$1 extends SuspendLambda implements Function2<p0, Continuation<? super IdentityToken>, Object> {
    int label;
    final /* synthetic */ IdentityManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityManagerImpl$initialize$2$onInitialized$1(IdentityManagerImpl identityManagerImpl, Continuation<? super IdentityManagerImpl$initialize$2$onInitialized$1> continuation) {
        super(2, continuation);
        this.this$0 = identityManagerImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IdentityManagerImpl$initialize$2$onInitialized$1(this.this$0, continuation);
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
        IdentityManagerImpl identityManagerImpl = this.this$0;
        this.label = 1;
        Object token = identityManagerImpl.getToken(false, this);
        return token == coroutine_suspended ? coroutine_suspended : token;
    }

    public final Object invoke(p0 p0Var, Continuation<? super IdentityToken> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
