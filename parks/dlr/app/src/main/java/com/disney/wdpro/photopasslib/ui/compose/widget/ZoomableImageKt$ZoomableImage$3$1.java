package com.disney.wdpro.photopasslib.ui.compose.widget;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d0.e2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final class ZoomableImageKt$ZoomableImage$3$1 implements PointerInputEventHandler {
    final /* synthetic */ kotlinx.coroutines.p0 $coroutineScope;
    final /* synthetic */ Function0<Unit> $onTap;
    final /* synthetic */ ZoomableImageState $state;

    ZoomableImageKt$ZoomableImage$3$1(kotlinx.coroutines.p0 p0Var, ZoomableImageState zoomableImageState, Function0<Unit> function0) {
        this.$coroutineScope = p0Var;
        this.$state = zoomableImageState;
        this.$onTap = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(kotlinx.coroutines.p0 p0Var, ZoomableImageState zoomableImageState, h2.e eVar) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new ZoomableImageKt$ZoomableImage$3$1$1$1(zoomableImageState, eVar, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(Function0 function0, h2.e eVar) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
        final kotlinx.coroutines.p0 p0Var = this.$coroutineScope;
        final ZoomableImageState zoomableImageState = this.$state;
        Function1 function1 = new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.y0
            public final Object invoke(Object obj) {
                return ZoomableImageKt$ZoomableImage$3$1.invoke$lambda$0(p0Var, zoomableImageState, (h2.e) obj);
            }
        };
        final Function0<Unit> function0 = this.$onTap;
        Object objK = e2.k(j0Var, function1, (Function1) null, (Function3) null, new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.z0
            public final Object invoke(Object obj) {
                return ZoomableImageKt$ZoomableImage$3$1.invoke$lambda$1(function0, (h2.e) obj);
            }
        }, continuation, 6, (Object) null);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }
}
