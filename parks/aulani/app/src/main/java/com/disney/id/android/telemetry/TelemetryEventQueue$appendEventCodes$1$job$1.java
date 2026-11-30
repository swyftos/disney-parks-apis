package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TelemetryEventQueue.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$appendEventCodes$1$job$1", f = "TelemetryEventQueue.kt", i = {1, 1, 1}, l = {101, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SHOW_BANNER_CALLED}, m = "invokeSuspend", n = {"event", "updatedEvent", "$i$a$-let-TelemetryEventQueue$appendEventCodes$1$job$1$1"}, s = {"L$0", "L$1", "I$0"})
final class TelemetryEventQueue$appendEventCodes$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TelemetryErrorCategory $errorCategory;
    final /* synthetic */ TelemetryErrorCode $errorCode;
    final /* synthetic */ String $info;
    final /* synthetic */ TelemetryEventKey $telemetryEventKey;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TelemetryEventQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TelemetryEventQueue$appendEventCodes$1$job$1(TelemetryEventQueue telemetryEventQueue, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, Continuation<? super TelemetryEventQueue$appendEventCodes$1$job$1> continuation) {
        super(2, continuation);
        this.this$0 = telemetryEventQueue;
        this.$telemetryEventKey = telemetryEventKey;
        this.$errorCategory = telemetryErrorCategory;
        this.$errorCode = telemetryErrorCode;
        this.$info = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TelemetryEventQueue$appendEventCodes$1$job$1(this.this$0, this.$telemetryEventKey, this.$errorCategory, this.$errorCode, this.$info, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0094, code lost:
    
        if (r3.insertEvent(r1, r7) == r0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getEvent(this.$telemetryEventKey, (Continuation) this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        TelemetryEvent telemetryEvent = (TelemetryEvent) obj;
        if (telemetryEvent == null) {
            Stumper.e$default(this.this$0.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "Error getting event " + this.$telemetryEventKey.getId(), null, null, 12, null);
        } else {
            TelemetryErrorCategory telemetryErrorCategory = this.$errorCategory;
            String description = telemetryErrorCategory != null ? telemetryErrorCategory.getDescription() : null;
            TelemetryErrorCode telemetryErrorCode = this.$errorCode;
            TelemetryEvent telemetryEventUpdateEvent = telemetryEvent.updateEvent(description, telemetryErrorCode != null ? telemetryErrorCode.getDescription() : null, this.$info);
            TelemetryEventQueue telemetryEventQueue = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
            this.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventUpdateEvent);
            this.I$0 = 0;
            this.label = 2;
        }
        return Unit.INSTANCE;
    }
}
