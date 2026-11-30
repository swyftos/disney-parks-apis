package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0002\u0010\n\u001a!\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001aý\u0001\u0010\u0011\u001a\u00020\u00122\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\b¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\f2\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001b¢\u0006\u0002\b\u00152\u0019\b\u0002\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\b¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001d\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001b¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010(\u001a\u00020$2\b\b\u0002\u0010)\u001a\u00020&2\b\b\u0002\u0010*\u001a\u00020&2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00120\b¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b-\u0010.\u001ao\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020$2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u001c\u0010+\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00120\b¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u0016H\u0003¢\u0006\u0004\b1\u00102\u001a\u0098\u0001\u00103\u001a\u00020\u00122\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001b¢\u0006\u0002\b\u00152\u0011\u00104\u001a\r\u0012\u0004\u0012\u00020\u00120\u001b¢\u0006\u0002\b\u00152\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00120\u001b¢\u0006\u0002\b\u00152\u0013\u0010\u001d\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001b¢\u0006\u0002\b\u00152\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00120\u001b¢\u0006\u0002\b\u00152\u0006\u0010(\u001a\u00020$2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u0001H\u0003¢\u0006\u0004\b8\u00109\u001a\u001c\u0010:\u001a\u00020;2\n\u00100\u001a\u0006\u0012\u0002\b\u00030<2\u0006\u0010=\u001a\u00020>H\u0002\"\u0010\u0010?\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010@\"\u0010\u0010A\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010@\"\u0010\u0010B\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010@¨\u0006C"}, d2 = {"rememberBottomSheetState", "Landroidx/compose/material/BottomSheetState;", "initialValue", "Landroidx/compose/material/BottomSheetValue;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "confirmStateChange", "Lkotlin/Function1;", "", "(Landroidx/compose/material/BottomSheetValue;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomSheetState;", "rememberBottomSheetScaffoldState", "Landroidx/compose/material/BottomSheetScaffoldState;", "bottomSheetState", "snackbarHostState", "Landroidx/compose/material/SnackbarHostState;", "(Landroidx/compose/material/BottomSheetState;Landroidx/compose/material/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomSheetScaffoldState;", "BottomSheetScaffold", "", "sheetContent", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "scaffoldState", "topBar", "Lkotlin/Function0;", "snackbarHost", "floatingActionButton", "floatingActionButtonPosition", "Landroidx/compose/material/FabPosition;", "sheetGesturesEnabled", "sheetShape", "Landroidx/compose/ui/graphics/Shape;", "sheetElevation", "Landroidx/compose/ui/unit/Dp;", "sheetBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "sheetContentColor", "sheetPeekHeight", "backgroundColor", "contentColor", "content", "Landroidx/compose/foundation/layout/PaddingValues;", "BottomSheetScaffold-HnlDQGw", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/BottomSheetScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/ui/graphics/Shape;FJJFJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "BottomSheet", "state", "BottomSheet-dAqlCkY", "(Landroidx/compose/material/BottomSheetState;ZLandroidx/compose/ui/graphics/Shape;FJJFLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BottomSheetScaffoldLayout", "body", "bottomSheet", "sheetOffset", "sheetState", "BottomSheetScaffoldLayout-HJHHjMs", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLkotlin/jvm/functions/Function0;ILandroidx/compose/material/BottomSheetState;Landroidx/compose/runtime/Composer;I)V", "ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/material/AnchoredDraggableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "FabSpacing", "F", "BottomSheetScaffoldPositionalThreshold", "BottomSheetScaffoldVelocityThreshold", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BottomSheetScaffoldKt {
    private static final float BottomSheetScaffoldPositionalThreshold = 0.0f;
    private static final float BottomSheetScaffoldVelocityThreshold = 0.0f;
    private static final float FabSpacing = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1, reason: invalid class name */
    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u00020\u0003*\u00020\u0015H\u0002¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0015*\u00020\u000eH\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u0017\u001a\u00020\u0015*\u00020\u0003H\u0003¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"androidx/compose/material/BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "onPreScroll", "Landroidx/compose/ui/geometry/Offset;", "available", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPreScroll-OzD1aCk", "(JI)J", "onPostScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toOffset", "", "(F)J", "toFloat", "velocityToFloat", "(J)F", "offsetToFloat", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 implements NestedScrollConnection {
        final /* synthetic */ Orientation $orientation;
        final /* synthetic */ AnchoredDraggableState<?> $state;

        AnonymousClass1(AnchoredDraggableState<?> r1, Orientation r2) {
            this.$state = r1;
            this.$orientation = r2;
        }

        /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
        public long m2238onPreScrollOzD1aCk(long r1, int r3) {
            float r2 = offsetToFloat(r1);
            if (r2 >= 0.0f) goto L9;
            if (NestedScrollSource.equals-impl0(r3, NestedScrollSource.Companion.getUserInput-WNlRxjI()) == false) goto L9;
            return toOffset(this.$state.dispatchRawDelta(r2));
        L9:
            return Offset.Companion.getZero-F1C5BW0();
        }

        /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
        public long m2236onPostScrollDzOQY0M(long r1, long r3, int r5) {
            if (NestedScrollSource.equals-impl0(r5, NestedScrollSource.Companion.getUserInput-WNlRxjI()) == false) goto L7;
            return toOffset(this.$state.dispatchRawDelta(offsetToFloat(r3)));
        L7:
            return Offset.Companion.getZero-F1C5BW0();
        }

        /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        public Object m2237onPreFlingQWom1Mo(long r6, Continuation<? super Velocity> r8) {
            if ((r8 instanceof BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) == false) goto L7;
            BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 r0 = (BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) r8;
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
            r0 = new BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1(this, r8);
            goto L8
        }

        /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
        public Object m2235onPostFlingRZ2iAVY(long r3, long r5, Continuation<? super Velocity> r7) {
            if ((r7 instanceof BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) == false) goto L7;
            BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 r4 = (BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) r7;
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
            r4 = new BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1(this, r7);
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

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[BottomSheetValue.values().length];
            r0[BottomSheetValue.Collapsed.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[BottomSheetValue.Expanded.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            $EnumSwitchMapping$0 = r0;
        }
    }

    public static /* synthetic */ boolean $r8$lambda$72wd4nt4X3OcKKtviurnv4dSI3w(BottomSheetValue r0) {
        return rememberBottomSheetState$lambda$1$lambda$0(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$90sedae99FeNN4wwva-hdjywoVU, reason: not valid java name */
    public static /* synthetic */ Pair m2225$r8$lambda$90sedae99FeNN4wwvahdjywoVU(BottomSheetState r0, float r1, IntSize r2, Constraints r3) {
        return BottomSheet_dAqlCkY$lambda$10$lambda$9(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$N4-VctFAR1OumD8rxfHjFZFoem0, reason: not valid java name */
    public static /* synthetic */ boolean m2226$r8$lambda$N4VctFAR1OumD8rxfHjFZFoem0(BottomSheetState r0, CoroutineScope r1) {
        return BottomSheet_dAqlCkY$lambda$14$lambda$13$lambda$11(r0, r1);
    }

    public static /* synthetic */ BottomSheetState $r8$lambda$Ndu7Rdy3vI1TA3sOSWxHanqwweU(BottomSheetValue r0, Density r1, AnimationSpec r2, Function1 r3) {
        return rememberBottomSheetState$lambda$3$lambda$2(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$YeDoy1PjWOA82_zhzRlfbp1sAzQ(Function2 r0, Function2 r1, Function2 r2, Function2 r3, Function2 r4, float r5, Function0 r6, int r7, BottomSheetState r8, int r9, Composer r10, int r11) {
        return BottomSheetScaffoldLayout_HJHHjMs$lambda$17(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    public static /* synthetic */ Unit $r8$lambda$aq0sf31oUmcKNR8tnsbGmx8NoZ4(Function3 r0, Modifier r1, BottomSheetScaffoldState r2, Function2 r3, Function3 r4, Function2 r5, int r6, boolean r7, Shape r8, float r9, long r10, long r12, float r14, long r15, long r17, Function3 r19, int r20, int r21, int r22, Composer r23, int r24) {
        return BottomSheetScaffold_HnlDQGw$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r15, r17, r19, r20, r21, r22, r23, r24);
    }

    /* JADX INFO: renamed from: $r8$lambda$gbvXG0-iG547t0hidsFDgFHc8lw, reason: not valid java name */
    public static /* synthetic */ Unit m2227$r8$lambda$gbvXG0iG547t0hidsFDgFHc8lw(BottomSheetState r0, boolean r1, Shape r2, float r3, long r4, long r6, float r8, Modifier r9, Function3 r10, int r11, int r12, Composer r13, int r14) {
        return BottomSheet_dAqlCkY$lambda$15(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12, r13, r14);
    }

    public static /* synthetic */ boolean $r8$lambda$hTlRuYTkujC3GxkdobbzAreYJuA(BottomSheetState r0, CoroutineScope r1) {
        return BottomSheet_dAqlCkY$lambda$14$lambda$13$lambda$12(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$t3mt05j3D2ctwc8AsTu7OICBBoA(BottomSheetState r0, CoroutineScope r1, SemanticsPropertyReceiver r2) {
        return BottomSheet_dAqlCkY$lambda$14$lambda$13(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$y-ZCIDa4OiCyu5wnVrSD9rmWu_0, reason: not valid java name */
    public static /* synthetic */ Unit m2228$r8$lambda$yZCIDa4OiCyu5wnVrSD9rmWu_0(int r0, float r1, float r2, DraggableAnchorsConfig r3) {
        return BottomSheet_dAqlCkY$lambda$10$lambda$9$lambda$8(r0, r1, r2, r3);
    }

    private static final Unit BottomSheetScaffoldLayout_HJHHjMs$lambda$17(Function2 r12, Function2 r13, Function2 r14, Function2 r15, Function2 r16, float r17, Function0 r18, int r19, BottomSheetState r20, int r21, Composer r22, int r23) {
        m2231BottomSheetScaffoldLayoutHJHHjMs(r12, r13, r14, r15, r16, r17, r18, r19, r20, r22, RecomposeScopeImplKt.updateChangedFlags(r21 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit BottomSheetScaffold_HnlDQGw$lambda$6(Function3 r25, Modifier r26, BottomSheetScaffoldState r27, Function2 r28, Function3 r29, Function2 r30, int r31, boolean r32, Shape r33, float r34, long r35, long r37, float r39, long r40, long r42, Function3 r44, int r45, int r46, int r47, Composer r48, int r49) {
        m2230BottomSheetScaffoldHnlDQGw(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r37, r39, r40, r42, r44, r48, RecomposeScopeImplKt.updateChangedFlags(r45 | 1), RecomposeScopeImplKt.updateChangedFlags(r46), r47);
        return Unit.INSTANCE;
    }

    private static final Unit BottomSheet_dAqlCkY$lambda$15(BottomSheetState r15, boolean r16, Shape r17, float r18, long r19, long r21, float r23, Modifier r24, Function3 r25, int r26, int r27, Composer r28, int r29) {
        m2229BottomSheetdAqlCkY(r15, r16, r17, r18, r19, r21, r23, r24, r25, r28, RecomposeScopeImplKt.updateChangedFlags(r26 | 1), r27);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: access$BottomSheet-dAqlCkY, reason: not valid java name */
    public static final /* synthetic */ void m2232access$BottomSheetdAqlCkY(BottomSheetState r0, boolean r1, Shape r2, float r3, long r4, long r6, float r8, Modifier r9, Function3 r10, Composer r11, int r12, int r13) {
        m2229BottomSheetdAqlCkY(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12, r13);
    }

    /* JADX INFO: renamed from: access$BottomSheetScaffoldLayout-HJHHjMs, reason: not valid java name */
    public static final /* synthetic */ void m2233access$BottomSheetScaffoldLayoutHJHHjMs(Function2 r0, Function2 r1, Function2 r2, Function2 r3, Function2 r4, float r5, Function0 r6, int r7, BottomSheetState r8, Composer r9, int r10) {
        m2231BottomSheetScaffoldLayoutHJHHjMs(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public static final /* synthetic */ NestedScrollConnection access$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(AnchoredDraggableState r0, Orientation r1) {
        return ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(r0, r1);
    }

    public static final /* synthetic */ float access$getBottomSheetScaffoldPositionalThreshold$p() {
        return BottomSheetScaffoldPositionalThreshold;
    }

    public static final /* synthetic */ float access$getBottomSheetScaffoldVelocityThreshold$p() {
        return BottomSheetScaffoldVelocityThreshold;
    }

    public static final /* synthetic */ float access$getFabSpacing$p() {
        return FabSpacing;
    }

    private static final boolean rememberBottomSheetState$lambda$1$lambda$0(BottomSheetValue r0) {
        return true;
    }

    public static final BottomSheetState rememberBottomSheetState(final BottomSheetValue r7, final AnimationSpec<Float> r8, final Function1<? super BottomSheetValue, Boolean> r9, Composer r10, int r11, int r12) {
        ComposerKt.sourceInformationMarkerStart(r10, 1808153344, "C(rememberBottomSheetState)N(initialValue,animationSpec,confirmStateChange)223@8800L8,225@8863L7,234@9135L211,226@8882L464:BottomSheetScaffold.kt#jmzs0o");
        if ((r12 & 2) == 0) goto L6;
        r8 = BottomSheetScaffoldDefaults.INSTANCE.getAnimationSpec();
    L6:
        if ((r12 & 4) == 0) goto L12;
        ComposerKt.sourceInformationMarkerStart(r10, -1826384280, "CC(remember):BottomSheetScaffold.kt#9igjgp");
        Object r13 = r10.rememberedValue();
        if (r13 != Composer.Companion.getEmpty()) goto L10;
        r13 = new BottomSheetScaffoldKt$$ExternalSyntheticLambda1();
        r10.updateRememberedValue(r13);
    L10:
        r9 = (Function1) r13;
        ComposerKt.sourceInformationMarkerEnd(r10);
    L12:
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(1808153344, r11, -1, "androidx.compose.material.rememberBottomSheetState (BottomSheetScaffold.kt:224)");
    L14:
        CompositionLocal r14 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r10, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r15 = r10.consume(r14);
        ComposerKt.sourceInformationMarkerEnd(r10);
        final Density r16 = (Density) r15;
        Object[] r1 = {r8};
        Saver<BottomSheetState, ?> r3 = BottomSheetState.Companion.Saver(r8, r9, r16);
        ComposerKt.sourceInformationMarkerStart(r10, -1826373357, "CC(remember):BottomSheetScaffold.kt#9igjgp");
        boolean r4 = true;
        if (((r11 & 14) ^ 6) <= 4) goto L19;
        if (r10.changed(r7.ordinal()) == false) goto L19;
    L20:
        boolean r0 = true;
    L22:
        boolean r2 = (r0 | r10.changed(r16)) | r10.changedInstance(r8);
        if (((r11 & 896) ^ 384) <= 256) goto L27;
        if (r10.changed(r9) == false) goto L27;
    L30:
        boolean r17 = r2 | r4;
        Object r5 = r10.rememberedValue();
        if (r17 == false) goto L33;
    L34:
        r5 = new BottomSheetScaffoldKt$$ExternalSyntheticLambda2(r7, r16, r8, r9);
        r10.updateRememberedValue(r5);
    L35:
        ComposerKt.sourceInformationMarkerEnd(r10);
        BottomSheetState r18 = (BottomSheetState) RememberSaveableKt.rememberSaveable(r1, r3, (Function0) r5, r10, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L38;
        ComposerKt.traceEventEnd();
    L38:
        ComposerKt.sourceInformationMarkerEnd(r10);
        return r18;
    L33:
        if (r5 != Composer.Companion.getEmpty()) goto L35;
    L27:
        if ((r11 & 384) == 256) goto L30;
        r4 = false;
    L19:
        if ((r11 & 6) == 4) goto L20;
        r0 = false;
        goto L22
    }

    private static final BottomSheetState rememberBottomSheetState$lambda$3$lambda$2(BottomSheetValue r1, Density r2, AnimationSpec r3, Function1 r4) {
        return new BottomSheetState(r1, r2, r3, r4);
    }

    public static final BottomSheetScaffoldState rememberBottomSheetScaffoldState(BottomSheetState r8, SnackbarHostState r9, Composer r10, int r11, int r12) {
        ComposerKt.sourceInformationMarkerStart(r10, -1022285988, "C(rememberBottomSheetScaffoldState)N(bottomSheetState,snackbarHostState)264@10031L35,265@10111L32,267@10186L197:BottomSheetScaffold.kt#jmzs0o");
        if ((r12 & 1) == 0) goto L5;
        Composer r5 = r10;
        r8 = rememberBottomSheetState(BottomSheetValue.Collapsed, null, null, r5, 6, 6);
    L7:
        if ((r12 & 2) == 0) goto L13;
        ComposerKt.sourceInformationMarkerStart(r5, 1130681820, "CC(remember):BottomSheetScaffold.kt#9igjgp");
        Object r13 = r5.rememberedValue();
        if (r13 != Composer.Companion.getEmpty()) goto L11;
        r13 = new SnackbarHostState();
        r5.updateRememberedValue(r13);
    L11:
        r9 = (SnackbarHostState) r13;
        ComposerKt.sourceInformationMarkerEnd(r5);
    L13:
        if (ComposerKt.isTraceInProgress() == false) goto L15;
        ComposerKt.traceEventStart(-1022285988, r11, -1, "androidx.compose.material.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:266)");
    L15:
        ComposerKt.sourceInformationMarkerStart(r5, 1130684385, "CC(remember):BottomSheetScaffold.kt#9igjgp");
        boolean r14 = false;
        if (((r11 & 14) ^ 6) <= 4) goto L20;
        if (r5.changed(r8) == false) goto L20;
    L21:
        boolean r15 = true;
    L24:
        if (((r11 & 112) ^ 48) <= 32) goto L28;
        if (r5.changed(r9) == false) goto L28;
    L29:
        r14 = true;
    L30:
        boolean r16 = r15 | r14;
        Object r17 = r5.rememberedValue();
        if (r16 == false) goto L33;
    L34:
        r17 = new BottomSheetScaffoldState(r8, r9);
        r5.updateRememberedValue(r17);
    L35:
        BottomSheetScaffoldState r18 = (BottomSheetScaffoldState) r17;
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (ComposerKt.isTraceInProgress() == false) goto L38;
        ComposerKt.traceEventEnd();
    L38:
        ComposerKt.sourceInformationMarkerEnd(r5);
        return r18;
    L33:
        if (r17 != Composer.Companion.getEmpty()) goto L35;
    L28:
        if ((r11 & 48) != 32) goto L30;
    L20:
        if ((r11 & 6) == 4) goto L21;
        r15 = false;
        goto L24
    L5:
        r5 = r10;
        goto L7
    }

    /* JADX INFO: renamed from: BottomSheetScaffold-HnlDQGw, reason: not valid java name */
    public static final void m2230BottomSheetScaffoldHnlDQGw(final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r36, Modifier r37, BottomSheetScaffoldState r38, Function2<? super Composer, ? super Integer, Unit> r39, Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r40, Function2<? super Composer, ? super Integer, Unit> r41, int r42, boolean r43, Shape r44, float r45, long r46, long r48, float r50, long r51, long r53, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> r55, Composer r56, final int r57, final int r58, final int r59) {
        Composer r4 = r56.startRestartGroup(194495313);
        ComposerKt.sourceInformation(r4, "C(BottomSheetScaffold)N(sheetContent,modifier,scaffoldState,topBar,snackbarHost,floatingActionButton,floatingActionButtonPosition:c#material.FabPosition,sheetGesturesEnabled,sheetShape,sheetElevation:c#ui.unit.Dp,sheetBackgroundColor:c#ui.graphics.Color,sheetContentColor:c#ui.graphics.Color,sheetPeekHeight:c#ui.unit.Dp,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,content)337@14316L1792,337@14230L1878:BottomSheetScaffold.kt#jmzs0o");
        if ((r59 & 1) == 0) goto L6;
        int r8 = r57 | 6;
    L13:
        int r9 = r59 & 2;
        if (r9 == 0) goto L17;
        r8 = r8 | 48;
    L23:
        Modifier r12 = r37;
    L25:
        if ((r57 & 384) == 0) goto L27;
        BottomSheetScaffoldState r13 = r38;
    L35:
        int r16 = r59 & 8;
        int r17 = 2048;
        if (r16 == 0) goto L39;
        r8 = r8 | 3072;
    L46:
        int r19 = r59 & 16;
        int r20 = 16384;
        if (r19 == 0) goto L50;
        r8 = r8 | 24576;
    L56:
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r7 = r40;
    L57:
        int r23 = r59 & 32;
        if (r23 == 0) goto L60;
        r8 = r8 | 196608;
        Function2<? super Composer, ? super Integer, Unit> r10 = r41;
    L67:
        int r26 = r59 & 64;
        if (r26 == 0) goto L70;
        r8 = r8 | 1572864;
        int r11 = r42;
    L77:
        int r14 = r59 & 128;
        if (r14 == 0) goto L80;
        r8 = r8 | 12582912;
        boolean r15 = r43;
    L88:
        if ((r57 & 100663296) != 0) goto L99;
        if ((r59 & 256) != 0) goto L95;
        if (r4.changed(r44) == false) goto L95;
        int r32 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r8 = r8 | r32;
    L95:
        r32 = 33554432;
    L99:
        if ((r57 & 805306368) != 0) goto L110;
        if ((r59 & 512) != 0) goto L106;
        if (r4.changed(r45) == false) goto L106;
        int r33 = 536870912;
    L107:
        r8 = r8 | r33;
    L106:
        r33 = 268435456;
    L110:
        if ((r58 & 6) == 0) goto L112;
        int r0 = r58;
    L120:
        if ((r58 & 48) != 0) goto L129;
        int r510 = r0;
        if ((r59 & 2048) == 0) goto L124;
    L126:
        int r25 = 16;
    L127:
        r0 = r510 | r25;
        goto L129
    L124:
        if (r4.changed(r48) == false) goto L126;
        r25 = 32;
    L129:
        int r511 = r0;
        if ((r58 & 384) == 0) goto L132;
        int r22 = r511;
    L141:
        if ((r58 & 3072) != 0) goto L149;
        long r5 = r51;
        if ((r59 & 8192) == 0) goto L145;
    L147:
        r17 = 1024;
    L148:
        r22 = r22 | r17;
    L151:
        if ((r58 & 24576) != 0) goto L162;
        if ((r59 & 16384) != 0) goto L158;
        if (r4.changed(r53) == false) goto L158;
    L159:
        r22 = r22 | r20;
    L158:
        r20 = 8192;
    L162:
        if ((r59 & 32768) == 0) goto L165;
        r22 = r22 | 196608;
    L172:
        if ((306783379 & r8) == 306783378) goto L174;
    L177:
        boolean r1 = true;
    L179:
        if (r4.shouldExecute(r1, r8 & 1) == false) goto L265;
        r4.startDefaults();
        ComposerKt.sourceInformation(r4, "322@13393L34,328@13762L6,330@13893L6,331@13940L37,333@14093L6,334@14138L32");
        if ((r57 & 1) != 0) goto L183;
    L211:
        if (r9 == 0) goto L214;
        r12 = (Modifier) Modifier.Companion;
    L214:
        if ((r59 & 4) == 0) goto L216;
        r8 = r8 & (-897);
        r13 = rememberBottomSheetScaffoldState(null, null, r4, 0, 3);
    L216:
        if (r16 == 0) goto L218;
        Function2<? super Composer, ? super Integer, Unit> r2 = null;
    L219:
        if (r19 == 0) goto L221;
        r7 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$937349512$material();
    L221:
        if (r23 == 0) goto L223;
        r10 = null;
    L223:
        if (r26 == 0) goto L225;
        int r18 = FabPosition.Companion.m2364getEnd5ygKITE();
    L226:
        if (r14 == 0) goto L229;
        r15 = true;
    L229:
        if ((r59 & 256) == 0) goto L231;
        CornerBasedShape r110 = MaterialTheme.INSTANCE.getShapes(r4, 6).getLarge();
        r8 = r8 & (-234881025);
    L233:
        if ((r59 & 512) == 0) goto L235;
        float r3 = BottomSheetScaffoldDefaults.INSTANCE.m2223getSheetElevationD9Ej5fM();
        r8 = r8 & (-1879048193);
    L237:
        if ((r59 & 1024) == 0) goto L239;
        r22 = r22 & (-15);
        long r111 = MaterialTheme.INSTANCE.getColors(r4, 6).m2281getSurface0d7_KjU();
    L241:
        if ((r59 & 2048) == 0) goto L243;
        long r112 = ColorsKt.m2295contentColorForek8zF_U(r111, r4, r22 & 14);
        r22 = r22 & (-113);
    L244:
        int r6 = r22;
        r39 = r2;
        if ((r59 & 4096) == 0) goto L247;
        float r21 = BottomSheetScaffoldDefaults.INSTANCE.m2224getSheetPeekHeightD9Ej5fM();
        r6 = r6 & (-897);
    L248:
        float r47 = r21;
        if ((r59 & 8192) == 0) goto L251;
        r5 = MaterialTheme.INSTANCE.getColors(r4, 6).m2270getBackground0d7_KjU();
        int r24 = r6 & (-7169);
    L253:
        if ((r59 & 16384) == 0) goto L255;
        long r113 = ColorsKt.m2295contentColorForek8zF_U(r5, r4, (r24 >> 9) & 14);
        r24 = r24 & (-57345);
        long r27 = r113;
    L256:
        long r114 = r5;
        long r28 = r111;
        r15 = r15;
        int r115 = r8;
    L210:
        int r29 = r24;
        Function2<? super Composer, ? super Integer, Unit> r30 = r39;
        r4.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L261;
        ComposerKt.traceEventStart(194495313, r115, r29, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:336)");
    L261:
        Modifier r31 = SizeKt.fillMaxSize$default(r12, 0.0f, 1, null);
        float r49 = r47;
        long r410 = r28;
        Function2<? super Composer, ? super Integer, Unit> r411 = r10;
        BottomSheetScaffoldState r310 = r13;
        boolean r412 = r15;
        long r413 = r112;
        float r34 = r3;
        Function2 r35 = ComposableLambdaKt.rememberComposableLambda(-747577963, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1(r310, r30, r411, r49, r18, r55, r412, r110, r3, r410, r413, r36, r7), r4, 54);
        int r52 = r29 >> 3;
        long r311 = r114;
        long r414 = r27;
        SurfaceKt.m2514SurfaceFjzlyU(r31, null, r311, r414, null, 0.0f, r35, r4, (r52 & 7168) | ((r52 & 896) | 1572864), 50);
        Composer r54 = r4;
        if (ComposerKt.isTraceInProgress() == false) goto L264;
        ComposerKt.traceEventEnd();
    L264:
        final Function2<? super Composer, ? super Integer, Unit> r60 = r30;
        final BottomSheetScaffoldState r61 = r13;
        final boolean r62 = r15;
        final long r116 = r414;
        final long r117 = r413;
        final float r118 = r49;
        final Function2<? super Composer, ? super Integer, Unit> r63 = r10;
        final float r119 = r34;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r64 = r7;
        final int r65 = r18;
        final Shape r66 = r110;
        final Modifier r67 = r12;
        final long r120 = r410;
        final long r121 = r311;
    L266:
        ScopeUpdateScope r68 = r54.endRestartGroup();
        if (r68 == null) goto L270;
        r68.updateScope(new BottomSheetScaffoldKt$$ExternalSyntheticLambda9(r36, r67, r61, r60, r64, r63, r65, r62, r66, r119, r120, r117, r118, r121, r116, r55, r57, r58, r59));
        return;
    L270:
        return;
    L255:
        r27 = r53;
        goto L256
    L251:
        r24 = r6;
        goto L253
    L247:
        r21 = r50;
        goto L248
    L243:
        r112 = r48;
        goto L244
    L239:
        r111 = r46;
        goto L241
    L235:
        r3 = r45;
        goto L237
    L231:
        r110 = r44;
        goto L233
    L225:
        r18 = r11;
        goto L226
    L218:
        r2 = r39;
        goto L219
    L183:
        if (r4.getDefaultsInvalid() == true) goto L211;
        r4.skipToGroupEnd();
        if ((r59 & 4) == 0) goto L189;
        r8 = r8 & (-897);
    L189:
        if ((r59 & 256) == 0) goto L192;
        r8 = r8 & (-234881025);
    L192:
        if ((r59 & 512) == 0) goto L195;
        r8 = r8 & (-1879048193);
    L195:
        if ((r59 & 1024) == 0) goto L198;
        r22 = r22 & (-15);
    L198:
        if ((r59 & 2048) == 0) goto L200;
        r22 = r22 & (-113);
    L200:
        r24 = r22;
        if ((r59 & 4096) == 0) goto L204;
        r24 = r24 & (-897);
    L204:
        if ((r59 & 8192) == 0) goto L207;
        r24 = r24 & (-7169);
    L207:
        if ((r59 & 16384) == 0) goto L209;
        r24 = r24 & (-57345);
    L209:
        r3 = r45;
        r112 = r48;
        r47 = r50;
        r27 = r53;
        r114 = r5;
        r115 = r8;
        r18 = r11;
        r110 = r44;
        r28 = r46;
        goto L210
    L265:
        r54 = r4;
        r54.skipToGroupEnd();
        r60 = r39;
        r66 = r44;
        r116 = r53;
        r121 = r5;
        r64 = r7;
        r63 = r10;
        r65 = r11;
        r67 = r12;
        r61 = r13;
        r62 = r15;
        r119 = r45;
        r120 = r46;
        r117 = r48;
        r118 = r50;
        goto L266
    L174:
        if ((r22 & 74899) != 74898) goto L177;
        r1 = false;
        goto L179
    L165:
        if ((r58 & 196608) != 0) goto L172;
        if (r4.changedInstance(r55) == false) goto L169;
        int r69 = 131072;
    L170:
        r22 = r22 | r69;
        goto L172
    L169:
        r69 = 65536;
        goto L170
    L145:
        if (r4.changed(r5) == false) goto L147;
    L149:
        r5 = r51;
        goto L151
    L132:
        if ((r59 & 4096) != 0) goto L137;
        if (r4.changed(r50) == false) goto L137;
        int r210 = 256;
    L138:
        r22 = r511 | r210;
    L137:
        r210 = 128;
        goto L138
    L112:
        if ((r59 & 1024) == 0) goto L114;
    L116:
        int r211 = 2;
    L117:
        r0 = r58 | r211;
        goto L120
    L114:
        if (r4.changed(r46) == false) goto L116;
        r211 = 4;
        goto L117
    L80:
        r15 = r43;
        if ((r57 & 12582912) != 0) goto L88;
        if (r4.changed(r15) == false) goto L85;
        int r312 = 8388608;
    L86:
        r8 = r8 | r312;
        goto L88
    L85:
        r312 = 4194304;
        goto L86
    L70:
        r11 = r42;
        if ((r57 & 1572864) != 0) goto L77;
        if (r4.changed(r11) == false) goto L75;
        int r212 = 1048576;
    L76:
        r8 = r8 | r212;
        goto L77
    L75:
        r212 = 524288;
        goto L76
    L60:
        r10 = r41;
        if ((r57 & 196608) != 0) goto L67;
        if (r4.changedInstance(r10) == false) goto L65;
        int r213 = 131072;
    L66:
        r8 = r8 | r213;
        goto L67
    L65:
        r213 = 65536;
        goto L66
    L50:
        if ((r57 & 24576) != 0) goto L56;
        r7 = r40;
        if (r4.changedInstance(r7) == false) goto L54;
        int r214 = 16384;
    L55:
        r8 = r8 | r214;
        goto L57
    L54:
        r214 = 8192;
        goto L55
    L39:
        if ((r57 & 3072) != 0) goto L46;
        if (r4.changedInstance(r39) == false) goto L43;
        int r122 = 2048;
    L44:
        r8 = r8 | r122;
        goto L46
    L43:
        r122 = 1024;
        goto L44
    L27:
        if ((r59 & 4) != 0) goto L31;
        r13 = r38;
        if (r4.changed(r13) == false) goto L32;
        int r123 = 256;
    L33:
        r8 = r8 | r123;
    L32:
        r123 = 128;
        goto L33
    L31:
        r13 = r38;
        goto L32
    L17:
        if ((r57 & 48) != 0) goto L23;
        r12 = r37;
        if (r4.changed(r12) == false) goto L21;
        int r124 = 32;
    L22:
        r8 = r8 | r124;
        goto L25
    L21:
        r124 = 16;
        goto L22
    L6:
        if ((r57 & 6) == 0) goto L8;
        r8 = r57;
        goto L13
    L8:
        if (r4.changedInstance(r36) == false) goto L10;
        int r70 = 4;
    L11:
        r8 = r70 | r57;
        goto L13
    L10:
        r70 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: BottomSheet-dAqlCkY, reason: not valid java name */
    private static final void m2229BottomSheetdAqlCkY(final BottomSheetState r27, final boolean r28, final Shape r29, final float r30, final long r31, final long r33, final float r35, Modifier r36, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r37, Composer r38, final int r39, final int r40) {
        Composer r2 = r38.startRestartGroup(-426833549);
        ComposerKt.sourceInformation(r2, "C(BottomSheet)N(state,sheetGesturesEnabled,sheetShape,sheetElevation:c#ui.unit.Dp,sheetBackgroundColor:c#ui.graphics.Color,sheetContentColor:c#ui.graphics.Color,sheetPeekHeight:c#ui.unit.Dp,modifier,content)388@16491L24,389@16557L7,392@16705L816,415@17745L893,440@18802L29,390@16597L2241:BottomSheetScaffold.kt#jmzs0o");
        if ((r40 & 1) == 0) goto L6;
        int r3 = r39 | 6;
    L14:
        if ((r40 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L25:
        if ((r40 & 4) == 0) goto L28;
        r3 = r3 | 384;
    L36:
        if ((r40 & 8) == 0) goto L39;
        r3 = r3 | 3072;
    L47:
        if ((r40 & 16) == 0) goto L50;
        r3 = r3 | 24576;
    L57:
        if ((r40 & 32) == 0) goto L60;
        r3 = r3 | 196608;
    L67:
        if ((r40 & 64) == 0) goto L70;
        r3 = r3 | 1572864;
    L76:
        int r8 = r40 & 128;
        if (r8 == 0) goto L79;
        r3 = r3 | 12582912;
        int r23 = 1572864;
        final Modifier r10 = r36;
    L87:
        if ((r40 & 256) == 0) goto L90;
        r3 = r3 | 100663296;
    L97:
        if ((38347923 & r3) == 38347922) goto L99;
        boolean r0 = true;
    L101:
        if (r2.shouldExecute(r0, r3 & 1) == false) goto L131;
        if (r8 == 0) goto L105;
        r10 = (Modifier) Modifier.Companion;
    L105:
        if (ComposerKt.isTraceInProgress() == false) goto L107;
        ComposerKt.traceEventStart(-426833549, r3, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:387)");
    L107:
        ComposerKt.sourceInformationMarkerStart(r2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r2, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r1 = r2.rememberedValue();
        if (r1 != Composer.Companion.getEmpty()) goto L110;
        r1 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r2);
        r2.updateRememberedValue(r1);
    L110:
        final CoroutineScope r4 = (CoroutineScope) r1;
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        CompositionLocal r5 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r6 = r2.consume(r5);
        ComposerKt.sourceInformationMarkerEnd(r2);
        final float r7 = ((Density) r6).toPx-0680j_4(r35);
        AnchoredDraggableState<BottomSheetValue> r9 = r27.getAnchoredDraggableState$material();
        Orientation r11 = Orientation.Vertical;
        int r26 = r3;
        ComposerKt.sourceInformationMarkerStart(r2, 2129839619, "CC(remember):BottomSheetScaffold.kt#9igjgp");
        boolean r12 = r2.changed(r7);
        int r13 = r26 & 14;
        if (r13 != 4) goto L113;
        boolean r14 = true;
    L114:
        boolean r15 = r12 | r14;
        Object r16 = r2.rememberedValue();
        if (r15 == false) goto L117;
    L118:
        r16 = new BottomSheetScaffoldKt$$ExternalSyntheticLambda6(r27, r7);
        r2.updateRememberedValue(r16);
    L119:
        ComposerKt.sourceInformationMarkerEnd(r2);
        Modifier r17 = AnchoredDraggableKt.anchoredDraggable$default(AnchoredDraggableKt.draggableAnchors(r10, r9, r11, (Function2) r16), r27.getAnchoredDraggableState$material(), Orientation.Vertical, r28, false, null, false, 56, null);
        ComposerKt.sourceInformationMarkerStart(r2, 2129872976, "CC(remember):BottomSheetScaffold.kt#9igjgp");
        if (r13 != 4) goto L122;
        boolean r18 = true;
    L123:
        boolean r19 = r18 | r2.changedInstance(r4);
        Object r20 = r2.rememberedValue();
        if (r19 == false) goto L126;
    L127:
        r20 = new BottomSheetScaffoldKt$$ExternalSyntheticLambda7(r27, r4);
        r2.updateRememberedValue(r20);
    L128:
        ComposerKt.sourceInformationMarkerEnd(r2);
        int r21 = r26 >> 6;
        int r24 = (((((r26 >> 3) & 112) | r23) | (r21 & 896)) | (r21 & 7168)) | (458752 & (r26 << 6));
        Composer r25 = r2;
        SurfaceKt.m2514SurfaceFjzlyU(SemanticsModifierKt.semantics$default(r17, false, (Function1) r20, 1, null), r29, r31, r33, null, r30, ComposableLambdaKt.rememberComposableLambda(1065607095, true, new BottomSheetScaffoldKt$BottomSheet$3(r37), r2, 54), r25, r24, 16);
        if (ComposerKt.isTraceInProgress() == false) goto L132;
        ComposerKt.traceEventEnd();
    L132:
        ScopeUpdateScope r110 = r25.endRestartGroup();
        if (r110 == null) goto L136;
        r110.updateScope(new BottomSheetScaffoldKt$$ExternalSyntheticLambda8(r27, r28, r29, r30, r31, r33, r35, r10, r37, r39, r40));
        return;
    L136:
        return;
    L126:
        if (r20 != Composer.Companion.getEmpty()) goto L128;
    L122:
        r18 = false;
        goto L123
    L117:
        if (r16 != Composer.Companion.getEmpty()) goto L119;
    L113:
        r14 = false;
        goto L114
    L131:
        r25 = r2;
        r25.skipToGroupEnd();
        goto L132
    L99:
        r0 = false;
        goto L101
    L90:
        if ((r39 & 100663296) != 0) goto L97;
        if (r2.changedInstance(r37) == false) goto L94;
        int r22 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L95:
        r3 = r3 | r22;
        goto L97
    L94:
        r22 = 33554432;
        goto L95
    L79:
        r23 = 1572864;
        r10 = r36;
        if ((r39 & 12582912) != 0) goto L87;
        if (r2.changed(r10) == false) goto L84;
        int r111 = 8388608;
    L85:
        r3 = r3 | r111;
        goto L87
    L84:
        r111 = 4194304;
        goto L85
    L70:
        if ((r39 & 1572864) != 0) goto L76;
        if (r2.changed(r35) == false) goto L74;
        int r32 = 1048576;
    L75:
        r3 = r3 | r32;
        goto L76
    L74:
        r32 = 524288;
        goto L75
    L60:
        if ((r39 & 196608) != 0) goto L67;
        if (r2.changed(r33) == false) goto L64;
        int r34 = 131072;
    L65:
        r3 = r3 | r34;
        goto L67
    L64:
        r34 = 65536;
        goto L65
    L50:
        if ((r39 & 24576) != 0) goto L57;
        if (r2.changed(r31) == false) goto L54;
        int r41 = 16384;
    L55:
        r3 = r3 | r41;
        goto L57
    L54:
        r41 = 8192;
        goto L55
    L39:
        if ((r39 & 3072) != 0) goto L47;
        if (r2.changed(r30) == false) goto L43;
        int r42 = 2048;
    L44:
        r3 = r3 | r42;
        goto L47
    L43:
        r42 = 1024;
        goto L44
    L28:
        if ((r39 & 384) != 0) goto L36;
        if (r2.changed(r29) == false) goto L32;
        int r43 = 256;
    L33:
        r3 = r3 | r43;
        goto L36
    L32:
        r43 = 128;
        goto L33
    L17:
        if ((r39 & 48) != 0) goto L25;
        if (r2.changed(r28) == false) goto L21;
        int r44 = 32;
    L22:
        r3 = r3 | r44;
        goto L25
    L21:
        r44 = 16;
        goto L22
    L6:
        if ((r39 & 6) == 0) goto L8;
        r3 = r39;
        goto L14
    L8:
        if (r2.changed(r27) == false) goto L10;
        int r45 = 4;
    L11:
        r3 = r45 | r39;
        goto L14
    L10:
        r45 = 2;
        goto L11
    }

    private static final Pair BottomSheet_dAqlCkY$lambda$10$lambda$9(BottomSheetState r4, final float r5, IntSize r6, Constraints r7) {
        final int r8 = Constraints.getMaxHeight-impl(r7.unbox-impl());
        final float r9 = (int) (r6.unbox-impl() & 4294967295L);
        DraggableAnchors r10 = AnchoredDraggableKt.DraggableAnchors(new BottomSheetScaffoldKt$$ExternalSyntheticLambda0(r8, r5, r9));
        int r11 = WhenMappings.$EnumSwitchMapping$0[r4.getAnchoredDraggableState$material().getTargetValue().ordinal()];
        if (r11 != 1) goto L5;
        BottomSheetValue r12 = BottomSheetValue.Collapsed;
    L14:
        return TuplesKt.to(r10, r12);
    L5:
        if (r11 != 2) goto L11;
        if (r10.hasAnchorFor(BottomSheetValue.Expanded) == false) goto L9;
        r12 = BottomSheetValue.Expanded;
        goto L14
    L9:
        r12 = BottomSheetValue.Collapsed;
        goto L14
    L11:
        throw new NoWhenBranchMatchedException();
    }

    private static final Unit BottomSheet_dAqlCkY$lambda$10$lambda$9$lambda$8(int r2, float r3, float r4, DraggableAnchorsConfig r5) {
        float r6 = r2;
        r5.at(BottomSheetValue.Collapsed, r6 - r3);
        if (r4 <= 0.0f) goto L9;
        if (r4 == r3) goto L9;
        r5.at(BottomSheetValue.Expanded, r6 - r4);
    L9:
        return Unit.INSTANCE;
    }

    private static final Unit BottomSheet_dAqlCkY$lambda$14$lambda$13(final BottomSheetState r3, final CoroutineScope r4, SemanticsPropertyReceiver r5) {
        if (r3.getAnchoredDraggableState$material().getAnchors().getSize() <= 1) goto L9;
        if (r3.isCollapsed() == false) goto L7;
        SemanticsPropertiesKt.expand$default(r5, null, new BottomSheetScaffoldKt$$ExternalSyntheticLambda3(r3, r4), 1, null);
        goto L9
    L7:
        SemanticsPropertiesKt.collapse$default(r5, null, new BottomSheetScaffoldKt$$ExternalSyntheticLambda4(r3, r4), 1, null);
    L9:
        return Unit.INSTANCE;
    }

    private static final boolean BottomSheet_dAqlCkY$lambda$14$lambda$13$lambda$11(BottomSheetState r8, CoroutineScope r9) {
        if (((Boolean) r8.getAnchoredDraggableState$material().getConfirmValueChange$material().invoke(BottomSheetValue.Expanded)).booleanValue() == false) goto L7;
        BuildersKt.launch$default(r9, null, null, new BottomSheetScaffoldKt$BottomSheet$2$1$1$1(r8, null), 3, null);
        return true;
    L7:
        return true;
    }

    private static final boolean BottomSheet_dAqlCkY$lambda$14$lambda$13$lambda$12(BottomSheetState r8, CoroutineScope r9) {
        if (((Boolean) r8.getAnchoredDraggableState$material().getConfirmValueChange$material().invoke(BottomSheetValue.Collapsed)).booleanValue() == false) goto L7;
        BuildersKt.launch$default(r9, null, null, new BottomSheetScaffoldKt$BottomSheet$2$1$2$1(r8, null), 3, null);
        return true;
    L7:
        return true;
    }

    /* JADX INFO: renamed from: BottomSheetScaffoldLayout-HJHHjMs, reason: not valid java name */
    private static final void m2231BottomSheetScaffoldLayoutHJHHjMs(final Function2<? super Composer, ? super Integer, Unit> r18, final Function2<? super Composer, ? super Integer, Unit> r19, final Function2<? super Composer, ? super Integer, Unit> r20, final Function2<? super Composer, ? super Integer, Unit> r21, final Function2<? super Composer, ? super Integer, Unit> r22, final float r23, final Function0<Float> r24, final int r25, final BottomSheetState r26, Composer r27, final int r28) {
        Composer r11 = r27.startRestartGroup(757616750);
        ComposerKt.sourceInformation(r11, "C(BottomSheetScaffoldLayout)N(topBar,body,bottomSheet,floatingActionButton,snackbarHost,sheetPeekHeight:c#ui.unit.Dp,sheetOffset,floatingActionButtonPosition:c#material.FabPosition,sheetState)479@20010L2783,470@19764L3029:BottomSheetScaffold.kt#jmzs0o");
        if ((r28 & 6) == 0) goto L5;
        int r12 = r28;
    L11:
        if ((r28 & 48) != 0) goto L18;
        if (r11.changedInstance(r19) == false) goto L15;
        int r15 = 32;
    L16:
        r12 = r12 | r15;
        goto L18
    L15:
        r15 = 16;
    L18:
        if ((r28 & 384) != 0) goto L25;
        if (r11.changedInstance(r20) == false) goto L22;
        int r16 = 256;
    L23:
        r12 = r12 | r16;
        goto L25
    L22:
        r16 = 128;
    L25:
        if ((r28 & 3072) != 0) goto L32;
        if (r11.changedInstance(r21) == false) goto L29;
        int r17 = 2048;
    L30:
        r12 = r12 | r17;
        goto L32
    L29:
        r17 = 1024;
    L32:
        if ((r28 & 24576) != 0) goto L39;
        if (r11.changedInstance(r22) == false) goto L36;
        int r110 = 16384;
    L37:
        r12 = r12 | r110;
        goto L39
    L36:
        r110 = 8192;
    L39:
        if ((196608 & r28) != 0) goto L46;
        if (r11.changed(r23) == false) goto L43;
        int r111 = 131072;
    L44:
        r12 = r12 | r111;
        goto L46
    L43:
        r111 = 65536;
    L46:
        if ((1572864 & r28) != 0) goto L53;
        if (r11.changedInstance(r24) == false) goto L50;
        int r112 = 1048576;
    L51:
        r12 = r12 | r112;
        goto L53
    L50:
        r112 = 524288;
    L53:
        if ((12582912 & r28) != 0) goto L60;
        if (r11.changed(r25) == false) goto L57;
        int r113 = 8388608;
    L58:
        r12 = r12 | r113;
        goto L60
    L57:
        r113 = 4194304;
    L60:
        if ((100663296 & r28) == 0) goto L62;
    L66:
        boolean r114 = true;
        if ((38347923 & r12) == 38347922) goto L69;
        boolean r13 = true;
    L71:
        if (r11.shouldExecute(r13, r12 & 1) == true) goto L73;
        r11.skipToGroupEnd();
    L125:
        ScopeUpdateScope r14 = r11.endRestartGroup();
        if (r14 == null) goto L129;
        r14.updateScope(new BottomSheetScaffoldKt$$ExternalSyntheticLambda5(r18, r19, r20, r21, r22, r23, r24, r25, r26, r28));
        return;
    L129:
        return;
    L73:
        if (ComposerKt.isTraceInProgress() == false) goto L75;
        ComposerKt.traceEventStart(757616750, r12, -1, "androidx.compose.material.BottomSheetScaffoldLayout (BottomSheetScaffold.kt:469)");
    L75:
        Function2[] r0 = new Function2[5];
        if (r18 != null) goto L78;
        Function2<? super Composer, ? super Integer, Unit> r115 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.m2300getLambda$505419337$material();
    L79:
        r0[0] = r115;
        r0[1] = r19;
        r0[2] = r20;
        if (r21 != null) goto L82;
        Function2<? super Composer, ? super Integer, Unit> r116 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.getLambda$687232378$material();
    L83:
        r0[3] = r116;
        r0[4] = r22;
        List r1 = CollectionsKt.listOf(r0);
        ComposerKt.sourceInformationMarkerStart(r11, -2074718739, "CC(remember):BottomSheetScaffold.kt#9igjgp");
        if ((3670016 & r12) != 1048576) goto L86;
        boolean r117 = true;
    L88:
        if ((29360128 & r12) != 8388608) goto L90;
        boolean r118 = true;
    L91:
        boolean r119 = r117 | r118;
        if ((458752 & r12) != 131072) goto L94;
        boolean r120 = true;
    L95:
        boolean r121 = r119 | r120;
        if ((r12 & 234881024) == 67108864) goto L99;
        r114 = false;
    L99:
        boolean r122 = r121 | r114;
        BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1 r123 = r11.rememberedValue();
        if (r122 == false) goto L102;
    L103:
        r123 = new BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1(r24, r25, r23, r26);
        r11.updateRememberedValue(r123);
    L104:
        MultiContentMeasurePolicy r124 = (MultiContentMeasurePolicy) r123;
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerStart(r11, 1399185516, "CC(Layout)P(!1,2)168@6883L62,165@6769L182:Layout.kt#80mrfh");
        Modifier r125 = Modifier.Companion;
        Function2 r2 = LayoutKt.combineAsVirtualLayouts(r1);
        ComposerKt.sourceInformationMarkerStart(r11, -290764973, "CC(remember):Layout.kt#9igjgp");
        boolean r126 = r11.changed(r124);
        Object r127 = r11.rememberedValue();
        if (r126 == false) goto L107;
    L108:
        r127 = MultiContentMeasurePolicyKt.createMeasurePolicy(r124);
        r11.updateRememberedValue(r127);
    L109:
        MeasurePolicy r128 = (MeasurePolicy) r127;
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerStart(r11, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r129 = ComposablesKt.getCurrentCompositeKeyHash(r11, 0);
        CompositionLocalMap r130 = r11.getCurrentCompositionLocalMap();
        Modifier r131 = ComposedModifierKt.materializeModifier(r11, r125);
        Function0 r3 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r11, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r11.getApplier() instanceof Applier) == true) goto L112;
        ComposablesKt.invalidApplier();
    L112:
        r11.startReusableNode();
        if (r11.getInserting() == false) goto L115;
        r11.createNode(r3);
    L116:
        Composer r4 = Updater.constructor-impl(r11);
        Updater.set-impl(r4, r128, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r4, r130, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r4.getInserting() == false) goto L119;
    L120:
        r4.updateRememberedValue(Integer.valueOf(r129));
        r4.apply(Integer.valueOf(r129), r5);
    L121:
        Updater.set-impl(r4, r131, ComposeUiNode.Companion.getSetModifier());
        r2.invoke(r11, 0);
        r11.endNode();
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        ComposerKt.sourceInformationMarkerEnd(r11);
        if (ComposerKt.isTraceInProgress() == false) goto L125;
        ComposerKt.traceEventEnd();
        goto L125
    L119:
        if (Intrinsics.areEqual(r4.rememberedValue(), Integer.valueOf(r129)) == true) goto L121;
    L115:
        r11.useNode();
        goto L116
    L107:
        if (r127 != Composer.Companion.getEmpty()) goto L109;
    L102:
        if (r123 != Composer.Companion.getEmpty()) goto L104;
    L94:
        r120 = false;
        goto L95
    L90:
        r118 = false;
        goto L91
    L86:
        r117 = false;
        goto L88
    L82:
        r116 = r21;
        goto L83
    L78:
        r115 = r18;
        goto L79
    L69:
        r13 = false;
        goto L71
    L62:
        if (r11.changed(r26) == false) goto L64;
        int r132 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L65:
        r12 = r12 | r132;
        goto L66
    L64:
        r132 = 33554432;
        goto L65
    L5:
        if (r11.changedInstance(r18) == false) goto L7;
        int r133 = 4;
    L8:
        r12 = r133 | r28;
        goto L11
    L7:
        r133 = 2;
        goto L8
    }

    private static final NestedScrollConnection ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(AnchoredDraggableState<?> r1, Orientation r2) {
        return new AnonymousClass1(r1, r2);
    }

    static {
        FabSpacing = Dp.constructor-impl(16);
        BottomSheetScaffoldPositionalThreshold = Dp.constructor-impl(56);
        BottomSheetScaffoldVelocityThreshold = Dp.constructor-impl(125);
    }
}
