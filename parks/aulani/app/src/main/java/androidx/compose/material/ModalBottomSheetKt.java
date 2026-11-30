package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.Velocity;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModalBottomSheet.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u000b\u001a\u0090\u0001\u0010\f\u001a\u00020\r2\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\r0\u001f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b \u0010!\u001a\u0014\u0010\"\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0002\u001a-\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u001b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\u001f2\u0006\u0010&\u001a\u00020\tH\u0003¢\u0006\u0004\b'\u0010(\u001a\u001c\u0010)\u001a\u00020*2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030,2\u0006\u0010-\u001a\u00020.H\u0002\"\u0010\u0010/\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u00100\"\u0010\u00101\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u00100\"\u0010\u00102\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u00100¨\u00063²\u0006\n\u00104\u001a\u00020\u0006X\u008a\u0084\u0002"}, d2 = {"rememberModalBottomSheetState", "Landroidx/compose/material/ModalBottomSheetState;", "initialValue", "Landroidx/compose/material/ModalBottomSheetValue;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "confirmValueChange", "Lkotlin/Function1;", "", "skipHalfExpanded", "(Landroidx/compose/material/ModalBottomSheetValue;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ModalBottomSheetState;", "ModalBottomSheetLayout", "", "sheetContent", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "sheetState", "sheetGesturesEnabled", "sheetShape", "Landroidx/compose/ui/graphics/Shape;", "sheetElevation", "Landroidx/compose/ui/unit/Dp;", "sheetBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "sheetContentColor", "scrimColor", "content", "Lkotlin/Function0;", "ModalBottomSheetLayout-Gs3lGvM", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/ModalBottomSheetState;ZLandroidx/compose/ui/graphics/Shape;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "modalBottomSheetAnchors", "Scrim", "color", "onDismiss", "visible", "Scrim-3J-VO9M", "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "state", "Landroidx/compose/material/AnchoredDraggableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "ModalBottomSheetPositionalThreshold", "F", "ModalBottomSheetVelocityThreshold", "MaxModalBottomSheetWidth", "material", "alpha"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ModalBottomSheetKt {
    private static final float MaxModalBottomSheetWidth = 0.0f;
    private static final float ModalBottomSheetPositionalThreshold = 0.0f;
    private static final float ModalBottomSheetVelocityThreshold = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u00020\u0003*\u00020\u0015H\u0002¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0015*\u00020\u000eH\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u0017\u001a\u00020\u0015*\u00020\u0003H\u0003¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"androidx/compose/material/ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "onPreScroll", "Landroidx/compose/ui/geometry/Offset;", "available", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPreScroll-OzD1aCk", "(JI)J", "onPostScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toOffset", "", "(F)J", "toFloat", "velocityToFloat", "(J)F", "offsetToFloat", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 implements NestedScrollConnection {
        final /* synthetic */ Orientation $orientation;
        final /* synthetic */ AnchoredDraggableState<?> $state;

        AnonymousClass1(AnchoredDraggableState<?> r1, Orientation r2) {
            this.$state = r1;
            this.$orientation = r2;
        }

        /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
        public long m2407onPreScrollOzD1aCk(long r1, int r3) {
            float r2 = offsetToFloat(r1);
            if (r2 >= 0.0f) goto L9;
            if (NestedScrollSource.equals-impl0(r3, NestedScrollSource.Companion.getUserInput-WNlRxjI()) == false) goto L9;
            return toOffset(this.$state.dispatchRawDelta(r2));
        L9:
            return Offset.Companion.getZero-F1C5BW0();
        }

        /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
        public long m2405onPostScrollDzOQY0M(long r1, long r3, int r5) {
            if (NestedScrollSource.equals-impl0(r5, NestedScrollSource.Companion.getUserInput-WNlRxjI()) == false) goto L7;
            return toOffset(this.$state.dispatchRawDelta(offsetToFloat(r3)));
        L7:
            return Offset.Companion.getZero-F1C5BW0();
        }

        /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        public Object m2406onPreFlingQWom1Mo(long r6, Continuation<? super Velocity> r8) {
            if ((r8 instanceof ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) == false) goto L7;
            ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 r0 = (ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) r8;
            if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
            r0.label -= Integer.MIN_VALUE;
        L8:
            Object r9 = r0.result;
            Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r2 = r0.label;
            if (r2 == 0) goto L14;
            if (r2 != 1) goto L13;
            r6 = r0.J$0;
            ResultKt.throwOnFailure(r9);
        L23:
            return Velocity.box-impl(r6);
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            ResultKt.throwOnFailure(r9);
            float r10 = velocityToFloat(r6);
            float r3 = this.$state.requireOffset();
            if (r10 < 0.0f) goto L17;
        L21:
            r6 = Velocity.Companion.getZero-9UxMQ8M();
            goto L23
        L17:
            if (r3 <= this.$state.getAnchors().minAnchor()) goto L21;
            AnchoredDraggableState<?> r5 = this.$state;
            r0.J$0 = r6;
            r0.label = 1;
            if (r5.settle(r10, r0) != r1) goto L23;
            return r1;
        L7:
            r0 = new ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1(this, r8);
            goto L8
        }

        /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
        public Object m2404onPostFlingRZ2iAVY(long r3, long r5, Continuation<? super Velocity> r7) {
            if ((r7 instanceof ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) == false) goto L7;
            ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 r4 = (ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) r7;
            if ((r4.label & Integer.MIN_VALUE) == 0) goto L7;
            r4.label -= Integer.MIN_VALUE;
        L8:
            Object r6 = r4.result;
            Object r8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r0 = r4.label;
            if (r0 == 0) goto L14;
            if (r0 != 1) goto L13;
            r5 = r4.J$0;
            ResultKt.throwOnFailure(r6);
        L18:
            return Velocity.box-impl(r5);
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            ResultKt.throwOnFailure(r6);
            AnchoredDraggableState<?> r9 = this.$state;
            float r2 = velocityToFloat(r5);
            r4.J$0 = r5;
            r4.label = 1;
            if (r9.settle(r2, r4) != r8) goto L18;
            return r8;
        L7:
            r4 = new ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1(this, r7);
            goto L8
        }

        private final long toOffset(float r5) {
            if (this.$orientation != Orientation.Horizontal) goto L5;
            float r0 = r5;
        L7:
            if (this.$orientation == Orientation.Vertical) goto L10;
            r5 = 0.0f;
        L10:
            long r1 = Float.floatToRawIntBits(r0);
            return Offset.constructor-impl((((long) Float.floatToRawIntBits(r5)) & 4294967295L) | (r1 << 32));
        L5:
            r0 = 0.0f;
            goto L7
        }

        private final float velocityToFloat(long r2) {
            if (this.$orientation != Orientation.Horizontal) goto L7;
            return Velocity.getX-impl(r2);
        L7:
            return Velocity.getY-impl(r2);
        }

        private final float offsetToFloat(long r3) {
            if (this.$orientation != Orientation.Horizontal) goto L7;
            long r2 = r3 >> 32;
        L6:
            return Float.intBitsToFloat((int) r2);
        L7:
            r2 = r3 & 4294967295L;
            goto L6
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[ModalBottomSheetValue.values().length];
            r0[ModalBottomSheetValue.Hidden.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[ModalBottomSheetValue.HalfExpanded.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[ModalBottomSheetValue.Expanded.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$2_0rRFGTx51Q3wMbhocGHaTEYfE(ModalBottomSheetState r0, CoroutineScope r1, SemanticsPropertyReceiver r2) {
        return ModalBottomSheetLayout_Gs3lGvM$lambda$13$lambda$12$lambda$11(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$5KKAz3zvdYnJ-foV-EIynP7cJ3Q, reason: not valid java name */
    public static /* synthetic */ Unit m2397$r8$lambda$5KKAz3zvdYnJfoVEIynP7cJ3Q(long r0, State r2, DrawScope r3) {
        return Scrim_3J_VO9M$lambda$23$lambda$22(r0, r2, r3);
    }

    public static /* synthetic */ boolean $r8$lambda$5uE5k74clRfQSVd_4vvfb6ghoaY(Function0 r0) {
        return Scrim_3J_VO9M$lambda$21$lambda$20$lambda$19(r0);
    }

    public static /* synthetic */ boolean $r8$lambda$FzmpWmXdT3YiaOWTqYO0qSnhkVM(ModalBottomSheetState r0, CoroutineScope r1) {
        return ModalBottomSheetLayout_Gs3lGvM$lambda$13$lambda$12$lambda$11$lambda$8(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$GzQRYHlG51AH744VUnr7rGyfdb0(ModalBottomSheetState r0, CoroutineScope r1) {
        return ModalBottomSheetLayout_Gs3lGvM$lambda$13$lambda$6$lambda$5$lambda$4(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$RWoNu-LC6qLeIDQvOvbeEiz_fQ0, reason: not valid java name */
    public static /* synthetic */ boolean m2398$r8$lambda$RWoNuLC6qLeIDQvOvbeEiz_fQ0(ModalBottomSheetState r0, CoroutineScope r1) {
        return ModalBottomSheetLayout_Gs3lGvM$lambda$13$lambda$12$lambda$11$lambda$9(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$RvW4npAkNSyK-eVch-vGLpJp72s, reason: not valid java name */
    public static /* synthetic */ Unit m2399$r8$lambda$RvW4npAkNSyKeVchvGLpJp72s(String r0, Function0 r1, SemanticsPropertyReceiver r2) {
        return Scrim_3J_VO9M$lambda$21$lambda$20(r0, r1, r2);
    }

    public static /* synthetic */ Pair $r8$lambda$SElKTY8kymhZErIynlL5HqqI_Mo(ModalBottomSheetState r0, IntSize r1, Constraints r2) {
        return modalBottomSheetAnchors$lambda$16(r0, r1, r2);
    }

    public static /* synthetic */ boolean $r8$lambda$SZj3YjRkjGVD4hkMxdrDQSipcy0(ModalBottomSheetValue r0) {
        return rememberModalBottomSheetState$lambda$1$lambda$0(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$aXDkPT86rd8OMmECmQ-NwmZaDIY, reason: not valid java name */
    public static /* synthetic */ ModalBottomSheetState m2400$r8$lambda$aXDkPT86rd8OMmECmQNwmZaDIY(ModalBottomSheetValue r0, Density r1, Function1 r2, AnimationSpec r3, boolean r4) {
        return rememberModalBottomSheetState$lambda$3$lambda$2(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$djy1Z3lYZJ9kim25RzDZ_oN41B8(long r0, Function0 r2, boolean r3, int r4, Composer r5, int r6) {
        return Scrim_3J_VO9M$lambda$24(r0, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Unit $r8$lambda$fl53qkzzZPF8LGUZWMnLsex0Uj0(float r0, ModalBottomSheetState r1, IntSize r2, DraggableAnchorsConfig r3) {
        return modalBottomSheetAnchors$lambda$16$lambda$15(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$pDh73lXS-OMb4yo45-xijuqWU2E, reason: not valid java name */
    public static /* synthetic */ Unit m2401$r8$lambda$pDh73lXSOMb4yo45xijuqWU2E(Function3 r0, Modifier r1, ModalBottomSheetState r2, boolean r3, Shape r4, float r5, long r6, long r8, long r10, Function2 r12, int r13, int r14, Composer r15, int r16) {
        return ModalBottomSheetLayout_Gs3lGvM$lambda$14(r0, r1, r2, r3, r4, r5, r6, r8, r10, r12, r13, r14, r15, r16);
    }

    public static /* synthetic */ boolean $r8$lambda$vUCugpAVZ03WV04hntaqmfgnQiY(ModalBottomSheetState r0, CoroutineScope r1) {
        return ModalBottomSheetLayout_Gs3lGvM$lambda$13$lambda$12$lambda$11$lambda$10(r0, r1);
    }

    private static final Unit ModalBottomSheetLayout_Gs3lGvM$lambda$14(Function3 r17, Modifier r18, ModalBottomSheetState r19, boolean r20, Shape r21, float r22, long r23, long r25, long r27, Function2 r29, int r30, int r31, Composer r32, int r33) {
        m2402ModalBottomSheetLayoutGs3lGvM(r17, r18, r19, r20, r21, r22, r23, r25, r27, r29, r32, RecomposeScopeImplKt.updateChangedFlags(r30 | 1), r31);
        return Unit.INSTANCE;
    }

    private static final Unit Scrim_3J_VO9M$lambda$24(long r6, Function0 r8, boolean r9, int r10, Composer r11, int r12) {
        m2403Scrim3JVO9M(r6, r8, r9, r11, RecomposeScopeImplKt.updateChangedFlags(r10 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ float access$getModalBottomSheetPositionalThreshold$p() {
        return ModalBottomSheetPositionalThreshold;
    }

    public static final /* synthetic */ float access$getModalBottomSheetVelocityThreshold$p() {
        return ModalBottomSheetVelocityThreshold;
    }

    private static final boolean rememberModalBottomSheetState$lambda$1$lambda$0(ModalBottomSheetValue r0) {
        return true;
    }

    public static final ModalBottomSheetState rememberModalBottomSheetState(final ModalBottomSheetValue r8, AnimationSpec<Float> r9, Function1<? super ModalBottomSheetValue, Boolean> r10, boolean r11, Composer r12, int r13, int r14) {
        ComposerKt.sourceInformationMarkerStart(r12, -126412120, "C(rememberModalBottomSheetState)N(initialValue,animationSpec,confirmValueChange,skipHalfExpanded)275@11458L8,278@11565L7:ModalBottomSheet.kt#jmzs0o");
        if ((r14 & 2) == 0) goto L5;
        r9 = ModalBottomSheetDefaults.INSTANCE.getAnimationSpec();
    L5:
        final AnimationSpec<Float> r6 = r9;
        if ((r14 & 4) == 0) goto L11;
        ComposerKt.sourceInformationMarkerStart(r12, -1222955632, "CC(remember):ModalBottomSheet.kt#9igjgp");
        Object r15 = r12.rememberedValue();
        if (r15 != Composer.Companion.getEmpty()) goto L10;
        r15 = new ModalBottomSheetKt$$ExternalSyntheticLambda9();
        r12.updateRememberedValue(r15);
    L10:
        r10 = (Function1) r15;
        ComposerKt.sourceInformationMarkerEnd(r12);
    L11:
        final Function1<? super ModalBottomSheetValue, Boolean> r5 = r10;
        if ((r14 & 8) == 0) goto L14;
        final boolean r7 = false;
    L16:
        if (ComposerKt.isTraceInProgress() == false) goto L18;
        ComposerKt.traceEventStart(-126412120, r13, -1, "androidx.compose.material.rememberModalBottomSheetState (ModalBottomSheet.kt:277)");
    L18:
        CompositionLocal r16 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r12, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r17 = r12.consume(r16);
        ComposerKt.sourceInformationMarkerEnd(r12);
        final Density r4 = (Density) r17;
        r12.startMovableGroup(-1222943993, r8);
        ComposerKt.sourceInformation(r12, "296@12260L299,283@11826L733");
        Object[] r18 = {r8, r6, Boolean.valueOf(r7), r5, r4};
        Saver<ModalBottomSheetState, ?> r19 = ModalBottomSheetState.Companion.Saver(r6, r5, r7, r4);
        ComposerKt.sourceInformationMarkerStart(r12, -1222929677, "CC(remember):ModalBottomSheet.kt#9igjgp");
        boolean r0 = true;
        if (((r13 & 14) ^ 6) <= 4) goto L23;
        if (r12.changed(r8.ordinal()) == false) goto L23;
    L24:
        boolean r110 = true;
    L26:
        boolean r111 = r110 | r12.changed(r4);
        if (((r13 & 896) ^ 384) <= 256) goto L31;
        if (r12.changed(r5) == false) goto L31;
    L32:
        boolean r1 = true;
    L34:
        boolean r112 = (r111 | r1) | r12.changedInstance(r6);
        if (((r13 & 7168) ^ 3072) <= 2048) goto L39;
        if (r12.changed(r7) == false) goto L39;
    L42:
        boolean r113 = r112 | r0;
        Object r114 = r12.rememberedValue();
        if (r113 == false) goto L45;
    L46:
        Function0 r2 = new ModalBottomSheetKt$$ExternalSyntheticLambda10(r8, r4, r5, r6, r7);
        r12.updateRememberedValue(r2);
        r114 = r2;
    L47:
        ComposerKt.sourceInformationMarkerEnd(r12);
        ModalBottomSheetState r20 = (ModalBottomSheetState) RememberSaveableKt.rememberSaveable(r18, r19, (Function0) r114, r12, 0);
        r12.endMovableGroup();
        if (ComposerKt.isTraceInProgress() == false) goto L50;
        ComposerKt.traceEventEnd();
    L50:
        ComposerKt.sourceInformationMarkerEnd(r12);
        return r20;
    L45:
        if (r114 != Composer.Companion.getEmpty()) goto L47;
    L39:
        if ((r13 & 3072) == 2048) goto L42;
        r0 = false;
    L31:
        if ((r13 & 384) == 256) goto L32;
        r1 = false;
    L23:
        if ((r13 & 6) == 4) goto L24;
        r110 = false;
        goto L26
    L14:
        r7 = r11;
        goto L16
    }

    private static final ModalBottomSheetState rememberModalBottomSheetState$lambda$3$lambda$2(ModalBottomSheetValue r6, Density r7, Function1 r8, AnimationSpec r9, boolean r10) {
        return new ModalBottomSheetState(r6, r7, r8, r9, r10);
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v84 */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ModalBottomSheetLayout-Gs3lGvM, reason: not valid java name */
    public static final void m2402ModalBottomSheetLayoutGs3lGvM(final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r29, Modifier r30, ModalBottomSheetState r31, boolean r32, Shape r33, float r34, long r35, long r37, long r39, final Function2<? super Composer, ? super Integer, Unit> r41, Composer r42, final int r43, final int r44) {
        Composer r6 = r42.startRestartGroup(-336264970);
        ComposerKt.sourceInformation(r6, "C(ModalBottomSheetLayout)N(sheetContent,modifier,sheetState,sheetGesturesEnabled,sheetShape,sheetElevation:c#ui.unit.Dp,sheetBackgroundColor:c#ui.graphics.Color,sheetContentColor:c#ui.graphics.Color,scrimColor:c#ui.graphics.Color,content)353@15034L24,355@15106L3927:ModalBottomSheet.kt#jmzs0o");
        if ((r44 & 1) == 0) goto L6;
        int r2 = r43 | 6;
    L13:
        int r3 = r44 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L25:
        if ((r43 & 384) == 0) goto L27;
        ModalBottomSheetState r5 = r31;
    L35:
        int r10 = r44 & 8;
        if (r10 == 0) goto L38;
        r2 = r2 | 3072;
        boolean r11 = r32;
    L46:
        if ((r43 & 24576) != 0) goto L54;
        Shape r12 = r33;
        if ((r44 & 16) == 0) goto L50;
    L52:
        int r7 = 8192;
    L53:
        r2 = r2 | r7;
    L56:
        if ((196608 & r43) == 0) goto L58;
        float r8 = r34;
    L67:
        if ((r43 & 1572864) != 0) goto L75;
        long r9 = r35;
        if ((r44 & 64) == 0) goto L71;
    L73:
        int r13 = 524288;
    L74:
        r2 = r2 | r13;
    L77:
        if ((12582912 & r43) != 0) goto L87;
        if ((r44 & 128) == 0) goto L81;
    L83:
        int r14 = 4194304;
    L84:
        r2 = r2 | r14;
        goto L87
    L81:
        if (r6.changed(r37) == false) goto L83;
        r14 = 8388608;
    L87:
        if ((100663296 & r43) == 0) goto L89;
        int r15 = r3;
    L98:
        if ((r44 & 512) == 0) goto L101;
        r2 = r2 | 805306368;
    L107:
        int r0 = r2;
        if ((306783379 & r0) == 306783378) goto L110;
        boolean r1 = true;
    L112:
        if (r6.shouldExecute(r1, r0 & 1) == false) goto L235;
        r6.startDefaults();
        ComposerKt.sourceInformation(r6, "344@14588L37,346@14707L6,348@14830L6,349@14877L37,350@14965L10");
        if ((r43 & 1) != 0) goto L116;
    L139:
        if (r15 == 0) goto L141;
        r30 = (Modifier) Modifier.Companion;
    L143:
        if ((r44 & 4) == 0) goto L145;
        boolean r4 = false;
        final ModalBottomSheetState r16 = rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, false, r6, 6, 14);
        r0 = r0 & (-897);
    L146:
        if (r10 == 0) goto L149;
        r11 = true;
    L149:
        if ((r44 & 16) == 0) goto L151;
        CornerBasedShape r17 = MaterialTheme.INSTANCE.getShapes(r6, 6).getLarge();
        r0 = r0 & (-57345);
    L153:
        if ((r44 & 32) == 0) goto L155;
        float r18 = ModalBottomSheetDefaults.INSTANCE.m2396getElevationD9Ej5fM();
        r0 = r0 & (-458753);
    L157:
        if ((r44 & 64) == 0) goto L159;
        long r19 = MaterialTheme.INSTANCE.getColors(r6, 6).m2281getSurface0d7_KjU();
        r0 = r0 & (-3670017);
    L161:
        if ((r44 & 128) == 0) goto L163;
        long r20 = ColorsKt.m2295contentColorForek8zF_U(r19, r6, (r0 >> 18) & 14);
        r0 = r0 & (-29360129);
    L165:
        if ((r44 & 256) == 0) goto L167;
        Shape r110 = r17;
        float r23 = r18;
        long r21 = ModalBottomSheetDefaults.INSTANCE.getScrimColor(r6, r4 ? 1 : 0);
        int r22 = r0 & (-234881025);
        long r111 = r19;
        long r24 = r20;
        int r25 = -336264970;
        ?? r26 = r4;
    L138:
        Modifier r27 = r30;
        r6.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L171;
        ComposerKt.traceEventStart(r25, r22, -1, "androidx.compose.material.ModalBottomSheetLayout (ModalBottomSheet.kt:352)");
    L171:
        ComposerKt.sourceInformationMarkerStart(r6, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r6, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r28 = r6.rememberedValue();
        if (r28 != Composer.Companion.getEmpty()) goto L174;
        r28 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r6);
        r6.updateRememberedValue(r28);
    L174:
        final CoroutineScope r36 = (CoroutineScope) r28;
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerEnd(r6);
        Orientation r38 = Orientation.Vertical;
        ComposerKt.sourceInformationMarkerStart(r6, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r40 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), r26);
        ComposerKt.sourceInformationMarkerStart(r6, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r112 = ComposablesKt.getCurrentCompositeKeyHash(r6, r26);
        CompositionLocalMap r113 = r6.getCurrentCompositionLocalMap();
        Modifier r45 = ComposedModifierKt.materializeModifier(r6, r27);
        Function0 r46 = ComposeUiNode.Companion.getConstructor();
        long r310 = r21;
        ComposerKt.sourceInformationMarkerStart(r6, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r6.getApplier() instanceof Applier) == true) goto L177;
        ComposablesKt.invalidApplier();
    L177:
        r6.startReusableNode();
        if (r6.getInserting() == false) goto L180;
        r6.createNode(r46);
    L181:
        Composer r47 = Updater.constructor-impl(r6);
        Updater.set-impl(r47, r40, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r47, r113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r48 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r47.getInserting() == false) goto L184;
    L185:
        r47.updateRememberedValue(Integer.valueOf(r112));
        r47.apply(Integer.valueOf(r112), r48);
    L186:
        Updater.set-impl(r47, r45, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r6, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r49 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r6, 350779258, "C356@15130L431,437@18973L54,368@15570L3457:ModalBottomSheet.kt#jmzs0o");
        Modifier r50 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(r6, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r6, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r51 = ComposablesKt.getCurrentCompositeKeyHash(r6, 0);
        CompositionLocalMap r52 = r6.getCurrentCompositionLocalMap();
        Modifier r53 = ComposedModifierKt.materializeModifier(r6, r50);
        Function0 r115 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r6, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r6.getApplier() instanceof Applier) == true) goto L189;
        ComposablesKt.invalidApplier();
    L189:
        r6.startReusableNode();
        if (r6.getInserting() == false) goto L192;
        r6.createNode(r115);
    L193:
        Composer r54 = Updater.constructor-impl(r6);
        Updater.set-impl(r54, r114, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r54, r52, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r55 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r54.getInserting() == false) goto L196;
    L197:
        r54.updateRememberedValue(Integer.valueOf(r51));
        r54.apply(Integer.valueOf(r51), r55);
    L198:
        Updater.set-impl(r54, r53, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r6, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r56 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r6, -1832269826, "C357@15172L9,360@15265L188,358@15194L357:ModalBottomSheet.kt#jmzs0o");
        r41.invoke(r6, Integer.valueOf((r22 >> 27) & 14));
        ComposerKt.sourceInformationMarkerStart(r6, -751839354, "CC(remember):ModalBottomSheet.kt#9igjgp");
        boolean r57 = r6.changedInstance(r16) | r6.changedInstance(r36);
        Object r58 = r6.rememberedValue();
        if (r57 == false) goto L201;
    L202:
        r58 = new ModalBottomSheetKt$$ExternalSyntheticLambda11(r16, r36);
        r6.updateRememberedValue(r58);
    L203:
        Function0 r59 = (Function0) r58;
        ComposerKt.sourceInformationMarkerEnd(r6);
        if (r16.getAnchoredDraggableState$material().getTargetValue() == ModalBottomSheetValue.Hidden) goto L206;
        boolean r60 = true;
    L207:
        m2403Scrim3JVO9M(r310, r59, r60, r6, (r22 >> 24) & 14);
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerEnd(r6);
        r6.endNode();
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerEnd(r6);
        int r210 = r22;
        Modifier r61 = SizeKt.fillMaxWidth$default(SizeKt.m1090widthInVpY3zN4$default(r49.align((Modifier) Modifier.Companion, Alignment.Companion.getTopCenter()), 0.0f, MaxModalBottomSheetWidth, 1, null), 0.0f, 1, null);
        if (r11 == false) goto L215;
        r6.startReplaceGroup(351375666);
        ComposerKt.sourceInformation(r6, "375@15915L355");
        Modifier r62 = Modifier.Companion;
        AnchoredDraggableState<ModalBottomSheetValue> r63 = r16.getAnchoredDraggableState$material();
        ComposerKt.sourceInformationMarkerStart(r6, 1258263027, "CC(remember):ModalBottomSheet.kt#9igjgp");
        boolean r64 = r6.changed(r63);
        Object r65 = r6.rememberedValue();
        if (r64 == false) goto L212;
    L213:
        r65 = ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(r16.getAnchoredDraggableState$material(), r38);
        r6.updateRememberedValue(r65);
    L214:
        ComposerKt.sourceInformationMarkerEnd(r6);
        Modifier r66 = NestedScrollModifierKt.nestedScroll$default(r62, (NestedScrollConnection) r65, null, 2, null);
        r6.endReplaceGroup();
    L216:
        Modifier r67 = modalBottomSheetAnchors(r61.then(r66), r16);
        AnchoredDraggableState<ModalBottomSheetValue> r68 = r16.getAnchoredDraggableState$material();
        if (r11 == true) goto L219;
    L221:
        boolean r69 = false;
    L222:
        Modifier r70 = AnchoredDraggableKt.anchoredDraggable$default(r67, r68, r38, r69, false, null, false, 56, null);
        if (r11 == false) goto L230;
        r6.startReplaceGroup(352377090);
        ComposerKt.sourceInformation(r6, "394@16846L1901");
        Modifier r71 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r6, 1258294365, "CC(remember):ModalBottomSheet.kt#9igjgp");
        boolean r72 = r6.changedInstance(r16) | r6.changedInstance(r36);
        Object r73 = r6.rememberedValue();
        if (r72 == false) goto L227;
    L228:
        r73 = new ModalBottomSheetKt$$ExternalSyntheticLambda12(r16, r36);
        r6.updateRememberedValue(r73);
    L229:
        ComposerKt.sourceInformationMarkerEnd(r6);
        Modifier r74 = SemanticsModifierKt.semantics$default(r71, false, (Function1) r73, 1, null);
        r6.endReplaceGroup();
    L231:
        int r75 = r210 >> 12;
        SurfaceKt.m2514SurfaceFjzlyU(r70.then(r74), r110, r111, r24, null, r23, ComposableLambdaKt.rememberComposableLambda(-1557535116, true, new ModalBottomSheetKt$ModalBottomSheetLayout$1$4(r29), r6, 54), r6, (((((r210 >> 9) & 112) | 1572864) | (r75 & 896)) | (r75 & 7168)) | (r210 & 458752), 16);
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerEnd(r6);
        r6.endNode();
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerEnd(r6);
        if (ComposerKt.isTraceInProgress() == false) goto L234;
        ComposerKt.traceEventEnd();
    L234:
        final ModalBottomSheetState r76 = r16;
        final boolean r77 = r11;
        final Shape r78 = r110;
        final long r79 = r111;
        final float r80 = r23;
        final Modifier r81 = r27;
        final long r116 = r310;
        final long r82 = r24;
    L236:
        ScopeUpdateScope r83 = r6.endRestartGroup();
        if (r83 == null) goto L240;
        r83.updateScope(new ModalBottomSheetKt$$ExternalSyntheticLambda13(r29, r81, r76, r77, r78, r80, r79, r82, r116, r41, r43, r44));
        return;
    L240:
        return;
    L227:
        if (r73 != Composer.Companion.getEmpty()) goto L229;
    L230:
        r6.startReplaceGroup(1258354200);
        r6.endReplaceGroup();
        r74 = Modifier.Companion;
        goto L231
    L219:
        if (r16.getAnchoredDraggableState$material().getCurrentValue() == ModalBottomSheetValue.Hidden) goto L221;
        r69 = true;
        goto L222
    L212:
        if (r65 != Composer.Companion.getEmpty()) goto L214;
    L215:
        r6.startReplaceGroup(1258275768);
        r6.endReplaceGroup();
        r66 = Modifier.Companion;
        goto L216
    L206:
        r60 = false;
        goto L207
    L201:
        if (r58 != Composer.Companion.getEmpty()) goto L203;
    L196:
        if (Intrinsics.areEqual(r54.rememberedValue(), Integer.valueOf(r51)) == true) goto L198;
    L192:
        r6.useNode();
        goto L193
    L184:
        if (Intrinsics.areEqual(r47.rememberedValue(), Integer.valueOf(r112)) == true) goto L186;
    L180:
        r6.useNode();
        goto L181
    L167:
        r110 = r17;
        r23 = r18;
        r111 = r19;
        r24 = r20;
        boolean r84 = r4;
    L137:
        r25 = -336264970;
        r21 = r39;
        r22 = r0;
        r26 = r84;
        goto L138
    L163:
        r20 = r37;
        goto L165
    L159:
        r19 = r9;
        goto L161
    L155:
        r18 = r34;
        goto L157
    L151:
        r17 = r12;
        goto L153
    L145:
        r4 = false;
        r16 = r5;
        goto L146
    L141:
        r30 = r30;
        goto L143
    L116:
        if (r6.getDefaultsInvalid() == true) goto L139;
        r6.skipToGroupEnd();
        if ((r44 & 4) == 0) goto L122;
        r0 = r0 & (-897);
    L122:
        if ((r44 & 16) == 0) goto L125;
        r0 = r0 & (-57345);
    L125:
        if ((r44 & 32) == 0) goto L128;
        r0 = r0 & (-458753);
    L128:
        if ((r44 & 64) == 0) goto L131;
        r0 = r0 & (-3670017);
    L131:
        if ((r44 & 128) == 0) goto L134;
        r0 = r0 & (-29360129);
    L134:
        if ((r44 & 256) == 0) goto L136;
        r0 = r0 & (-234881025);
    L136:
        r24 = r37;
        r84 = false;
        r16 = r5;
        r23 = r8;
        r111 = r9;
        r110 = r12;
        goto L137
    L235:
        r6.skipToGroupEnd();
        r81 = r30;
        r76 = r5;
        r79 = r9;
        r77 = r11;
        r78 = r12;
        r80 = r34;
        r82 = r37;
        r116 = r39;
        goto L236
    L110:
        r1 = false;
        goto L112
    L101:
        if ((r43 & 805306368) != 0) goto L107;
        if (r6.changedInstance(r41) == false) goto L105;
        int r85 = 536870912;
    L106:
        r2 = r2 | r85;
        goto L107
    L105:
        r85 = 268435456;
        goto L106
    L89:
        if ((r44 & 256) != 0) goto L93;
        r15 = r3;
        if (r6.changed(r39) == false) goto L94;
        int r117 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L95:
        r2 = r2 | r117;
    L94:
        r117 = 33554432;
        goto L95
    L93:
        r15 = r3;
        goto L94
    L71:
        if (r6.changed(r9) == false) goto L73;
        r13 = 1048576;
        goto L74
    L75:
        r9 = r35;
        goto L77
    L58:
        if ((r44 & 32) != 0) goto L62;
        r8 = r34;
        if (r6.changed(r8) == false) goto L63;
        int r86 = 131072;
    L64:
        r2 = r2 | r86;
    L63:
        r86 = 65536;
        goto L64
    L62:
        r8 = r34;
        goto L63
    L50:
        if (r6.changed(r12) == false) goto L52;
        r7 = 16384;
        goto L53
    L54:
        r12 = r33;
        goto L56
    L38:
        r11 = r32;
        if ((r43 & 3072) != 0) goto L46;
        if (r6.changed(r11) == false) goto L43;
        int r87 = 2048;
    L44:
        r2 = r2 | r87;
        goto L46
    L43:
        r87 = 1024;
        goto L44
    L27:
        if ((r44 & 4) != 0) goto L31;
        r5 = r31;
        if (r6.changedInstance(r5) == false) goto L32;
        int r88 = 256;
    L33:
        r2 = r2 | r88;
    L32:
        r88 = 128;
        goto L33
    L31:
        r5 = r31;
        goto L32
    L17:
        if ((r43 & 48) != 0) goto L25;
        if (r6.changed(r30) == false) goto L21;
        int r89 = 32;
    L22:
        r2 = r2 | r89;
        goto L25
    L21:
        r89 = 16;
        goto L22
    L6:
        if ((r43 & 6) == 0) goto L8;
        r2 = r43;
        goto L13
    L8:
        if (r6.changedInstance(r29) == false) goto L10;
        int r90 = 4;
    L11:
        r2 = r90 | r43;
        goto L13
    L10:
        r90 = 2;
        goto L11
    }

    private static final Unit ModalBottomSheetLayout_Gs3lGvM$lambda$13$lambda$6$lambda$5$lambda$4(ModalBottomSheetState r8, CoroutineScope r9) {
        if (((Boolean) r8.getAnchoredDraggableState$material().getConfirmValueChange$material().invoke(ModalBottomSheetValue.Hidden)).booleanValue() == false) goto L6;
        BuildersKt.launch$default(r9, null, null, new ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1(r8, null), 3, null);
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit ModalBottomSheetLayout_Gs3lGvM$lambda$13$lambda$12$lambda$11(final ModalBottomSheetState r4, final CoroutineScope r5, SemanticsPropertyReceiver r6) {
        if (r4.isVisible() == false) goto L11;
        SemanticsPropertiesKt.dismiss$default(r6, null, new ModalBottomSheetKt$$ExternalSyntheticLambda2(r4, r5), 1, null);
        if (r4.getAnchoredDraggableState$material().getCurrentValue() != ModalBottomSheetValue.HalfExpanded) goto L8;
        SemanticsPropertiesKt.expand$default(r6, null, new ModalBottomSheetKt$$ExternalSyntheticLambda3(r4, r5), 1, null);
        goto L11
    L8:
        if (r4.getHasHalfExpandedState$material() == false) goto L11;
        SemanticsPropertiesKt.collapse$default(r6, null, new ModalBottomSheetKt$$ExternalSyntheticLambda4(r4, r5), 1, null);
    L11:
        return Unit.INSTANCE;
    }

    private static final boolean ModalBottomSheetLayout_Gs3lGvM$lambda$13$lambda$12$lambda$11$lambda$8(ModalBottomSheetState r8, CoroutineScope r9) {
        if (((Boolean) r8.getAnchoredDraggableState$material().getConfirmValueChange$material().invoke(ModalBottomSheetValue.Hidden)).booleanValue() == false) goto L7;
        BuildersKt.launch$default(r9, null, null, new ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1(r8, null), 3, null);
        return true;
    L7:
        return true;
    }

    private static final boolean ModalBottomSheetLayout_Gs3lGvM$lambda$13$lambda$12$lambda$11$lambda$9(ModalBottomSheetState r8, CoroutineScope r9) {
        if (((Boolean) r8.getAnchoredDraggableState$material().getConfirmValueChange$material().invoke(ModalBottomSheetValue.Expanded)).booleanValue() == false) goto L7;
        BuildersKt.launch$default(r9, null, null, new ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1(r8, null), 3, null);
        return true;
    L7:
        return true;
    }

    private static final boolean ModalBottomSheetLayout_Gs3lGvM$lambda$13$lambda$12$lambda$11$lambda$10(ModalBottomSheetState r8, CoroutineScope r9) {
        if (((Boolean) r8.getAnchoredDraggableState$material().getConfirmValueChange$material().invoke(ModalBottomSheetValue.HalfExpanded)).booleanValue() == false) goto L7;
        BuildersKt.launch$default(r9, null, null, new ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1(r8, null), 3, null);
        return true;
    L7:
        return true;
    }

    private static final Modifier modalBottomSheetAnchors(Modifier r3, final ModalBottomSheetState r4) {
        return AnchoredDraggableKt.draggableAnchors(r3, r4.getAnchoredDraggableState$material(), Orientation.Vertical, new ModalBottomSheetKt$$ExternalSyntheticLambda1(r4));
    }

    private static final Pair modalBottomSheetAnchors$lambda$16(final ModalBottomSheetState r2, final IntSize r3, Constraints r4) {
        final float r5 = Constraints.getMaxHeight-impl(r4.unbox-impl());
        DraggableAnchors r6 = AnchoredDraggableKt.DraggableAnchors(new ModalBottomSheetKt$$ExternalSyntheticLambda8(r5, r2, r3));
        if (r2.getAnchoredDraggableState$material().getAnchors().getSize() <= 0) goto L5;
        boolean r7 = true;
    L6:
        ModalBottomSheetValue r1 = r2.getCurrentValue();
        if (r7 == false) goto L9;
    L11:
        int r8 = WhenMappings.$EnumSwitchMapping$0[r2.getTargetValue().ordinal()];
        if (r8 != 1) goto L14;
        r1 = ModalBottomSheetValue.Hidden;
    L30:
        return TuplesKt.to(r6, r1);
    L14:
        if (r8 == 2) goto L21;
        if (r8 == 3) goto L21;
        throw new NoWhenBranchMatchedException();
    L21:
        if (r6.hasAnchorFor(ModalBottomSheetValue.HalfExpanded) == false) goto L25;
        ModalBottomSheetValue r9 = ModalBottomSheetValue.HalfExpanded;
    L23:
        r1 = r9;
        goto L30
    L25:
        if (r6.hasAnchorFor(ModalBottomSheetValue.Expanded) == false) goto L27;
        r9 = ModalBottomSheetValue.Expanded;
        goto L23
    L27:
        r9 = ModalBottomSheetValue.Hidden;
        goto L23
    L9:
        if (r6.hasAnchorFor(r1) == false) goto L11;
    L5:
        r7 = false;
        goto L6
    }

    private static final Unit modalBottomSheetAnchors$lambda$16$lambda$15(float r5, ModalBottomSheetState r6, IntSize r7, DraggableAnchorsConfig r8) {
        r8.at(ModalBottomSheetValue.Hidden, r5);
        float r0 = r5 / 2.0f;
        if (r6.isSkipHalfExpanded$material() == true) goto L8;
        if (((int) (r7.unbox-impl() & 4294967295L)) <= r0) goto L8;
        r8.at(ModalBottomSheetValue.HalfExpanded, r0);
    L8:
        if (((int) (r7.unbox-impl() & 4294967295L)) == 0) goto L11;
        r8.at(ModalBottomSheetValue.Expanded, Math.max(0.0f, r5 - ((int) (r7.unbox-impl() & 4294967295L))));
    L11:
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Scrim-3J-VO9M, reason: not valid java name */
    private static final void m2403Scrim3JVO9M(final long r22, final Function0<Unit> r24, final boolean r25, Composer r26, final int r27) {
        Composer r11 = r26.startRestartGroup(-526532668);
        ComposerKt.sourceInformation(r11, "C(Scrim)N(color:c#ui.graphics.Color,onDismiss,visible):ModalBottomSheet.kt#jmzs0o");
        if ((r27 & 6) == 0) goto L5;
        int r6 = r27;
    L11:
        if ((r27 & 48) != 0) goto L18;
        if (r11.changedInstance(r24) == false) goto L15;
        int r7 = 32;
    L16:
        r6 = r6 | r7;
        goto L18
    L15:
        r7 = 16;
    L18:
        if ((r27 & 384) != 0) goto L25;
        if (r11.changed(r25) == false) goto L22;
        int r8 = 256;
    L23:
        r6 = r6 | r8;
        goto L25
    L22:
        r8 = 128;
    L25:
        if ((r6 & 147) == 146) goto L27;
        boolean r9 = true;
    L29:
        if (r11.shouldExecute(r9, r6 & 1) == true) goto L31;
        r11.skipToGroupEnd();
    L76:
        ScopeUpdateScope r10 = r11.endRestartGroup();
        if (r10 == null) goto L80;
        r10.updateScope(new ModalBottomSheetKt$$ExternalSyntheticLambda6(r22, r24, r25, r27));
        return;
    L80:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L34;
        ComposerKt.traceEventStart(-526532668, r6, -1, "androidx.compose.material.Scrim (ModalBottomSheet.kt:489)");
    L34:
        if (r22 == 16) goto L71;
        r11.startReplaceGroup(-714009568);
        ComposerKt.sourceInformation(r11, "492@21083L87,493@21196L29,508@21761L79,508@21708L132");
        if (r25 == false) goto L38;
        float r12 = 1.0f;
    L39:
        int r16 = r6;
        final State<Float> r13 = AnimateAsStateKt.animateFloatAsState(r12, new TweenSpec(0, 0, null, 7, null), 0.0f, null, null, r11, 48, 28);
        final String r14 = Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2505getCloseSheetUdPEhr4(), r11, 6);
        if (r25 == false) goto L60;
        r11.startReplaceGroup(-713791669);
        ComposerKt.sourceInformation(r11, "496@21332L37,497@21426L212");
        Modifier r15 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r11, 808259753, "CC(remember):ModalBottomSheet.kt#9igjgp");
        int r17 = r16 & 112;
        if (r17 != 32) goto L44;
        boolean r18 = true;
    L45:
        ModalBottomSheetKt$Scrim$dismissModifier$1$1 r19 = r11.rememberedValue();
        if (r18 == false) goto L48;
    L49:
        r19 = new ModalBottomSheetKt$Scrim$dismissModifier$1$1(r24);
        r11.updateRememberedValue(r19);
    L50:
        ComposerKt.sourceInformationMarkerEnd(r11);
        Modifier r20 = SuspendingPointerInputFilterKt.pointerInput(r15, r24, (PointerInputEventHandler) r19);
        ComposerKt.sourceInformationMarkerStart(r11, 808262936, "CC(remember):ModalBottomSheet.kt#9igjgp");
        boolean r110 = r11.changed(r14);
        if (r17 != 32) goto L53;
        boolean r111 = true;
    L54:
        boolean r112 = r111 | r110;
        Object r113 = r11.rememberedValue();
        if (r112 == false) goto L57;
    L58:
        r113 = new ModalBottomSheetKt$$ExternalSyntheticLambda0(r14, r24);
        r11.updateRememberedValue(r113);
    L59:
        ComposerKt.sourceInformationMarkerEnd(r11);
        Modifier r21 = SemanticsModifierKt.semantics(r20, true, (Function1) r113);
        r11.endReplaceGroup();
    L61:
        Modifier r0 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null).then(r21);
        ComposerKt.sourceInformationMarkerStart(r11, 808273523, "CC(remember):ModalBottomSheet.kt#9igjgp");
        if ((r16 & 14) != 4) goto L64;
        boolean r23 = true;
    L65:
        boolean r28 = r11.changed(r13) | r23;
        Object r29 = r11.rememberedValue();
        if (r28 == false) goto L68;
    L69:
        r29 = new ModalBottomSheetKt$$ExternalSyntheticLambda5(r22, r13);
        r11.updateRememberedValue(r29);
    L70:
        ComposerKt.sourceInformationMarkerEnd(r11);
        CanvasKt.Canvas(r0, (Function1) r29, r11, 0);
        r11.endReplaceGroup();
    L73:
        if (ComposerKt.isTraceInProgress() == false) goto L76;
        ComposerKt.traceEventEnd();
        goto L76
    L68:
        if (r29 != Composer.Companion.getEmpty()) goto L70;
    L64:
        r23 = false;
        goto L65
    L57:
        if (r113 != Composer.Companion.getEmpty()) goto L59;
    L53:
        r111 = false;
        goto L54
    L48:
        if (r19 != Composer.Companion.getEmpty()) goto L50;
    L44:
        r18 = false;
        goto L45
    L60:
        r11.startReplaceGroup(-713427946);
        r11.endReplaceGroup();
        r21 = Modifier.Companion;
        goto L61
    L38:
        r12 = 0.0f;
        goto L39
    L71:
        r11.startReplaceGroup(-713242690);
        r11.endReplaceGroup();
        goto L73
    L27:
        r9 = false;
        goto L29
    L5:
        if (r11.changed(r22) == false) goto L7;
        int r30 = 4;
    L8:
        r6 = r30 | r27;
        goto L11
    L7:
        r30 = 2;
        goto L8
    }

    private static final Unit Scrim_3J_VO9M$lambda$21$lambda$20(String r1, final Function0 r2, SemanticsPropertyReceiver r3) {
        SemanticsPropertiesKt.setContentDescription(r3, r1);
        SemanticsPropertiesKt.onClick$default(r3, null, new ModalBottomSheetKt$$ExternalSyntheticLambda7(r2), 1, null);
        return Unit.INSTANCE;
    }

    private static final boolean Scrim_3J_VO9M$lambda$21$lambda$20$lambda$19(Function0 r0) {
        r0.invoke();
        return true;
    }

    private static final Unit Scrim_3J_VO9M$lambda$23$lambda$22(long r16, State r18, DrawScope r19) {
        DrawScope.drawRect-n-J9OG0$default(r19, r16, 0, 0, RangesKt.coerceIn(Scrim_3J_VO9M$lambda$17(r18), 0.0f, 1.0f), null, null, 0, 118, null);
        return Unit.INSTANCE;
    }

    private static final NestedScrollConnection ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(AnchoredDraggableState<?> r1, Orientation r2) {
        return new AnonymousClass1(r1, r2);
    }

    private static final float Scrim_3J_VO9M$lambda$17(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    static {
        ModalBottomSheetPositionalThreshold = Dp.constructor-impl(56);
        ModalBottomSheetVelocityThreshold = Dp.constructor-impl(125);
        MaxModalBottomSheetWidth = Dp.constructor-impl(640);
    }
}
