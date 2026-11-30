package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: TransformableState.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateBy$3", f = "TransformableState.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
final class TransformableStateKt$animateBy$3 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DelegatingAnimationSpec $animationSpec;
    final /* synthetic */ Ref.ObjectRef<AnimationData> $previousState;
    final /* synthetic */ AnimationData $targetState;
    private /* synthetic */ Object L$0;
    int label;

    public static /* synthetic */ Unit $r8$lambda$Am6EQ8QcMoHXorekjuwVRiea1KI(Ref.ObjectRef r0, TransformScope r1, AnimationScope r2) {
        return invokeSuspend$lambda$0(r0, r1, r2);
    }

    TransformableStateKt$animateBy$3(Ref.ObjectRef<AnimationData> r1, AnimationData r2, DelegatingAnimationSpec r3, Continuation<? super TransformableStateKt$animateBy$3> r4) {
        this.$previousState = r1;
        this.$targetState = r2;
        this.$animationSpec = r3;
        super(2, r4);
    }

    public final Continuation<Unit> create(Object r4, Continuation<?> r5) {
        Continuation<Unit> r0 = new TransformableStateKt$animateBy$3(this.$previousState, this.$targetState, this.$animationSpec, r5);
        r0.L$0 = r4;
        return r0;
    }

    public final Object invoke(TransformScope r1, Continuation<? super Unit> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((TransformScope) r1, (Continuation) r2);
    }

    public final Object invokeSuspend(Object r24) {
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = this.label;
        if (r2 == 0) goto L8;
        if (r2 != 1) goto L7;
        ResultKt.throwOnFailure(r24);
    L12:
        return Unit.INSTANCE;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        ResultKt.throwOnFailure(r24);
        final TransformScope r3 = (TransformScope) this.L$0;
        AnimationState r15 = AnimationStateKt.AnimationState$default(AnimationDataConverter.INSTANCE, this.$previousState.element, TransformableStateKt.access$getZeroAnimationVelocity$p(), 0, 0, false, 56, null);
        AnimationData r4 = this.$targetState;
        DelegatingAnimationSpec r17 = this.$animationSpec;
        final Ref.ObjectRef<AnimationData> r5 = this.$previousState;
        this.label = 1;
        if (SuspendAnimationKt.animateTo$default(r15, r4, r17, false, new TransformableStateKt$animateBy$3$$ExternalSyntheticLambda0(r5, r3), (Continuation) this, 4, null) != r1) goto L12;
        return r1;
    }

    private static final Unit invokeSuspend$lambda$0(Ref.ObjectRef r6, TransformScope r7, AnimationScope r8) {
        if (((AnimationData) r6.element).getZoom() != 0.0f) goto L5;
        float r0 = 1.0f;
    L6:
        float r1 = ((AnimationData) r8.getValue()).getDegrees() - ((AnimationData) r6.element).getDegrees();
        r7.mo600transformByd4ec7I(r0, Offset.minus-MK-Hz9U(((AnimationData) r8.getValue()).m586getOffsetF1C5BW0(), ((AnimationData) r6.element).m586getOffsetF1C5BW0()), r1);
        r6.element = r8.getValue();
        return Unit.INSTANCE;
    L5:
        r0 = ((AnimationData) r8.getValue()).getZoom() / ((AnimationData) r6.element).getZoom();
        goto L6
    }
}
