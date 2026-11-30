package com.disney.wdpro.photopasslib.ui.compose.widget;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.photopasslib.ui.compose.widget.ZoomableImageState", f = "ZoomableImageState.kt", i = {0, 0, 0}, l = {109}, m = "toggleDoubleTapZoom-3MmeM6k", n = {"target", "$v$c$androidx-compose-ui-geometry-Offset$-tapPoint$0", "wasZoomed"}, s = {"L$0", "J$0", "Z$0"}, v = 1)
final class ZoomableImageState$toggleDoubleTapZoom$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ZoomableImageState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ZoomableImageState$toggleDoubleTapZoom$1(ZoomableImageState zoomableImageState, Continuation<? super ZoomableImageState$toggleDoubleTapZoom$1> continuation) {
        super(continuation);
        this.this$0 = zoomableImageState;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m427toggleDoubleTapZoom3MmeM6k(0L, this);
    }
}
