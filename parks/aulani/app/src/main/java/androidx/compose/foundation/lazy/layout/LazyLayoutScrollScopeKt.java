package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyLayoutScrollScope.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082\b\u001a\u0014\u0010\f\u001a\u00020\u0006*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a2\u0010\u0010\u001a\u00020\b*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0080@¢\u0006\u0002\u0010\u0015\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"TargetDistance", "Landroidx/compose/ui/unit/Dp;", "F", "BoundDistance", "MinimumDistance", "DEBUG", "", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "isItemVisible", "Landroidx/compose/foundation/lazy/layout/LazyLayoutScrollScope;", "index", "", "animateScrollToItem", "scrollOffset", "numOfItemsForTeleport", "density", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutScrollScope;IIILandroidx/compose/ui/unit/Density;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyLayoutScrollScopeKt {
    private static final float BoundDistance = 0.0f;
    private static final boolean DEBUG = false;
    private static final float MinimumDistance = 0.0f;
    private static final float TargetDistance = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt$animateScrollToItem$1, reason: invalid class name */
    /* JADX INFO: compiled from: LazyLayoutScrollScope.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt", f = "LazyLayoutScrollScope.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {177, 264}, m = "animateScrollToItem", n = {"$this$animateScrollToItem", "loop", "anim", "loops", "index", "scrollOffset", "numOfItemsForTeleport", "targetDistancePx", "boundDistancePx", "minDistancePx", "forward", "$this$animateScrollToItem", "index", "scrollOffset"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "F$0", "F$1", "F$2", "I$3", "L$0", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r7) {
            this.result = r7;
            this.label |= Integer.MIN_VALUE;
            return LazyLayoutScrollScopeKt.animateScrollToItem(null, 0, 0, 0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$7fF6SBtRCQ-vZIhWoQmX8TilrSM, reason: not valid java name */
    public static /* synthetic */ Unit m1287$r8$lambda$7fF6SBtRCQvZIhWoQmX8TilrSM(LazyLayoutScrollScope r0, int r1, float r2, Ref.FloatRef r3, Ref.BooleanRef r4, boolean r5, float r6, Ref.IntRef r7, int r8, int r9, Ref.ObjectRef r10, AnimationScope r11) {
        return animateScrollToItem$lambda$15(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    /* JADX INFO: renamed from: $r8$lambda$rFdAa1cZJfrCr7u-uTqf7n_eJEw, reason: not valid java name */
    public static /* synthetic */ Unit m1288$r8$lambda$rFdAa1cZJfrCr7uuTqf7n_eJEw(float r0, Ref.FloatRef r1, LazyLayoutScrollScope r2, AnimationScope r3) {
        return animateScrollToItem$lambda$19(r0, r1, r2, r3);
    }

    private static final void debugLog(Function0<String> r0) {
    }

    public static final boolean isItemVisible(LazyLayoutScrollScope r2, int r3) {
        int r0 = r2.getFirstVisibleItemIndex();
        if (r3 > r2.getLastVisibleItemIndex()) goto L7;
        if (r0 > r3) goto L7;
        return true;
    L7:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x01b5 -> B:18:0x0074). Please report as a decompilation issue!!! */
    public static final Object animateScrollToItem(LazyLayoutScrollScope r37, int r38, int r39, int r40, Density r41, Continuation<? super Unit> r42) {
        if ((r42 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r3 = (AnonymousClass1) r42;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        int r9 = 0;
        int r10 = 1;
        if (r5 == 0) goto L21;
        if (r5 == 1) goto L15;
        if (r5 != 2) goto L14;
        int r0 = r3.I$1;
        int r1 = r3.I$0;
        LazyLayoutScrollScope r6 = (LazyLayoutScrollScope) r3.L$0;
        ResultKt.throwOnFailure(r2);
    L104:
        r6.snapToItem(r1, r0);
    L106:
        return Unit.INSTANCE;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        int r7 = r3.I$3;
        float r8 = r3.F$2;
        float r11 = r3.F$1;
        float r12 = r3.F$0;
        int r13 = r3.I$2;
        int r14 = r3.I$1;
        int r15 = r3.I$0;
        Ref.IntRef r16 = (Ref.IntRef) r3.L$3;
        float r43 = 0.0f;
        Ref.ObjectRef r17 = (Ref.ObjectRef) r3.L$2;
        Ref.BooleanRef r18 = (Ref.BooleanRef) r3.L$1;
        LazyLayoutScrollScope r19 = (LazyLayoutScrollScope) r3.L$0;
        ResultKt.throwOnFailure(r2);     // Catch: ItemFoundInScroll -> L19
        Ref.ObjectRef r20 = r17;
        Ref.BooleanRef r21 = r18;
        final float r23 = r11;
        int r110 = r13;
        final int r26 = r14;
        AnonymousClass1 r22 = r3;
        float r24 = r8;
        LazyLayoutScrollScope r25 = r19;
    L18:
        int r27 = r15;
        r16.element++;     // Catch: ItemFoundInScroll -> L73
        final int r28 = r110;
        final Ref.IntRef r29 = r16;
        r9 = 0;
        r10 = 1;
    L111:
    L82:
        e = e;
        r15 = r27;
        AnonymousClass1 r210 = r22;
        int r30 = r26;
        final LazyLayoutScrollScope r31 = r25;
    L84:
        r3 = r210;
    L85:
        int r32 = 0;
    L96:
        AnimationState r111 = AnimationStateKt.copy$default(e.getPreviousAnimation(), 0.0f, 0.0f, 0, 0, false, 30, null);
        final float r33 = e.getItemOffset() + r30;
        final Ref.FloatRef r34 = new Ref.FloatRef();
        Float r112 = Boxing.boxFloat(r33);
        if (((Number) r111.getVelocity()).floatValue() != r43) goto L99;
        int r211 = 1;
    L100:
        Function1 r35 = new LazyLayoutScrollScopeKt$$ExternalSyntheticLambda1(r33, r34, r31);
        r3.L$0 = r31;
        r3.L$1 = null;
        r3.L$2 = null;
        r3.L$3 = null;
        r3.I$0 = r15;
        r3.I$1 = r30;
        r3.label = 2;
        if (SuspendAnimationKt.animateTo$default(r111, r112, null, r211 ^ 1, r35, r3, 2, null) != r4) goto L103;
    L102:
        return r4;
    L103:
        r6 = r31;
        r0 = r30;
        r1 = r15;
        goto L104
    L99:
        r211 = r32;
        goto L100
    L36:
        if (r21.element == false) goto L106;
        if (r25.getItemCount() <= 0) goto L106;
        int r113 = LazyLayoutScrollScope.calculateDistanceTo$default(r25, r27, r9, 2, null) + r26;     // Catch: ItemFoundInScroll -> L82
        if (Math.abs(r113) < r12) goto L119;
        if (r7 == 0) goto L51;
        final float r114 = r12;
    L53:
        r20.element = AnimationStateKt.copy$default((AnimationState) r20.element, 0.0f, 0.0f, 0, 0, false, 30, null);     // Catch: ItemFoundInScroll -> L82
        final Ref.FloatRef r212 = new Ref.FloatRef();     // Catch: ItemFoundInScroll -> L82
        AnimationState r36 = (AnimationState) r20.element;     // Catch: ItemFoundInScroll -> L82
        Float r115 = Boxing.boxFloat(r114);     // Catch: ItemFoundInScroll -> L82
        if (((Number) ((AnimationState) r20.element).getVelocity()).floatValue() != r43) goto L56;
        int r116 = r10;
    L57:
        boolean r117 = r116 ^ r10;     // Catch: ItemFoundInScroll -> L82
        if (r7 == 0) goto L60;
        final boolean r213 = r10;
    L61:
        final LazyLayoutScrollScope r118 = r25;
        final int r119 = r27;
        final Ref.BooleanRef r214 = r21;
        final Ref.ObjectRef r215 = r20;
        Function1 r120 = new LazyLayoutScrollScopeKt$$ExternalSyntheticLambda0(r118, r119, r114, r212, r214, r213, r23, r29, r28, r26, r215);     // Catch: ItemFoundInScroll -> L80
        r31 = r118;
        r15 = r119;
        float r44 = r23;
        r16 = r29;
        r110 = r28;
        r30 = r26;
        r22.L$0 = r31;     // Catch: ItemFoundInScroll -> L78
        r22.L$1 = r214;     // Catch: ItemFoundInScroll -> L78
        r22.L$2 = r215;     // Catch: ItemFoundInScroll -> L78
        r22.L$3 = r16;     // Catch: ItemFoundInScroll -> L78
        r22.I$0 = r15;     // Catch: ItemFoundInScroll -> L78
        r22.I$1 = r30;     // Catch: ItemFoundInScroll -> L78
        r22.I$2 = r110;     // Catch: ItemFoundInScroll -> L78
        r22.F$0 = r12;     // Catch: ItemFoundInScroll -> L78
        r22.F$1 = r44;     // Catch: ItemFoundInScroll -> L78
        r22.F$2 = r24;     // Catch: ItemFoundInScroll -> L78
        r22.I$3 = r7;     // Catch: ItemFoundInScroll -> L78
        r22.label = 1;     // Catch: ItemFoundInScroll -> L78
        r210 = r22;
        if (SuspendAnimationKt.animateTo$default(r36, r115, null, r117, r120, r210, 2, null) == r4) goto L102;
        r20 = r215;
        r21 = r214;
        r25 = r31;
        r22 = r210;
        r23 = r44;
        r26 = r30;
    L76:
        e = e;
    L78:
        e = e;
        r210 = r22;
    L80:
        e = e;
        r210 = r22;
        r31 = r118;
        r15 = r119;
        r30 = r26;
        goto L84
    L60:
        r213 = r9;
        goto L61
    L56:
        r116 = r9;
        goto L57
    L51:
        float r45 = -r12;
    L52:
        r114 = r45;
        goto L53
    L119:
        r45 = Math.max(Math.abs(r113), r24);     // Catch: ItemFoundInScroll -> L47
        if (r7 != 0) goto L52;
        r45 = -r45;
    L47:
        e = e;
        r15 = r27;
        r3 = r22;
        r32 = r9;
        r30 = r26;
    L75:
        r31 = r25;
    L73:
        e = e;
        r15 = r27;
        r3 = r22;
        r30 = r26;
        r32 = 0;
    L19:
        e = e;
        r31 = r19;
        r32 = 0;
        r30 = r14;
        goto L96
    L21:
        r43 = 0.0f;
        ResultKt.throwOnFailure(r2);
        if (r38 < 0.0f) goto L24;
        boolean r46 = true;
    L25:
        if (r46 == true) goto L125;
        InlineClassHelperKt.throwIllegalArgumentException("Index should be non-negative");
    L125:
        float r47 = r41.toPx-0680j_4(TargetDistance);     // Catch: ItemFoundInScroll -> L93
        float r48 = r41.toPx-0680j_4(BoundDistance);     // Catch: ItemFoundInScroll -> L93
        float r49 = r41.toPx-0680j_4(MinimumDistance);     // Catch: ItemFoundInScroll -> L93
        r21 = new Ref.BooleanRef();     // Catch: ItemFoundInScroll -> L93
        r21.element = true;     // Catch: ItemFoundInScroll -> L93
        r20 = new Ref.ObjectRef();     // Catch: ItemFoundInScroll -> L93
        r20.element = AnimationStateKt.AnimationState$default(0.0f, 0.0f, 0, 0, false, 30, null);     // Catch: ItemFoundInScroll -> L93
        if (isItemVisible(r37, r38) == false) goto L107;
        r31 = r37;
        r32 = 0;
    L91:
        e = e;
    L95:
        r30 = r39;
        r15 = r38;
        goto L96
    L90:
        throw new ItemFoundInScroll(LazyLayoutScrollScope.calculateDistanceTo$default(r31, r38, 0, 2, null), (AnimationState) r20.element);     // Catch: ItemFoundInScroll -> L91
    L107:
    L86:
        e = e;
        r31 = r37;
        r30 = r39;
        r15 = r38;
        goto L85
    L30:
        if (r38 <= r37.getFirstVisibleItemIndex()) goto L32;
        int r50 = 1;
    L33:
        Ref.IntRef r121 = new Ref.IntRef();     // Catch: ItemFoundInScroll -> L86
        r121.element = 1;     // Catch: ItemFoundInScroll -> L86
        r26 = r39;
        r28 = r40;
        r23 = r48;
        r29 = r121;
        r12 = r47;
        r22 = r3;
        r24 = r49;
        r27 = r38;
        r7 = r50;
        r25 = r37;
        goto L111
    L32:
        r50 = 0;
    L93:
        e = e;
        r31 = r37;
        r32 = 0;
        goto L95
    L24:
        r46 = false;
    L7:
        r3 = new AnonymousClass1(r42);
        goto L8
    }

    private static final boolean animateScrollToItem$isOvershot(boolean r2, LazyLayoutScrollScope r3, int r4, int r5) {
        if (r2 == false) goto L14;
        if (r3.getFirstVisibleItemIndex() <= r4) goto L8;
        return true;
    L8:
        if (r3.getFirstVisibleItemIndex() == r4) goto L10;
    L12:
        return false;
    L10:
        if (r3.getFirstVisibleItemScrollOffset() <= r5) goto L12;
        return true;
    L14:
        if (r3.getFirstVisibleItemIndex() >= r4) goto L17;
        return true;
    L17:
        if (r3.getFirstVisibleItemIndex() == r4) goto L19;
    L21:
        return false;
    L19:
        if (r3.getFirstVisibleItemScrollOffset() >= r5) goto L21;
        return true;
    }

    private static final Unit animateScrollToItem$lambda$15(LazyLayoutScrollScope r4, int r5, float r6, Ref.FloatRef r7, Ref.BooleanRef r8, boolean r9, float r10, Ref.IntRef r11, int r12, int r13, Ref.ObjectRef r14, AnimationScope r15) {
        if (isItemVisible(r4, r5) == true) goto L37;
        if (r6 <= 0.0f) goto L7;
        float r16 = RangesKt.coerceAtMost(((Number) r15.getValue()).floatValue(), r6);
    L8:
        float r17 = r16 - r7.element;
        float r0 = r4.scrollBy(r17);
        if (isItemVisible(r4, r5) == true) goto L37;
        if (animateScrollToItem$isOvershot(r9, r4, r5, r13) == true) goto L37;
        if (r17 != r0) goto L34;
        r7.element += r17;
        if (r9 == false) goto L21;
        if (((Number) r15.getValue()).floatValue() <= r10) goto L23;
        r15.cancelAnimation();
    L23:
        if (r9 == false) goto L30;
        if (r11.element < 2) goto L37;
        if ((r5 - r4.getLastVisibleItemIndex()) <= r12) goto L37;
        r4.snapToItem(r5 - r12, 0);
        goto L37
    L30:
        if (r11.element < 2) goto L37;
        if ((r4.getFirstVisibleItemIndex() - r5) <= r12) goto L37;
        r4.snapToItem(r12 + r5, 0);
        goto L37
    L21:
        if (((Number) r15.getValue()).floatValue() >= (-r10)) goto L23;
        r15.cancelAnimation();
        goto L23
    L34:
        r15.cancelAnimation();
        r8.element = false;
        return Unit.INSTANCE;
    L7:
        r16 = RangesKt.coerceAtLeast(((Number) r15.getValue()).floatValue(), r6);
    L37:
        if (animateScrollToItem$isOvershot(r9, r4, r5, r13) == false) goto L41;
        r4.snapToItem(r5, r13);
        r8.element = false;
        r15.cancelAnimation();
        return Unit.INSTANCE;
    L41:
        if (isItemVisible(r4, r5) == true) goto L45;
        return Unit.INSTANCE;
    L45:
        throw new ItemFoundInScroll(LazyLayoutScrollScope.calculateDistanceTo$default(r4, r5, 0, 2, null), (AnimationState) r14.element);
    }

    private static final Unit animateScrollToItem$lambda$19(float r2, Ref.FloatRef r3, LazyLayoutScrollScope r4, AnimationScope r5) {
        float r0 = 0.0f;
        if (r2 <= 0.0f) goto L6;
        r0 = RangesKt.coerceAtMost(((Number) r5.getValue()).floatValue(), r2);
    L8:
        float r6 = r0 - r3.element;
        if (r6 == r4.scrollBy(r6)) goto L11;
    L13:
        r5.cancelAnimation();
    L14:
        r3.element += r6;
        return Unit.INSTANCE;
    L11:
        if (r0 != ((Number) r5.getValue()).floatValue()) goto L13;
    L6:
        if (r2 >= 0.0f) goto L8;
        r0 = RangesKt.coerceAtLeast(((Number) r5.getValue()).floatValue(), r2);
        goto L8
    }

    static {
        TargetDistance = Dp.constructor-impl(2500);
        BoundDistance = Dp.constructor-impl(1500);
        MinimumDistance = Dp.constructor-impl(50);
    }
}
