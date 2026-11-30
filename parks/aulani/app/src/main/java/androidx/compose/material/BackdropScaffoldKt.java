package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.Velocity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: BackdropScaffold.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aH\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007\u001aE\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u0010\u001aï\u0001\u0010\u0011\u001a\u00020\u00122\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u00152\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u00152\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00012\u0019\b\u0002\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\n¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020\u001e2\b\b\u0002\u0010(\u001a\u00020#2\b\b\u0002\u0010)\u001a\u00020#2\b\b\u0002\u0010*\u001a\u00020#H\u0007¢\u0006\u0004\b+\u0010,\u001a-\u0010-\u001a\u00020\u00122\u0006\u0010.\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u00100\u001a\u00020\u000bH\u0003¢\u0006\u0004\b1\u00102\u001a;\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00032\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u00152\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u0015H\u0003¢\u0006\u0002\u00106\u001a[\u00107\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0011\u00108\u001a\r\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0002\b\u00152\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020:0\n2\u001d\u0010;\u001a\u0019\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120<¢\u0006\u0002\b\u0015H\u0003¢\u0006\u0002\u0010=\u001a\u001c\u0010B\u001a\u00020C2\n\u0010D\u001a\u0006\u0012\u0002\b\u00030E2\u0006\u0010F\u001a\u00020GH\u0000\"\u0010\u0010>\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010?\"\u0010\u0010@\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010?\"\u0010\u0010A\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010?¨\u0006H²\u0006\n\u0010I\u001a\u00020\bX\u008a\u0084\u0002²\u0006\n\u0010J\u001a\u00020\bX\u008a\u0084\u0002"}, d2 = {"BackdropScaffoldState", "Landroidx/compose/material/BackdropScaffoldState;", "initialValue", "Landroidx/compose/material/BackdropValue;", "density", "Landroidx/compose/ui/unit/Density;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "confirmValueChange", "Lkotlin/Function1;", "", "snackbarHostState", "Landroidx/compose/material/SnackbarHostState;", "rememberBackdropScaffoldState", "confirmStateChange", "(Landroidx/compose/material/BackdropValue;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BackdropScaffoldState;", "BackdropScaffold", "", "appBar", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "backLayerContent", "frontLayerContent", "modifier", "Landroidx/compose/ui/Modifier;", "scaffoldState", "snackbarHost", "gesturesEnabled", "peekHeight", "Landroidx/compose/ui/unit/Dp;", "headerHeight", "persistentAppBar", "stickyFrontLayer", "backLayerBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "backLayerContentColor", "frontLayerShape", "Landroidx/compose/ui/graphics/Shape;", "frontLayerElevation", "frontLayerBackgroundColor", "frontLayerContentColor", "frontLayerScrimColor", "BackdropScaffold-0hNv9B8", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/material/BackdropScaffoldState;Lkotlin/jvm/functions/Function3;ZFFZZJJLandroidx/compose/ui/graphics/Shape;FJJJLandroidx/compose/runtime/Composer;III)V", "Scrim", "color", "onDismiss", "visible", "Scrim-3J-VO9M", "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "BackLayerTransition", "target", "content", "(Landroidx/compose/material/BackdropValue;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "BackdropStack", "backLayer", "calculateBackLayerConstraints", "Landroidx/compose/ui/unit/Constraints;", "frontLayer", "Lkotlin/Function2;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "AnimationSlideOffset", "F", "VelocityThreshold", "PositionalThreshold", "ConsumeSwipeNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "state", "Landroidx/compose/material/AnchoredDraggableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "material", "alpha", "animationProgress"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BackdropScaffoldKt {
    private static final float AnimationSlideOffset = 0.0f;
    private static final float PositionalThreshold = 0.0f;
    private static final float VelocityThreshold = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.material.BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackdropScaffold.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u00020\u0003*\u00020\u0015H\u0002¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0015*\u00020\u000eH\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u0017\u001a\u00020\u0015*\u00020\u0003H\u0003¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"androidx/compose/material/BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "onPreScroll", "Landroidx/compose/ui/geometry/Offset;", "available", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPreScroll-OzD1aCk", "(JI)J", "onPostScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toOffset", "", "(F)J", "toFloat", "velocityToFloat", "(J)F", "offsetToFloat", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 implements NestedScrollConnection {
        final /* synthetic */ Orientation $orientation;
        final /* synthetic */ AnchoredDraggableState<?> $state;

        AnonymousClass1(AnchoredDraggableState<?> r1, Orientation r2) {
            this.$state = r1;
            this.$orientation = r2;
        }

        /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
        public long m2201onPreScrollOzD1aCk(long r1, int r3) {
            float r2 = offsetToFloat(r1);
            if (r2 >= 0.0f) goto L9;
            if (NestedScrollSource.equals-impl0(r3, NestedScrollSource.Companion.getUserInput-WNlRxjI()) == false) goto L9;
            return toOffset(this.$state.dispatchRawDelta(r2));
        L9:
            return Offset.Companion.getZero-F1C5BW0();
        }

        /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
        public long m2199onPostScrollDzOQY0M(long r1, long r3, int r5) {
            if (NestedScrollSource.equals-impl0(r5, NestedScrollSource.Companion.getUserInput-WNlRxjI()) == false) goto L7;
            return toOffset(this.$state.dispatchRawDelta(offsetToFloat(r3)));
        L7:
            return Offset.Companion.getZero-F1C5BW0();
        }

        /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        public Object m2200onPreFlingQWom1Mo(long r6, Continuation<? super Velocity> r8) {
            if ((r8 instanceof BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1$onPreFling$1) == false) goto L7;
            BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1$onPreFling$1 r0 = (BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1$onPreFling$1) r8;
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
            r0 = new BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1$onPreFling$1(this, r8);
            goto L8
        }

        /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
        public Object m2198onPostFlingRZ2iAVY(long r3, long r5, Continuation<? super Velocity> r7) {
            if ((r7 instanceof BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1$onPostFling$1) == false) goto L7;
            BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1$onPostFling$1 r4 = (BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1$onPostFling$1) r7;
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
            r4 = new BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1$onPostFling$1(this, r7);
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

    /* JADX INFO: renamed from: $r8$lambda$0-aNZTMMlJLvWBIUIiqWXOWKNOg, reason: not valid java name */
    public static /* synthetic */ Unit m2187$r8$lambda$0aNZTMMlJLvWBIUIiqWXOWKNOg(BackdropValue r0, Function2 r1, Function2 r2, int r3, Composer r4, int r5) {
        return BackLayerTransition$lambda$34(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ Unit $r8$lambda$0HupMh_MKR7_LFlNQoBhetBwlWs(long r0, Function0 r2, boolean r3, int r4, Composer r5, int r6) {
        return Scrim_3J_VO9M$lambda$18(r0, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ BackdropScaffoldState $r8$lambda$4MpI6rkxeXiD3IJbM5XffpErlSU(BackdropValue r0, Density r1, AnimationSpec r2, Function1 r3, SnackbarHostState r4) {
        return rememberBackdropScaffoldState$lambda$6$lambda$5(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: $r8$lambda$56zQ3abWK-Uu_3vGgUE8M3wjB7A, reason: not valid java name */
    public static /* synthetic */ MeasureResult m2188$r8$lambda$56zQ3abWKUu_3vGgUE8M3wjB7A(State r0, MeasureScope r1, Measurable r2, Constraints r3) {
        return BackLayerTransition$lambda$33$lambda$23$lambda$22(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$5lw9_GAzAorvnuWdGf8qjtWkAOI(Placeable r0, float r1, Placeable.PlacementScope r2) {
        return BackLayerTransition$lambda$33$lambda$23$lambda$22$lambda$21(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$CBXCrw6o_4Q1MExF6Mw4o_-Fnno, reason: not valid java name */
    public static /* synthetic */ Unit m2189$r8$lambda$CBXCrw6o_4Q1MExF6Mw4o_Fnno(float r0, State r1, GraphicsLayerScope r2) {
        return BackLayerTransition$lambda$33$lambda$31$lambda$30(r0, r1, r2);
    }

    public static /* synthetic */ boolean $r8$lambda$Gb3wR7dgVynKdKBPhYJCUXHatEA(BackdropValue r0) {
        return BackdropScaffoldState$lambda$0(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$LmgFTErmJ32YQPMa_ZJ3L8UrYus(Function2 r0, Function2 r1, Function2 r2, Modifier r3, BackdropScaffoldState r4, Function3 r5, boolean r6, float r7, float r8, boolean r9, boolean r10, long r11, long r13, Shape r15, float r16, long r17, long r19, long r21, int r23, int r24, int r25, Composer r26, int r27) {
        return BackdropScaffold_0hNv9B8$lambda$13(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r15, r16, r17, r19, r21, r23, r24, r25, r26, r27);
    }

    public static /* synthetic */ MeasureResult $r8$lambda$LyaQPP7doATczD31o4EMUGcg0RE(Function2 r0, Function1 r1, Function4 r2, SubcomposeMeasureScope r3, Constraints r4) {
        return BackdropStack$lambda$40$lambda$39(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$QbA5iVG82Jkhd1COczuvRKcK5Tw(Placeable r0, List r1, Placeable.PlacementScope r2) {
        return BackdropStack$lambda$40$lambda$39$lambda$38(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$UBuc9jXheu-Druc-mtyKwVp4jTM, reason: not valid java name */
    public static /* synthetic */ MeasureResult m2190$r8$lambda$UBuc9jXheuDrucmtyKwVp4jTM(State r0, MeasureScope r1, Measurable r2, Constraints r3) {
        return BackLayerTransition$lambda$33$lambda$29$lambda$28(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$dMd3tAVtj4tqCt3-kmzq1qgcw-w, reason: not valid java name */
    public static /* synthetic */ Unit m2191$r8$lambda$dMd3tAVtj4tqCt3kmzq1qgcww(Placeable r0, float r1, Placeable.PlacementScope r2) {
        return BackLayerTransition$lambda$33$lambda$29$lambda$28$lambda$27(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$fvONUs0WXh5ImZFU_EaJRRsB1GA(BackdropScaffoldState r0, Density r1) {
        return BackdropScaffold_0hNv9B8$lambda$8$lambda$7(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$mYALIh3R3-BaqHc7Y0TFTiNP6QU, reason: not valid java name */
    public static /* synthetic */ Unit m2192$r8$lambda$mYALIh3R3BaqHc7Y0TFTiNP6QU(Modifier r0, Function2 r1, Function1 r2, Function4 r3, int r4, Composer r5, int r6) {
        return BackdropStack$lambda$41(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Constraints $r8$lambda$s5OHXYUzkSyVgyJl8pDPfcECJ7E(float r0, Constraints r1) {
        return BackdropScaffold_0hNv9B8$lambda$12$lambda$11(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$s74OrHD8AREnheDU4WTPqC6d4F8(float r0, State r1, GraphicsLayerScope r2) {
        return BackLayerTransition$lambda$33$lambda$25$lambda$24(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$uBeTKXU81tkZ6OGUrtXQka94Po8(long r0, State r2, DrawScope r3) {
        return Scrim_3J_VO9M$lambda$17$lambda$16(r0, r2, r3);
    }

    public static /* synthetic */ boolean $r8$lambda$w8m0py7wru1kBfo0VDfeolYxvF0(BackdropValue r0) {
        return rememberBackdropScaffoldState$lambda$3$lambda$2(r0);
    }

    private static final Unit BackLayerTransition$lambda$34(BackdropValue r0, Function2 r1, Function2 r2, int r3, Composer r4, int r5) {
        BackLayerTransition(r0, r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    private static final boolean BackdropScaffoldState$lambda$0(BackdropValue r0) {
        return true;
    }

    private static final Unit BackdropScaffold_0hNv9B8$lambda$13(Function2 r28, Function2 r29, Function2 r30, Modifier r31, BackdropScaffoldState r32, Function3 r33, boolean r34, float r35, float r36, boolean r37, boolean r38, long r39, long r41, Shape r43, float r44, long r45, long r47, long r49, int r51, int r52, int r53, Composer r54, int r55) {
        m2193BackdropScaffold0hNv9B8(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r41, r43, r44, r45, r47, r49, r54, RecomposeScopeImplKt.updateChangedFlags(r51 | 1), RecomposeScopeImplKt.updateChangedFlags(r52), r53);
        return Unit.INSTANCE;
    }

    private static final Unit BackdropStack$lambda$41(Modifier r6, Function2 r7, Function1 r8, Function4 r9, int r10, Composer r11, int r12) {
        BackdropStack(r6, r7, r8, r9, r11, RecomposeScopeImplKt.updateChangedFlags(r10 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Scrim_3J_VO9M$lambda$18(long r6, Function0 r8, boolean r9, int r10, Composer r11, int r12) {
        m2194Scrim3JVO9M(r6, r8, r9, r11, RecomposeScopeImplKt.updateChangedFlags(r10 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$BackLayerTransition(BackdropValue r0, Function2 r1, Function2 r2, Composer r3, int r4) {
        BackLayerTransition(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ void access$BackdropStack(Modifier r0, Function2 r1, Function1 r2, Function4 r3, Composer r4, int r5) {
        BackdropStack(r0, r1, r2, r3, r4, r5);
    }

    /* JADX INFO: renamed from: access$Scrim-3J-VO9M, reason: not valid java name */
    public static final /* synthetic */ void m2195access$Scrim3JVO9M(long r0, Function0 r2, boolean r3, Composer r4, int r5) {
        m2194Scrim3JVO9M(r0, r2, r3, r4, r5);
    }

    public static final /* synthetic */ float access$getPositionalThreshold$p() {
        return PositionalThreshold;
    }

    public static final /* synthetic */ float access$getVelocityThreshold$p() {
        return VelocityThreshold;
    }

    private static final boolean rememberBackdropScaffoldState$lambda$3$lambda$2(BackdropValue r0) {
        return true;
    }

    public static /* synthetic */ BackdropScaffoldState BackdropScaffoldState$default(BackdropValue r0, Density r1, AnimationSpec r2, Function1 r3, SnackbarHostState r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r2 = BackdropScaffoldDefaults.INSTANCE.getAnimationSpec();
    L6:
        if ((r5 & 8) == 0) goto L9;
        r3 = new BackdropScaffoldKt$$ExternalSyntheticLambda5();
    L9:
        if ((r5 & 16) == 0) goto L12;
        r4 = new SnackbarHostState();
    L12:
        return BackdropScaffoldState(r0, r1, r2, r3, r4);
    }

    public static final BackdropScaffoldState BackdropScaffoldState(BackdropValue r1, Density r2, AnimationSpec<Float> r3, Function1<? super BackdropValue, Boolean> r4, SnackbarHostState r5) {
        BackdropScaffoldState r0 = new BackdropScaffoldState(r1, r3, r4, r5);
        r0.setDensity$material(r2);
        return r0;
    }

    public static final BackdropScaffoldState rememberBackdropScaffoldState(final BackdropValue r8, AnimationSpec<Float> r9, Function1<? super BackdropValue, Boolean> r10, SnackbarHostState r11, Composer r12, int r13, int r14) {
        ComposerKt.sourceInformationMarkerStart(r12, -862178912, "C(rememberBackdropScaffoldState)N(initialValue,animationSpec,confirmStateChange,snackbarHostState)255@10390L8,256@10443L32,258@10535L7,270@10922L267,259@10554L635:BackdropScaffold.kt#jmzs0o");
        if ((r14 & 2) == 0) goto L5;
        r9 = BackdropScaffoldDefaults.INSTANCE.getAnimationSpec();
    L5:
        final AnimationSpec<Float> r5 = r9;
        if ((r14 & 4) == 0) goto L11;
        ComposerKt.sourceInformationMarkerStart(r12, 374760584, "CC(remember):BackdropScaffold.kt#9igjgp");
        Object r15 = r12.rememberedValue();
        if (r15 != Composer.Companion.getEmpty()) goto L10;
        r15 = new BackdropScaffoldKt$$ExternalSyntheticLambda3();
        r12.updateRememberedValue(r15);
    L10:
        r10 = (Function1) r15;
        ComposerKt.sourceInformationMarkerEnd(r12);
    L11:
        final Function1<? super BackdropValue, Boolean> r6 = r10;
        if ((r14 & 8) == 0) goto L17;
        ComposerKt.sourceInformationMarkerStart(r12, 374762304, "CC(remember):BackdropScaffold.kt#9igjgp");
        Object r16 = r12.rememberedValue();
        if (r16 != Composer.Companion.getEmpty()) goto L16;
        r16 = new SnackbarHostState();
        r12.updateRememberedValue(r16);
    L16:
        r11 = (SnackbarHostState) r16;
        ComposerKt.sourceInformationMarkerEnd(r12);
    L17:
        final SnackbarHostState r7 = r11;
        if (ComposerKt.isTraceInProgress() == false) goto L20;
        ComposerKt.traceEventStart(-862178912, r13, -1, "androidx.compose.material.rememberBackdropScaffoldState (BackdropScaffold.kt:257)");
    L20:
        CompositionLocal r17 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r12, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r18 = r12.consume(r17);
        ComposerKt.sourceInformationMarkerEnd(r12);
        final Density r4 = (Density) r18;
        Object[] r19 = {r5, r6, r7};
        Saver<BackdropScaffoldState, ?> r110 = BackdropScaffoldState.Companion.Saver(r5, r6, r7, r4);
        ComposerKt.sourceInformationMarkerStart(r12, 374777867, "CC(remember):BackdropScaffold.kt#9igjgp");
        boolean r111 = true;
        if (((r13 & 14) ^ 6) <= 4) goto L25;
        if (r12.changed(r8.ordinal()) == false) goto L25;
    L26:
        boolean r112 = true;
    L28:
        boolean r113 = (r112 | r12.changed(r4)) | r12.changedInstance(r5);
        if (((r13 & 896) ^ 384) <= 256) goto L33;
        if (r12.changed(r6) == false) goto L33;
    L34:
        boolean r0 = true;
    L36:
        boolean r114 = r113 | r0;
        if (((r13 & 7168) ^ 3072) <= 2048) goto L41;
        if (r12.changed(r7) == false) goto L41;
    L44:
        boolean r115 = r114 | r111;
        Object r116 = r12.rememberedValue();
        if (r115 == false) goto L47;
    L48:
        Function0 r2 = new BackdropScaffoldKt$$ExternalSyntheticLambda4(r8, r4, r5, r6, r7);
        r12.updateRememberedValue(r2);
        r116 = r2;
    L49:
        ComposerKt.sourceInformationMarkerEnd(r12);
        BackdropScaffoldState r20 = (BackdropScaffoldState) RememberSaveableKt.rememberSaveable(r19, r110, (Function0) r116, r12, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L52;
        ComposerKt.traceEventEnd();
    L52:
        ComposerKt.sourceInformationMarkerEnd(r12);
        return r20;
    L47:
        if (r116 != Composer.Companion.getEmpty()) goto L49;
    L41:
        if ((r13 & 3072) == 2048) goto L44;
        r111 = false;
    L33:
        if ((r13 & 384) == 256) goto L34;
        r0 = false;
    L25:
        if ((r13 & 6) == 4) goto L26;
        r112 = false;
        goto L28
    }

    private static final BackdropScaffoldState rememberBackdropScaffoldState$lambda$6$lambda$5(BackdropValue r0, Density r1, AnimationSpec r2, Function1 r3, SnackbarHostState r4) {
        return BackdropScaffoldState(r0, r1, r2, r3, r4);
    }

    /* JADX WARN: Failed to calculate best type for var: r0v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v29 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v30 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v14 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v15 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v17 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v22 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v23 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v41 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v41 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v43 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v43 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r63v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r63v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v18 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v19 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v23 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v27 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r63v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r63v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r29v4 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    /* JADX INFO: renamed from: BackdropScaffold-0hNv9B8, reason: not valid java name */
    public static final void m2193BackdropScaffold0hNv9B8(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, androidx.compose.ui.Modifier r41, androidx.compose.material.BackdropScaffoldState r42, kotlin.jvm.functions.Function3<? super androidx.compose.material.SnackbarHostState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r43, boolean r44, float r45, float r46, boolean r47, boolean r48, long r49, long r51, androidx.compose.ui.graphics.Shape r53, float r54, long r55, long r57, long r59, androidx.compose.runtime.Composer r61, int r62, int r63, int r64) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0141: ARITH (r17v36 ?? I:??[int, boolean]) = (r63v0 ?? I:??[int, boolean, short, byte, char]) | (6 ??[int, float, short, byte, char]) A[DECLARE_VAR] in method: androidx.compose.material.BackdropScaffoldKt.BackdropScaffold-0hNv9B8(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, androidx.compose.ui.Modifier, androidx.compose.material.BackdropScaffoldState, kotlin.jvm.functions.Function3<? super androidx.compose.material.SnackbarHostState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, boolean, float, float, boolean, boolean, long, long, androidx.compose.ui.graphics.Shape, float, long, long, long, androidx.compose.runtime.Composer, int, int, int):void, file: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 11 more
            */
        /*
            Method dump skipped, instruction units count: 1410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.BackdropScaffoldKt.m2193BackdropScaffold0hNv9B8(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, androidx.compose.material.BackdropScaffoldState, kotlin.jvm.functions.Function3, boolean, float, float, boolean, boolean, long, long, androidx.compose.ui.graphics.Shape, float, long, long, long, androidx.compose.runtime.Composer, int, int, int):void");
    }

    private static final Unit BackdropScaffold_0hNv9B8$lambda$8$lambda$7(BackdropScaffoldState r0, Density r1) {
        r0.setDensity$material(r1);
        return Unit.INSTANCE;
    }

    private static final Constraints BackdropScaffold_0hNv9B8$lambda$12$lambda$11(float r14, Constraints r15) {
        return Constraints.box-impl(ConstraintsKt.offset-NN6Ew-U$default(Constraints.copy-Zbe2FdA$default(r15.unbox-impl(), 0, 0, 0, 0, 10, null), 0, -MathKt.roundToInt(r14), 1, null));
    }

    /* JADX INFO: renamed from: Scrim-3J-VO9M, reason: not valid java name */
    private static final void m2194Scrim3JVO9M(final long r22, final Function0<Unit> r24, final boolean r25, Composer r26, final int r27) {
        Composer r11 = r26.startRestartGroup(-92141505);
        ComposerKt.sourceInformation(r11, "C(Scrim)N(color:c#ui.graphics.Color,onDismiss,visible):BackdropScaffold.kt#jmzs0o");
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
    L67:
        ScopeUpdateScope r10 = r11.endRestartGroup();
        if (r10 == null) goto L71;
        r10.updateScope(new BackdropScaffoldKt$$ExternalSyntheticLambda2(r22, r24, r25, r27));
        return;
    L71:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L34;
        ComposerKt.traceEventStart(-92141505, r6, -1, "androidx.compose.material.Scrim (BackdropScaffold.kt:493)");
    L34:
        if (r22 == 16) goto L62;
        r11.startReplaceGroup(-503346240);
        ComposerKt.sourceInformation(r11, "496@22099L87,503@22447L62,503@22394L115");
        if (r25 == false) goto L38;
        float r12 = 1.0f;
    L39:
        int r16 = r6;
        final State<Float> r13 = AnimateAsStateKt.animateFloatAsState(r12, new TweenSpec(0, 0, null, 7, null), 0.0f, null, null, r11, 48, 28);
        if (r25 == false) goto L51;
        r11.startReplaceGroup(-503180638);
        ComposerKt.sourceInformation(r11, "499@22288L37");
        Modifier r14 = Modifier.Companion;
        Unit r15 = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r11, 1646337764, "CC(remember):BackdropScaffold.kt#9igjgp");
        if ((r16 & 112) != 32) goto L44;
        boolean r17 = true;
    L45:
        BackdropScaffoldKt$Scrim$dismissModifier$1$1 r18 = r11.rememberedValue();
        if (r17 == false) goto L48;
    L49:
        r18 = new BackdropScaffoldKt$Scrim$dismissModifier$1$1(r24);
        r11.updateRememberedValue(r18);
    L50:
        ComposerKt.sourceInformationMarkerEnd(r11);
        Modifier r19 = SuspendingPointerInputFilterKt.pointerInput(r14, r15, (PointerInputEventHandler) r18);
        r11.endReplaceGroup();
    L52:
        Modifier r0 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null).then(r19);
        ComposerKt.sourceInformationMarkerStart(r11, 1646342877, "CC(remember):BackdropScaffold.kt#9igjgp");
        if ((r16 & 14) != 4) goto L55;
        boolean r20 = true;
    L56:
        boolean r21 = r11.changed(r13) | r20;
        Object r23 = r11.rememberedValue();
        if (r21 == false) goto L59;
    L60:
        r23 = new BackdropScaffoldKt$$ExternalSyntheticLambda1(r22, r13);
        r11.updateRememberedValue(r23);
    L61:
        ComposerKt.sourceInformationMarkerEnd(r11);
        CanvasKt.Canvas(r0, (Function1) r23, r11, 0);
        r11.endReplaceGroup();
    L64:
        if (ComposerKt.isTraceInProgress() == false) goto L67;
        ComposerKt.traceEventEnd();
        goto L67
    L59:
        if (r23 != Composer.Companion.getEmpty()) goto L61;
    L55:
        r20 = false;
        goto L56
    L48:
        if (r18 != Composer.Companion.getEmpty()) goto L50;
    L44:
        r17 = false;
        goto L45
    L51:
        r11.startReplaceGroup(-503080229);
        r11.endReplaceGroup();
        r19 = Modifier.Companion;
        goto L52
    L38:
        r12 = 0.0f;
        goto L39
    L62:
        r11.startReplaceGroup(-502912829);
        r11.endReplaceGroup();
        goto L64
    L27:
        r9 = false;
        goto L29
    L5:
        if (r11.changed(r22) == false) goto L7;
        int r28 = 4;
    L8:
        r6 = r28 | r27;
        goto L11
    L7:
        r28 = 2;
        goto L8
    }

    private static final Unit Scrim_3J_VO9M$lambda$17$lambda$16(long r13, State r15, DrawScope r16) {
        DrawScope.drawRect-n-J9OG0$default(r16, r13, 0, 0, Scrim_3J_VO9M$lambda$14(r15), null, null, 0, 118, null);
        return Unit.INSTANCE;
    }

    private static final void BackLayerTransition(final BackdropValue r23, final Function2<? super Composer, ? super Integer, Unit> r24, final Function2<? super Composer, ? super Integer, Unit> r25, Composer r26, final int r27) {
        Composer r10 = r26.startRestartGroup(2129748230);
        ComposerKt.sourceInformation(r10, "C(BackLayerTransition)N(target,appBar,content)523@23139L133,527@23322L7,529@23368L1451:BackdropScaffold.kt#jmzs0o");
        if ((r27 & 6) == 0) goto L5;
        int r5 = r27;
    L11:
        if ((r27 & 48) != 0) goto L18;
        if (r10.changedInstance(r24) == false) goto L15;
        int r6 = 32;
    L16:
        r5 = r5 | r6;
        goto L18
    L15:
        r6 = 16;
    L18:
        if ((r27 & 384) == 0) goto L20;
    L24:
        int r13 = r5;
        if ((r13 & 147) == 146) goto L27;
        boolean r7 = true;
    L29:
        if (r10.shouldExecute(r7, r13 & 1) == true) goto L31;
        r10.skipToGroupEnd();
    L97:
        ScopeUpdateScope r0 = r10.endRestartGroup();
        if (r0 == null) goto L101;
        r0.updateScope(new BackdropScaffoldKt$$ExternalSyntheticLambda13(r23, r24, r25, r27));
        return;
    L101:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L34;
        ComposerKt.traceEventStart(2129748230, r13, -1, "androidx.compose.material.BackLayerTransition (BackdropScaffold.kt:519)");
    L34:
        if (r23 != BackdropValue.Revealed) goto L36;
        float r4 = 0.0f;
    L37:
        final State<Float> r8 = AnimateAsStateKt.animateFloatAsState(r4, new TweenSpec(0, 0, null, 7, null), 0.0f, null, null, r10, 48, 28);
        CompositionLocal r9 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r10, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r11 = r10.consume(r9);
        ComposerKt.sourceInformationMarkerEnd(r10);
        final float r12 = ((Density) r11).toPx-0680j_4(AnimationSlideOffset);
        ComposerKt.sourceInformationMarkerStart(r10, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        Modifier r14 = Modifier.Companion;
        MeasurePolicy r15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r10, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r16 = ComposablesKt.getCurrentCompositeKeyHash(r10, 0);
        CompositionLocalMap r17 = r10.getCurrentCompositionLocalMap();
        Modifier r18 = ComposedModifierKt.materializeModifier(r10, r14);
        Function0 r19 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r10, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r10.getApplier() instanceof Applier) == true) goto L40;
        ComposablesKt.invalidApplier();
    L40:
        r10.startReusableNode();
        if (r10.getInserting() == false) goto L43;
        r10.createNode(r19);
    L44:
        Composer r20 = Updater.constructor-impl(r10);
        Updater.set-impl(r20, r15, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r20, r17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r21 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r20.getInserting() == false) goto L47;
    L48:
        r20.updateRememberedValue(Integer.valueOf(r16));
        r20.apply(Integer.valueOf(r16), r21);
    L49:
        Updater.set-impl(r20, r18, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r10, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r22 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r10, -287273344, "C531@23415L351,538@23798L218,530@23382L677,548@24163L353,555@24548L221,546@24068L745:BackdropScaffold.kt#jmzs0o");
        Modifier r28 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r10, 1237659083, "CC(remember):BackdropScaffold.kt#9igjgp");
        boolean r110 = r10.changed(r8);
        Object r111 = r10.rememberedValue();
        if (r110 == false) goto L52;
    L53:
        r111 = new BackdropScaffoldKt$$ExternalSyntheticLambda9(r8);
        r10.updateRememberedValue(r111);
    L54:
        ComposerKt.sourceInformationMarkerEnd(r10);
        Modifier r29 = LayoutModifierKt.layout(r28, (Function3) r111);
        ComposerKt.sourceInformationMarkerStart(r10, 1237671206, "CC(remember):BackdropScaffold.kt#9igjgp");
        boolean r112 = r10.changed(r8) | r10.changed(r12);
        Object r113 = r10.rememberedValue();
        if (r112 == false) goto L57;
    L58:
        r113 = new BackdropScaffoldKt$$ExternalSyntheticLambda10(r12, r8);
        r10.updateRememberedValue(r113);
    L59:
        ComposerKt.sourceInformationMarkerEnd(r10);
        Modifier r30 = GraphicsLayerModifierKt.graphicsLayer(r29, (Function1) r113);
        ComposerKt.sourceInformationMarkerStart(r10, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r10, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r31 = ComposablesKt.getCurrentCompositeKeyHash(r10, 0);
        CompositionLocalMap r115 = r10.getCurrentCompositionLocalMap();
        Modifier r32 = ComposedModifierKt.materializeModifier(r10, r30);
        Function0 r33 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r10, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r10.getApplier() instanceof Applier) == true) goto L62;
        ComposablesKt.invalidApplier();
    L62:
        r10.startReusableNode();
        if (r10.getInserting() == false) goto L65;
        r10.createNode(r33);
    L66:
        Composer r1 = Updater.constructor-impl(r10);
        Updater.set-impl(r1, r114, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r1, r115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r34 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r1.getInserting() == false) goto L69;
    L70:
        r1.updateRememberedValue(Integer.valueOf(r31));
        r1.apply(Integer.valueOf(r31), r34);
    L71:
        Updater.set-impl(r1, r32, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r10, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r2 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r10, 327736681, "C544@24041L8:BackdropScaffold.kt#jmzs0o");
        r24.invoke(r10, Integer.valueOf((r13 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        r10.endNode();
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        Modifier r3 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r10, 1237683021, "CC(remember):BackdropScaffold.kt#9igjgp");
        boolean r35 = r10.changed(r8);
        Object r36 = r10.rememberedValue();
        if (r35 == false) goto L74;
    L75:
        r36 = new BackdropScaffoldKt$$ExternalSyntheticLambda11(r8);
        r10.updateRememberedValue(r36);
    L76:
        ComposerKt.sourceInformationMarkerEnd(r10);
        Modifier r37 = LayoutModifierKt.layout(r3, (Function3) r36);
        ComposerKt.sourceInformationMarkerStart(r10, 1237695209, "CC(remember):BackdropScaffold.kt#9igjgp");
        boolean r38 = r10.changed(r8) | r10.changed(r12);
        Object r39 = r10.rememberedValue();
        if (r38 == false) goto L79;
    L80:
        r39 = new BackdropScaffoldKt$$ExternalSyntheticLambda12(r12, r8);
        r10.updateRememberedValue(r39);
    L81:
        ComposerKt.sourceInformationMarkerEnd(r10);
        Modifier r40 = GraphicsLayerModifierKt.graphicsLayer(r37, (Function1) r39);
        ComposerKt.sourceInformationMarkerStart(r10, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r41 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r10, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r42 = ComposablesKt.getCurrentCompositeKeyHash(r10, 0);
        CompositionLocalMap r43 = r10.getCurrentCompositionLocalMap();
        Modifier r44 = ComposedModifierKt.materializeModifier(r10, r40);
        Function0 r45 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r10, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r10.getApplier() instanceof Applier) == true) goto L84;
        ComposablesKt.invalidApplier();
    L84:
        r10.startReusableNode();
        if (r10.getInserting() == false) goto L87;
        r10.createNode(r45);
    L88:
        Composer r46 = Updater.constructor-impl(r10);
        Updater.set-impl(r46, r41, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r46, r43, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r47 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r46.getInserting() == false) goto L91;
    L92:
        r46.updateRememberedValue(Integer.valueOf(r42));
        r46.apply(Integer.valueOf(r42), r47);
    L93:
        Updater.set-impl(r46, r44, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r10, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r48 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r10, -786845391, "C561@24794L9:BackdropScaffold.kt#jmzs0o");
        r25.invoke(r10, Integer.valueOf((r13 >> 6) & 14));
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        r10.endNode();
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        r10.endNode();
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        if (ComposerKt.isTraceInProgress() == false) goto L97;
        ComposerKt.traceEventEnd();
        goto L97
    L91:
        if (Intrinsics.areEqual(r46.rememberedValue(), Integer.valueOf(r42)) == true) goto L93;
    L87:
        r10.useNode();
        goto L88
    L79:
        if (r39 != Composer.Companion.getEmpty()) goto L81;
    L74:
        if (r36 != Composer.Companion.getEmpty()) goto L76;
    L69:
        if (Intrinsics.areEqual(r1.rememberedValue(), Integer.valueOf(r31)) == true) goto L71;
    L65:
        r10.useNode();
        goto L66
    L57:
        if (r113 != Composer.Companion.getEmpty()) goto L59;
    L52:
        if (r111 != Composer.Companion.getEmpty()) goto L54;
    L47:
        if (Intrinsics.areEqual(r20.rememberedValue(), Integer.valueOf(r16)) == true) goto L49;
    L43:
        r10.useNode();
        goto L44
    L36:
        r4 = 2.0f;
        goto L37
    L27:
        r7 = false;
        goto L29
    L20:
        if (r10.changedInstance(r25) == false) goto L22;
        int r49 = 256;
    L23:
        r5 = r5 | r49;
        goto L24
    L22:
        r49 = 128;
        goto L23
    L5:
        if (r10.changed(r23.ordinal()) == false) goto L7;
        int r50 = 4;
    L8:
        r5 = r50 | r27;
        goto L11
    L7:
        r50 = 2;
        goto L8
    }

    private static final MeasureResult BackLayerTransition$lambda$33$lambda$23$lambda$22(State r7, MeasureScope r8, Measurable r9, Constraints r10) {
        final float r11 = BackLayerTransition$lambda$19(r7) - 1;
        if (r11 >= 0.0f) goto L6;
        r11 = 0.0f;
    L6:
        if (r11 <= 1.0f) goto L8;
        r11 = 1.0f;
    L8:
        final Placeable r12 = r9.measure-BRTryo0(r10.unbox-impl());
        return MeasureScope.layout$default(r8, r12.getWidth(), r12.getHeight(), null, new BackdropScaffoldKt$$ExternalSyntheticLambda8(r12, r11), 4, null);
    }

    private static final Unit BackLayerTransition$lambda$33$lambda$23$lambda$22$lambda$21(Placeable r1, float r2, Placeable.PlacementScope r3) {
        r3.place(r1, 0, 0, r2);
        return Unit.INSTANCE;
    }

    private static final Unit BackLayerTransition$lambda$33$lambda$25$lambda$24(float r3, State r4, GraphicsLayerScope r5) {
        float r0 = 1;
        float r6 = BackLayerTransition$lambda$19(r4) - r0;
        if (r6 >= 0.0f) goto L6;
        r6 = 0.0f;
    L6:
        if (r6 <= 1.0f) goto L8;
        r6 = 1.0f;
    L8:
        r5.setAlpha(r6);
        r5.setTranslationY((r0 - r6) * r3);
        return Unit.INSTANCE;
    }

    private static final MeasureResult BackLayerTransition$lambda$33$lambda$29$lambda$28(State r8, MeasureScope r9, Measurable r10, Constraints r11) {
        final float r0 = 1 - BackLayerTransition$lambda$19(r8);
        if (r0 >= 0.0f) goto L6;
        r0 = 0.0f;
    L6:
        if (r0 <= 1.0f) goto L8;
        r0 = 1.0f;
    L8:
        final Placeable r12 = r10.measure-BRTryo0(r11.unbox-impl());
        return MeasureScope.layout$default(r9, r12.getWidth(), r12.getHeight(), null, new BackdropScaffoldKt$$ExternalSyntheticLambda17(r12, r0), 4, null);
    }

    private static final Unit BackLayerTransition$lambda$33$lambda$29$lambda$28$lambda$27(Placeable r1, float r2, Placeable.PlacementScope r3) {
        r3.place(r1, 0, 0, r2);
        return Unit.INSTANCE;
    }

    private static final Unit BackLayerTransition$lambda$33$lambda$31$lambda$30(float r3, State r4, GraphicsLayerScope r5) {
        float r0 = 1;
        float r6 = r0 - BackLayerTransition$lambda$19(r4);
        if (r6 >= 0.0f) goto L6;
        r6 = 0.0f;
    L6:
        if (r6 <= 1.0f) goto L8;
        r6 = 1.0f;
    L8:
        r5.setAlpha(r6);
        r5.setTranslationY((r0 - r6) * r3);
        return Unit.INSTANCE;
    }

    private static final void BackdropStack(final Modifier r9, final Function2<? super Composer, ? super Integer, Unit> r10, final Function1<? super Constraints, Constraints> r11, final Function4<? super Constraints, ? super Float, ? super Composer, ? super Integer, Unit> r12, Composer r13, final int r14) {
        Composer r15 = r13.startRestartGroup(1490100844);
        ComposerKt.sourceInformation(r15, "C(BackdropStack)N(modifier,backLayer,calculateBackLayerConstraints,frontLayer)573@25083L896,573@25056L923:BackdropScaffold.kt#jmzs0o");
        if ((r14 & 6) == 0) goto L5;
        int r1 = r14;
    L11:
        if ((r14 & 48) != 0) goto L18;
        if (r15.changedInstance(r10) == false) goto L15;
        int r2 = 32;
    L16:
        r1 = r1 | r2;
        goto L18
    L15:
        r2 = 16;
    L18:
        if ((r14 & 384) != 0) goto L25;
        if (r15.changedInstance(r11) == false) goto L22;
        int r3 = 256;
    L23:
        r1 = r1 | r3;
        goto L25
    L22:
        r3 = 128;
    L25:
        if ((r14 & 3072) == 0) goto L27;
    L31:
        boolean r7 = true;
        if ((r1 & 1171) == 1170) goto L34;
        boolean r4 = true;
    L36:
        if (r15.shouldExecute(r4, r1 & 1) == true) goto L38;
        r15.skipToGroupEnd();
    L61:
        ScopeUpdateScope r16 = r15.endRestartGroup();
        if (r16 == null) goto L65;
        r16.updateScope(new BackdropScaffoldKt$$ExternalSyntheticLambda7(r9, r10, r11, r12, r14));
        return;
    L65:
        return;
    L38:
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventStart(1490100844, r1, -1, "androidx.compose.material.BackdropStack (BackdropScaffold.kt:572)");
    L40:
        ComposerKt.sourceInformationMarkerStart(r15, 1762810732, "CC(remember):BackdropScaffold.kt#9igjgp");
        if ((r1 & 112) != 32) goto L43;
        boolean r0 = true;
    L45:
        if ((r1 & 896) != 256) goto L47;
        boolean r5 = true;
    L48:
        boolean r6 = r0 | r5;
        if ((r1 & 7168) == 2048) goto L52;
        r7 = false;
    L52:
        boolean r8 = r6 | r7;
        Object r17 = r15.rememberedValue();
        if (r8 == false) goto L55;
    L56:
        r17 = new BackdropScaffoldKt$$ExternalSyntheticLambda6(r10, r11, r12);
        r15.updateRememberedValue(r17);
    L57:
        ComposerKt.sourceInformationMarkerEnd(r15);
        SubcomposeLayoutKt.SubcomposeLayout(r9, (Function2) r17, r15, r1 & 14, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L61;
        ComposerKt.traceEventEnd();
        goto L61
    L55:
        if (r17 != Composer.Companion.getEmpty()) goto L57;
    L47:
        r5 = false;
        goto L48
    L43:
        r0 = false;
        goto L45
    L34:
        r4 = false;
        goto L36
    L27:
        if (r15.changedInstance(r12) == false) goto L29;
        int r18 = 2048;
    L30:
        r1 = r1 | r18;
        goto L31
    L29:
        r18 = 1024;
        goto L30
    L5:
        if (r15.changed(r9) == false) goto L7;
        int r19 = 4;
    L8:
        r1 = r19 | r14;
        goto L11
    L7:
        r19 = 2;
        goto L8
    }

    private static final MeasureResult BackdropStack$lambda$40$lambda$39(Function2 r9, Function1 r10, final Function4 r11, SubcomposeMeasureScope r12, final Constraints r13) {
        final Placeable r14 = ((Measurable) CollectionsKt.first(r12.subcompose(BackdropLayers.Back, r9))).measure-BRTryo0(((Constraints) r10.invoke(r13)).unbox-impl());
        final float r15 = r14.getHeight();
        List r16 = r12.subcompose(BackdropLayers.Front, ComposableLambdaKt.composableLambdaInstance(-344317043, true, new BackdropScaffoldKt$BackdropStack$1$1$placeables$1(r11, r13, r15)));
        ArrayList r17 = new ArrayList(r16.size());
        int r0 = r16.size();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r17.add(((Measurable) r16.get(r2)).measure-BRTryo0(r13.unbox-impl()));
        r2 = r2 + 1;
        goto L3
    L5:
        final ArrayList r18 = r17;
        int r19 = Math.max(Constraints.getMinWidth-impl(r13.unbox-impl()), r14.getWidth());
        int r110 = Math.max(Constraints.getMinHeight-impl(r13.unbox-impl()), r14.getHeight());
        int r3 = r18.size();
        int r4 = r19;
        int r5 = r110;
    L6:
        if (r1 >= r3) goto L9;
        Placeable r111 = (Placeable) r18.get(r1);
        r4 = Math.max(r4, r111.getWidth());
        r5 = Math.max(r5, r111.getHeight());
        r1 = r1 + 1;
        goto L6
    L9:
        return MeasureScope.layout$default((MeasureScope) r12, r4, r5, null, new BackdropScaffoldKt$$ExternalSyntheticLambda0(r14, r18), 4, null);
    }

    private static final Unit BackdropStack$lambda$40$lambda$39$lambda$38(Placeable r15, List r16, Placeable.PlacementScope r17) {
        Placeable.PlacementScope.placeRelative$default(r17, r15, 0, 0, 0.0f, 4, null);
        int r18 = r16.size();
        int r1 = 0;
    L3:
        if (r1 >= r18) goto L6;
        Placeable.PlacementScope.placeRelative$default(r17, (Placeable) r16.get(r1), 0, 0, 0.0f, 4, null);
        r1 = r1 + 1;
        goto L3
    L6:
        return Unit.INSTANCE;
    }

    public static final NestedScrollConnection ConsumeSwipeNestedScrollConnection(AnchoredDraggableState<?> r1, Orientation r2) {
        return new AnonymousClass1(r1, r2);
    }

    private static final float Scrim_3J_VO9M$lambda$14(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final float BackLayerTransition$lambda$19(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    static {
        AnimationSlideOffset = Dp.constructor-impl(20);
        VelocityThreshold = Dp.constructor-impl(125);
        PositionalThreshold = Dp.constructor-impl(56);
    }
}
