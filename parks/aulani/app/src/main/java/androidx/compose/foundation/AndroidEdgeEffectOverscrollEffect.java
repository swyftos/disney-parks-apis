package androidx.compose.foundation;

import android.content.Context;
import android.widget.EdgeEffect;
import androidx.collection.SieveCacheKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0$H\u0016¢\u0006\u0004\b%\u0010&J<\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020)2\"\u0010*\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020)\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0,\u0012\u0006\u0012\u0004\u0018\u00010-0+H\u0096@¢\u0006\u0004\b.\u0010/J\u0017\u00103\u001a\u00020\u00132\u0006\u00104\u001a\u000201H\u0000¢\u0006\u0004\b5\u00106J\u000f\u00109\u001a\u00020\rH\u0000¢\u0006\u0004\b:\u0010;J\r\u0010B\u001a\u00020\u0013H\u0000¢\u0006\u0002\bCJ\b\u0010D\u001a\u00020\u0013H\u0002J\u0017\u0010E\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\rH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020I2\u0006\u0010J\u001a\u00020\rH\u0002¢\u0006\u0004\bN\u0010LJ\u0017\u0010O\u001a\u00020I2\u0006\u0010J\u001a\u00020\rH\u0002¢\u0006\u0004\bP\u0010LJ\u0017\u0010Q\u001a\u00020I2\u0006\u0010J\u001a\u00020\rH\u0002¢\u0006\u0004\bR\u0010LR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u00020\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0014\u00102\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u001bR\u0010\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\u00020?X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010A¨\u0006S"}, d2 = {"Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "Landroidx/compose/foundation/OverscrollEffect;", "context", "Landroid/content/Context;", "density", "Landroidx/compose/ui/unit/Density;", "glowColor", "Landroidx/compose/ui/graphics/Color;", "glowDrawPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "<init>", "(Landroid/content/Context;Landroidx/compose/ui/unit/Density;JLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "pointerPosition", "Landroidx/compose/ui/geometry/Offset;", "J", "edgeEffectWrapper", "Landroidx/compose/foundation/EdgeEffectWrapper;", "redrawSignal", "Landroidx/compose/runtime/MutableState;", "", "getRedrawSignal$foundation_release", "()Landroidx/compose/runtime/MutableState;", "invalidationEnabled", "", "getInvalidationEnabled$foundation_release$annotations", "()V", "getInvalidationEnabled$foundation_release", "()Z", "setInvalidationEnabled$foundation_release", "(Z)V", "scrollCycleInProgress", "applyToScroll", "delta", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "performScroll", "Lkotlin/Function1;", "applyToScroll-Rhakbz0", "(JILkotlin/jvm/functions/Function1;)J", "applyToFling", "velocity", "Landroidx/compose/ui/unit/Velocity;", "performFling", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "applyToFling-BMRW4eQ", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "containerSize", "Landroidx/compose/ui/geometry/Size;", "isInProgress", "updateSize", "size", "updateSize-uvyYCjk$foundation_release", "(J)V", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "displacement", "displacement-F1C5BW0$foundation_release", "()J", "pointerInputNode", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "node", "Landroidx/compose/ui/node/DelegatableNode;", "getNode", "()Landroidx/compose/ui/node/DelegatableNode;", "invalidateOverscroll", "invalidateOverscroll$foundation_release", "animateToReleaseIfNeeded", "releaseOppositeOverscroll", "releaseOppositeOverscroll-k-4lQ0M", "(J)Z", "pullTop", "", "scroll", "pullTop-k-4lQ0M", "(J)F", "pullBottom", "pullBottom-k-4lQ0M", "pullLeft", "pullLeft-k-4lQ0M", "pullRight", "pullRight-k-4lQ0M", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AndroidEdgeEffectOverscrollEffect implements OverscrollEffect {
    public static final int $stable = 0;
    private long containerSize;
    private final Density density;
    private final EdgeEffectWrapper edgeEffectWrapper;
    private boolean invalidationEnabled;
    private final DelegatableNode node;
    private long pointerId;
    private final SuspendingPointerInputModifierNode pointerInputNode;
    private long pointerPosition;
    private final MutableState<Unit> redrawSignal;
    private boolean scrollCycleInProgress;

    static {
    }

    public /* synthetic */ AndroidEdgeEffectOverscrollEffect(Context r1, Density r2, long r3, PaddingValues r5, DefaultConstructorMarker r6) {
        this(r1, r2, r3, r5);
    }

    public static /* synthetic */ void getInvalidationEnabled$foundation_release$annotations() {
    }

    private AndroidEdgeEffectOverscrollEffect(Context r3, Density r4, long r5, PaddingValues r7) {
        this.density = r4;
        this.pointerPosition = Offset.Companion.getUnspecified-F1C5BW0();
        EdgeEffectWrapper r6 = new EdgeEffectWrapper(r3, ColorKt.toArgb-8_81llA(r5));
        this.edgeEffectWrapper = r6;
        this.redrawSignal = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
        this.invalidationEnabled = true;
        this.containerSize = Size.Companion.getZero-NH-jbRc();
        this.pointerId = PointerId.constructor-impl(-1);
        DelegatableNode r8 = SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(new AndroidEdgeEffectOverscrollEffect$pointerInputNode$1(this));
        this.pointerInputNode = r8;
        this.node = new StretchOverscrollNode(r8, this, r6);
    }

    public static final /* synthetic */ long access$getPointerId$p(AndroidEdgeEffectOverscrollEffect r2) {
        return r2.pointerId;
    }

    public static final /* synthetic */ void access$setPointerId$p(AndroidEdgeEffectOverscrollEffect r0, long r1) {
        r0.pointerId = r1;
    }

    public static final /* synthetic */ void access$setPointerPosition$p(AndroidEdgeEffectOverscrollEffect r0, long r1) {
        r0.pointerPosition = r1;
    }

    public final MutableState<Unit> getRedrawSignal$foundation_release() {
        return this.redrawSignal;
    }

    public final boolean getInvalidationEnabled$foundation_release() {
        return this.invalidationEnabled;
    }

    public final void setInvalidationEnabled$foundation_release(boolean r1) {
        this.invalidationEnabled = r1;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0, reason: not valid java name */
    public long mo327applyToScrollRhakbz0(long r21, int r23, Function1<? super Offset, Offset> r24) {
        if (Size.isEmpty-impl(this.containerSize) == false) goto L7;
        return ((Offset) r24.invoke(Offset.box-impl(r21))).unbox-impl();
    L7:
        if (this.scrollCycleInProgress == false) goto L9;
    L21:
        float r4 = AndroidOverscroll_androidKt.m344access$destretchMultiplierGyEprt8(r23);
        long r6 = Offset.times-tuRUvjQ(r21, r4);
        int r10 = (int) (r21 & 4294967295L);
        if (Float.intBitsToFloat(r10) != 0.0f) goto L25;
    L23:
        float r11 = 0.0f;
    L45:
        int r13 = (int) (r21 >> 32);
        if (Float.intBitsToFloat(r13) != 0.0f) goto L49;
    L47:
        float r5 = 0.0f;
    L69:
        long r7 = Offset.constructor-impl((Float.floatToRawIntBits(r5) << 32) | (((long) Float.floatToRawIntBits(r11)) & 4294967295L));
        if (Offset.equals-impl0(r7, Offset.Companion.getZero-F1C5BW0()) == true) goto L72;
        invalidateOverscroll$foundation_release();
    L72:
        long r14 = Offset.minus-MK-Hz9U(r21, r7);
        long r3 = ((Offset) r24.invoke(Offset.box-impl(r14))).unbox-impl();
        long r8 = Offset.minus-MK-Hz9U(r14, r3);
        if (Float.intBitsToFloat((int) (r14 >> 32)) != 0.0f) goto L78;
        if (Float.intBitsToFloat((int) (r14 & 4294967295L)) != 0.0f) goto L78;
    L92:
        if (NestedScrollSource.equals-impl0(r23, NestedScrollSource.Companion.getUserInput-WNlRxjI()) == false) goto L112;
        int r12 = (int) (r8 >> 32);
        if (Float.intBitsToFloat(r12) <= 0.5f) goto L98;
        m322pullLeftk4lQ0M(r8);
    L96:
        boolean r15 = true;
    L101:
        int r9 = (int) (r8 & 4294967295L);
        if (Float.intBitsToFloat(r9) <= 0.5f) goto L106;
        m324pullTopk4lQ0M(r8);
    L104:
        boolean r16 = true;
    L109:
        if (r15 == true) goto L111;
        if (r16 == true) goto L111;
    L113:
        boolean r17 = false;
    L115:
        if (Offset.equals-impl0(r14, Offset.Companion.getZero-F1C5BW0()) == false) goto L117;
    L122:
        if (r17 == false) goto L125;
        invalidateOverscroll$foundation_release();
    L125:
        return Offset.plus-MK-Hz9U(r7, r3);
    L117:
        if (m325releaseOppositeOverscrollk4lQ0M(r21) == true) goto L121;
        if (r17 == true) goto L121;
        r17 = false;
    L121:
        r17 = true;
    L111:
        r17 = true;
        goto L115
    L106:
        if (Float.intBitsToFloat(r9) >= (-0.5f)) goto L108;
        m321pullBottomk4lQ0M(r8);
        goto L104
    L108:
        r16 = false;
        goto L109
    L98:
        if (Float.intBitsToFloat(r12) >= (-0.5f)) goto L100;
        m323pullRightk4lQ0M(r8);
        goto L96
    L100:
        r15 = false;
        goto L101
    L112:
        r7 = r7;
    L78:
        if (Float.intBitsToFloat((int) (r3 >> 32)) == 0.0f) goto L80;
    L82:
        EdgeEffectWrapper r18 = this.edgeEffectWrapper;
        if (r18.isLeftStretched() == false) goto L85;
    L90:
        animateToReleaseIfNeeded();
        goto L92
    L85:
        if (r18.isTopStretched() == true) goto L90;
        if (r18.isRightStretched() == true) goto L90;
        if (r18.isBottomStretched() == false) goto L92;
    L80:
        if (Float.intBitsToFloat((int) (r3 & 4294967295L)) != 0.0f) goto L82;
    L49:
        if (this.edgeEffectWrapper.isLeftStretched() == false) goto L60;
        if (Float.intBitsToFloat(r13) >= 0.0f) goto L60;
        float r19 = m322pullLeftk4lQ0M(r6);
        if (this.edgeEffectWrapper.isLeftStretched() == true) goto L56;
        this.edgeEffectWrapper.getOrCreateLeftEffect().finish();
    L56:
        if (r19 != Float.intBitsToFloat((int) (r6 >> 32))) goto L58;
        r5 = Float.intBitsToFloat(r13);
    L58:
        r5 = r19 / r4;
    L60:
        if (this.edgeEffectWrapper.isRightStretched() == false) goto L47;
        if (Float.intBitsToFloat(r13) <= 0.0f) goto L47;
        r19 = m323pullRightk4lQ0M(r6);
        if (this.edgeEffectWrapper.isRightStretched() == true) goto L67;
        this.edgeEffectWrapper.getOrCreateRightEffect().finish();
    L67:
        if (r19 != Float.intBitsToFloat((int) (r6 >> 32))) goto L58;
        r5 = Float.intBitsToFloat(r13);
        goto L69
    L25:
        if (this.edgeEffectWrapper.isTopStretched() == false) goto L36;
        if (Float.intBitsToFloat(r10) >= 0.0f) goto L36;
        float r110 = m324pullTopk4lQ0M(r6);
        if (this.edgeEffectWrapper.isTopStretched() == true) goto L32;
        this.edgeEffectWrapper.getOrCreateTopEffect().finish();
    L32:
        if (r110 != Float.intBitsToFloat((int) (r6 & 4294967295L))) goto L34;
        r11 = Float.intBitsToFloat(r10);
    L34:
        r11 = r110 / r4;
    L36:
        if (this.edgeEffectWrapper.isBottomStretched() == false) goto L23;
        if (Float.intBitsToFloat(r10) <= 0.0f) goto L23;
        r110 = m321pullBottomk4lQ0M(r6);
        if (this.edgeEffectWrapper.isBottomStretched() == true) goto L43;
        this.edgeEffectWrapper.getOrCreateBottomEffect().finish();
    L43:
        if (r110 != Float.intBitsToFloat((int) (r6 & 4294967295L))) goto L34;
        r11 = Float.intBitsToFloat(r10);
        goto L45
    L9:
        if (this.edgeEffectWrapper.isLeftStretched() == false) goto L12;
        m322pullLeftk4lQ0M(Offset.Companion.getZero-F1C5BW0());
    L12:
        if (this.edgeEffectWrapper.isRightStretched() == false) goto L15;
        m323pullRightk4lQ0M(Offset.Companion.getZero-F1C5BW0());
    L15:
        if (this.edgeEffectWrapper.isTopStretched() == false) goto L18;
        m324pullTopk4lQ0M(Offset.Companion.getZero-F1C5BW0());
    L18:
        if (this.edgeEffectWrapper.isBottomStretched() == false) goto L20;
        m321pullBottomk4lQ0M(Offset.Companion.getZero-F1C5BW0());
    L20:
        this.scrollCycleInProgress = true;
        goto L21
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ, reason: not valid java name */
    public Object mo326applyToFlingBMRW4eQ(long r12, Function2<? super Velocity, ? super Continuation<? super Velocity>, ? extends Object> r14, Continuation<? super Unit> r15) {
        if ((r15 instanceof AndroidEdgeEffectOverscrollEffect$applyToFling$1) == false) goto L7;
        AndroidEdgeEffectOverscrollEffect$applyToFling$1 r0 = (AndroidEdgeEffectOverscrollEffect$applyToFling$1) r15;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r16 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L16;
        if (r2 == 1) goto L15;
        if (r2 != 2) goto L14;
        long r13 = r0.J$0;
        ResultKt.throwOnFailure(r16);
    L51:
        long r17 = Velocity.minus-AH228Gc(r13, ((Velocity) r16).unbox-impl());
        this.scrollCycleInProgress = false;
        if (Velocity.getX-impl(r17) <= 0.0f) goto L55;
        EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.edgeEffectWrapper.getOrCreateLeftEffect(), MathKt.roundToInt(Velocity.getX-impl(r17)));
    L58:
        if (Velocity.getY-impl(r17) <= 0.0f) goto L61;
        EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.edgeEffectWrapper.getOrCreateTopEffect(), MathKt.roundToInt(Velocity.getY-impl(r17)));
    L63:
        animateToReleaseIfNeeded();
        return Unit.INSTANCE;
    L61:
        if (Velocity.getY-impl(r17) >= 0.0f) goto L63;
        EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.edgeEffectWrapper.getOrCreateBottomEffect(), -MathKt.roundToInt(Velocity.getY-impl(r17)));
        goto L63
    L55:
        if (Velocity.getX-impl(r17) >= 0.0f) goto L58;
        EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.edgeEffectWrapper.getOrCreateRightEffect(), -MathKt.roundToInt(Velocity.getX-impl(r17)));
        goto L58
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        ResultKt.throwOnFailure(r16);
    L22:
        return Unit.INSTANCE;
    L16:
        ResultKt.throwOnFailure(r16);
        if (Size.isEmpty-impl(this.containerSize) == false) goto L24;
        Velocity r11 = Velocity.box-impl(r12);
        r0.label = 1;
        if (r14.invoke(r11, r0) != r1) goto L22;
    L50:
        return r1;
    L24:
        if (this.edgeEffectWrapper.isLeftStretched() == false) goto L29;
        if (Velocity.getX-impl(r12) >= 0.0f) goto L29;
        float r18 = EdgeEffectCompat.INSTANCE.absorbToRelaxIfNeeded(this.edgeEffectWrapper.getOrCreateLeftEffect(), Velocity.getX-impl(r12), Float.intBitsToFloat((int) (this.containerSize >> 32)), this.density);
    L35:
        if (this.edgeEffectWrapper.isTopStretched() == false) goto L40;
        if (Velocity.getY-impl(r12) >= 0.0f) goto L40;
        float r3 = EdgeEffectCompat.INSTANCE.absorbToRelaxIfNeeded(this.edgeEffectWrapper.getOrCreateTopEffect(), Velocity.getY-impl(r12), Float.intBitsToFloat((int) (4294967295L & this.containerSize)), this.density);
    L45:
        long r6 = VelocityKt.Velocity(r18, r3);
        if (Velocity.equals-impl0(r6, Velocity.Companion.getZero-9UxMQ8M()) == true) goto L48;
        invalidateOverscroll$foundation_release();
    L48:
        r13 = Velocity.minus-AH228Gc(r12, r6);
        Velocity r19 = Velocity.box-impl(r13);
        r0.J$0 = r13;
        r0.label = 2;
        r16 = r14.invoke(r19, r0);
        if (r16 != r1) goto L51;
    L40:
        if (this.edgeEffectWrapper.isBottomStretched() == true) goto L42;
    L44:
        r3 = 0.0f;
        goto L45
    L42:
        if (Velocity.getY-impl(r12) <= 0.0f) goto L44;
        r3 = -EdgeEffectCompat.INSTANCE.absorbToRelaxIfNeeded(this.edgeEffectWrapper.getOrCreateBottomEffect(), -Velocity.getY-impl(r12), Float.intBitsToFloat((int) (4294967295L & this.containerSize)), this.density);
    L29:
        if (this.edgeEffectWrapper.isRightStretched() == true) goto L31;
    L33:
        r18 = 0.0f;
        goto L35
    L31:
        if (Velocity.getX-impl(r12) <= 0.0f) goto L33;
        r18 = -EdgeEffectCompat.INSTANCE.absorbToRelaxIfNeeded(this.edgeEffectWrapper.getOrCreateRightEffect(), -Velocity.getX-impl(r12), Float.intBitsToFloat((int) (this.containerSize >> 32)), this.density);
    L7:
        r0 = new AndroidEdgeEffectOverscrollEffect$applyToFling$1(this, r15);
        goto L8
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public boolean isInProgress() {
        EdgeEffectWrapper r4 = this.edgeEffectWrapper;
        EdgeEffect r0 = EdgeEffectWrapper.access$getTopEffect$p(r4);
        if (r0 != null) goto L5;
    L8:
        EdgeEffect r1 = EdgeEffectWrapper.access$getBottomEffect$p(r4);
        if (r1 != null) goto L11;
    L14:
        EdgeEffect r2 = EdgeEffectWrapper.access$getLeftEffect$p(r4);
        if (r2 != null) goto L17;
    L20:
        EdgeEffect r5 = EdgeEffectWrapper.access$getRightEffect$p(r4);
        if (r5 != null) goto L23;
        return false;
    L23:
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(r5) == 0.0f) goto L28;
        return true;
    L28:
        return false;
    L17:
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(r2) == 0.0f) goto L20;
        return true;
    L11:
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(r1) == 0.0f) goto L14;
        return true;
    L5:
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(r0) == 0.0f) goto L8;
        return true;
    }

    /* JADX INFO: renamed from: updateSize-uvyYCjk$foundation_release, reason: not valid java name */
    public final void m329updateSizeuvyYCjk$foundation_release(long r10) {
        boolean r0 = Size.equals-impl0(this.containerSize, Size.Companion.getZero-NH-jbRc());
        boolean r1 = Size.equals-impl0(r10, this.containerSize);
        this.containerSize = r10;
        if (r1 == true) goto L5;
        EdgeEffectWrapper r2 = this.edgeEffectWrapper;
        int r4 = MathKt.roundToInt(Float.intBitsToFloat((int) (r10 >> 32)));
        long r11 = ((long) MathKt.roundToInt(Float.intBitsToFloat((int) (r10 & 4294967295L)))) & 4294967295L;
        r2.m414updateSizeozmzZPI(IntSize.constructor-impl(r11 | (((long) r4) << 32)));
    L5:
        if (r0 == true) goto L9;
        if (r1 == true) goto L10;
        animateToReleaseIfNeeded();
        return;
    L10:
        return;
    }

    /* JADX INFO: renamed from: displacement-F1C5BW0$foundation_release, reason: not valid java name */
    public final long m328displacementF1C5BW0$foundation_release() {
        long r0 = this.pointerPosition;
        if ((SieveCacheKt.InvalidMapping & r0) != 9205357640488583168L) goto L6;
        r0 = SizeKt.getCenter-uvyYCjk(this.containerSize);
    L6:
        float r3 = Float.intBitsToFloat((int) (r0 >> 32)) / Float.intBitsToFloat((int) (this.containerSize >> 32));
        float r1 = Float.intBitsToFloat((int) (r0 & 4294967295L)) / Float.intBitsToFloat((int) (this.containerSize & 4294967295L));
        long r6 = Float.floatToRawIntBits(r3);
        return Offset.constructor-impl((((long) Float.floatToRawIntBits(r1)) & 4294967295L) | (r6 << 32));
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public DelegatableNode getNode() {
        return this.node;
    }

    public final void invalidateOverscroll$foundation_release() {
        if (this.invalidationEnabled == false) goto L6;
        this.redrawSignal.setValue(Unit.INSTANCE);
        return;
    }

    private final void animateToReleaseIfNeeded() {
        EdgeEffectWrapper r0 = this.edgeEffectWrapper;
        EdgeEffect r1 = EdgeEffectWrapper.access$getTopEffect$p(r0);
        boolean r2 = true;
        if (r1 == null) goto L5;
        r1.onRelease();
        boolean r3 = !r1.isFinished();
    L6:
        EdgeEffect r4 = EdgeEffectWrapper.access$getBottomEffect$p(r0);
        if (r4 == null) goto L14;
        r4.onRelease();
        if (r4.isFinished() == false) goto L13;
        if (r3 == true) goto L13;
        r3 = false;
    L13:
        r3 = true;
    L14:
        EdgeEffect r5 = EdgeEffectWrapper.access$getLeftEffect$p(r0);
        if (r5 == null) goto L22;
        r5.onRelease();
        if (r5.isFinished() == false) goto L21;
        if (r3 == true) goto L21;
        r3 = false;
    L21:
        r3 = true;
    L22:
        EdgeEffect r6 = EdgeEffectWrapper.access$getRightEffect$p(r0);
        if (r6 == null) goto L30;
        r6.onRelease();
        if (r6.isFinished() == false) goto L29;
        if (r3 == true) goto L29;
        r2 = false;
    L29:
        r3 = r2;
    L30:
        if (r3 == false) goto L33;
        invalidateOverscroll$foundation_release();
        return;
    L33:
        return;
    L5:
        r3 = false;
        goto L6
    }

    /* JADX INFO: renamed from: releaseOppositeOverscroll-k-4lQ0M, reason: not valid java name */
    private final boolean m325releaseOppositeOverscrollk4lQ0M(long r11) {
        if (this.edgeEffectWrapper.isLeftAnimating() == false) goto L7;
        int r0 = (int) (r11 >> 32);
        if (Float.intBitsToFloat(r0) >= 0.0f) goto L7;
        EdgeEffectCompat.INSTANCE.onReleaseWithOppositeDelta(this.edgeEffectWrapper.getOrCreateLeftEffect(), Float.intBitsToFloat(r0));
        boolean r1 = this.edgeEffectWrapper.isLeftAnimating();
    L9:
        if (this.edgeEffectWrapper.isRightAnimating() == false) goto L20;
        int r2 = (int) (r11 >> 32);
        if (Float.intBitsToFloat(r2) <= 0.0f) goto L20;
        EdgeEffectCompat.INSTANCE.onReleaseWithOppositeDelta(this.edgeEffectWrapper.getOrCreateRightEffect(), Float.intBitsToFloat(r2));
        if (r1 == false) goto L15;
    L18:
        r1 = true;
        goto L20
    L15:
        if (this.edgeEffectWrapper.isRightAnimating() == true) goto L18;
        r1 = false;
    L20:
        if (this.edgeEffectWrapper.isTopAnimating() == false) goto L31;
        int r3 = (int) (r11 & 4294967295L);
        if (Float.intBitsToFloat(r3) >= 0.0f) goto L31;
        EdgeEffectCompat.INSTANCE.onReleaseWithOppositeDelta(this.edgeEffectWrapper.getOrCreateTopEffect(), Float.intBitsToFloat(r3));
        if (r1 == false) goto L26;
    L29:
        r1 = true;
        goto L31
    L26:
        if (this.edgeEffectWrapper.isTopAnimating() == true) goto L29;
        r1 = false;
    L31:
        if (this.edgeEffectWrapper.isBottomAnimating() == false) goto L41;
        int r12 = (int) (r11 & 4294967295L);
        if (Float.intBitsToFloat(r12) <= 0.0f) goto L41;
        EdgeEffectCompat.INSTANCE.onReleaseWithOppositeDelta(this.edgeEffectWrapper.getOrCreateBottomEffect(), Float.intBitsToFloat(r12));
        if (r1 == false) goto L37;
    L40:
        return true;
    L37:
        if (this.edgeEffectWrapper.isBottomAnimating() == true) goto L40;
        return false;
    L41:
        return r1;
    L7:
        r1 = false;
        goto L9
    }

    /* JADX INFO: renamed from: pullTop-k-4lQ0M, reason: not valid java name */
    private final float m324pullTopk4lQ0M(long r7) {
        float r0 = Float.intBitsToFloat((int) (m328displacementF1C5BW0$foundation_release() >> 32));
        int r8 = (int) (r7 & 4294967295L);
        float r9 = Float.intBitsToFloat(r8) / Float.intBitsToFloat((int) (this.containerSize & 4294967295L));
        EdgeEffect r3 = this.edgeEffectWrapper.getOrCreateTopEffect();
        float r10 = EdgeEffectCompat.INSTANCE.onPullDistanceCompat(r3, r9, r0) * Float.intBitsToFloat((int) (this.containerSize & 4294967295L));
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(r3) != 0.0f) goto L6;
        return r10;
    L6:
        return Float.intBitsToFloat(r8);
    }

    /* JADX INFO: renamed from: pullBottom-k-4lQ0M, reason: not valid java name */
    private final float m321pullBottomk4lQ0M(long r7) {
        float r0 = Float.intBitsToFloat((int) (m328displacementF1C5BW0$foundation_release() >> 32));
        int r8 = (int) (r7 & 4294967295L);
        float r9 = Float.intBitsToFloat(r8) / Float.intBitsToFloat((int) (this.containerSize & 4294967295L));
        EdgeEffect r3 = this.edgeEffectWrapper.getOrCreateBottomEffect();
        float r10 = (-EdgeEffectCompat.INSTANCE.onPullDistanceCompat(r3, -r9, 1 - r0)) * Float.intBitsToFloat((int) (this.containerSize & 4294967295L));
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(r3) != 0.0f) goto L6;
        return r10;
    L6:
        return Float.intBitsToFloat(r8);
    }

    /* JADX INFO: renamed from: pullLeft-k-4lQ0M, reason: not valid java name */
    private final float m322pullLeftk4lQ0M(long r6) {
        float r0 = Float.intBitsToFloat((int) (m328displacementF1C5BW0$foundation_release() & 4294967295L));
        int r7 = (int) (r6 >> 32);
        float r8 = Float.intBitsToFloat(r7) / Float.intBitsToFloat((int) (this.containerSize >> 32));
        EdgeEffect r2 = this.edgeEffectWrapper.getOrCreateLeftEffect();
        float r9 = EdgeEffectCompat.INSTANCE.onPullDistanceCompat(r2, r8, 1 - r0) * Float.intBitsToFloat((int) (this.containerSize >> 32));
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(r2) != 0.0f) goto L6;
        return r9;
    L6:
        return Float.intBitsToFloat(r7);
    }

    /* JADX INFO: renamed from: pullRight-k-4lQ0M, reason: not valid java name */
    private final float m323pullRightk4lQ0M(long r6) {
        float r0 = Float.intBitsToFloat((int) (m328displacementF1C5BW0$foundation_release() & 4294967295L));
        int r7 = (int) (r6 >> 32);
        float r8 = Float.intBitsToFloat(r7) / Float.intBitsToFloat((int) (this.containerSize >> 32));
        EdgeEffect r2 = this.edgeEffectWrapper.getOrCreateRightEffect();
        float r9 = (-EdgeEffectCompat.INSTANCE.onPullDistanceCompat(r2, -r8, r0)) * Float.intBitsToFloat((int) (this.containerSize >> 32));
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(r2) != 0.0f) goto L6;
        return r9;
    L6:
        return Float.intBitsToFloat(r7);
    }
}
