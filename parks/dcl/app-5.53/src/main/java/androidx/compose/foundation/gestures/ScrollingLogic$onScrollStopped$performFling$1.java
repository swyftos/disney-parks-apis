package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/unit/Velocity;", "velocity"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1", f = "Scrollable.kt", i = {0, 1, 1, 2, 2}, l = {748, 751, 754}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"})
final class ScrollingLogic$onScrollStopped$performFling$1 extends SuspendLambda implements Function2<Velocity, Continuation<? super Velocity>, Object> {
    /* synthetic */ long J$0;
    long J$1;
    int label;
    final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollingLogic$onScrollStopped$performFling$1(ScrollingLogic scrollingLogic, Continuation<? super ScrollingLogic$onScrollStopped$performFling$1> continuation) {
        super(2, continuation);
        this.this$0 = scrollingLogic;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScrollingLogic$onScrollStopped$performFling$1 scrollingLogic$onScrollStopped$performFling$1 = new ScrollingLogic$onScrollStopped$performFling$1(this.this$0, continuation);
        scrollingLogic$onScrollStopped$performFling$1.J$0 = ((Velocity) obj).getPackedValue();
        return scrollingLogic$onScrollStopped$performFling$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m285invokesFctU(((Velocity) obj).getPackedValue(), (Continuation) obj2);
    }

    /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
    public final Object m285invokesFctU(long j, Continuation<? super Velocity> continuation) {
        return create(Velocity.m2835boximpl(j), continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
    
        if (r0 == r6) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM1820dispatchPreFlingQWom1Mo;
        long j;
        Object objM277doFlingAnimationQWom1Mo;
        long j2;
        long j3;
        long j4;
        Object objM1818dispatchPostFlingRZ2iAVY;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j5 = this.J$0;
            NestedScrollDispatcher nestedScrollDispatcher = this.this$0.nestedScrollDispatcher;
            this.J$0 = j5;
            this.label = 1;
            objM1820dispatchPreFlingQWom1Mo = nestedScrollDispatcher.m1820dispatchPreFlingQWom1Mo(j5, this);
            if (objM1820dispatchPreFlingQWom1Mo != coroutine_suspended) {
                j = j5;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
            objM1820dispatchPreFlingQWom1Mo = obj;
        } else if (i == 2) {
            j3 = this.J$1;
            j2 = this.J$0;
            ResultKt.throwOnFailure(obj);
            objM277doFlingAnimationQWom1Mo = obj;
            long packedValue = ((Velocity) objM277doFlingAnimationQWom1Mo).getPackedValue();
            NestedScrollDispatcher nestedScrollDispatcher2 = this.this$0.nestedScrollDispatcher;
            long jM2844minusAH228Gc = Velocity.m2844minusAH228Gc(j3, packedValue);
            this.J$0 = j2;
            this.J$1 = packedValue;
            this.label = 3;
            j4 = packedValue;
            objM1818dispatchPostFlingRZ2iAVY = nestedScrollDispatcher2.m1818dispatchPostFlingRZ2iAVY(jM2844minusAH228Gc, j4, this);
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j6 = this.J$1;
            long j7 = this.J$0;
            ResultKt.throwOnFailure(obj);
            j2 = j7;
            j4 = j6;
            objM1818dispatchPostFlingRZ2iAVY = obj;
        }
        return Velocity.m2835boximpl(Velocity.m2844minusAH228Gc(j2, Velocity.m2844minusAH228Gc(j4, ((Velocity) objM1818dispatchPostFlingRZ2iAVY).getPackedValue())));
        long jM2844minusAH228Gc2 = Velocity.m2844minusAH228Gc(j, ((Velocity) objM1820dispatchPreFlingQWom1Mo).getPackedValue());
        ScrollingLogic scrollingLogic = this.this$0;
        this.J$0 = j;
        this.J$1 = jM2844minusAH228Gc2;
        this.label = 2;
        objM277doFlingAnimationQWom1Mo = scrollingLogic.m277doFlingAnimationQWom1Mo(jM2844minusAH228Gc2, this);
        if (objM277doFlingAnimationQWom1Mo != coroutine_suspended) {
            j2 = j;
            j3 = jM2844minusAH228Gc2;
            long packedValue2 = ((Velocity) objM277doFlingAnimationQWom1Mo).getPackedValue();
            NestedScrollDispatcher nestedScrollDispatcher3 = this.this$0.nestedScrollDispatcher;
            long jM2844minusAH228Gc3 = Velocity.m2844minusAH228Gc(j3, packedValue2);
            this.J$0 = j2;
            this.J$1 = packedValue2;
            this.label = 3;
            j4 = packedValue2;
            objM1818dispatchPostFlingRZ2iAVY = nestedScrollDispatcher3.m1818dispatchPostFlingRZ2iAVY(jM2844minusAH228Gc3, j4, this);
        }
        return coroutine_suspended;
    }
}
