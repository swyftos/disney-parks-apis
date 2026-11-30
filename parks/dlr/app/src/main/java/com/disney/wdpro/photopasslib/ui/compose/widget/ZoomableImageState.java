package com.disney.wdpro.photopasslib.ui.compose.widget;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import n1.y1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BT\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u0010\u0010\u0011J0\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010%J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010+J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010+J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010+J\u0017\u00103\u001a\u00020\u000e2\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0004\b1\u00102J%\u00108\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u00020\u0006¢\u0006\u0004\b6\u00107J\u0017\u0010=\u001a\u00020:2\u0006\u00109\u001a\u00020\u0018H\u0000¢\u0006\u0004\b;\u0010<J\u0018\u0010@\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b>\u0010?J\u0018\u0010D\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020AH\u0086@¢\u0006\u0004\bC\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ER\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010ER\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ER\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010FR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010FR/\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010GR\u0016\u0010H\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR$\u0010N\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u00068F@BX\u0086\u000e¢\u0006\f\u001a\u0004\bK\u0010%\"\u0004\bL\u0010MR$\u0010Q\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u00068F@BX\u0086\u000e¢\u0006\f\u001a\u0004\bO\u0010%\"\u0004\bP\u0010MR$\u0010T\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u00068F@BX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010%\"\u0004\bS\u0010MR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\r\u0010U¨\u0006V"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageState;", "", "Ln1/y1;", "scaleState", "offsetXState", "offsetYState", "", "minScale", "maxScale", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "isZoomed", "", "onZoomChanged", "<init>", "(Ln1/y1;Ln1/y1;Ln1/y1;FFLkotlin/jvm/functions/Function1;)V", "axisState", "initialVelocity", "min", "max", "flingAxis", "(Ln1/y1;FFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lh2/e;", "centroid", "oldScale", "newScale", "applyFocalPreservingScale-9KIMszo", "(JFF)V", "applyFocalPreservingScale", "wasZoomed", "notifyZoomChangeIfNeeded", "(Z)V", "clampOffset", "()V", "maxOffsetX", "()F", "minOffsetX", "maxOffsetY", "minOffsetY", "targetScale", "maxOffsetXFor", "(F)F", "minOffsetXFor", "maxOffsetYFor", "minOffsetYFor", "Lx3/r;", "size", "onSizeChanged-ozmzZPI$photopass_release", "(J)V", "onSizeChanged", "pan", "zoom", "onGesture-Wko1d7g", "(JJF)V", "onGesture", "tapPoint", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/ZoomTarget;", "computeDoubleTapTarget-k-4lQ0M$photopass_release", "(J)Lcom/disney/wdpro/photopasslib/ui/compose/widget/ZoomTarget;", "computeDoubleTapTarget", "toggleDoubleTapZoom-3MmeM6k", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleDoubleTapZoom", "Lx3/y;", "velocity", "fling-sF-c-tU", "fling", "Ln1/y1;", "F", "Lkotlin/jvm/functions/Function1;", "containerSize", "J", "value", "getScale", "setScale", "(F)V", "scale", "getOffsetX", "setOffsetX", "offsetX", "getOffsetY", "setOffsetY", "offsetY", "()Z", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZoomableImageState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZoomableImageState.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageState\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,192:1\n65#2:193\n69#2:196\n65#2:203\n69#2:206\n65#2:213\n69#2:216\n60#3:194\n70#3:197\n85#3:200\n90#3:202\n60#3:204\n70#3:207\n85#3:210\n90#3:212\n60#3:214\n70#3:217\n85#3:220\n90#3:222\n22#4:195\n22#4:198\n22#4:205\n22#4:208\n22#4:215\n22#4:218\n54#5:199\n59#5:201\n54#5:209\n59#5:211\n54#5:219\n59#5:221\n*S KotlinDebug\n*F\n+ 1 ZoomableImageState.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ZoomableImageState\n*L\n77#1:193\n78#1:196\n94#1:203\n95#1:206\n141#1:213\n142#1:216\n77#1:194\n78#1:197\n91#1:200\n92#1:202\n94#1:204\n95#1:207\n138#1:210\n139#1:212\n141#1:214\n142#1:217\n159#1:220\n161#1:222\n77#1:195\n78#1:198\n94#1:205\n95#1:208\n141#1:215\n142#1:218\n91#1:199\n92#1:201\n138#1:209\n139#1:211\n159#1:219\n161#1:221\n*E\n"})
public final class ZoomableImageState {
    public static final int $stable = 8;
    private long containerSize;
    private final float maxScale;
    private final float minScale;

    @NotNull
    private final y1 offsetXState;

    @NotNull
    private final y1 offsetYState;

    @NotNull
    private final Function1<Boolean, Unit> onZoomChanged;

    @NotNull
    private final y1 scaleState;

    /* JADX WARN: Multi-variable type inference failed */
    public ZoomableImageState(@NotNull y1 y1Var, @NotNull y1 y1Var2, @NotNull y1 y1Var3, float f, float f2, @NotNull Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(y1Var, "scaleState");
        Intrinsics.checkNotNullParameter(y1Var2, "offsetXState");
        Intrinsics.checkNotNullParameter(y1Var3, "offsetYState");
        Intrinsics.checkNotNullParameter(function1, "onZoomChanged");
        this.scaleState = y1Var;
        this.offsetXState = y1Var2;
        this.offsetYState = y1Var3;
        this.minScale = f;
        this.maxScale = f2;
        this.onZoomChanged = function1;
        this.containerSize = x3.r.b.a();
    }

    /* JADX INFO: renamed from: applyFocalPreservingScale-9KIMszo, reason: not valid java name */
    private final void m422applyFocalPreservingScale9KIMszo(long centroid, float oldScale, float newScale) {
        long j = this.containerSize;
        float f = newScale / oldScale;
        float f2 = 1.0f - f;
        setOffsetX(((Float.intBitsToFloat((int) (centroid >> 32)) - (((int) (j >> 32)) / 2.0f)) * f2) + (getOffsetX() * f));
        setOffsetY(((Float.intBitsToFloat((int) (centroid & 4294967295L)) - (((int) (j & 4294967295L)) / 2.0f)) * f2) + (getOffsetY() * f));
    }

    private final void clampOffset() {
        setOffsetX(RangesKt.coerceIn(getOffsetX(), minOffsetX(), maxOffsetX()));
        setOffsetY(RangesKt.coerceIn(getOffsetY(), minOffsetY(), maxOffsetY()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object flingAxis(final y1 y1Var, float f, float f2, float f3, Continuation<? super Unit> continuation) {
        a0.b bVarB = a0.c.b(y1Var.a(), 0.0f, 2, (Object) null);
        bVarB.w(Boxing.boxFloat(f2), Boxing.boxFloat(f3));
        Object objE = bVarB.e(Boxing.boxFloat(f), a0.c0.c(0.0f, 0.0f, 3, (Object) null), new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.c1
            public final Object invoke(Object obj) {
                return ZoomableImageState.flingAxis$lambda$0(y1Var, (a0.b) obj);
            }
        }, continuation);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flingAxis$lambda$0(y1 y1Var, a0.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "$this$animateDecay");
        y1Var.n(((Number) bVar.n()).floatValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float maxOffsetX() {
        return maxOffsetXFor(getScale());
    }

    private final float maxOffsetXFor(float targetScale) {
        return RangesKt.coerceAtLeast((((int) (this.containerSize >> 32)) * (targetScale - 1.0f)) / 2.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float maxOffsetY() {
        return maxOffsetYFor(getScale());
    }

    private final float maxOffsetYFor(float targetScale) {
        return RangesKt.coerceAtLeast((((int) (this.containerSize & 4294967295L)) * (targetScale - 1.0f)) / 2.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float minOffsetX() {
        return minOffsetXFor(getScale());
    }

    private final float minOffsetXFor(float targetScale) {
        return -maxOffsetXFor(targetScale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float minOffsetY() {
        return minOffsetYFor(getScale());
    }

    private final float minOffsetYFor(float targetScale) {
        return -maxOffsetYFor(targetScale);
    }

    private final void notifyZoomChangeIfNeeded(boolean wasZoomed) {
        if (wasZoomed != isZoomed()) {
            this.onZoomChanged.invoke(Boolean.valueOf(isZoomed()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOffsetX(float f) {
        this.offsetXState.n(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOffsetY(float f) {
        this.offsetYState.n(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScale(float f) {
        this.scaleState.n(f);
    }

    @NotNull
    /* JADX INFO: renamed from: computeDoubleTapTarget-k-4lQ0M$photopass_release, reason: not valid java name */
    public final ZoomTarget m423computeDoubleTapTargetk4lQ0M$photopass_release(long tapPoint) {
        if (isZoomed()) {
            return new ZoomTarget(this.minScale, 0.0f, 0.0f);
        }
        float scale = getScale();
        long j = this.containerSize;
        float f = this.maxScale / scale;
        float f2 = 1.0f - f;
        float fIntBitsToFloat = ((Float.intBitsToFloat((int) (tapPoint >> 32)) - (((int) (j >> 32)) / 2.0f)) * f2) + (getOffsetX() * f);
        float fIntBitsToFloat2 = ((Float.intBitsToFloat((int) (tapPoint & 4294967295L)) - (((int) (j & 4294967295L)) / 2.0f)) * f2) + (getOffsetY() * f);
        float f3 = this.maxScale;
        return new ZoomTarget(f3, RangesKt.coerceIn(fIntBitsToFloat, minOffsetXFor(f3), maxOffsetXFor(this.maxScale)), RangesKt.coerceIn(fIntBitsToFloat2, minOffsetYFor(this.maxScale), maxOffsetYFor(this.maxScale)));
    }

    @Nullable
    /* JADX INFO: renamed from: fling-sF-c-tU, reason: not valid java name */
    public final Object m424flingsFctU(long j, @NotNull Continuation<? super Unit> continuation) {
        Object objG;
        return (isZoomed() && (objG = kotlinx.coroutines.q0.g(new ZoomableImageState$fling$2(this, j, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objG : Unit.INSTANCE;
    }

    public final float getOffsetX() {
        return this.offsetXState.a();
    }

    public final float getOffsetY() {
        return this.offsetYState.a();
    }

    public final float getScale() {
        return this.scaleState.a();
    }

    public final boolean isZoomed() {
        return getScale() > this.minScale;
    }

    /* JADX INFO: renamed from: onGesture-Wko1d7g, reason: not valid java name */
    public final void m425onGestureWko1d7g(long centroid, long pan, float zoom) {
        boolean zIsZoomed = isZoomed();
        float scale = getScale();
        float fCoerceIn = RangesKt.coerceIn(zoom * scale, this.minScale, this.maxScale);
        m422applyFocalPreservingScale9KIMszo(centroid, scale, fCoerceIn);
        setOffsetX(getOffsetX() + Float.intBitsToFloat((int) (pan >> 32)));
        setOffsetY(getOffsetY() + Float.intBitsToFloat((int) (pan & 4294967295L)));
        setScale(fCoerceIn);
        clampOffset();
        notifyZoomChangeIfNeeded(zIsZoomed);
    }

    /* JADX INFO: renamed from: onSizeChanged-ozmzZPI$photopass_release, reason: not valid java name */
    public final void m426onSizeChangedozmzZPI$photopass_release(long size) {
        this.containerSize = size;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: toggleDoubleTapZoom-3MmeM6k, reason: not valid java name */
    public final Object m427toggleDoubleTapZoom3MmeM6k(long j, @NotNull Continuation<? super Unit> continuation) {
        ZoomableImageState$toggleDoubleTapZoom$1 zoomableImageState$toggleDoubleTapZoom$1;
        boolean z;
        if (continuation instanceof ZoomableImageState$toggleDoubleTapZoom$1) {
            zoomableImageState$toggleDoubleTapZoom$1 = (ZoomableImageState$toggleDoubleTapZoom$1) continuation;
            int i = zoomableImageState$toggleDoubleTapZoom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                zoomableImageState$toggleDoubleTapZoom$1.label = i - Integer.MIN_VALUE;
            } else {
                zoomableImageState$toggleDoubleTapZoom$1 = new ZoomableImageState$toggleDoubleTapZoom$1(this, continuation);
            }
        } else {
            zoomableImageState$toggleDoubleTapZoom$1 = new ZoomableImageState$toggleDoubleTapZoom$1(this, continuation);
        }
        Object obj = zoomableImageState$toggleDoubleTapZoom$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zoomableImageState$toggleDoubleTapZoom$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zIsZoomed = isZoomed();
            ZoomTarget zoomTargetM423computeDoubleTapTargetk4lQ0M$photopass_release = m423computeDoubleTapTargetk4lQ0M$photopass_release(j);
            ZoomableImageState$toggleDoubleTapZoom$2 zoomableImageState$toggleDoubleTapZoom$2 = new ZoomableImageState$toggleDoubleTapZoom$2(this, zoomTargetM423computeDoubleTapTargetk4lQ0M$photopass_release, null);
            zoomableImageState$toggleDoubleTapZoom$1.L$0 = SpillingKt.nullOutSpilledVariable(zoomTargetM423computeDoubleTapTargetk4lQ0M$photopass_release);
            zoomableImageState$toggleDoubleTapZoom$1.J$0 = j;
            zoomableImageState$toggleDoubleTapZoom$1.Z$0 = zIsZoomed;
            zoomableImageState$toggleDoubleTapZoom$1.label = 1;
            if (kotlinx.coroutines.q0.g(zoomableImageState$toggleDoubleTapZoom$2, zoomableImageState$toggleDoubleTapZoom$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            z = zIsZoomed;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = zoomableImageState$toggleDoubleTapZoom$1.Z$0;
            ResultKt.throwOnFailure(obj);
        }
        notifyZoomChangeIfNeeded(z);
        return Unit.INSTANCE;
    }
}
