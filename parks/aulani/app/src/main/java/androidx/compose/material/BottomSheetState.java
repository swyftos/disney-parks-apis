package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.unit.Density;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003H\u0007J\u000e\u0010!\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010#J\u0006\u0010%\u001a\u00020\bJ\"\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\bH\u0080@¢\u0006\u0004\b)\u0010*J\u0018\u0010+\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b,\u0010-R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\b8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Landroidx/compose/material/BottomSheetState;", "", "initialValue", "Landroidx/compose/material/BottomSheetValue;", "density", "Landroidx/compose/ui/unit/Density;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "confirmValueChange", "Lkotlin/Function1;", "", "<init>", "(Landroidx/compose/material/BottomSheetValue;Landroidx/compose/ui/unit/Density;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "anchoredDraggableState", "Landroidx/compose/material/AnchoredDraggableState;", "getAnchoredDraggableState$material", "()Landroidx/compose/material/AnchoredDraggableState;", "currentValue", "getCurrentValue", "()Landroidx/compose/material/BottomSheetValue;", "targetValue", "getTargetValue", "isExpanded", "()Z", "isCollapsed", "progress", "getProgress$annotations", "()V", "getProgress", "()F", "from", "to", "expand", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collapse", "requireOffset", "animateTo", "target", "velocity", "animateTo$material", "(Landroidx/compose/material/BottomSheetValue;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapTo", "snapTo$material", "(Landroidx/compose/material/BottomSheetValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BottomSheetState {
    public static final int $stable = 0;
    public static final Companion Companion = null;
    private final AnchoredDraggableState<BottomSheetValue> anchoredDraggableState;

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/material/BottomSheetState$Companion;", "", "<init>", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material/BottomSheetState;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "confirmStateChange", "Lkotlin/Function1;", "Landroidx/compose/material/BottomSheetValue;", "", "density", "Landroidx/compose/ui/unit/Density;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        /* JADX INFO: renamed from: $r8$lambda$DwTvcfRbNT5P-9otiKYDzvnIXZs, reason: not valid java name */
        public static /* synthetic */ BottomSheetValue m2241$r8$lambda$DwTvcfRbNT5P9otiKYDzvnIXZs(SaverScope r0, BottomSheetState r1) {
            return Saver$lambda$0(r0, r1);
        }

        public static /* synthetic */ BottomSheetState $r8$lambda$sWURz6JVjlBv6mb7KzV2Idoax9A(Density r0, AnimationSpec r1, Function1 r2, BottomSheetValue r3) {
            return Saver$lambda$1(r0, r1, r2, r3);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private Companion() {
        }

        public final Saver<BottomSheetState, ?> Saver(final AnimationSpec<Float> r2, final Function1<? super BottomSheetValue, Boolean> r3, final Density r4) {
            return SaverKt.Saver(new BottomSheetState$Companion$$ExternalSyntheticLambda0(), new BottomSheetState$Companion$$ExternalSyntheticLambda1(r4, r2, r3));
        }

        private static final BottomSheetValue Saver$lambda$0(SaverScope r0, BottomSheetState r1) {
            return r1.getAnchoredDraggableState$material().getCurrentValue();
        }

        private static final BottomSheetState Saver$lambda$1(Density r1, AnimationSpec r2, Function1 r3, BottomSheetValue r4) {
            return new BottomSheetState(r4, r1, r2, r3);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$bGiD-hppXKFGFVfv4H8dipWuniU, reason: not valid java name */
    public static /* synthetic */ float m2239$r8$lambda$bGiDhppXKFGFVfv4H8dipWuniU(Density r0) {
        return anchoredDraggableState$lambda$4(r0);
    }

    public static /* synthetic */ float $r8$lambda$ffeqSVeXXuy_XhsJOh9YxiVwAwE(Density r0, float r1) {
        return anchoredDraggableState$lambda$2(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$nZsV7ir1-OQph8OyrKw7cRrLpXE, reason: not valid java name */
    public static /* synthetic */ boolean m2240$r8$lambda$nZsV7ir1OQph8OyrKw7cRrLpXE(BottomSheetValue r0) {
        return _init_$lambda$0(r0);
    }

    static {
        Companion = new Companion(null);
    }

    private static final boolean _init_$lambda$0(BottomSheetValue r0) {
        return true;
    }

    @Deprecated(message = "Please use the progress function to query progress explicitly between targets.", replaceWith = @ReplaceWith(expression = "progress(from = , to = )", imports = {}))
    public static /* synthetic */ void getProgress$annotations() {
    }

    public BottomSheetState(BottomSheetValue r7, final Density r8, AnimationSpec<Float> r9, Function1<? super BottomSheetValue, Boolean> r10) {
        this.anchoredDraggableState = new AnchoredDraggableState(r7, new BottomSheetState$$ExternalSyntheticLambda1(r8), new BottomSheetState$$ExternalSyntheticLambda2(r8), r9, r10);
    }

    public /* synthetic */ BottomSheetState(BottomSheetValue r1, Density r2, AnimationSpec r3, Function1 r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = BottomSheetScaffoldDefaults.INSTANCE.getAnimationSpec();
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = new BottomSheetState$$ExternalSyntheticLambda0();
    L8:
        this(r1, r2, r3, r4);
    }

    public final AnchoredDraggableState<BottomSheetValue> getAnchoredDraggableState$material() {
        return this.anchoredDraggableState;
    }

    private static final float anchoredDraggableState$lambda$2(Density r0, float r1) {
        return r0.toPx-0680j_4(BottomSheetScaffoldKt.access$getBottomSheetScaffoldPositionalThreshold$p());
    }

    private static final float anchoredDraggableState$lambda$4(Density r1) {
        return r1.toPx-0680j_4(BottomSheetScaffoldKt.access$getBottomSheetScaffoldVelocityThreshold$p());
    }

    public final BottomSheetValue getCurrentValue() {
        return this.anchoredDraggableState.getCurrentValue();
    }

    public final BottomSheetValue getTargetValue() {
        return this.anchoredDraggableState.getTargetValue();
    }

    public final boolean isExpanded() {
        if (this.anchoredDraggableState.getCurrentValue() != BottomSheetValue.Expanded) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean isCollapsed() {
        if (this.anchoredDraggableState.getCurrentValue() != BottomSheetValue.Collapsed) goto L6;
        return true;
    L6:
        return false;
    }

    public final float getProgress() {
        return this.anchoredDraggableState.getProgress();
    }

    public final float progress(BottomSheetValue r3, BottomSheetValue r4) {
        float r5 = this.anchoredDraggableState.getAnchors().positionOf(r3);
        float r6 = this.anchoredDraggableState.getAnchors().positionOf(r4);
        float r2 = (RangesKt.coerceIn(this.anchoredDraggableState.getOffset(), Math.min(r5, r6), Math.max(r5, r6)) - r5) / (r6 - r5);
        if (Float.isNaN(r2) == false) goto L7;
        return 1.0f;
    L7:
        return Math.abs(r2);
    }

    public final Object expand(Continuation<? super Unit> r8) {
        if (this.anchoredDraggableState.getAnchors().hasAnchorFor(BottomSheetValue.Expanded) == false) goto L5;
        BottomSheetValue r0 = BottomSheetValue.Expanded;
    L6:
        AnchoredDraggableState<BottomSheetValue> r1 = this.anchoredDraggableState;
        Object r7 = AnchoredDraggableKt.animateTo$default(r1, r0, 0.0f, r8, 2, null);
        if (r7 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L10;
        return r7;
    L10:
        return Unit.INSTANCE;
    L5:
        r0 = BottomSheetValue.Collapsed;
        goto L6
    }

    public final Object collapse(Continuation<? super Unit> r7) {
        Object r6 = AnchoredDraggableKt.animateTo$default(this.anchoredDraggableState, BottomSheetValue.Collapsed, 0.0f, r7, 2, null);
        if (r6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r6;
    L6:
        return Unit.INSTANCE;
    }

    public final float requireOffset() {
        return this.anchoredDraggableState.requireOffset();
    }

    public static /* synthetic */ Object animateTo$material$default(BottomSheetState r0, BottomSheetValue r1, float r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = r0.anchoredDraggableState.getLastVelocity();
    L6:
        return r0.animateTo$material(r1, r2, r3);
    }

    public final Object animateTo$material(BottomSheetValue r1, float r2, Continuation<? super Unit> r3) {
        Object r0 = AnchoredDraggableKt.animateTo(this.anchoredDraggableState, r1, r2, r3);
        if (r0 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r0;
    L6:
        return Unit.INSTANCE;
    }

    public final Object snapTo$material(BottomSheetValue r1, Continuation<? super Unit> r2) {
        Object r0 = AnchoredDraggableKt.snapTo(this.anchoredDraggableState, r1, r2);
        if (r0 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r0;
    L6:
        return Unit.INSTANCE;
    }
}
