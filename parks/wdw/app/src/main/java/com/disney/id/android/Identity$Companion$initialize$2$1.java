package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.recaptcha.RecaptchaProvider;
import com.disney.id.android.model.Recaptcha;
import com.disney.id.android.model.Security;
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
@DebugMetadata(c = "com.disney.id.android.Identity$Companion$initialize$2$1", f = "Identity.kt", i = {}, l = {410}, m = "invokeSuspend", n = {}, s = {})
final class Identity$Companion$initialize$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InitializationResult $initializationResult;
    final /* synthetic */ TelemetryEventKey $telemetryEventKey;
    final /* synthetic */ Identity $this_apply;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Identity$Companion$initialize$2$1(Identity identity, InitializationResult initializationResult, TelemetryEventKey telemetryEventKey, Continuation<? super Identity$Companion$initialize$2$1> continuation) {
        super(2, continuation);
        this.$this_apply = identity;
        this.$initializationResult = initializationResult;
        this.$telemetryEventKey = telemetryEventKey;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Identity$Companion$initialize$2$1(this.$this_apply, this.$initializationResult, this.$telemetryEventKey, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecaptchaProvider recaptchaProvider$IdentitySDK_release = this.$this_apply.getRecaptchaProvider$IdentitySDK_release();
            Security security = this.$initializationResult.getSiteConfig().getSecurity();
            Recaptcha recaptcha = security != null ? security.getRecaptcha() : null;
            boolean z = this.$this_apply.getSessionProviderHolder$IdentitySDK_release().get() != null;
            TelemetryEventKey telemetryEventKey = this.$telemetryEventKey;
            this.label = 1;
            if (RecaptchaProvider.initialize$default(recaptchaProvider$IdentitySDK_release, recaptcha, 0L, z, telemetryEventKey, this, 2, null) == coroutine_suspended) {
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
