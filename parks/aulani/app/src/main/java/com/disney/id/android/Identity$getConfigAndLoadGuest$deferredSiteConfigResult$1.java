package com.disney.id.android;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Identity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/core/scalp/SiteConfigResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.id.android.Identity$getConfigAndLoadGuest$deferredSiteConfigResult$1", f = "Identity.kt", i = {}, l = {284}, m = "invokeSuspend", n = {}, s = {})
final class Identity$getConfigAndLoadGuest$deferredSiteConfigResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SiteConfigResult>, Object> {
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

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SiteConfigResult> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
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
        this.label = 1;
        Object objInitializeSiteConfigHolder = this.this$0.getSiteConfigController$IdentitySDK_release().initializeSiteConfigHolder(this.$telemetryEventKey, (Continuation) this);
        return objInitializeSiteConfigHolder == coroutine_suspended ? coroutine_suspended : objInitializeSiteConfigHolder;
    }
}
