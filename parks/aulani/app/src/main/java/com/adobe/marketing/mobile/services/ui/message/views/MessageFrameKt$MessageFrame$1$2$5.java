package com.adobe.marketing.mobile.services.ui.message.views;

import androidx.compose.runtime.MutableState;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.services.ui.message.GestureTracker;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MessageFrame.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.message.views.MessageFrameKt$MessageFrame$1$2$5", f = "MessageFrame.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MessageFrameKt$MessageFrame$1$2$5 extends SuspendLambda implements Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Float> $dragVelocity;
    final /* synthetic */ GestureTracker $gestureTracker;
    final /* synthetic */ MutableState<Float> $offsetX;
    final /* synthetic */ MutableState<Float> $offsetY;
    /* synthetic */ float F$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MessageFrameKt$MessageFrame$1$2$5(GestureTracker gestureTracker, MutableState<Float> mutableState, MutableState<Float> mutableState2, MutableState<Float> mutableState3, Continuation<? super MessageFrameKt$MessageFrame$1$2$5> continuation) {
        super(3, continuation);
        this.$gestureTracker = gestureTracker;
        this.$offsetX = mutableState;
        this.$offsetY = mutableState2;
        this.$dragVelocity = mutableState3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((CoroutineScope) obj, ((Number) obj2).floatValue(), (Continuation<? super Unit>) obj3);
    }

    public final Object invoke(CoroutineScope coroutineScope, float f, Continuation<? super Unit> continuation) {
        MessageFrameKt$MessageFrame$1$2$5 messageFrameKt$MessageFrame$1$2$5 = new MessageFrameKt$MessageFrame$1$2$5(this.$gestureTracker, this.$offsetX, this.$offsetY, this.$dragVelocity, continuation);
        messageFrameKt$MessageFrame$1$2$5.F$0 = f;
        return messageFrameKt$MessageFrame$1$2$5.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$gestureTracker.onDragFinished$core_phoneRelease(((Number) this.$offsetX.getValue()).floatValue(), ((Number) this.$offsetY.getValue()).floatValue(), this.F$0);
            this.$dragVelocity.setValue(Boxing.boxFloat(0.0f));
            this.$offsetY.setValue(Boxing.boxFloat(0.0f));
            this.$offsetX.setValue(Boxing.boxFloat(0.0f));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
