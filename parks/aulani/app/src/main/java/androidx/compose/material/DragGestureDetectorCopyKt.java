package androidx.compose.material;

import androidx.autofill.HintConstants;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: DragGestureDetectorCopy.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a^\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000626\u0010\u0007\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\bH\u0080@¢\u0006\u0004\b\u000f\u0010\u0010\u001aT\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f0\u0013H\u0082H¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0017\u001a\u00020\u0018*\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010!\u001a\u00020\f*\u00020\"2\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0004\b#\u0010$\"\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e\"\u0010\u0010\u001f\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e\"\u000e\u0010 \u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"awaitHorizontalPointerSlopOrCancellation", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "pointerType", "Landroidx/compose/ui/input/pointer/PointerType;", "onPointerSlopReached", "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "change", "", "overSlop", "", "awaitHorizontalPointerSlopOrCancellation-gDDlDlE", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitPointerSlopOrCancellation", "getDragDirectionValue", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "awaitPointerSlopOrCancellation-pn7EDYM", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isPointerUp", "", "Landroidx/compose/ui/input/pointer/PointerEvent;", "isPointerUp-DmW0f2w", "(Landroidx/compose/ui/input/pointer/PointerEvent;J)Z", "mouseSlop", "Landroidx/compose/ui/unit/Dp;", "F", "defaultTouchSlop", "mouseToTouchSlopRatio", "pointerSlop", "Landroidx/compose/ui/platform/ViewConfiguration;", "pointerSlop-E8SPZFQ", "(Landroidx/compose/ui/platform/ViewConfiguration;I)F", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DragGestureDetectorCopyKt {
    private static final float defaultTouchSlop = 0.0f;
    private static final float mouseSlop = 0.0f;
    private static final float mouseToTouchSlopRatio = 0.0f;

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x012b -> B:56:0x0176). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x016d -> B:53:0x016f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0191 -> B:56:0x0176). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: awaitHorizontalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    public static final Object m2312awaitHorizontalPointerSlopOrCancellationgDDlDlE(AwaitPointerEventScope r20, long r21, int r23, Function2<? super PointerInputChange, ? super Float, Unit> r24, Continuation<? super PointerInputChange> r25) {
        if ((r25 instanceof DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1) == false) goto L7;
        DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 r3 = (DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1) r25;
        if ((r3.label & Integer.MIN_VALUE) == 0) goto L7;
        r3.label -= Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r5 = r3.label;
        int r8 = 1;
        PointerEventPass r9 = null;
        if (r5 == 0) goto L16;
        if (r5 == 1) goto L15;
        if (r5 != 2) goto L14;
        float r0 = r3.F$1;
        float r1 = r3.F$0;
        PointerInputChange r6 = (PointerInputChange) r3.L$3;
        Ref.LongRef r10 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r11 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> r12 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        float r7 = r0;
        PointerEventPass r18 = null;
        AwaitPointerEventScope r13 = r11;
        Ref.LongRef r14 = r10;
        DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 r15 = r3;
        float r16 = r1;
        Function2<? super PointerInputChange, ? super Float, Unit> r17 = r12;
    L54:
        if (r6.isConsumed() == false) goto L56;
        return r18;
    L56:
        DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 r19 = r15;
        Ref.LongRef r110 = r14;
        r9 = r18;
        r8 = 1;
    L20:
        r19.L$0 = r17;
        r19.L$1 = r13;
        r19.L$2 = r110;
        r19.L$3 = r9;
        r19.F$0 = r16;
        r19.F$1 = r7;
        r19.label = r8;
        Object r111 = AwaitPointerEventScope.awaitPointerEvent$default(r13, r9, r19, r8, r9);
        if (r111 == r4) goto L51;
        float r112 = r16;
        float r22 = r7;
        r2 = r111;
        r14 = r110;
        r15 = r19;
        float r26 = r112;
    L24:
        PointerEvent r27 = (PointerEvent) r2;
        List r113 = r27.getChanges();
        int r114 = r113.size();
        int r115 = 0;
    L25:
        if (r115 >= r114) goto L30;
        Object r116 = r113.get(r115);
        r18 = r9;
        int r117 = r115;
        if (PointerId.equals-impl0(((PointerInputChange) r116).getId-J3iCeTQ(), r14.element) == true) goto L31;
        r115 = r117 + 1;
        r9 = r18;
    L31:
        Intrinsics.checkNotNull(r116);
        PointerInputChange r28 = (PointerInputChange) r116;
        if (r28.isConsumed() == false) goto L35;
        return r18;
    L35:
        if (PointerEventKt.changedToUpIgnoreConsumed(r28) == false) goto L47;
        List r29 = r27.getChanges();
        int r30 = r29.size();
        int r118 = 0;
    L37:
        if (r118 >= r30) goto L42;
        Object r31 = r29.get(r118);
        if (((PointerInputChange) r31).getPressed() == true) goto L43;
        r118 = r118 + 1;
    L43:
        PointerInputChange r32 = (PointerInputChange) r31;
        if (r32 != null) goto L46;
        return r18;
    L46:
        r14.element = r32.getId-J3iCeTQ();
        r7 = r22;
        r16 = r26;
        goto L56
    L42:
        r31 = r18;
        goto L43
    L47:
        r7 = r22 + (Float.intBitsToFloat((int) (r28.getPosition-F1C5BW0() >> 32)) - Float.intBitsToFloat((int) (r28.getPreviousPosition-F1C5BW0() >> 32)));
        if (Math.abs(r7) >= r26) goto L57;
        PointerEventPass r33 = PointerEventPass.Final;
        r15.L$0 = r17;
        r15.L$1 = r13;
        r15.L$2 = r14;
        r15.L$3 = r28;
        r15.F$0 = r26;
        r15.F$1 = r7;
        r15.label = 2;
        if (r13.awaitPointerEvent(r33, r15) == r4) goto L51;
        r16 = r26;
        r6 = r28;
        goto L54
    L57:
        r17.invoke(r28, Boxing.boxFloat(r7 - (Math.signum(r7) * r26)));
        if (r28.isConsumed() == false) goto L60;
        return r28;
    L60:
        r16 = r26;
        r7 = 0.0f;
        goto L56
    L30:
        r18 = r9;
        r116 = r18;
    L51:
        return r4;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        float r34 = r3.F$1;
        float r35 = r3.F$0;
        Ref.LongRef r36 = (Ref.LongRef) r3.L$2;
        AwaitPointerEventScope r119 = (AwaitPointerEventScope) r3.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> r120 = (Function2) r3.L$0;
        ResultKt.throwOnFailure(r2);
        DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 r121 = r3;
        r22 = r34;
        r13 = r119;
        r15 = r121;
        r26 = r35;
        r17 = r120;
        r14 = r36;
        goto L24
    L16:
        ResultKt.throwOnFailure(r2);
        if (m2314isPointerUpDmW0f2w(r20.getCurrentEvent(), r21) == false) goto L19;
        return null;
    L19:
        float r37 = m2315pointerSlopE8SPZFQ(r20.getViewConfiguration(), r23);
        Ref.LongRef r38 = new Ref.LongRef();
        r38.element = r21;
        r13 = r20;
        r17 = r24;
        r110 = r38;
        r19 = r3;
        r16 = r37;
        r7 = 0.0f;
    L7:
        r3 = new DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1(r25);
        goto L8
    }

    /* JADX INFO: renamed from: awaitPointerSlopOrCancellation-pn7EDYM, reason: not valid java name */
    private static final Object m2313awaitPointerSlopOrCancellationpn7EDYM(AwaitPointerEventScope r16, long r17, int r19, Function2<? super PointerInputChange, ? super Float, Unit> r20, Function1<? super Offset, Float> r21, Continuation<? super PointerInputChange> r22) {
        if (m2314isPointerUpDmW0f2w(r16.getCurrentEvent(), r17) == false) goto L5;
        return null;
    L5:
        float r5 = m2315pointerSlopE8SPZFQ(r16.getViewConfiguration(), r19);
        Ref.LongRef r7 = new Ref.LongRef();
        r7.element = r17;
        float r2 = 0.0f;
    L6:
        PointerEvent r8 = (PointerEvent) AwaitPointerEventScope.awaitPointerEvent$default(r16, null, r22, 1, null);
        List r9 = r8.getChanges();
        int r10 = r9.size();
        int r11 = 0;
        int r12 = 0;
    L7:
        if (r12 >= r10) goto L12;
        Object r13 = r9.get(r12);
        float r18 = r2;
        if (Boolean.valueOf(PointerId.equals-impl0(((PointerInputChange) r13).getId-J3iCeTQ(), r7.element)).booleanValue() == true) goto L13;
        r12 = r12 + 1;
        r2 = r18;
    L13:
        Intrinsics.checkNotNull(r13);
        PointerInputChange r14 = (PointerInputChange) r13;
        if (r14.isConsumed() == true) goto L15;
        if (PointerEventKt.changedToUpIgnoreConsumed(r14) == false) goto L29;
        List r1 = r8.getChanges();
        int r3 = r1.size();
    L19:
        if (r11 >= r3) goto L24;
        Object r15 = r1.get(r11);
        if (Boolean.valueOf(((PointerInputChange) r15).getPressed()).booleanValue() == true) goto L25;
        r11 = r11 + 1;
    L25:
        PointerInputChange r23 = (PointerInputChange) r15;
        if (r23 == null) goto L27;
        r7.element = r23.getId-J3iCeTQ();
        float r4 = r18;
    L40:
        r2 = r4;
        goto L6
    L27:
        return null;
    L24:
        r15 = null;
        goto L25
    L29:
        float r6 = r18 + (((Number) r21.invoke(Offset.box-impl(r14.getPosition-F1C5BW0()))).floatValue() - ((Number) r21.invoke(Offset.box-impl(r14.getPreviousPosition-F1C5BW0()))).floatValue());
        if (Math.abs(r6) >= r5) goto L36;
        r16.awaitPointerEvent(PointerEventPass.Final, r22);
        if (r14.isConsumed() == true) goto L33;
        r4 = r6;
        goto L40
    L33:
        return null;
    L36:
        r20.invoke(r14, Float.valueOf(r6 - (Math.signum(r6) * r5)));
        if (r14.isConsumed() == true) goto L38;
        r4 = 0.0f;
        goto L40
    L38:
        return r14;
    L15:
        return null;
    L12:
        r18 = r2;
        r13 = null;
        goto L13
    }

    /* JADX INFO: renamed from: isPointerUp-DmW0f2w, reason: not valid java name */
    private static final boolean m2314isPointerUpDmW0f2w(PointerEvent r6, long r7) {
        List r8 = r6.getChanges();
        int r0 = r8.size();
        boolean r1 = false;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        Object r3 = r8.get(r2);
        if (PointerId.equals-impl0(((PointerInputChange) r3).getId-J3iCeTQ(), r7) == true) goto L9;
        r2 = r2 + 1;
    L9:
        PointerInputChange r4 = (PointerInputChange) r3;
        if (r4 == null) goto L15;
        if (r4.getPressed() != true) goto L15;
        r1 = true;
    L15:
        return true ^ r1;
    L8:
        r3 = null;
        goto L9
    }

    /* JADX INFO: renamed from: pointerSlop-E8SPZFQ, reason: not valid java name */
    public static final float m2315pointerSlopE8SPZFQ(ViewConfiguration r1, int r2) {
        if (PointerType.equals-impl0(r2, PointerType.Companion.getMouse-T8wyACA()) == false) goto L7;
        return r1.getTouchSlop() * mouseToTouchSlopRatio;
    L7:
        return r1.getTouchSlop();
    }

    static {
        float r0 = Dp.constructor-impl((float) 0.125d);
        mouseSlop = r0;
        float r1 = Dp.constructor-impl(18);
        defaultTouchSlop = r1;
        mouseToTouchSlopRatio = r0 / r1;
    }
}
