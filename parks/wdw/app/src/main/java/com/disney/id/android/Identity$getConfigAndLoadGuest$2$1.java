package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.id.android.Identity$getConfigAndLoadGuest$2$1", f = "Identity.kt", i = {}, l = {497}, m = "invokeSuspend", n = {}, s = {})
final class Identity$getConfigAndLoadGuest$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TelemetryEventKey $telemetryEventKey;
    int label;
    final /* synthetic */ Identity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Identity$getConfigAndLoadGuest$2$1(Identity identity, TelemetryEventKey telemetryEventKey, Continuation<? super Identity$getConfigAndLoadGuest$2$1> continuation) {
        super(2, continuation);
        this.this$0 = identity;
        this.$telemetryEventKey = telemetryEventKey;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Identity$getConfigAndLoadGuest$2$1(this.this$0, this.$telemetryEventKey, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            com.disney.id.android.session.Session session$IdentitySDK_release = this.this$0.getSession$IdentitySDK_release();
            TelemetryEventKey telemetryEventKey = this.$telemetryEventKey;
            this.label = 1;
            if (com.disney.id.android.session.Session.refreshTokenInStorage$default(session$IdentitySDK_release, telemetryEventKey, "source(initialize)", null, false, this, 12, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
