package com.disney.wdpro.photopasslib.ui.compose.widget;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class ZoomableImageKt$ZoomableImage$4$1 implements PointerInputEventHandler {
    final /* synthetic */ kotlinx.coroutines.p0 $coroutineScope;
    final /* synthetic */ ZoomableImageState $state;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageKt$ZoomableImage$4$1$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function3<h2.e, h2.e, Float, Unit> {
        AnonymousClass2(Object obj) {
            super(3, obj, ZoomableImageState.class, "onGesture", "onGesture-Wko1d7g(JJF)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m421invokeWko1d7g(((h2.e) obj).t(), ((h2.e) obj2).t(), ((Number) obj3).floatValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-Wko1d7g, reason: not valid java name */
        public final void m421invokeWko1d7g(long j, long j2, float f) {
            ((ZoomableImageState) ((CallableReference) this).receiver).m425onGestureWko1d7g(j, j2, f);
        }
    }

    ZoomableImageKt$ZoomableImage$4$1(ZoomableImageState zoomableImageState, kotlinx.coroutines.p0 p0Var) {
        this.$state = zoomableImageState;
        this.$coroutineScope = p0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(kotlinx.coroutines.p0 p0Var, ZoomableImageState zoomableImageState, x3.y yVar) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new ZoomableImageKt$ZoomableImage$4$1$3$1(zoomableImageState, yVar, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
        final ZoomableImageState zoomableImageState = this.$state;
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.a1
            public final Object invoke() {
                return Boolean.valueOf(zoomableImageState.isZoomed());
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$state);
        final kotlinx.coroutines.p0 p0Var = this.$coroutineScope;
        final ZoomableImageState zoomableImageState2 = this.$state;
        Object objDetectZoomPanGestures = ZoomableImageKt.detectZoomPanGestures(j0Var, function0, anonymousClass2, new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.b1
            public final Object invoke(Object obj) {
                return ZoomableImageKt$ZoomableImage$4$1.invoke$lambda$1(p0Var, zoomableImageState2, (x3.y) obj);
            }
        }, continuation);
        return objDetectZoomPanGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectZoomPanGestures : Unit.INSTANCE;
    }
}
