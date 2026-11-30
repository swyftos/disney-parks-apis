package androidx.compose.foundation.gestures;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: TransformableState.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aS\u0010\u0000\u001a\u00020\u00012K\u0010\u0002\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003\u001aZ\u0010\f\u001a\u00020\u00012K\u0010\u0002\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003H\u0007¢\u0006\u0002\u0010\r\u001a*\u0010\u000e\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00042\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0086@¢\u0006\u0002\u0010\u0012\u001a*\u0010\u0013\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00042\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0086@¢\u0006\u0002\u0010\u0012\u001a,\u0010\u0015\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u0016\u001a\u00020\b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018\u001a\\\u0010\u0019\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00042\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0086@¢\u0006\u0004\b\u001f\u0010 \u001a\u001a\u0010#\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010$\u001a\u001a\u0010%\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010$\u001a\u001c\u0010&\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u0016\u001a\u00020\bH\u0086@¢\u0006\u0004\b'\u0010(\u001a\u001c\u0010)\u001a\u00020\u000b*\u00020\u00012\b\b\u0002\u0010*\u001a\u00020+H\u0086@¢\u0006\u0002\u0010,\"\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"TransformableState", "Landroidx/compose/foundation/gestures/TransformableState;", "onTransformation", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "zoomChange", "Landroidx/compose/ui/geometry/Offset;", "panChange", "rotationChange", "", "rememberTransformableState", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/TransformableState;", "animateZoomBy", "zoomFactor", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "(Landroidx/compose/foundation/gestures/TransformableState;FLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateRotateBy", "degrees", "animatePanBy", "offset", "animatePanBy-ubNVwUQ", "(Landroidx/compose/foundation/gestures/TransformableState;JLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateBy", "panOffset", "rotationDegrees", "zoomAnimationSpec", "panAnimationSpec", "rotationAnimationSpec", "animateBy-Su4bsnU", "(Landroidx/compose/foundation/gestures/TransformableState;FJFLandroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ZeroAnimationVelocity", "Landroidx/compose/foundation/gestures/AnimationData;", "zoomBy", "(Landroidx/compose/foundation/gestures/TransformableState;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rotateBy", "panBy", "panBy-d-4ec7I", "(Landroidx/compose/foundation/gestures/TransformableState;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopTransformation", "terminationPriority", "Landroidx/compose/foundation/MutatePriority;", "(Landroidx/compose/foundation/gestures/TransformableState;Landroidx/compose/foundation/MutatePriority;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TransformableStateKt {
    private static final AnimationData ZeroAnimationVelocity = null;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2, reason: invalid class name */
    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2", f = "TransformableState.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnimationSpec<Float> $animationSpec;
        final /* synthetic */ float $degrees;
        final /* synthetic */ Ref.FloatRef $previous;
        private /* synthetic */ Object L$0;
        int label;

        public static /* synthetic */ Unit $r8$lambda$HNrZnkxOYDgnXHPUE05TNAvu9Zc(Ref.FloatRef r0, TransformScope r1, AnimationScope r2) {
            return invokeSuspend$lambda$0(r0, r1, r2);
        }

        AnonymousClass2(Ref.FloatRef r1, float r2, AnimationSpec<Float> r3, Continuation<? super AnonymousClass2> r4) {
            this.$previous = r1;
            this.$degrees = r2;
            this.$animationSpec = r3;
            super(2, r4);
        }

        public final Continuation<Unit> create(Object r4, Continuation<?> r5) {
            Continuation<Unit> r0 = new AnonymousClass2(this.$previous, this.$degrees, this.$animationSpec, r5);
            r0.L$0 = r4;
            return r0;
        }

        public final Object invoke(TransformScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((TransformScope) r1, (Continuation) r2);
        }

        public final Object invokeSuspend(Object r23) {
            Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r2 = this.label;
            if (r2 == 0) goto L8;
            if (r2 != 1) goto L7;
            ResultKt.throwOnFailure(r23);
        L12:
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r23);
            final TransformScope r3 = (TransformScope) this.L$0;
            AnimationState r14 = AnimationStateKt.AnimationState$default(this.$previous.element, 0.0f, 0, 0, false, 30, null);
            Float r15 = Boxing.boxFloat(this.$degrees);
            AnimationSpec<Float> r4 = this.$animationSpec;
            final Ref.FloatRef r5 = this.$previous;
            this.label = 1;
            if (SuspendAnimationKt.animateTo$default(r14, r15, r4, false, new TransformableStateKt$animateRotateBy$2$$ExternalSyntheticLambda0(r5, r3), (Continuation) this, 4, null) != r1) goto L12;
            return r1;
        }

        private static final Unit invokeSuspend$lambda$0(Ref.FloatRef r9, TransformScope r10, AnimationScope r11) {
            TransformScope.m759transformByd4ec7I$default(r10, 0.0f, 0, ((Number) r11.getValue()).floatValue() - r9.element, 3, null);
            r9.element = ((Number) r11.getValue()).floatValue();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3, reason: invalid class name */
    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3", f = "TransformableState.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnimationSpec<Float> $animationSpec;
        final /* synthetic */ Ref.FloatRef $previous;
        final /* synthetic */ float $zoomFactor;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: $r8$lambda$ZwUyA-EG9dH5jcIDhqAyefLxa8U, reason: not valid java name */
        public static /* synthetic */ Unit m771$r8$lambda$ZwUyAEG9dH5jcIDhqAyefLxa8U(Ref.FloatRef r0, TransformScope r1, AnimationScope r2) {
            return invokeSuspend$lambda$0(r0, r1, r2);
        }

        AnonymousClass3(Ref.FloatRef r1, float r2, AnimationSpec<Float> r3, Continuation<? super AnonymousClass3> r4) {
            this.$previous = r1;
            this.$zoomFactor = r2;
            this.$animationSpec = r3;
            super(2, r4);
        }

        public final Continuation<Unit> create(Object r4, Continuation<?> r5) {
            Continuation<Unit> r0 = new AnonymousClass3(this.$previous, this.$zoomFactor, this.$animationSpec, r5);
            r0.L$0 = r4;
            return r0;
        }

        public final Object invoke(TransformScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((TransformScope) r1, (Continuation) r2);
        }

        public final Object invokeSuspend(Object r23) {
            Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r2 = this.label;
            if (r2 == 0) goto L8;
            if (r2 != 1) goto L7;
            ResultKt.throwOnFailure(r23);
        L12:
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r23);
            final TransformScope r3 = (TransformScope) this.L$0;
            AnimationState r14 = AnimationStateKt.AnimationState$default(this.$previous.element, 0.0f, 0, 0, false, 30, null);
            Float r15 = Boxing.boxFloat(this.$zoomFactor);
            AnimationSpec<Float> r4 = this.$animationSpec;
            final Ref.FloatRef r5 = this.$previous;
            this.label = 1;
            if (SuspendAnimationKt.animateTo$default(r14, r15, r4, false, new TransformableStateKt$animateZoomBy$3$$ExternalSyntheticLambda0(r5, r3), (Continuation) this, 4, null) != r1) goto L12;
            return r1;
        }

        private static final Unit invokeSuspend$lambda$0(Ref.FloatRef r8, TransformScope r9, AnimationScope r10) {
            if (r8.element != 0.0f) goto L5;
            float r0 = 1.0f;
        L6:
            TransformScope.m759transformByd4ec7I$default(r9, r0, 0, 0.0f, 6, null);
            r8.element = ((Number) r10.getValue()).floatValue();
            return Unit.INSTANCE;
        L5:
            r0 = ((Number) r10.getValue()).floatValue() / r8.element;
            goto L6
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$rotateBy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$rotateBy$2", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C01412 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $degrees;
        private /* synthetic */ Object L$0;
        int label;

        C01412(float r1, Continuation<? super C01412> r2) {
            this.$degrees = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            Continuation<Unit> r0 = new C01412(this.$degrees, r3);
            r0.L$0 = r2;
            return r0;
        }

        public final Object invoke(TransformScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((TransformScope) r1, (Continuation) r2);
        }

        public final Object invokeSuspend(Object r4) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) goto L7;
            ResultKt.throwOnFailure(r4);
            ((TransformScope) this.L$0).mo600transformByd4ec7I(1.0f, Offset.Companion.getZero-F1C5BW0(), this.$degrees);
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$stopTransformation$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$stopTransformation$2", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C01422 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
        int label;

        C01422(Continuation<? super C01422> r2) {
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
            return new C01422(r2);
        }

        public final Object invoke(TransformScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((TransformScope) r1, (Continuation) r2);
        }

        public final Object invokeSuspend(Object r1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) goto L7;
            ResultKt.throwOnFailure(r1);
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$zoomBy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/TransformScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableStateKt$zoomBy$2", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C01432 extends SuspendLambda implements Function2<TransformScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $zoomFactor;
        private /* synthetic */ Object L$0;
        int label;

        C01432(float r1, Continuation<? super C01432> r2) {
            this.$zoomFactor = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            Continuation<Unit> r0 = new C01432(this.$zoomFactor, r3);
            r0.L$0 = r2;
            return r0;
        }

        public final Object invoke(TransformScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((TransformScope) r1, (Continuation) r2);
        }

        public final Object invokeSuspend(Object r4) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) goto L7;
            ResultKt.throwOnFailure(r4);
            ((TransformScope) this.L$0).mo600transformByd4ec7I(this.$zoomFactor, Offset.Companion.getZero-F1C5BW0(), 0.0f);
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$9YJwBKcRv7-pqXf8qCnPf4LZbn8, reason: not valid java name */
    public static /* synthetic */ Unit m764$r8$lambda$9YJwBKcRv7pqXf8qCnPf4LZbn8(State r0, float r1, Offset r2, float r3) {
        return rememberTransformableState$lambda$1$lambda$0(r0, r1, r2, r3);
    }

    public static final /* synthetic */ AnimationData access$getZeroAnimationVelocity$p() {
        return ZeroAnimationVelocity;
    }

    public static final TransformableState TransformableState(Function3<? super Float, ? super Offset, ? super Float, Unit> r1) {
        return new DefaultTransformableState(r1);
    }

    public static final TransformableState rememberTransformableState(Function3<? super Float, ? super Offset, ? super Float, Unit> r3, Composer r4, int r5) {
        ComposerKt.sourceInformationMarkerStart(r4, 1681419281, "C(rememberTransformableState)N(onTransformation)123@5674L38,124@5724L80:TransformableState.kt#8bwon0");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1681419281, r5, -1, "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:122)");
    L5:
        final State r6 = SnapshotStateKt.rememberUpdatedState(r3, r4, r5 & 14);
        ComposerKt.sourceInformationMarkerStart(r4, 936233249, "CC(remember):TransformableState.kt#9igjgp");
        Object r7 = r4.rememberedValue();
        if (r7 != Composer.Companion.getEmpty()) goto L8;
        r7 = TransformableState(new TransformableStateKt$$ExternalSyntheticLambda0(r6));
        r4.updateRememberedValue(r7);
    L8:
        TransformableState r8 = (TransformableState) r7;
        ComposerKt.sourceInformationMarkerEnd(r4);
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventEnd();
    L11:
        ComposerKt.sourceInformationMarkerEnd(r4);
        return r8;
    }

    private static final Unit rememberTransformableState$lambda$1$lambda$0(State r0, float r1, Offset r2, float r3) {
        ((Function3) r0.getValue()).invoke(Float.valueOf(r1), r2, Float.valueOf(r3));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object animateZoomBy$default(TransformableState r6, float r7, SpringSpec r8, Continuation r9, int r10, Object r11) {
        if ((r10 & 2) == 0) goto L6;
        r8 = new SpringSpec(0.0f, 200.0f, null, 5, null);
    L6:
        return animateZoomBy(r6, r7, r8, r9);
    }

    public static final Object animateZoomBy(TransformableState r9, float r10, AnimationSpec<Float> r11, Continuation<? super Unit> r12) {
        if (r10 <= 0.0f) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("zoom value should be greater than 0");
    L8:
        Ref.FloatRef r1 = new Ref.FloatRef();
        r1.element = 1.0f;
        Object r13 = TransformableState.transform$default(r9, null, new AnonymousClass3(r1, r10, r11, null), r12, 1, null);
        if (r13 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L12;
        return r13;
    L12:
        return Unit.INSTANCE;
    L5:
        r0 = false;
        goto L6
    }

    public static /* synthetic */ Object animateRotateBy$default(TransformableState r6, float r7, SpringSpec r8, Continuation r9, int r10, Object r11) {
        if ((r10 & 2) == 0) goto L6;
        r8 = new SpringSpec(0.0f, 200.0f, null, 5, null);
    L6:
        return animateRotateBy(r6, r7, r8, r9);
    }

    public static final Object animateRotateBy(TransformableState r9, float r10, AnimationSpec<Float> r11, Continuation<? super Unit> r12) {
        Object r13 = TransformableState.transform$default(r9, null, new AnonymousClass2(new Ref.FloatRef(), r10, r11, null), r12, 1, null);
        if (r13 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r13;
    L6:
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: animatePanBy-ubNVwUQ$default, reason: not valid java name */
    public static /* synthetic */ Object m768animatePanByubNVwUQ$default(TransformableState r6, long r7, SpringSpec r9, Continuation r10, int r11, Object r12) {
        if ((r11 & 2) == 0) goto L6;
        r9 = new SpringSpec(0.0f, 200.0f, null, 5, null);
    L6:
        return m767animatePanByubNVwUQ(r6, r7, r9, r10);
    }

    /* JADX INFO: renamed from: animatePanBy-ubNVwUQ, reason: not valid java name */
    public static final Object m767animatePanByubNVwUQ(TransformableState r7, long r8, AnimationSpec<Offset> r10, Continuation<? super Unit> r11) {
        Ref.LongRef r1 = new Ref.LongRef();
        r1.element = Offset.Companion.getZero-F1C5BW0();
        Object r9 = TransformableState.transform$default(r7, null, new TransformableStateKt$animatePanBy$2(r1, r8, r10, null), r11, 1, null);
        if (r9 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r9;
    L6:
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: animateBy-Su4bsnU$default, reason: not valid java name */
    public static /* synthetic */ Object m766animateBySu4bsnU$default(TransformableState r14, float r15, long r16, float r18, AnimationSpec r19, AnimationSpec r20, AnimationSpec r21, Continuation r22, int r23, Object r24) {
        if ((r23 & 8) == 0) goto L5;
        AnimationSpec r6 = new SpringSpec(0.0f, 200.0f, null, 5, null);
    L7:
        if ((r23 & 16) == 0) goto L9;
        AnimationSpec r7 = new SpringSpec(0.0f, 200.0f, null, 5, null);
    L11:
        if ((r23 & 32) == 0) goto L13;
        AnimationSpec r8 = new SpringSpec(0.0f, 200.0f, null, 5, null);
    L15:
        return m765animateBySu4bsnU(r14, r15, r16, r18, r6, r7, r8, r22);
    L13:
        r8 = r21;
        goto L15
    L9:
        r7 = r20;
        goto L11
    L5:
        r6 = r19;
        goto L7
    }

    /* JADX INFO: renamed from: animateBy-Su4bsnU, reason: not valid java name */
    public static final Object m765animateBySu4bsnU(TransformableState r8, float r9, long r10, float r12, AnimationSpec<Float> r13, AnimationSpec<Offset> r14, AnimationSpec<Float> r15, Continuation<? super Unit> r16) {
        if (r9 <= 0.0f) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("zoom value should be greater than 0");
    L8:
        Ref.ObjectRef r1 = new Ref.ObjectRef();
        r1.element = new AnimationData(1.0f, Offset.Companion.getZero-F1C5BW0(), 0.0f, null);
        Object r2 = TransformableState.transform$default(r8, null, new TransformableStateKt$animateBy$3(r1, new AnimationData(r9, r10, r12, null), new DelegatingAnimationSpec(r13, r14, r15), null), r16, 1, null);
        if (r2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L12;
        return r2;
    L12:
        return Unit.INSTANCE;
    L5:
        r0 = false;
        goto L6
    }

    static {
        ZeroAnimationVelocity = new AnimationData(0.0f, Offset.Companion.getZero-F1C5BW0(), 0.0f, null);
    }

    public static final Object zoomBy(TransformableState r8, float r9, Continuation<? super Unit> r10) {
        Object r11 = TransformableState.transform$default(r8, null, new C01432(r9, null), r10, 1, null);
        if (r11 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r11;
    L6:
        return Unit.INSTANCE;
    }

    public static final Object rotateBy(TransformableState r8, float r9, Continuation<? super Unit> r10) {
        Object r11 = TransformableState.transform$default(r8, null, new C01412(r9, null), r10, 1, null);
        if (r11 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r11;
    L6:
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: panBy-d-4ec7I, reason: not valid java name */
    public static final Object m769panByd4ec7I(TransformableState r8, long r9, Continuation<? super Unit> r11) {
        Object r10 = TransformableState.transform$default(r8, null, new TransformableStateKt$panBy$2(r9, null), r11, 1, null);
        if (r10 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r10;
    L6:
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object stopTransformation$default(TransformableState r0, MutatePriority r1, Continuation r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = MutatePriority.Default;
    L6:
        return stopTransformation(r0, r1, r2);
    }

    public static final Object stopTransformation(TransformableState r2, MutatePriority r3, Continuation<? super Unit> r4) {
        Object r5 = r2.transform(r3, new C01422(null), r4);
        if (r5 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r5;
    L6:
        return Unit.INSTANCE;
    }
}
