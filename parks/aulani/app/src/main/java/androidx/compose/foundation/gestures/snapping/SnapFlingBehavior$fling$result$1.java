package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.material.TextFieldImplKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SnapFlingBehavior.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/gestures/snapping/AnimationResult;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", i = {0}, l = {134, TextFieldImplKt.AnimationDuration}, m = "invokeSuspend", n = {"remainingScrollOffset"}, s = {"L$0"})
final class SnapFlingBehavior$fling$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AnimationResult<Float, AnimationVector1D>>, Object> {
    final /* synthetic */ float $initialVelocity;
    final /* synthetic */ Function1<Float, Unit> $onRemainingScrollOffsetUpdate;
    final /* synthetic */ ScrollScope $this_fling;
    Object L$0;
    int label;
    final /* synthetic */ SnapFlingBehavior this$0;

    /* JADX INFO: renamed from: $r8$lambda$G3TX7gnS-QWu7EAS1r8Ck4-BvKE, reason: not valid java name */
    public static /* synthetic */ Unit m782$r8$lambda$G3TX7gnSQWu7EAS1r8Ck4BvKE(Ref.FloatRef r0, Function1 r1, float r2) {
        return invokeSuspend$lambda$4(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$LkhOammxwSciryWhAVUmO1N7BLo(Ref.FloatRef r0, Function1 r1, float r2) {
        return invokeSuspend$lambda$1(r0, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    SnapFlingBehavior$fling$result$1(SnapFlingBehavior r1, float r2, Function1<? super Float, Unit> r3, ScrollScope r4, Continuation<? super SnapFlingBehavior$fling$result$1> r5) {
        this.this$0 = r1;
        this.$initialVelocity = r2;
        this.$onRemainingScrollOffsetUpdate = r3;
        this.$this_fling = r4;
        super(2, r5);
    }

    public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
        return new SnapFlingBehavior$fling$result$1(this.this$0, this.$initialVelocity, this.$onRemainingScrollOffsetUpdate, this.$this_fling, r8);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((CoroutineScope) r1, (Continuation) r2);
    }

    public final Object invoke(CoroutineScope r1, Continuation<? super AnimationResult<Float, AnimationVector1D>> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object r18) {
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = this.label;
        if (r2 == 0) goto L11;
        if (r2 == 1) goto L10;
        if (r2 != 2) goto L9;
        ResultKt.throwOnFailure(r18);
        return r18;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        Ref.FloatRef r3 = (Ref.FloatRef) this.L$0;
        ResultKt.throwOnFailure(r18);
        final Ref.FloatRef r5 = r3;
        Object r4 = r18;
    L17:
        AnimationState r6 = (AnimationState) r4;
        float r7 = SnapFlingBehavior.access$getSnapLayoutInfoProvider$p(this.this$0).calculateSnapOffset(((Number) r6.getVelocity()).floatValue());
        if (Float.isNaN(r7) == false) goto L20;
        InlineClassHelperKt.throwIllegalStateException("calculateSnapOffset returned NaN. Please use a valid value.");
    L20:
        r5.element = r7;
        ScrollScope r8 = this.$this_fling;
        float r9 = r5.element;
        float r10 = r5.element;
        AnimationState r11 = AnimationStateKt.copy$default(r6, 0.0f, 0.0f, 0, 0, false, 30, null);
        AnimationSpec r12 = SnapFlingBehavior.access$getSnapAnimationSpec$p(this.this$0);
        final Function1<Float, Unit> r13 = this.$onRemainingScrollOffsetUpdate;
        this.L$0 = null;
        this.label = 2;
        Object r0 = SnapFlingBehaviorKt.access$animateWithTarget(r8, r9, r10, r11, r12, new SnapFlingBehavior$fling$result$1$$ExternalSyntheticLambda1(r5, r13), (Continuation) this);
        if (r0 != r1) goto L23;
    L22:
        return r1;
    L23:
        return r0;
    L11:
        ResultKt.throwOnFailure(r18);
        float r14 = DecayAnimationSpecKt.calculateTargetValue(SnapFlingBehavior.access$getDecayAnimationSpec$p(this.this$0), 0.0f, this.$initialVelocity);
        float r15 = SnapFlingBehavior.access$getSnapLayoutInfoProvider$p(this.this$0).calculateApproachOffset(this.$initialVelocity, r14);
        if (Float.isNaN(r15) == false) goto L14;
        InlineClassHelperKt.throwIllegalStateException("calculateApproachOffset returned NaN. Please use a valid value.");
    L14:
        r5 = new Ref.FloatRef();
        r5.element = Math.abs(r15) * Math.signum(this.$initialVelocity);
        this.$onRemainingScrollOffsetUpdate.invoke(Boxing.boxFloat(r5.element));
        SnapFlingBehavior r16 = this.this$0;
        ScrollScope r17 = this.$this_fling;
        float r19 = r5.element;
        float r110 = this.$initialVelocity;
        final Function1<Float, Unit> r20 = this.$onRemainingScrollOffsetUpdate;
        this.L$0 = r5;
        this.label = 1;
        r4 = SnapFlingBehavior.access$tryApproach(r16, r17, r19, r110, new SnapFlingBehavior$fling$result$1$$ExternalSyntheticLambda0(r5, r20), (Continuation) this);
        if (r4 != r1) goto L17;
        goto L17
    }

    private static final Unit invokeSuspend$lambda$1(Ref.FloatRef r1, Function1 r2, float r3) {
        r1.element -= r3;
        r2.invoke(Float.valueOf(r1.element));
        return Unit.INSTANCE;
    }

    private static final Unit invokeSuspend$lambda$4(Ref.FloatRef r1, Function1 r2, float r3) {
        r1.element -= r3;
        r2.invoke(Float.valueOf(r1.element));
        return Unit.INSTANCE;
    }
}
