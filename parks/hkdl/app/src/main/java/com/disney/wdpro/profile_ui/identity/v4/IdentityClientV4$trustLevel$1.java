package com.disney.wdpro.profile_ui.identity.v4;

import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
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

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v4.IdentityClientV4$trustLevel$1", f = "IdentityClientV4.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IdentityClientV4$trustLevel$1 extends SuspendLambda implements Function2<p0, Continuation<? super TrustLevel>, Object> {
    int label;
    final /* synthetic */ IdentityClientV4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityClientV4$trustLevel$1(IdentityClientV4 identityClientV4, Continuation<? super IdentityClientV4$trustLevel$1> continuation) {
        super(2, continuation);
        this.this$0 = identityClientV4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IdentityClientV4$trustLevel$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) throws IdentityException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            IdentityClientV4 identityClientV4 = this.this$0;
            this.label = 1;
            obj = IdentityClient.getToken$default(identityClientV4, false, this, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return ((IdentityToken) obj).getTrustLevel();
    }

    public final Object invoke(p0 p0Var, Continuation<? super TrustLevel> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
