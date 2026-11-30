package com.disney.wdpro.photopasslib.ui.compose.widget;

import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.f2;
import n1.y1;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$fling$2", f = "ZoomableImageState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ZoomableImageState$fling$2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super f2>, Object> {

    /* JADX INFO: renamed from: $$v$c$androidx-compose-ui-unit-Velocity$-velocity$0, reason: not valid java name */
    final /* synthetic */ long f42$$v$c$androidxcomposeuiunitVelocity$velocity$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ZoomableImageState this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$fling$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$fling$2$1", f = "ZoomableImageState.kt", i = {}, l = {ProfilePreference.MAGIC_BAND_LINKED_REQUEST_CODE}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: $$v$c$androidx-compose-ui-unit-Velocity$-velocity$0, reason: not valid java name */
        final /* synthetic */ long f43$$v$c$androidxcomposeuiunitVelocity$velocity$0;
        int label;
        final /* synthetic */ ZoomableImageState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ZoomableImageState zoomableImageState, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = zoomableImageState;
            this.f43$$v$c$androidxcomposeuiunitVelocity$velocity$0 = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.f43$$v$c$androidxcomposeuiunitVelocity$velocity$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ZoomableImageState zoomableImageState = this.this$0;
                y1 y1Var = zoomableImageState.offsetXState;
                float fH = x3.y.h(this.f43$$v$c$androidxcomposeuiunitVelocity$velocity$0);
                float fMinOffsetX = this.this$0.minOffsetX();
                float fMaxOffsetX = this.this$0.maxOffsetX();
                this.label = 1;
                if (zoomableImageState.flingAxis(y1Var, fH, fMinOffsetX, fMaxOffsetX, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$fling$2$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$fling$2$2", f = "ZoomableImageState.kt", i = {}, l = {ProfilePreference.SHOW_QR_REQUEST_CODE}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: $$v$c$androidx-compose-ui-unit-Velocity$-velocity$0, reason: not valid java name */
        final /* synthetic */ long f44$$v$c$androidxcomposeuiunitVelocity$velocity$0;
        int label;
        final /* synthetic */ ZoomableImageState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ZoomableImageState zoomableImageState, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = zoomableImageState;
            this.f44$$v$c$androidxcomposeuiunitVelocity$velocity$0 = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.f44$$v$c$androidxcomposeuiunitVelocity$velocity$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ZoomableImageState zoomableImageState = this.this$0;
                y1 y1Var = zoomableImageState.offsetYState;
                float fI = x3.y.i(this.f44$$v$c$androidxcomposeuiunitVelocity$velocity$0);
                float fMinOffsetY = this.this$0.minOffsetY();
                float fMaxOffsetY = this.this$0.maxOffsetY();
                this.label = 1;
                if (zoomableImageState.flingAxis(y1Var, fI, fMinOffsetY, fMaxOffsetY, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ZoomableImageState$fling$2(ZoomableImageState zoomableImageState, long j, Continuation<? super ZoomableImageState$fling$2> continuation) {
        super(2, continuation);
        this.this$0 = zoomableImageState;
        this.f42$$v$c$androidxcomposeuiunitVelocity$velocity$0 = j;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ZoomableImageState$fling$2 zoomableImageState$fling$2 = new ZoomableImageState$fling$2(this.this$0, this.f42$$v$c$androidxcomposeuiunitVelocity$velocity$0, continuation);
        zoomableImageState$fling$2.L$0 = obj;
        return zoomableImageState$fling$2;
    }

    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(this.this$0, this.f42$$v$c$androidxcomposeuiunitVelocity$velocity$0, null), 3, (Object) null);
        return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(this.this$0, this.f42$$v$c$androidxcomposeuiunitVelocity$velocity$0, null), 3, (Object) null);
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super f2> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
