package androidx.compose.material;

import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.GestureCancellationException;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.core.view.PointerIconCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SliderKt$sliderTapModifier$2$1$1 implements PointerInputEventHandler {
    final /* synthetic */ DraggableState $draggableState;
    final /* synthetic */ State<Function1<Float, Unit>> $gestureEndAction;
    final /* synthetic */ boolean $isRtl;
    final /* synthetic */ float $maxPx;
    final /* synthetic */ MutableState<Float> $pressOffset;
    final /* synthetic */ State<Float> $rawOffset;
    final /* synthetic */ CoroutineScope $scope;

    /* JADX INFO: renamed from: androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "pos", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$1", f = "Slider.kt", i = {}, l = {PointerIconCompat.TYPE_VERTICAL_TEXT}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRtl;
        final /* synthetic */ float $maxPx;
        final /* synthetic */ MutableState<Float> $pressOffset;
        final /* synthetic */ State<Float> $rawOffset;
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(boolean r1, float r2, MutableState<Float> r3, State<Float> r4, Continuation<? super AnonymousClass1> r5) {
            this.$isRtl = r1;
            this.$maxPx = r2;
            this.$pressOffset = r3;
            this.$rawOffset = r4;
            super(3, r5);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4, Object r5) {
            return m2485invoked4ec7I((PressGestureScope) r3, ((Offset) r4).unbox-impl(), (Continuation) r5);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m2485invoked4ec7I(PressGestureScope r7, long r8, Continuation<? super Unit> r10) {
            AnonymousClass1 r0 = new AnonymousClass1(this.$isRtl, this.$maxPx, this.$pressOffset, this.$rawOffset, r10);
            r0.L$0 = r7;
            r0.J$0 = r8;
            return r0.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v8 */
        public final Object invokeSuspend(Object r7) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L9;
            if (r1 != 1) goto L8;
            ResultKt.throwOnFailure(r7);     // Catch: GestureCancellationException -> L17
            AnonymousClass1 this = this;
        L20:
        L19:
            return Unit.INSTANCE;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            ResultKt.throwOnFailure(r7);
            PressGestureScope r8 = (PressGestureScope) this.L$0;
            long r3 = this.J$0;
            if (this.$isRtl == false) goto L12;
            float r2 = this.$maxPx - Float.intBitsToFloat((int) (r3 >> 32));
        L13:
            this.$pressOffset.setValue(Boxing.boxFloat(r2 - ((Number) this.$rawOffset.getValue()).floatValue()));
            this.label = 1;     // Catch: GestureCancellationException -> L17
            Object r6 = r8.awaitRelease((Continuation) this);     // Catch: GestureCancellationException -> L17
            this = r6;
            if (r6 != r0) goto L20;
            return r0;
        L12:
            r2 = Float.intBitsToFloat((int) (r3 >> 32));
        L17:
            this.$pressOffset.setValue(Boxing.boxFloat(0.0f));
            goto L19
        }
    }

    public static /* synthetic */ Unit $r8$lambda$7LPKa0QB_Ek2bkRASddFlqXOGQU(CoroutineScope r0, DraggableState r1, State r2, Offset r3) {
        return invoke$lambda$0(r0, r1, r2, r3);
    }

    SliderKt$sliderTapModifier$2$1$1(boolean r1, float r2, MutableState<Float> r3, State<Float> r4, CoroutineScope r5, DraggableState r6, State<? extends Function1<? super Float, Unit>> r7) {
        this.$isRtl = r1;
        this.$maxPx = r2;
        this.$pressOffset = r3;
        this.$rawOffset = r4;
        this.$scope = r5;
        this.$draggableState = r6;
        this.$gestureEndAction = r7;
    }

    public final Object invoke(PointerInputScope r10, Continuation<? super Unit> r11) {
        AnonymousClass1 r4 = new AnonymousClass1(this.$isRtl, this.$maxPx, this.$pressOffset, this.$rawOffset, null);
        final CoroutineScope r0 = this.$scope;
        final DraggableState r1 = this.$draggableState;
        final State<Function1<Float, Unit>> r9 = this.$gestureEndAction;
        Object r12 = TapGestureDetectorKt.detectTapGestures$default(r10, null, null, r4, new SliderKt$sliderTapModifier$2$1$1$$ExternalSyntheticLambda0(r0, r1, r9), r11, 3, null);
        if (r12 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r12;
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit invoke$lambda$0(CoroutineScope r7, DraggableState r8, State r9, Offset r10) {
        BuildersKt.launch$default(r7, null, null, new SliderKt$sliderTapModifier$2$1$1$2$1(r8, r9, null), 3, null);
        return Unit.INSTANCE;
    }
}
