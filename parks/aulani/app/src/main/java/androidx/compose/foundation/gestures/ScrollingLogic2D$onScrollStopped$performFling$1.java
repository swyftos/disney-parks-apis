package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Scrollable2D.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/unit/Velocity;", "velocity"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic2D$onScrollStopped$performFling$1", f = "Scrollable2D.kt", i = {0, 1, 1, 2, 2}, l = {379, 382, 385}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"})
final class ScrollingLogic2D$onScrollStopped$performFling$1 extends SuspendLambda implements Function2<Velocity, Continuation<? super Velocity>, Object> {
    /* synthetic */ long J$0;
    long J$1;
    int label;
    final /* synthetic */ ScrollingLogic2D this$0;

    ScrollingLogic2D$onScrollStopped$performFling$1(ScrollingLogic2D r1, Continuation<? super ScrollingLogic2D$onScrollStopped$performFling$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
        Continuation<Unit> r0 = new ScrollingLogic2D$onScrollStopped$performFling$1(this.this$0, r3);
        r0.J$0 = ((Velocity) r2).unbox-impl();
        return r0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
        return m750invokesFctU(((Velocity) r3).unbox-impl(), (Continuation) r4);
    }

    /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
    public final Object m750invokesFctU(long r1, Continuation<? super Velocity> r3) {
        return create(Velocity.box-impl(r1), r3).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object r18) {
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = this.label;
        if (r2 == 0) goto L12;
        if (r2 == 1) goto L11;
        if (r2 == 2) goto L10;
        if (r2 != 3) goto L9;
        long r3 = this.J$1;
        long r4 = this.J$0;
        ResultKt.throwOnFailure(r18);
        Object r0 = r18;
    L24:
        return Velocity.box-impl(Velocity.minus-AH228Gc(r4, Velocity.minus-AH228Gc(r3, ((Velocity) r0).unbox-impl())));
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        long r5 = this.J$1;
        long r6 = this.J$0;
        ResultKt.throwOnFailure(r18);
        long r7 = r5;
        long r8 = r6;
        Object r9 = r18;
    L19:
        long r12 = ((Velocity) r9).unbox-impl();
        this.J$0 = r8;
        this.J$1 = r12;
        this.label = 3;
        r0 = ScrollingLogic2D.access$getNestedScrollDispatcher$p(this.this$0).dispatchPostFling-RZ2iAVY(Velocity.minus-AH228Gc(r7, r12), r12, (Continuation) this);
        if (r0 != r1) goto L22;
    L21:
        return r1;
    L22:
        r4 = r8;
        r3 = r12;
        goto L24
    L11:
        r8 = this.J$0;
        ResultKt.throwOnFailure(r18);
        Object r10 = r18;
    L16:
        r7 = Velocity.minus-AH228Gc(r8, ((Velocity) r10).unbox-impl());
        this.J$0 = r8;
        this.J$1 = r7;
        this.label = 2;
        r9 = this.this$0.mo704doFlingAnimationQWom1Mo(r7, (Continuation) this);
        if (r9 != r1) goto L19;
    L12:
        ResultKt.throwOnFailure(r18);
        long r11 = this.J$0;
        this.J$0 = r11;
        this.label = 1;
        r10 = ScrollingLogic2D.access$getNestedScrollDispatcher$p(this.this$0).dispatchPreFling-QWom1Mo(r11, (Continuation) this);
        if (r10 == r1) goto L21;
        r8 = r11;
        goto L16
    }
}
