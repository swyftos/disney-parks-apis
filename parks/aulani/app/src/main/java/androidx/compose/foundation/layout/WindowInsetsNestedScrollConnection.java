package androidx.compose.foundation.layout;

import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010#\u001a\u0004\u0018\u00010\u0016H\u0082@¢\u0006\u0002\u0010$J\u001f\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J'\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u00101\u001a\u00020\u001cH\u0002¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\u0002052\u0006\u0010'\u001a\u000205H\u0096@¢\u0006\u0004\b6\u00107J \u00108\u001a\u0002052\u0006\u0010-\u001a\u0002052\u0006\u0010'\u001a\u000205H\u0096@¢\u0006\u0004\b9\u0010:J(\u0010;\u001a\u0002052\u0006\u0010'\u001a\u0002052\u0006\u0010<\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020 2\u0006\u0010A\u001a\u00020\u001cH\u0002J\u0018\u0010B\u001a\u00020 2\u0006\u0010C\u001a\u00020\u00162\u0006\u0010D\u001a\u00020EH\u0016J\u0006\u0010F\u001a\u00020 J\u0010\u0010G\u001a\u00020 2\u0006\u0010C\u001a\u00020\u0016H\u0016J\u0012\u0010H\u001a\u00020 2\b\u0010C\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010I\u001a\u00020 H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroid/view/WindowInsetsAnimationControlListener;", "windowInsets", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "view", "Landroid/view/View;", "sideCalculator", "Landroidx/compose/foundation/layout/SideCalculator;", "density", "Landroidx/compose/ui/unit/Density;", "<init>", "(Landroidx/compose/foundation/layout/AndroidWindowInsets;Landroid/view/View;Landroidx/compose/foundation/layout/SideCalculator;Landroidx/compose/ui/unit/Density;)V", "getWindowInsets", "()Landroidx/compose/foundation/layout/AndroidWindowInsets;", "getView", "()Landroid/view/View;", "getSideCalculator", "()Landroidx/compose/foundation/layout/SideCalculator;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "animationController", "Landroid/view/WindowInsetsAnimationController;", "isControllerRequested", "", "cancellationSignal", "Landroid/os/CancellationSignal;", "partialConsumption", "", "animationJob", "Lkotlinx/coroutines/Job;", "requestAnimationController", "", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "getAnimationController", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "Landroidx/compose/ui/geometry/Offset;", "available", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPreScroll-OzD1aCk", "(JI)J", "onPostScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "scroll", "scrollAmount", "scroll-8S9VItk", "(JF)J", "onPreFling", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fling", "flingAmount", "towardShown", "fling-huYlsQE", "(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adjustInsets", "inset", "onReady", "controller", "types", "", "dispose", "onFinished", "onCancelled", "animationEnded", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class WindowInsetsNestedScrollConnection implements NestedScrollConnection, WindowInsetsAnimationControlListener {
    private WindowInsetsAnimationController animationController;
    private Job animationJob;
    private final CancellationSignal cancellationSignal;
    private CancellableContinuation<? super WindowInsetsAnimationController> continuation;
    private final Density density;
    private boolean isControllerRequested;
    private float partialConsumption;
    private final SideCalculator sideCalculator;
    private final View view;
    private final AndroidWindowInsets windowInsets;

    public static /* synthetic */ Unit $r8$lambda$rXEQFxpBZgu2W6VuxhG_2fCc6yg(Throwable r0) {
        return dispose$lambda$4(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$svXfe53-m7dR6T_0kPYSvZbNOnY, reason: not valid java name */
    public static /* synthetic */ Unit m1118$r8$lambda$svXfe53m7dR6T_0kPYSvZbNOnY(Throwable r0) {
        return onReady$lambda$3(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$wxhG1VI3ODMfC9lSafsgl5Y_h4w(Throwable r0) {
        return animationEnded$lambda$5(r0);
    }

    public static final /* synthetic */ void access$adjustInsets(WindowInsetsNestedScrollConnection r0, float r1) {
        r0.adjustInsets(r1);
    }

    /* JADX INFO: renamed from: access$fling-huYlsQE, reason: not valid java name */
    public static final /* synthetic */ Object m1119access$flinghuYlsQE(WindowInsetsNestedScrollConnection r0, long r1, float r3, boolean r4, Continuation r5) {
        return r0.m1120flinghuYlsQE(r1, r3, r4, r5);
    }

    public static final /* synthetic */ Object access$getAnimationController(WindowInsetsNestedScrollConnection r0, Continuation r1) {
        return r0.getAnimationController(r1);
    }

    public static final /* synthetic */ Job access$getAnimationJob$p(WindowInsetsNestedScrollConnection r0) {
        return r0.animationJob;
    }

    public static final /* synthetic */ void access$requestAnimationController(WindowInsetsNestedScrollConnection r0) {
        r0.requestAnimationController();
    }

    public static final /* synthetic */ void access$setAnimationController$p(WindowInsetsNestedScrollConnection r0, WindowInsetsAnimationController r1) {
        r0.animationController = r1;
    }

    public static final /* synthetic */ void access$setAnimationJob$p(WindowInsetsNestedScrollConnection r0, Job r1) {
        r0.animationJob = r1;
    }

    public static final /* synthetic */ void access$setContinuation$p(WindowInsetsNestedScrollConnection r0, CancellableContinuation r1) {
        r0.continuation = r1;
    }

    public WindowInsetsNestedScrollConnection(AndroidWindowInsets r1, View r2, SideCalculator r3, Density r4) {
        this.windowInsets = r1;
        this.view = r2;
        this.sideCalculator = r3;
        this.density = r4;
        this.cancellationSignal = new CancellationSignal();
    }

    public final AndroidWindowInsets getWindowInsets() {
        return this.windowInsets;
    }

    public final View getView() {
        return this.view;
    }

    public final SideCalculator getSideCalculator() {
        return this.sideCalculator;
    }

    public final Density getDensity() {
        return this.density;
    }

    private final void requestAnimationController() {
        if (this.isControllerRequested == true) goto L8;
        this.isControllerRequested = true;
        WindowInsetsController r1 = this.view.getWindowInsetsController();
        if (r1 == null) goto L9;
        r1.controlWindowInsetsAnimation(this.windowInsets.getType$foundation_layout(), -1, null, this.cancellationSignal, this);
        return;
    L9:
        return;
    }

    private final Object getAnimationController(Continuation<? super WindowInsetsAnimationController> r4) {
        WindowInsetsAnimationController r0 = this.animationController;
        if (r0 != null) goto L8;
        CancellableContinuation r1 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(r4), 1);
        r1.initCancellability();
        access$setContinuation$p(this, r1);
        access$requestAnimationController(this);
        Object r3 = r1.getResult();
        if (r3 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L7;
        DebugProbesKt.probeCoroutineSuspended(r4);
    L7:
        return r3;
    L8:
        return r0;
    }

    /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
    public long m1125onPreScrollOzD1aCk(long r4, int r6) {
        return m1121scroll8S9VItk(r4, this.sideCalculator.hideMotion(Float.intBitsToFloat((int) (r4 >> 32)), Float.intBitsToFloat((int) (4294967295L & r4))));
    }

    /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
    public long m1123onPostScrollDzOQY0M(long r3, long r5, int r7) {
        return m1121scroll8S9VItk(r5, this.sideCalculator.showMotion(Float.intBitsToFloat((int) (r5 >> 32)), Float.intBitsToFloat((int) (4294967295L & r5))));
    }

    /* JADX INFO: renamed from: scroll-8S9VItk, reason: not valid java name */
    private final long m1121scroll8S9VItk(long r8, float r10) {
        Job r0 = this.animationJob;
        if (r0 == null) goto L5;
        r0.cancel(new WindowInsetsAnimationCancelledException());
        this.animationJob = null;
    L5:
        WindowInsetsAnimationController r1 = this.animationController;
        if (r10 == 0.0f) goto L15;
        boolean r2 = this.windowInsets.isVisible();
        if (r10 <= 0.0f) goto L11;
        boolean r4 = true;
    L12:
        if (r2 != r4) goto L16;
        if (r1 == null) goto L15;
    L16:
        if (r1 != null) goto L19;
        this.partialConsumption = 0.0f;
        requestAnimationController();
        return this.sideCalculator.mo1063consumedOffsetsMKHz9U(r8);
    L19:
        int r3 = this.sideCalculator.valueOf(r1.getHiddenStateInsets());
        int r5 = this.sideCalculator.valueOf(r1.getShownStateInsets());
        Insets r6 = r1.getCurrentInsets();
        int r7 = this.sideCalculator.valueOf(r6);
        if (r10 <= 0.0f) goto L22;
        int r9 = r5;
    L23:
        if (r7 != r9) goto L26;
        this.partialConsumption = 0.0f;
        return Offset.Companion.getZero-F1C5BW0();
    L26:
        float r11 = (r7 + r10) + this.partialConsumption;
        int r12 = RangesKt.coerceIn(Math.round(r11), r3, r5);
        this.partialConsumption = r11 - Math.round(r11);
        if (r12 == r7) goto L30;
        r1.setInsetsAndAlpha(this.sideCalculator.adjustInsets(r6, r12), 1.0f, 0.0f);
    L30:
        return this.sideCalculator.mo1063consumedOffsetsMKHz9U(r8);
    L22:
        r9 = r3;
        goto L23
    L11:
        r4 = false;
    L15:
        return Offset.Companion.getZero-F1C5BW0();
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
    public Object m1124onPreFlingQWom1Mo(long r10, Continuation<? super Velocity> r12) {
        return m1120flinghuYlsQE(r10, this.sideCalculator.hideMotion(Velocity.getX-impl(r10), Velocity.getY-impl(r10)), false, r12);
    }

    /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
    public Object m1122onPostFlingRZ2iAVY(long r8, long r10, Continuation<? super Velocity> r12) {
        return m1120flinghuYlsQE(r10, this.sideCalculator.showMotion(Velocity.getX-impl(r10), Velocity.getY-impl(r10)), true, r12);
    }

    /* JADX INFO: renamed from: fling-huYlsQE, reason: not valid java name */
    private final Object m1120flinghuYlsQE(long r19, float r21, boolean r22, Continuation<? super Velocity> r23) {
        float r0 = r21;
        if ((r23 instanceof WindowInsetsNestedScrollConnection$fling$1) == false) goto L7;
        WindowInsetsNestedScrollConnection$fling$1 r4 = (WindowInsetsNestedScrollConnection$fling$1) r23;
        if ((r4.label & Integer.MIN_VALUE) == 0) goto L7;
        r4.label -= Integer.MIN_VALUE;
    L8:
        WindowInsetsNestedScrollConnection$fling$1 r11 = r4;
        Object r3 = r11.result;
        Object r12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r11.label;
        boolean r6 = true;
        if (r5 == 0) goto L19;
        if (r5 == 1) goto L17;
        if (r5 == 2) goto L16;
        if (r5 != 3) goto L15;
        long r7 = r11.J$0;
        ResultKt.throwOnFailure(r3);
    L67:
        return Velocity.box-impl(this.sideCalculator.mo1064consumedVelocityQWom1Mo(r7, 0.0f));
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        long r8 = r11.J$0;
        Ref.FloatRef r1 = (Ref.FloatRef) r11.L$0;
        ResultKt.throwOnFailure(r3);
    L73:
        return Velocity.box-impl(this.sideCalculator.mo1064consumedVelocityQWom1Mo(r8, r1.element));
    L17:
        r0 = r11.F$0;
        long r14 = r11.J$0;
        ResultKt.throwOnFailure(r3);
        Object r9 = r3;
    L18:
        float r10 = r0;
        WindowInsetsAnimationController r13 = (WindowInsetsAnimationController) r9;
        if (r13 == null) goto L38;
        int r2 = this.sideCalculator.valueOf(r13.getHiddenStateInsets());
        int r15 = this.sideCalculator.valueOf(r13.getShownStateInsets());
        int r16 = this.sideCalculator.valueOf(r13.getCurrentInsets());
        boolean r17 = false;
        if (r10 > 0.0f) goto L43;
        if (r16 != r2) goto L43;
    L45:
        if (r16 == r15) goto L48;
        r6 = false;
    L48:
        r13.finish(r6);
        this.animationController = null;
        return Velocity.box-impl(Velocity.Companion.getZero-9UxMQ8M());
    L43:
        if (r10 < 0.0f) goto L50;
        if (r16 == r15) goto L45;
    L50:
        SplineBasedFloatDecayAnimationSpec r18 = new SplineBasedFloatDecayAnimationSpec(this.density);
        float r110 = r16 + r18.flingDistance(r10);
        float r20 = r2;
        if (((r110 - r20) / (r15 - r2)) <= 0.5f) goto L54;
        r17 = true;
    L54:
        if (r17 == false) goto L56;
        int r24 = r15;
    L58:
        if (r110 <= r15) goto L60;
    L68:
        Ref.FloatRef r25 = new Ref.FloatRef();
        WindowInsetsNestedScrollConnection$fling$2 r26 = new WindowInsetsNestedScrollConnection$fling$2(this, r16, r10, r18, r2, r15, r25, r13, r17, null);
        r11.L$0 = r25;
        r11.J$0 = r14;
        r11.label = 2;
        if (CoroutineScopeKt.coroutineScope(r26, r11) != r12) goto L71;
    L70:
        return r12;
    L71:
        r1 = r25;
        r8 = r14;
        goto L73
    L60:
        if (r110 < r20) goto L68;
        WindowInsetsNestedScrollConnection$fling$3 r27 = new WindowInsetsNestedScrollConnection$fling$3(this, r16, r24, r10, r13, r17, null);
        r11.J$0 = r14;
        r11.label = 3;
        if (CoroutineScopeKt.coroutineScope(r27, r11) == r12) goto L70;
        r7 = r14;
        goto L67
    L56:
        r24 = r2;
        goto L58
    L38:
        return Velocity.box-impl(Velocity.Companion.getZero-9UxMQ8M());
    L19:
        ResultKt.throwOnFailure(r3);
        Job r28 = this.animationJob;
        if (r28 == null) goto L22;
        r28.cancel(new WindowInsetsAnimationCancelledException());
    L22:
        this.animationJob = null;
        this.partialConsumption = 0.0f;
        if (r0 != 0.0f) goto L26;
        if (r22 == true) goto L26;
    L30:
        return Velocity.box-impl(Velocity.Companion.getZero-9UxMQ8M());
    L26:
        if (this.animationController == null) goto L28;
    L31:
        r11.J$0 = r19;
        r11.F$0 = r0;
        r11.label = 1;
        r9 = getAnimationController(r11);
        if (r9 == r12) goto L70;
        r14 = r19;
        goto L18
    L28:
        if (this.windowInsets.isVisible() != r22) goto L31;
    L7:
        r4 = new WindowInsetsNestedScrollConnection$fling$1(this, r23);
        goto L8
    }

    private final void adjustInsets(float r3) {
        WindowInsetsAnimationController r0 = this.animationController;
        if (r0 == null) goto L6;
        Insets r1 = r0.getCurrentInsets();
        r0.setInsetsAndAlpha(this.sideCalculator.adjustInsets(r1, Math.round(r3)), 1.0f, 0.0f);
        return;
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onReady(WindowInsetsAnimationController r2, int r3) {
        this.animationController = r2;
        this.isControllerRequested = false;
        CancellableContinuation<? super WindowInsetsAnimationController> r4 = this.continuation;
        if (r4 == null) goto L5;
        r4.resume(r2, new WindowInsetsNestedScrollConnection$$ExternalSyntheticLambda2());
    L5:
        this.continuation = null;
    }

    private static final Unit onReady$lambda$3(Throwable r0) {
        return Unit.INSTANCE;
    }

    private static final Unit dispose$lambda$4(Throwable r0) {
        return Unit.INSTANCE;
    }

    public final void dispose() {
        CancellableContinuation<? super WindowInsetsAnimationController> r0 = this.continuation;
        if (r0 == null) goto L5;
        r0.resume(null, new WindowInsetsNestedScrollConnection$$ExternalSyntheticLambda1());
    L5:
        Job r1 = this.animationJob;
        if (r1 == null) goto L8;
        Job.DefaultImpls.cancel$default(r1, null, 1, null);
    L8:
        WindowInsetsAnimationController r3 = this.animationController;
        if (r3 == null) goto L12;
        r3.finish(!Intrinsics.areEqual(r3.getCurrentInsets(), r3.getHiddenStateInsets()));
        return;
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onFinished(WindowInsetsAnimationController r1) {
        animationEnded();
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onCancelled(WindowInsetsAnimationController r1) {
        animationEnded();
    }

    private final void animationEnded() {
        WindowInsetsAnimationController r0 = this.animationController;
        if (r0 != null) goto L5;
    L9:
        this.animationController = null;
        CancellableContinuation<? super WindowInsetsAnimationController> r1 = this.continuation;
        if (r1 == null) goto L12;
        r1.resume(null, new WindowInsetsNestedScrollConnection$$ExternalSyntheticLambda0());
    L12:
        this.continuation = null;
        Job r2 = this.animationJob;
        if (r2 == null) goto L15;
        r2.cancel(new WindowInsetsAnimationCancelledException());
    L15:
        this.animationJob = null;
        this.partialConsumption = 0.0f;
        this.isControllerRequested = false;
        return;
    L5:
        if (r0.isReady() != true) goto L9;
        WindowInsetsAnimationController r3 = this.animationController;
        if (r3 == null) goto L9;
        r3.finish(this.windowInsets.isVisible());
        goto L9
    }

    private static final Unit animationEnded$lambda$5(Throwable r0) {
        return Unit.INSTANCE;
    }
}
