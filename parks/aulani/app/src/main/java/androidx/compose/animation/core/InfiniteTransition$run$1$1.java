package androidx.compose.animation.core;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: InfiniteTransition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1", f = "InfiniteTransition.kt", i = {0, 0, 1, 1}, l = {172, 193}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "durationScale", "$this$LaunchedEffect", "durationScale"}, s = {"L$0", "L$1", "L$0", "L$1"})
final class InfiniteTransition$run$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<State<Long>> $toolingOverride;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ InfiniteTransition this$0;

    /* JADX INFO: renamed from: androidx.compose.animation.core.InfiniteTransition$run$1$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: InfiniteTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", f = "InfiniteTransition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Float, Continuation<? super Boolean>, Object> {
        /* synthetic */ float F$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> r2) {
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
            Continuation<Unit> r0 = new AnonymousClass3(r2);
            r0.F$0 = ((Number) r1).floatValue();
            return r0;
        }

        public final Object invoke(float r1, Continuation<? super Boolean> r2) {
            return create(Float.valueOf(r1), r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke(((Number) r1).floatValue(), (Continuation) r2);
        }

        public final Object invokeSuspend(Object r2) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) goto L11;
            ResultKt.throwOnFailure(r2);
            if (this.F$0 <= 0.0f) goto L7;
            boolean r1 = true;
        L9:
            return Boxing.boxBoolean(r1);
        L7:
            r1 = false;
            goto L9
        L11:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ float $r8$lambda$2H1wq9aivv7o5ryZwRur_hlEERM(CoroutineScope r0) {
        return invokeSuspend$lambda$3(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$EMxJryBabpqtE5tI2d5waiKxaV4(MutableState r0, InfiniteTransition r1, Ref.FloatRef r2, CoroutineScope r3, long r4) {
        return invokeSuspend$lambda$2(r0, r1, r2, r3, r4);
    }

    InfiniteTransition$run$1$1(MutableState<State<Long>> r1, InfiniteTransition r2, Continuation<? super InfiniteTransition$run$1$1> r3) {
        this.$toolingOverride = r1;
        this.this$0 = r2;
        super(2, r3);
    }

    public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
        Continuation<Unit> r0 = new InfiniteTransition$run$1$1(this.$toolingOverride, this.this$0, r4);
        r0.L$0 = r3;
        return r0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((CoroutineScope) r1, (Continuation) r2);
    }

    public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005f -> B:11:0x0041). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007f -> B:11:0x0041). Please report as a decompilation issue!!! */
    public final Object invokeSuspend(Object r8) {
        Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        final Ref.FloatRef r2 = (Ref.FloatRef) this.L$1;
        CoroutineScope r4 = (CoroutineScope) this.L$0;
        ResultKt.throwOnFailure(r8);
        final CoroutineScope r9 = r4;
    L11:
        final MutableState<State<Long>> r5 = this.$toolingOverride;
        final InfiniteTransition r6 = this.this$0;
        this.L$0 = r9;
        this.L$1 = r2;
        this.label = 1;
        if (InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(new InfiniteTransition$run$1$1$$ExternalSyntheticLambda0(r5, r6, r2, r9), (Continuation) this) != r0) goto L15;
    L18:
        return r0;
    L15:
        if (r2.element != 0.0f) goto L11;
        this.L$0 = r9;
        this.L$1 = r2;
        this.label = 2;
        if (FlowKt.first(SnapshotStateKt.snapshotFlow(new InfiniteTransition$run$1$1$$ExternalSyntheticLambda1(r9)), new AnonymousClass3(null), (Continuation) this) != r0) goto L11;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r2 = (Ref.FloatRef) this.L$1;
        CoroutineScope r7 = (CoroutineScope) this.L$0;
        ResultKt.throwOnFailure(r8);
        r9 = r7;
        goto L15
    L10:
        ResultKt.throwOnFailure(r8);
        r9 = (CoroutineScope) this.L$0;
        r2 = new Ref.FloatRef();
        r2.element = 1.0f;
        goto L11
    }

    private static final Unit invokeSuspend$lambda$2(MutableState r6, InfiniteTransition r7, Ref.FloatRef r8, CoroutineScope r9, long r10) {
        State r11 = (State) r6.getValue();
        if (r11 == null) goto L5;
        long r0 = ((Number) r11.getValue()).longValue();
    L6:
        int r2 = 0;
        if (InfiniteTransition.access$getStartTimeNanos$p(r7) != Long.MIN_VALUE) goto L9;
    L11:
        InfiniteTransition.access$setStartTimeNanos$p(r7, r10);
        MutableVector r12 = InfiniteTransition.access$get_animations$p(r7);
        Object[] r13 = r12.content;
        int r14 = r12.getSize();
        int r15 = 0;
    L12:
        if (r15 >= r14) goto L14;
        ((InfiniteTransition.TransitionAnimationState) r13[r15]).reset$animation_core();
        r15 = r15 + 1;
        goto L12
    L14:
        r8.element = SuspendAnimationKt.getDurationScale(r9.getCoroutineContext());
    L16:
        if (r8.element != 0.0f) goto L20;
        MutableVector r16 = InfiniteTransition.access$get_animations$p(r7);
        Object[] r17 = r16.content;
        int r18 = r16.getSize();
    L18:
        if (r2 >= r18) goto L22;
        ((InfiniteTransition.TransitionAnimationState) r17[r2]).skipToEnd$animation_core();
        r2 = r2 + 1;
    L22:
        return Unit.INSTANCE;
    L20:
        InfiniteTransition.access$onFrame(r7, (long) ((r0 - InfiniteTransition.access$getStartTimeNanos$p(r7)) / r8.element));
        goto L22
    L9:
        if (r8.element != SuspendAnimationKt.getDurationScale(r9.getCoroutineContext())) goto L11;
    L5:
        r0 = r10;
        goto L6
    }

    private static final float invokeSuspend$lambda$3(CoroutineScope r0) {
        return SuspendAnimationKt.getDurationScale(r0.getCoroutineContext());
    }
}
