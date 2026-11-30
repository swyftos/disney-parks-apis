package com.disney.id.android;

import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigResult;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/id/android/core/scalp/SiteConfigResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/id/android/core/scalp/SiteConfigResult;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.id.android.Identity$getConfigAndLoadGuest$deferredSiteConfigResult$1", f = "Identity.kt", i = {}, l = {463}, m = "invokeSuspend", n = {}, s = {})
final class Identity$getConfigAndLoadGuest$deferredSiteConfigResult$1 extends SuspendLambda implements Function2<p0, Continuation<? super SiteConfigResult>, Object> {
    final /* synthetic */ TelemetryEventKey $telemetryEventKey;
    int label;
    final /* synthetic */ Identity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Identity$getConfigAndLoadGuest$deferredSiteConfigResult$1(Identity identity, TelemetryEventKey telemetryEventKey, Continuation<? super Identity$getConfigAndLoadGuest$deferredSiteConfigResult$1> continuation) {
        super(2, continuation);
        this.this$0 = identity;
        this.$telemetryEventKey = telemetryEventKey;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Identity$getConfigAndLoadGuest$deferredSiteConfigResult$1(this.this$0, this.$telemetryEventKey, continuation);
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
        SiteConfigController siteConfigController$IdentitySDK_release = this.this$0.getSiteConfigController$IdentitySDK_release();
        TelemetryEventKey telemetryEventKey = this.$telemetryEventKey;
        this.label = 1;
        Object objInitializeSiteConfigHolder = siteConfigController$IdentitySDK_release.initializeSiteConfigHolder(telemetryEventKey, this);
        return objInitializeSiteConfigHolder == coroutine_suspended ? coroutine_suspended : objInitializeSiteConfigHolder;
    }

    public final Object invoke(p0 p0Var, Continuation<? super SiteConfigResult> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
