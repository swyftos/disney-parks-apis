package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.core.view.MotionEventCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PressDownGesture.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006H\u0080@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"detectPressDownGesture", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "onDown", "Landroidx/compose/foundation/text/input/internal/selection/TapOnPosition;", "onUp", "Lkotlin/Function0;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/text/input/internal/selection/TapOnPosition;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PressDownGestureKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2, reason: invalid class name */
    /* JADX INFO: compiled from: PressDownGesture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2", f = "PressDownGesture.kt", i = {0, 1, 1}, l = {31, MotionEventCompat.AXIS_GENERIC_6}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TapOnPosition $onDown;
        final /* synthetic */ Function0<Unit> $onUp;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(TapOnPosition r1, Function0<Unit> r2, Continuation<? super AnonymousClass2> r3) {
            this.$onDown = r1;
            this.$onUp = r2;
            super(2, r3);
        }

        public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
            Continuation<Unit> r0 = new AnonymousClass2(this.$onDown, this.$onUp, r4);
            r0.L$0 = r3;
            return r0;
        }

        public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0065 -> B:20:0x0068). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r13) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            PointerInputChange r2 = (PointerInputChange) this.L$1;
            AwaitPointerEventScope r4 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r13);
        L20:
            List r14 = ((PointerEvent) r13).getChanges();
            int r5 = r14.size();
            int r6 = 0;
        L21:
            if (r6 >= r5) goto L28;
            PointerInputChange r7 = (PointerInputChange) r14.get(r6);
            if (PointerId.equals-impl0(r7.getId-J3iCeTQ(), r2.getId-J3iCeTQ()) == false) goto L27;
            if (r7.getPressed() == false) goto L27;
        L17:
            this.L$0 = r4;
            this.L$1 = r2;
            this.label = 2;
            r13 = AwaitPointerEventScope.awaitPointerEvent$default(r4, null, (Continuation) this, 1, null);
            if (r13 != r0) goto L20;
        L19:
            return r0;
        L27:
            r6 = r6 + 1;
            goto L21
        L28:
            this.$onUp.invoke();
        L30:
            return Unit.INSTANCE;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            AwaitPointerEventScope r3 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r13);
        L14:
            PointerInputChange r15 = (PointerInputChange) r13;
            this.$onDown.mo1915onEventk4lQ0M(r15.getPosition-F1C5BW0());
            if (this.$onUp == null) goto L30;
            r4 = r3;
            r2 = r15;
            goto L17
        L10:
            ResultKt.throwOnFailure(r13);
            AwaitPointerEventScope r8 = (AwaitPointerEventScope) this.L$0;
            this.L$0 = r8;
            this.label = 1;
            r13 = TapGestureDetectorKt.awaitFirstDown$default(r8, false, null, (Continuation) this, 2, null);
            if (r13 == r0) goto L19;
            r3 = r8;
            goto L14
        }
    }

    public static /* synthetic */ Object detectPressDownGesture$default(PointerInputScope r0, TapOnPosition r1, Function0 r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return detectPressDownGesture(r0, r1, r2, r3);
    }

    public static final Object detectPressDownGesture(PointerInputScope r2, TapOnPosition r3, Function0<Unit> r4, Continuation<? super Unit> r5) {
        Object r6 = ForEachGestureKt.awaitEachGesture(r2, new AnonymousClass2(r3, r4, null), r5);
        if (r6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r6;
    L6:
        return Unit.INSTANCE;
    }
}
