package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.Velocity;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000~\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a;\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\n2\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0002\u0010\u000e\u001a\u0090\u0001\u0010\u000f\u001a\u00020\u00102\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001e2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00100\"¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b#\u0010$\u001a\u0090\u0001\u0010%\u001a\u00020\u00102\u001c\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001e2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00100\"¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b&\u0010'\u001a \u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0002\u001a-\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u001e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100\"2\u0006\u0010/\u001a\u00020\u0006H\u0003¢\u0006\u0004\b0\u00101\u001a;\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100\"2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\r0\"2\u0006\u0010-\u001a\u00020\u001eH\u0003¢\u0006\u0004\b6\u00107\u001a\u0014\u0010?\u001a\u00020@2\n\u0010A\u001a\u0006\u0012\u0002\b\u00030BH\u0002\"\u0010\u00108\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u00109\"\u0010\u0010:\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u00109\"\u0010\u0010;\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u00109\"\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0=X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010>\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006C²\u0006\n\u0010D\u001a\u00020\rX\u008a\u0084\u0002"}, d2 = {"rememberDrawerState", "Landroidx/compose/material/DrawerState;", "initialValue", "Landroidx/compose/material/DrawerValue;", "confirmStateChange", "Lkotlin/Function1;", "", "(Landroidx/compose/material/DrawerValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/DrawerState;", "rememberBottomDrawerState", "Landroidx/compose/material/BottomDrawerState;", "Landroidx/compose/material/BottomDrawerValue;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "(Landroidx/compose/material/BottomDrawerValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomDrawerState;", "ModalDrawer", "", "drawerContent", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "drawerState", "gesturesEnabled", "drawerShape", "Landroidx/compose/ui/graphics/Shape;", "drawerElevation", "Landroidx/compose/ui/unit/Dp;", "drawerBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "drawerContentColor", "scrimColor", "content", "Lkotlin/Function0;", "ModalDrawer-Gs3lGvM", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/DrawerState;ZLandroidx/compose/ui/graphics/Shape;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "BottomDrawer", "BottomDrawer-Gs3lGvM", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/BottomDrawerState;ZLandroidx/compose/ui/graphics/Shape;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "calculateFraction", "a", "b", "pos", "BottomDrawerScrim", "color", "onDismiss", "visible", "BottomDrawerScrim-3J-VO9M", "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "Scrim", "open", "onClose", "fraction", "Scrim-Bx497Mc", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/Composer;I)V", "EndDrawerPadding", "F", "DrawerPositionalThreshold", "DrawerVelocityThreshold", "AnimationSpec", "Landroidx/compose/animation/core/TweenSpec;", "BottomDrawerOpenFraction", "ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "state", "Landroidx/compose/material/AnchoredDraggableState;", "material", "alpha"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DrawerKt {
    private static final TweenSpec<Float> AnimationSpec = null;
    private static final float BottomDrawerOpenFraction = 0.5f;
    private static final float DrawerPositionalThreshold = 0.0f;
    private static final float DrawerVelocityThreshold = 0.0f;
    private static final float EndDrawerPadding = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1, reason: invalid class name */
    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u00020\u0007*\u00020\u0019H\u0002¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0019*\u00020\u0012H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001b\u001a\u00020\u0019*\u00020\u0007H\u0003¢\u0006\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001f"}, d2 = {"androidx/compose/material/DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "onPreScroll", "Landroidx/compose/ui/geometry/Offset;", "available", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPreScroll-OzD1aCk", "(JI)J", "onPostScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toOffset", "", "(F)J", "toFloat", "velocityToFloat", "(J)F", "offsetToFloat", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 implements NestedScrollConnection {
        final /* synthetic */ AnchoredDraggableState<?> $state;
        private final Orientation orientation;

        AnonymousClass1(AnchoredDraggableState<?> r1) {
            this.$state = r1;
            this.orientation = Orientation.Vertical;
        }

        public final Orientation getOrientation() {
            return this.orientation;
        }

        /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
        public long m2336onPreScrollOzD1aCk(long r1, int r3) {
            float r2 = offsetToFloat(r1);
            if (r2 >= 0.0f) goto L9;
            if (NestedScrollSource.equals-impl0(r3, NestedScrollSource.Companion.getUserInput-WNlRxjI()) == false) goto L9;
            return toOffset(this.$state.dispatchRawDelta(r2));
        L9:
            return Offset.Companion.getZero-F1C5BW0();
        }

        /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
        public long m2334onPostScrollDzOQY0M(long r1, long r3, int r5) {
            if (NestedScrollSource.equals-impl0(r5, NestedScrollSource.Companion.getUserInput-WNlRxjI()) == false) goto L7;
            return toOffset(this.$state.dispatchRawDelta(offsetToFloat(r3)));
        L7:
            return Offset.Companion.getZero-F1C5BW0();
        }

        /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        public Object m2335onPreFlingQWom1Mo(long r6, Continuation<? super Velocity> r8) {
            if ((r8 instanceof DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) == false) goto L7;
            DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 r0 = (DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) r8;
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
            r0 = new DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1(this, r8);
            goto L8
        }

        /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
        public Object m2333onPostFlingRZ2iAVY(long r3, long r5, Continuation<? super Velocity> r7) {
            if ((r7 instanceof DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) == false) goto L7;
            DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 r4 = (DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) r7;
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
            r4 = new DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1(this, r7);
            goto L8
        }

        private final long toOffset(float r5) {
            if (this.orientation != Orientation.Horizontal) goto L5;
            float r0 = r5;
        L7:
            if (this.orientation == Orientation.Vertical) goto L10;
            r5 = 0.0f;
        L10:
            long r1 = Float.floatToRawIntBits(r0);
            return Offset.constructor-impl((((long) Float.floatToRawIntBits(r5)) & 4294967295L) | (r1 << 32));
        L5:
            r0 = 0.0f;
            goto L7
        }

        private final float velocityToFloat(long r2) {
            if (this.orientation != Orientation.Horizontal) goto L7;
            return Velocity.getX-impl(r2);
        L7:
            return Velocity.getY-impl(r2);
        }

        private final float offsetToFloat(long r3) {
            if (this.orientation != Orientation.Horizontal) goto L7;
            long r2 = r3 >> 32;
        L6:
            return Float.intBitsToFloat((int) r2);
        L7:
            r2 = r3 & 4294967295L;
            goto L6
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-7qC7_5eDqHRA35yVyLR9frYgnw, reason: not valid java name */
    public static /* synthetic */ BottomDrawerState m2319$r8$lambda$7qC7_5eDqHRA35yVyLR9frYgnw(BottomDrawerValue r0, Density r1, Function1 r2, AnimationSpec r3) {
        return rememberBottomDrawerState$lambda$7$lambda$6(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$1zkmOjyGKAY2ZiFoOAKokvVs30k(long r0, Function0 r2, DrawScope r3) {
        return Scrim_Bx497Mc$lambda$23$lambda$22(r0, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$5nQnYU7cy9lljjAP86YsfvQ9b8M(Function3 r0, Modifier r1, BottomDrawerState r2, boolean r3, Shape r4, float r5, long r6, long r8, long r10, Function2 r12, int r13, int r14, Composer r15, int r16) {
        return BottomDrawer_Gs3lGvM$lambda$9(r0, r1, r2, r3, r4, r5, r6, r8, r10, r12, r13, r14, r15, r16);
    }

    public static /* synthetic */ Unit $r8$lambda$8qXpQIGisJyDN1lTi5eMxZI0b28(long r0, Function0 r2, boolean r3, int r4, Composer r5, int r6) {
        return BottomDrawerScrim_3J_VO9M$lambda$17(r0, r2, r3, r4, r5, r6);
    }

    /* JADX INFO: renamed from: $r8$lambda$AHBkKrCIk1buPXRoi-_1ihTjpo4, reason: not valid java name */
    public static /* synthetic */ Unit m2320$r8$lambda$AHBkKrCIk1buPXRoi_1ihTjpo4(boolean r0, Function0 r1, Function0 r2, long r3, int r5, Composer r6, int r7) {
        return Scrim_Bx497Mc$lambda$24(r0, r1, r2, r3, r5, r6, r7);
    }

    public static /* synthetic */ DrawerState $r8$lambda$DOnz3URl6tbzCBOEvIZYJ8kNf3o(DrawerValue r0, Function1 r1) {
        return rememberDrawerState$lambda$3$lambda$2(r0, r1);
    }

    public static /* synthetic */ boolean $r8$lambda$HiGoRTnJui4ECVvUpPhiGBMpI7k(BottomDrawerValue r0) {
        return rememberBottomDrawerState$lambda$5$lambda$4(r0);
    }

    public static /* synthetic */ boolean $r8$lambda$KCvl30s9h4gO5tfNq4xI4nkpBfw(Function0 r0) {
        return BottomDrawerScrim_3J_VO9M$lambda$14$lambda$13$lambda$12(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$QPfLM5-0tD5RG0Hss3BOeaP8uGw, reason: not valid java name */
    public static /* synthetic */ boolean m2321$r8$lambda$QPfLM50tD5RG0Hss3BOeaP8uGw(DrawerValue r0) {
        return rememberDrawerState$lambda$1$lambda$0(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$fbysEe7Drbz3EwjsXZpTcUsMOBI(String r0, Function0 r1, SemanticsPropertyReceiver r2) {
        return Scrim_Bx497Mc$lambda$21$lambda$20(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$kwRLtKPbjvlSML9uSzWfsTQqn5Q(Function3 r0, Modifier r1, DrawerState r2, boolean r3, Shape r4, float r5, long r6, long r8, long r10, Function2 r12, int r13, int r14, Composer r15, int r16) {
        return ModalDrawer_Gs3lGvM$lambda$8(r0, r1, r2, r3, r4, r5, r6, r8, r10, r12, r13, r14, r15, r16);
    }

    /* JADX INFO: renamed from: $r8$lambda$s8g8gM_OpB-IXzyprK1a6YDzaGE, reason: not valid java name */
    public static /* synthetic */ boolean m2322$r8$lambda$s8g8gM_OpBIXzyprK1a6YDzaGE(Function0 r0) {
        return Scrim_Bx497Mc$lambda$21$lambda$20$lambda$19(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$snJ1rNm0pmPYMcB03OwTEj0SPjA(String r0, Function0 r1, SemanticsPropertyReceiver r2) {
        return BottomDrawerScrim_3J_VO9M$lambda$14$lambda$13(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$zHDkxD4Z6sJo5dLj5-r4ySsAoTg, reason: not valid java name */
    public static /* synthetic */ Unit m2323$r8$lambda$zHDkxD4Z6sJo5dLj5r4ySsAoTg(long r0, State r2, DrawScope r3) {
        return BottomDrawerScrim_3J_VO9M$lambda$16$lambda$15(r0, r2, r3);
    }

    private static final Unit BottomDrawerScrim_3J_VO9M$lambda$17(long r6, Function0 r8, boolean r9, int r10, Composer r11, int r12) {
        m2325BottomDrawerScrim3JVO9M(r6, r8, r9, r11, RecomposeScopeImplKt.updateChangedFlags(r10 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit BottomDrawer_Gs3lGvM$lambda$9(Function3 r17, Modifier r18, BottomDrawerState r19, boolean r20, Shape r21, float r22, long r23, long r25, long r27, Function2 r29, int r30, int r31, Composer r32, int r33) {
        m2324BottomDrawerGs3lGvM(r17, r18, r19, r20, r21, r22, r23, r25, r27, r29, r32, RecomposeScopeImplKt.updateChangedFlags(r30 | 1), r31);
        return Unit.INSTANCE;
    }

    private static final Unit ModalDrawer_Gs3lGvM$lambda$8(Function3 r17, Modifier r18, DrawerState r19, boolean r20, Shape r21, float r22, long r23, long r25, long r27, Function2 r29, int r30, int r31, Composer r32, int r33) {
        m2326ModalDrawerGs3lGvM(r17, r18, r19, r20, r21, r22, r23, r25, r27, r29, r32, RecomposeScopeImplKt.updateChangedFlags(r30 | 1), r31);
        return Unit.INSTANCE;
    }

    private static final Unit Scrim_Bx497Mc$lambda$24(boolean r7, Function0 r8, Function0 r9, long r10, int r12, Composer r13, int r14) {
        m2327ScrimBx497Mc(r7, r8, r9, r10, r13, RecomposeScopeImplKt.updateChangedFlags(r12 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: access$BottomDrawerScrim-3J-VO9M, reason: not valid java name */
    public static final /* synthetic */ void m2328access$BottomDrawerScrim3JVO9M(long r0, Function0 r2, boolean r3, Composer r4, int r5) {
        m2325BottomDrawerScrim3JVO9M(r0, r2, r3, r4, r5);
    }

    public static final /* synthetic */ NestedScrollConnection access$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(AnchoredDraggableState r0) {
        return ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(r0);
    }

    /* JADX INFO: renamed from: access$Scrim-Bx497Mc, reason: not valid java name */
    public static final /* synthetic */ void m2329access$ScrimBx497Mc(boolean r0, Function0 r1, Function0 r2, long r3, Composer r5, int r6) {
        m2327ScrimBx497Mc(r0, r1, r2, r3, r5, r6);
    }

    public static final /* synthetic */ float access$calculateFraction(float r0, float r1, float r2) {
        return calculateFraction(r0, r1, r2);
    }

    public static final /* synthetic */ TweenSpec access$getAnimationSpec$p() {
        return AnimationSpec;
    }

    public static final /* synthetic */ float access$getDrawerPositionalThreshold$p() {
        return DrawerPositionalThreshold;
    }

    public static final /* synthetic */ float access$getDrawerVelocityThreshold$p() {
        return DrawerVelocityThreshold;
    }

    public static final /* synthetic */ float access$getEndDrawerPadding$p() {
        return EndDrawerPadding;
    }

    private static final float calculateFraction(float r0, float r1, float r2) {
        float r3 = (r2 - r0) / (r1 - r0);
        if (r3 >= 0.0f) goto L6;
        r3 = 0.0f;
    L6:
        if (r3 <= 1.0f) goto L8;
        return 1.0f;
    L8:
        return r3;
    }

    private static final boolean rememberBottomDrawerState$lambda$5$lambda$4(BottomDrawerValue r0) {
        return true;
    }

    private static final boolean rememberDrawerState$lambda$1$lambda$0(DrawerValue r0) {
        return true;
    }

    public static final DrawerState rememberDrawerState(final DrawerValue r6, final Function1<? super DrawerValue, Boolean> r7, Composer r8, int r9, int r10) {
        ComposerKt.sourceInformationMarkerStart(r8, -1435874229, "C(rememberDrawerState)N(initialValue,confirmStateChange)389@14774L8,391@14876L61,391@14812L125:Drawer.kt#jmzs0o");
        if ((r10 & 2) == 0) goto L9;
        ComposerKt.sourceInformationMarkerStart(r8, -1190628237, "CC(remember):Drawer.kt#9igjgp");
        Object r11 = r8.rememberedValue();
        if (r11 != Composer.Companion.getEmpty()) goto L7;
        r11 = new DrawerKt$$ExternalSyntheticLambda5();
        r8.updateRememberedValue(r11);
    L7:
        r7 = (Function1) r11;
        ComposerKt.sourceInformationMarkerEnd(r8);
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-1435874229, r9, -1, "androidx.compose.material.rememberDrawerState (Drawer.kt:390)");
    L11:
        Object[] r1 = new Object[0];
        Saver<DrawerState, DrawerValue> r2 = DrawerState.Companion.Saver(r7);
        ComposerKt.sourceInformationMarkerStart(r8, -1190624920, "CC(remember):Drawer.kt#9igjgp");
        boolean r3 = true;
        if (((r9 & 14) ^ 6) <= 4) goto L16;
        if (r8.changed(r6.ordinal()) == false) goto L16;
    L17:
        boolean r0 = true;
    L20:
        if (((r9 & 112) ^ 48) <= 32) goto L24;
        if (r8.changed(r7) == false) goto L24;
    L27:
        boolean r12 = r0 | r3;
        Object r4 = r8.rememberedValue();
        if (r12 == false) goto L30;
    L31:
        r4 = new DrawerKt$$ExternalSyntheticLambda6(r6, r7);
        r8.updateRememberedValue(r4);
    L32:
        ComposerKt.sourceInformationMarkerEnd(r8);
        DrawerState r13 = (DrawerState) RememberSaveableKt.rememberSaveable(r1, r2, (Function0) r4, r8, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L35;
        ComposerKt.traceEventEnd();
    L35:
        ComposerKt.sourceInformationMarkerEnd(r8);
        return r13;
    L30:
        if (r4 != Composer.Companion.getEmpty()) goto L32;
    L24:
        if ((r9 & 48) == 32) goto L27;
        r3 = false;
    L16:
        if ((r9 & 6) == 4) goto L17;
        r0 = false;
        goto L20
    }

    private static final DrawerState rememberDrawerState$lambda$3$lambda$2(DrawerValue r1, Function1 r2) {
        return new DrawerState(r1, r2);
    }

    public static final BottomDrawerState rememberBottomDrawerState(final BottomDrawerValue r7, final Function1<? super BottomDrawerValue, Boolean> r8, final TweenSpec<Float> r9, Composer r10, int r11, int r12) {
        ComposerKt.sourceInformationMarkerStart(r10, 1477366969, "C(rememberBottomDrawerState)N(initialValue,confirmStateChange,animationSpec)407@15417L8,410@15553L7,414@15698L91,411@15572L217:Drawer.kt#jmzs0o");
        if ((r12 & 2) == 0) goto L9;
        ComposerKt.sourceInformationMarkerStart(r10, -1884513375, "CC(remember):Drawer.kt#9igjgp");
        Object r13 = r10.rememberedValue();
        if (r13 != Composer.Companion.getEmpty()) goto L7;
        r13 = new DrawerKt$$ExternalSyntheticLambda1();
        r10.updateRememberedValue(r13);
    L7:
        r8 = (Function1) r13;
        ComposerKt.sourceInformationMarkerEnd(r10);
    L9:
        if ((r12 & 4) == 0) goto L12;
        r9 = DrawerDefaults.INSTANCE.getAnimationSpec();
    L12:
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(1477366969, r11, -1, "androidx.compose.material.rememberBottomDrawerState (Drawer.kt:409)");
    L14:
        CompositionLocal r14 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r10, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r15 = r10.consume(r14);
        ComposerKt.sourceInformationMarkerEnd(r10);
        final Density r16 = (Density) r15;
        Object[] r1 = {r16};
        Saver<BottomDrawerState, BottomDrawerValue> r3 = BottomDrawerState.Companion.Saver(r16, r8, r9);
        ComposerKt.sourceInformationMarkerStart(r10, -1884504300, "CC(remember):Drawer.kt#9igjgp");
        boolean r4 = true;
        if (((r11 & 14) ^ 6) <= 4) goto L19;
        if (r10.changed(r7.ordinal()) == false) goto L19;
    L20:
        boolean r0 = true;
    L22:
        boolean r2 = r0 | r10.changed(r16);
        if (((r11 & 112) ^ 48) <= 32) goto L27;
        if (r10.changed(r8) == false) goto L27;
    L30:
        boolean r17 = (r2 | r4) | r10.changedInstance(r9);
        Object r5 = r10.rememberedValue();
        if (r17 == false) goto L33;
    L34:
        r5 = new DrawerKt$$ExternalSyntheticLambda2(r7, r16, r8, r9);
        r10.updateRememberedValue(r5);
    L35:
        ComposerKt.sourceInformationMarkerEnd(r10);
        BottomDrawerState r18 = (BottomDrawerState) RememberSaveableKt.rememberSaveable(r1, r3, (Function0) r5, r10, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L38;
        ComposerKt.traceEventEnd();
    L38:
        ComposerKt.sourceInformationMarkerEnd(r10);
        return r18;
    L33:
        if (r5 != Composer.Companion.getEmpty()) goto L35;
    L27:
        if ((r11 & 48) == 32) goto L30;
        r4 = false;
    L19:
        if ((r11 & 6) == 4) goto L20;
        r0 = false;
        goto L22
    }

    private static final BottomDrawerState rememberBottomDrawerState$lambda$7$lambda$6(BottomDrawerValue r1, Density r2, Function1 r3, AnimationSpec r4) {
        return new BottomDrawerState(r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: ModalDrawer-Gs3lGvM, reason: not valid java name */
    public static final void m2326ModalDrawerGs3lGvM(final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r31, Modifier r32, DrawerState r33, boolean r34, Shape r35, float r36, long r37, long r39, long r41, final Function2<? super Composer, ? super Integer, Unit> r43, Composer r44, final int r45, final int r46) {
        Composer r1 = r44.startRestartGroup(1979404999);
        ComposerKt.sourceInformation(r1, "C(ModalDrawer)N(drawerContent,modifier,drawerState,gesturesEnabled,drawerShape,drawerElevation:c#ui.unit.Dp,drawerBackgroundColor:c#ui.graphics.Color,drawerContentColor:c#ui.graphics.Color,scrimColor:c#ui.graphics.Color,content)462@17984L24,463@18056L3421,463@18013L3464:Drawer.kt#jmzs0o");
        if ((r46 & 1) == 0) goto L6;
        int r4 = r45 | 6;
    L13:
        int r5 = r46 & 2;
        if (r5 == 0) goto L17;
        r4 = r4 | 48;
    L23:
        Modifier r6 = r32;
    L25:
        if ((r45 & 384) == 0) goto L27;
        DrawerState r7 = r33;
    L35:
        int r8 = r46 & 8;
        if (r8 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        boolean r9 = r34;
    L47:
        if ((r45 & 24576) == 0) goto L49;
        Shape r10 = r35;
    L57:
        int r11 = r46 & 32;
        if (r11 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        float r12 = r36;
    L69:
        if ((1572864 & r45) == 0) goto L71;
        int r13 = r4;
    L80:
        if ((r45 & 12582912) != 0) goto L90;
        if ((r46 & 128) == 0) goto L84;
    L86:
        int r0 = 4194304;
    L87:
        r13 = r13 | r0;
        goto L90
    L84:
        if (r1.changed(r39) == false) goto L86;
        r0 = 8388608;
    L90:
        if ((100663296 & r45) != 0) goto L100;
        if ((r46 & 256) == 0) goto L94;
    L96:
        int r2 = 33554432;
    L97:
        r13 = r13 | r2;
        goto L100
    L94:
        if (r1.changed(r41) == false) goto L96;
        r2 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L100:
        if ((r46 & 512) == 0) goto L103;
        r13 = r13 | 805306368;
    L111:
        if ((306783379 & r13) == 306783378) goto L113;
        boolean r3 = true;
    L115:
        if (r1.shouldExecute(r3, r13 & 1) == false) goto L176;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "453@17560L39,455@17678L5,457@17787L15,458@17836L38,459@17915L10");
        if ((r45 & 1) != 0) goto L119;
    L137:
        if (r5 == 0) goto L139;
        Modifier r14 = (Modifier) Modifier.Companion;
    L141:
        if ((r46 & 4) == 0) goto L143;
        DrawerState r15 = rememberDrawerState(DrawerValue.Closed, null, r1, 6, 2);
        r13 = r13 & (-897);
    L144:
        if (r8 == 0) goto L147;
        r9 = true;
    L147:
        if ((r46 & 16) == 0) goto L149;
        Shape r16 = DrawerDefaults.INSTANCE.getShape(r1, 6);
        r13 = r13 & (-57345);
    L150:
        if (r11 == 0) goto L152;
        float r17 = DrawerDefaults.INSTANCE.m2318getElevationD9Ej5fM();
    L154:
        if ((r46 & 64) == 0) goto L156;
        long r18 = DrawerDefaults.INSTANCE.getBackgroundColor(r1, 6);
        r13 = r13 & (-3670017);
    L158:
        if ((r46 & 128) == 0) goto L160;
        long r19 = ColorsKt.m2295contentColorForek8zF_U(r18, r1, (r13 >> 18) & 14);
        r13 = (-29360129) & r13;
    L162:
        if ((r46 & 256) == 0) goto L164;
        long r20 = DrawerDefaults.INSTANCE.getScrimColor(r1, 6);
        r13 = r13 & (-234881025);
    L165:
        Shape r22 = r16;
        float r27 = r17;
        long r23 = r18;
        long r25 = r19;
        DrawerState r110 = r15;
        boolean r111 = r9;
    L166:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L169;
        ComposerKt.traceEventStart(1979404999, r13, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
    L169:
        ComposerKt.sourceInformationMarkerStart(r1, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r1, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r21 = r1.rememberedValue();
        if (r21 != Composer.Companion.getEmpty()) goto L172;
        r21 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r1);
        r1.updateRememberedValue(r21);
    L172:
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(r14, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1549911011, true, new DrawerKt$ModalDrawer$1(r110, r111, (CoroutineScope) r21, r20, r22, r23, r25, r27, r43, r31), r1, 54), r1, 3072, 6);
        if (ComposerKt.isTraceInProgress() == false) goto L175;
        ComposerKt.traceEventEnd();
    L175:
        final Modifier r24 = r14;
        final DrawerState r26 = r110;
        final boolean r28 = r111;
        final long r112 = r20;
        final Shape r29 = r22;
        final long r30 = r23;
        final long r38 = r25;
        final float r40 = r27;
    L177:
        ScopeUpdateScope r42 = r1.endRestartGroup();
        if (r42 == null) goto L181;
        r42.updateScope(new DrawerKt$$ExternalSyntheticLambda0(r31, r24, r26, r28, r29, r40, r30, r38, r112, r43, r45, r46));
        return;
    L181:
        return;
    L164:
        r20 = r41;
        goto L165
    L160:
        r19 = r39;
        goto L162
    L156:
        r18 = r37;
        goto L158
    L152:
        r17 = r12;
        goto L154
    L149:
        r16 = r10;
        goto L150
    L143:
        r15 = r7;
        goto L144
    L139:
        r14 = r6;
        goto L141
    L119:
        if (r1.getDefaultsInvalid() == true) goto L137;
        r1.skipToGroupEnd();
        if ((r46 & 4) == 0) goto L125;
        r13 = r13 & (-897);
    L125:
        if ((r46 & 16) == 0) goto L128;
        r13 = r13 & (-57345);
    L128:
        if ((r46 & 64) == 0) goto L131;
        r13 = r13 & (-3670017);
    L131:
        if ((r46 & 128) == 0) goto L134;
        r13 = r13 & (-29360129);
    L134:
        if ((r46 & 256) == 0) goto L136;
        r13 = r13 & (-234881025);
    L136:
        r23 = r37;
        r25 = r39;
        r20 = r41;
        r14 = r6;
        r110 = r7;
        r111 = r9;
        r22 = r10;
        r27 = r12;
        goto L166
    L176:
        r1.skipToGroupEnd();
        r24 = r6;
        r26 = r7;
        r28 = r9;
        r29 = r10;
        r40 = r12;
        r30 = r37;
        r38 = r39;
        r112 = r41;
        goto L177
    L113:
        r3 = false;
        goto L115
    L103:
        if ((r45 & 805306368) != 0) goto L111;
        if (r1.changedInstance(r43) == false) goto L107;
        int r47 = 536870912;
    L108:
        r13 = r13 | r47;
        goto L111
    L107:
        r47 = 268435456;
        goto L108
    L71:
        if ((r46 & 64) != 0) goto L75;
        int r113 = r4;
        if (r1.changed(r37) == false) goto L76;
        int r114 = 1048576;
    L77:
        r13 = r113 | r114;
    L76:
        r114 = 524288;
        goto L77
    L75:
        r113 = r4;
        goto L76
    L61:
        if ((196608 & r45) != 0) goto L67;
        r12 = r36;
        if (r1.changed(r12) == false) goto L65;
        int r115 = 131072;
    L66:
        r4 = r4 | r115;
        goto L69
    L65:
        r115 = 65536;
        goto L66
    L49:
        if ((r46 & 16) != 0) goto L53;
        r10 = r35;
        if (r1.changed(r10) == false) goto L54;
        int r116 = 16384;
    L55:
        r4 = r4 | r116;
    L54:
        r116 = 8192;
        goto L55
    L53:
        r10 = r35;
        goto L54
    L39:
        if ((r45 & 3072) != 0) goto L45;
        r9 = r34;
        if (r1.changed(r9) == false) goto L43;
        int r117 = 2048;
    L44:
        r4 = r4 | r117;
        goto L47
    L43:
        r117 = 1024;
        goto L44
    L27:
        if ((r46 & 4) != 0) goto L31;
        r7 = r33;
        if (r1.changed(r7) == false) goto L32;
        int r48 = 256;
    L33:
        r4 = r4 | r48;
    L32:
        r48 = 128;
        goto L33
    L31:
        r7 = r33;
        goto L32
    L17:
        if ((r45 & 48) != 0) goto L23;
        r6 = r32;
        if (r1.changed(r6) == false) goto L21;
        int r49 = 32;
    L22:
        r4 = r4 | r49;
        goto L25
    L21:
        r49 = 16;
        goto L22
    L6:
        if ((r45 & 6) == 0) goto L8;
        r4 = r45;
        goto L13
    L8:
        if (r1.changedInstance(r31) == false) goto L10;
        int r50 = 4;
    L11:
        r4 = r50 | r45;
        goto L13
    L10:
        r50 = 2;
        goto L11
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX INFO: renamed from: BottomDrawer-Gs3lGvM, reason: not valid java name */
    public static final void m2324BottomDrawerGs3lGvM(final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r31, Modifier r32, BottomDrawerState r33, boolean r34, Shape r35, float r36, long r37, long r39, long r41, final Function2<? super Composer, ? super Integer, Unit> r43, Composer r44, final int r45, final int r46) {
        Composer r4 = r44.startRestartGroup(-1403479060);
        ComposerKt.sourceInformation(r4, "C(BottomDrawer)N(drawerContent,modifier,drawerState,gesturesEnabled,drawerShape,drawerElevation:c#ui.unit.Dp,drawerBackgroundColor:c#ui.graphics.Color,drawerContentColor:c#ui.graphics.Color,scrimColor:c#ui.graphics.Color,content)589@23753L24,590@23825L4662,590@23782L4705:Drawer.kt#jmzs0o");
        if ((r46 & 1) == 0) goto L5;
        int r1 = r45 | 6;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r7 = r31;
    L13:
        int r2 = r46 & 2;
        if (r2 == 0) goto L17;
        r1 = r1 | 48;
    L25:
        if ((r45 & 384) == 0) goto L27;
        BottomDrawerState r5 = r33;
    L35:
        int r8 = r46 & 8;
        if (r8 == 0) goto L38;
        r1 = r1 | 3072;
        boolean r9 = r34;
    L46:
        if ((r45 & 24576) != 0) goto L54;
        Shape r10 = r35;
        if ((r46 & 16) == 0) goto L50;
    L52:
        int r6 = 8192;
    L53:
        r1 = r1 | r6;
    L55:
        int r11 = r46 & 32;
        if (r11 == 0) goto L58;
        r1 = r1 | 196608;
        float r12 = r36;
    L66:
        if ((1572864 & r45) != 0) goto L74;
        int r47 = r1;
        if ((r46 & 64) == 0) goto L70;
    L72:
        int r13 = 524288;
    L73:
        int r14 = r47 | r13;
    L76:
        if ((r45 & 12582912) == 0) goto L78;
        int r15 = r2;
    L87:
        if ((r45 & 100663296) != 0) goto L98;
        if ((r46 & 256) != 0) goto L94;
        if (r4.changed(r41) == false) goto L94;
        int r16 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L95:
        r14 = r14 | r16;
    L94:
        r16 = 33554432;
    L98:
        if ((r46 & 512) == 0) goto L101;
        r14 = r14 | 805306368;
    L108:
        int r3 = r14;
        if ((306783379 & r3) == 306783378) goto L111;
        boolean r0 = true;
    L113:
        if (r4.shouldExecute(r0, r3 & 1) == false) goto L174;
        r4.startDefaults();
        ComposerKt.sourceInformation(r4, "580@23335L33,582@23447L5,584@23556L15,585@23605L38,586@23684L10");
        if ((r45 & 1) != 0) goto L117;
    L136:
        if (r15 == 0) goto L138;
        r32 = (Modifier) Modifier.Companion;
    L140:
        if ((r46 & 4) == 0) goto L142;
        boolean r17 = true;
        BottomDrawerState r18 = rememberBottomDrawerState(BottomDrawerValue.Closed, null, null, r4, 6, 6);
        int r19 = r3 & (-897);
    L143:
        if (r8 == 0) goto L146;
        r9 = r17 ? 1 : 0;
    L146:
        if ((r46 & 16) == 0) goto L148;
        Shape r20 = DrawerDefaults.INSTANCE.getShape(r4, 6);
        r19 = r19 & (-57345);
    L149:
        if (r11 == 0) goto L151;
        float r21 = DrawerDefaults.INSTANCE.m2318getElevationD9Ej5fM();
    L153:
        if ((r46 & 64) == 0) goto L155;
        long r110 = DrawerDefaults.INSTANCE.getBackgroundColor(r4, 6);
        r19 = r19 & (-3670017);
    L157:
        if ((r46 & 128) == 0) goto L159;
        long r111 = ColorsKt.m2295contentColorForek8zF_U(r110, r4, (r19 >> 18) & 14);
        r19 = r19 & (-29360129);
    L161:
        if ((r46 & 256) == 0) goto L163;
        r19 = r19 & (-234881025);
        Shape r23 = r20;
        float r28 = r21;
        long r24 = r110;
        long r26 = r111;
        long r22 = DrawerDefaults.INSTANCE.getScrimColor(r4, 6);
        BottomDrawerState r112 = r18;
        boolean r113 = r9;
        ?? r25 = r17;
    L135:
        Modifier r27 = r32;
        r4.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L167;
        ComposerKt.traceEventStart(-1403479060, r19, -1, "androidx.compose.material.BottomDrawer (Drawer.kt:588)");
    L167:
        ComposerKt.sourceInformationMarkerStart(r4, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r4, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r29 = r4.rememberedValue();
        if (r29 != Composer.Companion.getEmpty()) goto L170;
        r29 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r4);
        r4.updateRememberedValue(r29);
    L170:
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(r27, 0.0f, r25, null), null, false, ComposableLambdaKt.rememberComposableLambda(468886998, r25, new DrawerKt$BottomDrawer$1(r113, r112, r43, r22, (CoroutineScope) r29, r23, r24, r26, r28, r7), r4, 54), r4, 3072, 6);
        if (ComposerKt.isTraceInProgress() == false) goto L173;
        ComposerKt.traceEventEnd();
    L173:
        final Modifier r30 = r27;
        final boolean r38 = r113;
        final BottomDrawerState r40 = r112;
        final long r114 = r22;
        final Shape r42 = r23;
        final long r48 = r24;
        final long r49 = r26;
        final float r50 = r28;
    L175:
        ScopeUpdateScope r51 = r4.endRestartGroup();
        if (r51 == null) goto L179;
        r51.updateScope(new DrawerKt$$ExternalSyntheticLambda7(r31, r30, r40, r38, r42, r50, r48, r49, r114, r43, r45, r46));
        return;
    L179:
        return;
    L163:
        r22 = r41;
        r112 = r18;
        r23 = r20;
        r28 = r21;
        r113 = r9;
        r24 = r110;
        r26 = r111;
        r25 = r17;
        goto L135
    L159:
        r111 = r39;
        goto L161
    L155:
        r110 = r37;
        goto L157
    L151:
        r21 = r12;
        goto L153
    L148:
        r20 = r10;
        goto L149
    L142:
        r17 = true;
        r18 = r5;
        r19 = r3;
        goto L143
    L138:
        r32 = r32;
        goto L140
    L117:
        if (r4.getDefaultsInvalid() == true) goto L136;
        r4.skipToGroupEnd();
        if ((r46 & 4) == 0) goto L123;
        r3 = r3 & (-897);
    L123:
        if ((r46 & 16) == 0) goto L126;
        r3 = r3 & (-57345);
    L126:
        if ((r46 & 64) == 0) goto L129;
        r3 = r3 & (-3670017);
    L129:
        if ((r46 & 128) == 0) goto L132;
        r3 = r3 & (-29360129);
    L132:
        if ((r46 & 256) == 0) goto L134;
        r3 = r3 & (-234881025);
    L134:
        r24 = r37;
        r26 = r39;
        r22 = r41;
        r25 = 1;
        r112 = r5;
        r113 = r9 ? 1 : 0;
        r23 = r10;
        r28 = r12;
        r19 = r3;
        goto L135
    L174:
        r4.skipToGroupEnd();
        r30 = r32;
        r48 = r37;
        r40 = r5;
        r38 = r9 ? 1 : 0;
        r42 = r10;
        r50 = r12;
        r49 = r39;
        r114 = r41;
        goto L175
    L111:
        r0 = false;
        goto L113
    L101:
        if ((r45 & 805306368) != 0) goto L108;
        if (r4.changedInstance(r43) == false) goto L105;
        int r52 = 536870912;
    L106:
        r14 = r14 | r52;
        goto L108
    L105:
        r52 = 268435456;
        goto L106
    L78:
        if ((r46 & 128) != 0) goto L82;
        r15 = r2;
        if (r4.changed(r39) == false) goto L83;
        int r115 = 8388608;
    L84:
        r14 = r14 | r115;
    L83:
        r115 = 4194304;
        goto L84
    L82:
        r15 = r2;
        goto L83
    L70:
        if (r4.changed(r37) == false) goto L72;
        r13 = 1048576;
        goto L73
    L74:
        r14 = r1;
        goto L76
    L58:
        r12 = r36;
        if ((196608 & r45) != 0) goto L66;
        if (r4.changed(r12) == false) goto L63;
        int r53 = 131072;
    L64:
        r1 = r1 | r53;
        goto L66
    L63:
        r53 = 65536;
        goto L64
    L50:
        if (r4.changed(r10) == false) goto L52;
        r6 = 16384;
        goto L53
    L54:
        r10 = r35;
        goto L55
    L38:
        r9 = r34;
        if ((r45 & 3072) != 0) goto L46;
        if (r4.changed(r9) == false) goto L43;
        int r54 = 2048;
    L44:
        r1 = r1 | r54;
        goto L46
    L43:
        r54 = 1024;
        goto L44
    L27:
        if ((r46 & 4) != 0) goto L31;
        r5 = r33;
        if (r4.changedInstance(r5) == false) goto L32;
        int r55 = 256;
    L33:
        r1 = r1 | r55;
    L32:
        r55 = 128;
        goto L33
    L31:
        r5 = r33;
        goto L32
    L17:
        if ((r45 & 48) != 0) goto L25;
        if (r4.changed(r32) == false) goto L21;
        int r56 = 32;
    L22:
        r1 = r1 | r56;
        goto L25
    L21:
        r56 = 16;
        goto L22
    L5:
        r7 = r31;
        if ((r45 & 6) == 0) goto L8;
        r1 = r45;
        goto L13
    L8:
        if (r4.changedInstance(r7) == false) goto L10;
        int r57 = 4;
    L11:
        r1 = r57 | r45;
        goto L13
    L10:
        r57 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: BottomDrawerScrim-3J-VO9M, reason: not valid java name */
    private static final void m2325BottomDrawerScrim3JVO9M(final long r22, final Function0<Unit> r24, final boolean r25, Composer r26, final int r27) {
        Composer r11 = r26.startRestartGroup(-513067266);
        ComposerKt.sourceInformation(r11, "C(BottomDrawerScrim)N(color:c#ui.graphics.Color,onDismiss,visible):Drawer.kt#jmzs0o");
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
        r10.updateScope(new DrawerKt$$ExternalSyntheticLambda13(r22, r24, r25, r27));
        return;
    L80:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L34;
        ComposerKt.traceEventStart(-513067266, r6, -1, "androidx.compose.material.BottomDrawerScrim (Drawer.kt:725)");
    L34:
        if (r22 == 16) goto L71;
        r11.startReplaceGroup(1001834356);
        ComposerKt.sourceInformation(r11, "728@29733L87,729@29847L30,744@30414L62,744@30361L115");
        if (r25 == false) goto L38;
        float r12 = 1.0f;
    L39:
        int r16 = r6;
        final State<Float> r13 = AnimateAsStateKt.animateFloatAsState(r12, new TweenSpec(0, 0, null, 7, null), 0.0f, null, null, r11, 48, 28);
        final String r14 = Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2504getCloseDrawerUdPEhr4(), r11, 6);
        if (r25 == false) goto L60;
        r11.startReplaceGroup(1002054704);
        ComposerKt.sourceInformation(r11, "732@29984L37,733@30078L213");
        Modifier r15 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r11, 863609635, "CC(remember):Drawer.kt#9igjgp");
        int r17 = r16 & 112;
        if (r17 != 32) goto L44;
        boolean r18 = true;
    L45:
        DrawerKt$BottomDrawerScrim$dismissModifier$1$1 r19 = r11.rememberedValue();
        if (r18 == false) goto L48;
    L49:
        r19 = new DrawerKt$BottomDrawerScrim$dismissModifier$1$1(r24);
        r11.updateRememberedValue(r19);
    L50:
        ComposerKt.sourceInformationMarkerEnd(r11);
        Modifier r20 = SuspendingPointerInputFilterKt.pointerInput(r15, r24, (PointerInputEventHandler) r19);
        ComposerKt.sourceInformationMarkerStart(r11, 863612819, "CC(remember):Drawer.kt#9igjgp");
        boolean r110 = r11.changed(r14);
        if (r17 != 32) goto L53;
        boolean r111 = true;
    L54:
        boolean r112 = r111 | r110;
        Object r113 = r11.rememberedValue();
        if (r112 == false) goto L57;
    L58:
        r113 = new DrawerKt$$ExternalSyntheticLambda11(r14, r24);
        r11.updateRememberedValue(r113);
    L59:
        ComposerKt.sourceInformationMarkerEnd(r11);
        Modifier r21 = SemanticsModifierKt.semantics(r20, true, (Function1) r113);
        r11.endReplaceGroup();
    L61:
        Modifier r0 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null).then(r21);
        ComposerKt.sourceInformationMarkerStart(r11, 863623420, "CC(remember):Drawer.kt#9igjgp");
        if ((r16 & 14) != 4) goto L64;
        boolean r23 = true;
    L65:
        boolean r28 = r11.changed(r13) | r23;
        Object r29 = r11.rememberedValue();
        if (r28 == false) goto L68;
    L69:
        r29 = new DrawerKt$$ExternalSyntheticLambda12(r22, r13);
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
        r11.startReplaceGroup(1002419388);
        r11.endReplaceGroup();
        r21 = Modifier.Companion;
        goto L61
    L38:
        r12 = 0.0f;
        goto L39
    L71:
        r11.startReplaceGroup(1002587780);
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

    private static final Unit BottomDrawerScrim_3J_VO9M$lambda$14$lambda$13(String r1, final Function0 r2, SemanticsPropertyReceiver r3) {
        SemanticsPropertiesKt.setContentDescription(r3, r1);
        SemanticsPropertiesKt.onClick$default(r3, null, new DrawerKt$$ExternalSyntheticLambda3(r2), 1, null);
        return Unit.INSTANCE;
    }

    private static final boolean BottomDrawerScrim_3J_VO9M$lambda$14$lambda$13$lambda$12(Function0 r0) {
        r0.invoke();
        return true;
    }

    private static final Unit BottomDrawerScrim_3J_VO9M$lambda$16$lambda$15(long r13, State r15, DrawScope r16) {
        DrawScope.drawRect-n-J9OG0$default(r16, r13, 0, 0, BottomDrawerScrim_3J_VO9M$lambda$10(r15), null, null, 0, 118, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Scrim-Bx497Mc, reason: not valid java name */
    private static final void m2327ScrimBx497Mc(final boolean r17, final Function0<Unit> r18, final Function0<Float> r19, final long r20, Composer r22, final int r23) {
        Composer r7 = r22.startRestartGroup(1983403750);
        ComposerKt.sourceInformation(r7, "C(Scrim)N(open,onClose,fraction,color:c#ui.graphics.Color)752@30613L30,767@31111L39,767@31060L90:Drawer.kt#jmzs0o");
        if ((r23 & 6) == 0) goto L5;
        int r8 = r23;
    L11:
        if ((r23 & 48) != 0) goto L18;
        if (r7.changedInstance(r18) == false) goto L15;
        int r9 = 32;
    L16:
        r8 = r8 | r9;
        goto L18
    L15:
        r9 = 16;
    L18:
        if ((r23 & 384) != 0) goto L25;
        if (r7.changedInstance(r19) == false) goto L22;
        int r10 = 256;
    L23:
        r8 = r8 | r10;
        goto L25
    L22:
        r10 = 128;
    L25:
        if ((r23 & 3072) == 0) goto L27;
    L31:
        boolean r15 = true;
        if ((r8 & 1171) == 1170) goto L34;
        boolean r11 = true;
    L36:
        if (r7.shouldExecute(r11, r8 & 1) == true) goto L38;
        r7.skipToGroupEnd();
    L79:
        ScopeUpdateScope r12 = r7.endRestartGroup();
        if (r12 == null) goto L83;
        r12.updateScope(new DrawerKt$$ExternalSyntheticLambda10(r17, r18, r19, r20, r23));
        return;
    L83:
        return;
    L38:
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventStart(1983403750, r8, -1, "androidx.compose.material.Scrim (Drawer.kt:751)");
    L40:
        final String r0 = Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2504getCloseDrawerUdPEhr4(), r7, 6);
        if (r17 == false) goto L61;
        r7.startReplaceGroup(1716233810);
        ComposerKt.sourceInformation(r7, "755@30731L35,756@30819L187");
        Modifier r13 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r7, -914467799, "CC(remember):Drawer.kt#9igjgp");
        int r14 = r8 & 112;
        if (r14 != 32) goto L45;
        boolean r16 = true;
    L46:
        DrawerKt$Scrim$dismissDrawer$1$1 r110 = r7.rememberedValue();
        if (r16 == false) goto L49;
    L50:
        r110 = new DrawerKt$Scrim$dismissDrawer$1$1(r18);
        r7.updateRememberedValue(r110);
    L51:
        ComposerKt.sourceInformationMarkerEnd(r7);
        Modifier r111 = SuspendingPointerInputFilterKt.pointerInput(r13, r18, (PointerInputEventHandler) r110);
        ComposerKt.sourceInformationMarkerStart(r7, -914464831, "CC(remember):Drawer.kt#9igjgp");
        boolean r112 = r7.changed(r0);
        if (r14 != 32) goto L54;
        boolean r113 = true;
    L55:
        boolean r114 = r113 | r112;
        Object r115 = r7.rememberedValue();
        if (r114 == false) goto L58;
    L59:
        r115 = new DrawerKt$$ExternalSyntheticLambda8(r0, r18);
        r7.updateRememberedValue(r115);
    L60:
        ComposerKt.sourceInformationMarkerEnd(r7);
        Modifier r1 = SemanticsModifierKt.semantics(r111, true, (Function1) r115);
        r7.endReplaceGroup();
    L62:
        Modifier r2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null).then(r1);
        ComposerKt.sourceInformationMarkerStart(r7, -914455635, "CC(remember):Drawer.kt#9igjgp");
        if ((r8 & 7168) != 2048) goto L65;
        boolean r21 = true;
    L67:
        if ((r8 & 896) == 256) goto L70;
        r15 = false;
    L70:
        boolean r24 = r21 | r15;
        Object r25 = r7.rememberedValue();
        if (r24 == false) goto L73;
    L74:
        r25 = new DrawerKt$$ExternalSyntheticLambda9(r20, r19);
        r7.updateRememberedValue(r25);
    L75:
        ComposerKt.sourceInformationMarkerEnd(r7);
        CanvasKt.Canvas(r2, (Function1) r25, r7, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L79;
        ComposerKt.traceEventEnd();
        goto L79
    L73:
        if (r25 != Composer.Companion.getEmpty()) goto L75;
    L65:
        r21 = false;
        goto L67
    L58:
        if (r115 != Composer.Companion.getEmpty()) goto L60;
    L54:
        r113 = false;
        goto L55
    L49:
        if (r110 != Composer.Companion.getEmpty()) goto L51;
    L45:
        r16 = false;
        goto L46
    L61:
        r7.startReplaceGroup(1716557884);
        r7.endReplaceGroup();
        r1 = Modifier.Companion;
        goto L62
    L34:
        r11 = false;
        goto L36
    L27:
        if (r7.changed(r20) == false) goto L29;
        int r26 = 2048;
    L30:
        r8 = r8 | r26;
        goto L31
    L29:
        r26 = 1024;
        goto L30
    L5:
        if (r7.changed(r17) == false) goto L7;
        int r27 = 4;
    L8:
        r8 = r27 | r23;
        goto L11
    L7:
        r27 = 2;
        goto L8
    }

    private static final Unit Scrim_Bx497Mc$lambda$21$lambda$20(String r1, final Function0 r2, SemanticsPropertyReceiver r3) {
        SemanticsPropertiesKt.setContentDescription(r3, r1);
        SemanticsPropertiesKt.onClick$default(r3, null, new DrawerKt$$ExternalSyntheticLambda4(r2), 1, null);
        return Unit.INSTANCE;
    }

    private static final boolean Scrim_Bx497Mc$lambda$21$lambda$20$lambda$19(Function0 r0) {
        r0.invoke();
        return true;
    }

    private static final Unit Scrim_Bx497Mc$lambda$23$lambda$22(long r14, Function0 r16, DrawScope r17) {
        DrawScope.drawRect-n-J9OG0$default(r17, r14, 0, 0, ((Number) r16.invoke()).floatValue(), null, null, 0, 118, null);
        return Unit.INSTANCE;
    }

    private static final NestedScrollConnection ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(AnchoredDraggableState<?> r1) {
        return new AnonymousClass1(r1);
    }

    private static final float BottomDrawerScrim_3J_VO9M$lambda$10(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    static {
        float r0 = 56;
        EndDrawerPadding = Dp.constructor-impl(r0);
        DrawerPositionalThreshold = Dp.constructor-impl(r0);
        DrawerVelocityThreshold = Dp.constructor-impl(400);
        AnimationSpec = new TweenSpec(256, 0, null, 6, null);
    }
}
