package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.core.view.PointerIconCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: DragGestureDetector.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2", f = "DragGestureDetector.kt", i = {0, 0, 1, 1, 1}, l = {PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW, 1037}, m = "invokeSuspend", n = {"$this$withTimeout", "finished", "$this$withTimeout", "event", "finished"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"})
final class DragGestureDetectorKt$awaitLongPressOrCancellation$2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<PointerInputChange> $currentDown;
    final /* synthetic */ Ref.BooleanRef $deepPress;
    final /* synthetic */ Ref.ObjectRef<PointerInputChange> $longPress;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    DragGestureDetectorKt$awaitLongPressOrCancellation$2(Ref.BooleanRef r1, Ref.ObjectRef<PointerInputChange> r2, Ref.ObjectRef<PointerInputChange> r3, Continuation<? super DragGestureDetectorKt$awaitLongPressOrCancellation$2> r4) {
        this.$deepPress = r1;
        this.$currentDown = r2;
        this.$longPress = r3;
        super(2, r4);
    }

    public final Continuation<Unit> create(Object r4, Continuation<?> r5) {
        Continuation<Unit> r0 = new DragGestureDetectorKt$awaitLongPressOrCancellation$2(this.$deepPress, this.$currentDown, this.$longPress, r5);
        r0.L$0 = r4;
        return r0;
    }

    public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c5 -> B:38:0x00c8). Please report as a decompilation issue!!! */
    public final Object invokeSuspend(Object r17) {
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = this.label;
        Object r4 = null;
        boolean r6 = true;
        r6 = true;
        r6 = true;
        if (r2 == 0) goto L10;
        if (r2 == 1) goto L9;
        if (r2 != 2) goto L8;
        int r3 = this.I$0;
        PointerEvent r7 = (PointerEvent) this.L$1;
        AwaitPointerEventScope r8 = (AwaitPointerEventScope) this.L$0;
        ResultKt.throwOnFailure(r17);
        Object r5 = r17;
    L38:
        List r9 = ((PointerEvent) r5).getChanges();
        int r10 = r9.size();
        int r11 = 0;
    L39:
        if (r11 >= r10) goto L45;
        if (((PointerInputChange) r9.get(r11)).isConsumed() == true) goto L42;
        r11 = r11 + 1;
        goto L39
    L42:
        r3 = r6 ? 1 : 0;
    L45:
        if (DragGestureDetectorKt.m607access$isPointerUpDmW0f2w(r7, ((PointerInputChange) this.$currentDown.element).getId-J3iCeTQ()) == false) goto L57;
        List r12 = r7.getChanges();
        int r13 = r12.size();
        int r14 = 0;
    L47:
        if (r14 >= r13) goto L52;
        Object r15 = r12.get(r14);
        if (((PointerInputChange) r15).getPressed() == true) goto L53;
        r14 = r14 + 1;
    L53:
        PointerInputChange r16 = (PointerInputChange) r15;
        if (r16 == null) goto L56;
        this.$currentDown.element = r16;
        Ref.ObjectRef<PointerInputChange> r18 = this.$longPress;
        r18.element = this.$currentDown.element;
    L65:
        AwaitPointerEventScope r19 = r8;
        r4 = null;
        r6 = true;
    L11:
        if (r3 != 0) goto L67;
        this.L$0 = r19;
        this.L$1 = r4;
        this.I$0 = r3;
        this.label = r6 ? 1 : 0;
        Object r20 = r19.awaitPointerEvent(PointerEventPass.Main, (Continuation) this);
        if (r20 == r1) goto L36;
    L15:
        PointerEvent r21 = (PointerEvent) r20;
        List r22 = r21.getChanges();
        int r110 = r22.size();
        int r111 = 0;
    L16:
        if (r111 >= r110) goto L21;
        if (PointerEventKt.changedToUpIgnoreConsumed((PointerInputChange) r22.get(r111)) == false) goto L22;
        r111 = r111 + 1;
    L22:
        List r23 = r21.getChanges();
        int r112 = r23.size();
        int r113 = 0;
    L23:
        if (r113 >= r112) goto L32;
        PointerInputChange r114 = (PointerInputChange) r23.get(r113);
        if (r114.isConsumed() == true) goto L30;
        if (PointerEventKt.isOutOfBounds-jwHxaWs(r114, r19.getSize-YbymL2g(), r19.getExtendedTouchPadding-NH-jbRc()) == true) goto L30;
        r113 = r113 + 1;
    L30:
        r3 = r6 ? 1 : 0;
    L32:
        if (TapGestureDetector_androidKt.isDeepPress(r21) == false) goto L34;
        this.$deepPress.element = r6;
        r3 = r6 ? 1 : 0;
    L34:
        this.L$0 = r19;
        this.L$1 = r21;
        this.I$0 = r3;
        this.label = 2;
        r5 = r19.awaitPointerEvent(PointerEventPass.Final, (Continuation) this);
        if (r5 == r1) goto L36;
        r8 = r19;
        r7 = r21;
        goto L38
    L21:
        r3 = r6 ? 1 : 0;
    L36:
        return r1;
    L67:
        return Unit.INSTANCE;
    L56:
        r3 = r6 ? 1 : 0;
        r19 = r8;
        r4 = null;
        goto L11
    L52:
        r15 = null;
        goto L53
    L57:
        Ref.ObjectRef<PointerInputChange> r24 = this.$longPress;
        List r25 = r7.getChanges();
        Ref.ObjectRef<PointerInputChange> r26 = this.$currentDown;
        int r27 = r25.size();
        int r115 = 0;
    L58:
        if (r115 >= r27) goto L63;
        Object r116 = r25.get(r115);
        Ref.ObjectRef<PointerInputChange> r117 = r26;
        if (PointerId.equals-impl0(((PointerInputChange) r116).getId-J3iCeTQ(), ((PointerInputChange) r26.element).getId-J3iCeTQ()) == true) goto L64;
        r115 = r115 + 1;
        r26 = r117;
    L64:
        r24.element = r116;
        goto L65
    L63:
        r116 = null;
        goto L64
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r3 = this.I$0;
        r19 = (AwaitPointerEventScope) this.L$0;
        ResultKt.throwOnFailure(r17);
        r20 = r17;
        goto L15
    L10:
        ResultKt.throwOnFailure(r17);
        r19 = (AwaitPointerEventScope) this.L$0;
        r3 = 0;
        goto L11
    }
}
