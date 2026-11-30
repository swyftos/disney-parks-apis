package com.disney.wdpro.photopasslib.ui.compose.widget;

import a0.c2;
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

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlinx/coroutines/f2;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$toggleDoubleTapZoom$2", f = "ZoomableImageState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ZoomableImageState$toggleDoubleTapZoom$2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super f2>, Object> {
    final /* synthetic */ ZoomTarget $target;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ZoomableImageState this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$toggleDoubleTapZoom$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$toggleDoubleTapZoom$2$1", f = "ZoomableImageState.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ZoomTarget $target;
        int label;
        final /* synthetic */ ZoomableImageState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ZoomableImageState zoomableImageState, ZoomTarget zoomTarget, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = zoomableImageState;
            this.$target = zoomTarget;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ZoomableImageState zoomableImageState, float f, float f2) {
            zoomableImageState.setScale(f);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$target, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                float scale = this.this$0.getScale();
                float scale2 = this.$target.getScale();
                final ZoomableImageState zoomableImageState = this.this$0;
                Function2 function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.d1
                    public final Object invoke(Object obj2, Object obj3) {
                        return ZoomableImageState$toggleDoubleTapZoom$2.AnonymousClass1.invokeSuspend$lambda$0(zoomableImageState, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.label = 1;
                if (c2.m(scale, scale2, 0.0f, (a0.k) null, function2, this, 12, (Object) null) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$toggleDoubleTapZoom$2$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$toggleDoubleTapZoom$2$2", f = "ZoomableImageState.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ZoomTarget $target;
        int label;
        final /* synthetic */ ZoomableImageState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ZoomableImageState zoomableImageState, ZoomTarget zoomTarget, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = zoomableImageState;
            this.$target = zoomTarget;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ZoomableImageState zoomableImageState, float f, float f2) {
            zoomableImageState.setOffsetX(f);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$target, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                float offsetX = this.this$0.getOffsetX();
                float offsetX2 = this.$target.getOffsetX();
                final ZoomableImageState zoomableImageState = this.this$0;
                Function2 function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.e1
                    public final Object invoke(Object obj2, Object obj3) {
                        return ZoomableImageState$toggleDoubleTapZoom$2.AnonymousClass2.invokeSuspend$lambda$0(zoomableImageState, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.label = 1;
                if (c2.m(offsetX, offsetX2, 0.0f, (a0.k) null, function2, this, 12, (Object) null) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$toggleDoubleTapZoom$2$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState$toggleDoubleTapZoom$2$3", f = "ZoomableImageState.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ZoomTarget $target;
        int label;
        final /* synthetic */ ZoomableImageState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ZoomableImageState zoomableImageState, ZoomTarget zoomTarget, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = zoomableImageState;
            this.$target = zoomTarget;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ZoomableImageState zoomableImageState, float f, float f2) {
            zoomableImageState.setOffsetY(f);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$target, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                float offsetY = this.this$0.getOffsetY();
                float offsetY2 = this.$target.getOffsetY();
                final ZoomableImageState zoomableImageState = this.this$0;
                Function2 function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.f1
                    public final Object invoke(Object obj2, Object obj3) {
                        return ZoomableImageState$toggleDoubleTapZoom$2.AnonymousClass3.invokeSuspend$lambda$0(zoomableImageState, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.label = 1;
                if (c2.m(offsetY, offsetY2, 0.0f, (a0.k) null, function2, this, 12, (Object) null) == coroutine_suspended) {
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
    ZoomableImageState$toggleDoubleTapZoom$2(ZoomableImageState zoomableImageState, ZoomTarget zoomTarget, Continuation<? super ZoomableImageState$toggleDoubleTapZoom$2> continuation) {
        super(2, continuation);
        this.this$0 = zoomableImageState;
        this.$target = zoomTarget;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ZoomableImageState$toggleDoubleTapZoom$2 zoomableImageState$toggleDoubleTapZoom$2 = new ZoomableImageState$toggleDoubleTapZoom$2(this.this$0, this.$target, continuation);
        zoomableImageState$toggleDoubleTapZoom$2.L$0 = obj;
        return zoomableImageState$toggleDoubleTapZoom$2;
    }

    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(this.this$0, this.$target, null), 3, (Object) null);
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(this.this$0, this.$target, null), 3, (Object) null);
        return kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(this.this$0, this.$target, null), 3, (Object) null);
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super f2> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
