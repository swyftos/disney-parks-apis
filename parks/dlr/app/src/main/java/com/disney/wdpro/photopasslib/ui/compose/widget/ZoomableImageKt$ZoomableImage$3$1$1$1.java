package com.disney.wdpro.photopasslib.ui.compose.widget;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageKt$ZoomableImage$3$1$1$1", f = "ZoomableImage.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ZoomableImageKt$ZoomableImage$3$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ZoomableImageState $state;
    final /* synthetic */ h2.e $tapOffset;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ZoomableImageKt$ZoomableImage$3$1$1$1(ZoomableImageState zoomableImageState, h2.e eVar, Continuation<? super ZoomableImageKt$ZoomableImage$3$1$1$1> continuation) {
        super(2, continuation);
        this.$state = zoomableImageState;
        this.$tapOffset = eVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ZoomableImageKt$ZoomableImage$3$1$1$1(this.$state, this.$tapOffset, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ZoomableImageState zoomableImageState = this.$state;
            long jT = this.$tapOffset.t();
            this.label = 1;
            if (zoomableImageState.m427toggleDoubleTapZoom3MmeM6k(jT, this) == coroutine_suspended) {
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

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
