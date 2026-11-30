package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/service/model/Profile;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/service/model/Profile;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUserImpl$getLoggedInUserName$2$1", f = "LoggedInUserImpl.kt", i = {}, l = {17}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class LoggedInUserImpl$getLoggedInUserName$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Profile>, Object> {
    int label;
    final /* synthetic */ LoggedInUserImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoggedInUserImpl$getLoggedInUserName$2$1(LoggedInUserImpl loggedInUserImpl, Continuation<? super LoggedInUserImpl$getLoggedInUserName$2$1> continuation) {
        super(2, continuation);
        this.this$0 = loggedInUserImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoggedInUserImpl$getLoggedInUserName$2$1(this.this$0, continuation);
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
        ProfileManager profileManager = this.this$0.getProfileManager();
        this.label = 1;
        Object profileAsync = profileManager.getProfileAsync(this);
        return profileAsync == coroutine_suspended ? coroutine_suspended : profileAsync;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Profile> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
