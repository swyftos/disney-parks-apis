package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager$getProfile$1$1", f = "ProfileUserInfoManager.kt", i = {0, 0}, l = {176}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-with-ProfileUserInfoManager$getProfile$1$1$1"}, s = {"L$2", "I$0"}, v = 1)
final class ProfileUserInfoManager$getProfile$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
    final /* synthetic */ Function1<Profile, T> $getVal;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ProfileUserInfoManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileUserInfoManager$getProfile$1$1(ProfileUserInfoManager profileUserInfoManager, Function1<? super Profile, ? extends T> function1, Continuation<? super ProfileUserInfoManager$getProfile$1$1> continuation) {
        super(2, continuation);
        this.this$0 = profileUserInfoManager;
        this.$getVal = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileUserInfoManager$getProfile$1$1(this.this$0, this.$getVal, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Exception exc;
        ProfileUserInfoManager profileUserInfoManager;
        Function1 function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.this$0.profileManager.get();
            ProfileUserInfoManager profileUserInfoManager2 = this.this$0;
            Function1 function2 = this.$getVal;
            ProfileManager profileManager = (ProfileManager) obj2;
            try {
                l0 l0VarB = g1.b();
                ProfileUserInfoManager$getProfile$1$1$1$1 profileUserInfoManager$getProfile$1$1$1$1 = new ProfileUserInfoManager$getProfile$1$1$1$1(profileManager, null);
                this.L$0 = profileUserInfoManager2;
                this.L$1 = function2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(profileManager);
                this.I$0 = 0;
                this.label = 1;
                obj = i.g(l0VarB, profileUserInfoManager$getProfile$1$1$1$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function1 = function2;
            } catch (Exception e) {
                exc = e;
                profileUserInfoManager = profileUserInfoManager2;
                ProfileUserInfoManager.trackProfileError$default(profileUserInfoManager, "profile", null, exc.getMessage(), 2, null);
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) this.L$1;
            ProfileUserInfoManager profileUserInfoManager3 = (ProfileUserInfoManager) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                exc = e2;
                profileUserInfoManager = profileUserInfoManager3;
                ProfileUserInfoManager.trackProfileError$default(profileUserInfoManager, "profile", null, exc.getMessage(), 2, null);
                return Unit.INSTANCE;
            }
        }
        Profile profile = (Profile) obj;
        if (profile != null) {
            return function1.invoke(profile);
        }
        return null;
    }

    public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
