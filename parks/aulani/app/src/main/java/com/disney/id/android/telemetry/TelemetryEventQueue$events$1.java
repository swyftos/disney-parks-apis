package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TelemetryEventQueue.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$events$1", f = "TelemetryEventQueue.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
final class TelemetryEventQueue$events$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TelemetryEvent>>, Object> {
    int label;
    final /* synthetic */ TelemetryEventQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TelemetryEventQueue$events$1(TelemetryEventQueue telemetryEventQueue, Continuation<? super TelemetryEventQueue$events$1> continuation) {
        super(2, continuation);
        this.this$0 = telemetryEventQueue;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TelemetryEventQueue$events$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<TelemetryEvent>> continuation) {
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
        Object all = this.this$0.getEventDatabase$IdentitySDK_release().telemetryDao().getAll((Continuation) this);
        return all == coroutine_suspended ? coroutine_suspended : all;
    }
}
