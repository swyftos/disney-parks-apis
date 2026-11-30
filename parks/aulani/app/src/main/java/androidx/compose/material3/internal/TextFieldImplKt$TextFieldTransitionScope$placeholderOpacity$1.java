package androidx.compose.material3.internal;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: aulani-dex\classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1 implements Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>> {
    final /* synthetic */ FiniteAnimationSpec<Float> $fastOpacityTransitionSpec;
    final /* synthetic */ FiniteAnimationSpec<Float> $slowOpacityTransitionSpec;

    public TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1(FiniteAnimationSpec<Float> finiteAnimationSpec, FiniteAnimationSpec<Float> finiteAnimationSpec2) {
        this.$fastOpacityTransitionSpec = finiteAnimationSpec;
        this.$slowOpacityTransitionSpec = finiteAnimationSpec2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((Transition.Segment<InputPhase>) obj, (Composer) obj2, ((Number) obj3).intValue());
    }

    public final FiniteAnimationSpec<Float> invoke(Transition.Segment<InputPhase> segment, Composer composer, int i) {
        FiniteAnimationSpec<Float> finiteAnimationSpec;
        composer.startReplaceGroup(-984009111);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-984009111, i, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:404)");
        }
        if (segment.isTransitioningTo(InputPhase.Focused, InputPhase.UnfocusedEmpty)) {
            finiteAnimationSpec = this.$fastOpacityTransitionSpec;
        } else if (segment.isTransitioningTo(InputPhase.UnfocusedEmpty, InputPhase.Focused) || segment.isTransitioningTo(InputPhase.UnfocusedNotEmpty, InputPhase.UnfocusedEmpty)) {
            finiteAnimationSpec = this.$slowOpacityTransitionSpec;
        } else {
            finiteAnimationSpec = this.$fastOpacityTransitionSpec;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return finiteAnimationSpec;
    }
}
