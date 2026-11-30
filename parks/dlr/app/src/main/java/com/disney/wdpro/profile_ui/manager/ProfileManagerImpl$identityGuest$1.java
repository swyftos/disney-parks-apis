package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.profile_ui.identity.IdentityManager;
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

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityGuest;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.profile_ui.manager.ProfileManagerImpl$identityGuest$1", f = "ProfileManagerImpl.kt", i = {}, l = {438}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ProfileManagerImpl$identityGuest$1 extends SuspendLambda implements Function2<p0, Continuation<? super IdentityGuest>, Object> {
    int label;
    final /* synthetic */ ProfileManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileManagerImpl$identityGuest$1(ProfileManagerImpl profileManagerImpl, Continuation<? super ProfileManagerImpl$identityGuest$1> continuation) {
        super(2, continuation);
        this.this$0 = profileManagerImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileManagerImpl$identityGuest$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IdentityManager identityManager = this.this$0.identityManager;
                this.label = 1;
                obj = IdentityManager.getGuest$default(identityManager, false, this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (IdentityGuest) obj;
        } catch (IdentityException unused) {
            return null;
        }
    }

    public final Object invoke(p0 p0Var, Continuation<? super IdentityGuest> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
