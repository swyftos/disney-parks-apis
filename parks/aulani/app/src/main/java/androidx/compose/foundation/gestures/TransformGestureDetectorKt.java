package androidx.compose.foundation.gestures;

import androidx.autofill.HintConstants;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: TransformGestureDetector.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a~\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042`\u0010\u0005\u001a\\\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\u0006H\u0086@¢\u0006\u0002\u0010\u000f\u001a\n\u0010\u0010\u001a\u00020\f*\u00020\u0011\u001a\u0013\u0010\u0012\u001a\u00020\f*\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\n\u0010\u0015\u001a\u00020\f*\u00020\u0011\u001a\u000f\u0010\u0016\u001a\u00020\u0007*\u00020\u0011¢\u0006\u0002\u0010\u0017\u001a\u0014\u0010\u0018\u001a\u00020\f*\u00020\u00112\b\b\u0002\u0010\u0019\u001a\u00020\u0004\u001a\u0019\u0010\u001a\u001a\u00020\u0007*\u00020\u00112\b\b\u0002\u0010\u0019\u001a\u00020\u0004¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, d2 = {"detectTransformGestures", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "panZoomLock", "", "onGesture", "Lkotlin/Function4;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "centroid", "pan", "", "zoom", "rotation", "(Landroidx/compose/ui/input/pointer/PointerInputScope;ZLkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateRotation", "Landroidx/compose/ui/input/pointer/PointerEvent;", "angle", "angle-k-4lQ0M", "(J)F", "calculateZoom", "calculatePan", "(Landroidx/compose/ui/input/pointer/PointerEvent;)J", "calculateCentroidSize", "useCurrent", "calculateCentroid", "(Landroidx/compose/ui/input/pointer/PointerEvent;Z)J", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TransformGestureDetectorKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2, reason: invalid class name */
    /* JADX INFO: compiled from: TransformGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2", f = "TransformGestureDetector.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {60, 62}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$awaitEachGesture", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom"}, s = {"L$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1"})
    static final class AnonymousClass2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function4<Offset, Offset, Float, Float, Unit> $onGesture;
        final /* synthetic */ boolean $panZoomLock;
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        int I$1;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(boolean r1, Function4<? super Offset, ? super Offset, ? super Float, ? super Float, Unit> r2, Continuation<? super AnonymousClass2> r3) {
            this.$panZoomLock = r1;
            this.$onGesture = r2;
            super(2, r3);
        }

        public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
            Continuation<Unit> r0 = new AnonymousClass2(this.$panZoomLock, this.$onGesture, r4);
            r0.L$0 = r3;
            return r0;
        }

        public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v4, types: [int] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x009f -> B:17:0x00a2). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r24) {
            Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r2 = this.label;
            float r3 = 1.0f;
            int r4 = 2;
            float r5 = 0.0f;
            boolean r6 = false;
            int r7 = 1;
            if (r2 == 0) goto L10;
            if (r2 == 1) goto L9;
            if (r2 != 2) goto L8;
            int r8 = this.I$1;
            float r9 = this.F$2;
            int r10 = this.I$0;
            long r11 = this.J$0;
            float r12 = this.F$1;
            float r13 = this.F$0;
            AwaitPointerEventScope r14 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r24);
            float r16 = 1.0f;
            Object r15 = r24;
        L17:
            PointerEvent r17 = (PointerEvent) r15;
            ?? r18 = r17.getChanges();
            int r19 = ((Collection) r18).size();
            float r110 = r5;
            ?? r20 = r6;
        L18:
            if (r20 >= r19) goto L23;
            if (((PointerInputChange) r18.get(r20)).isConsumed() == true) goto L21;
            r20 = r20 + 1;
            goto L18
        L21:
            ?? r21 = r7;
        L24:
            if (r21 != 0) goto L62;
            float r22 = TransformGestureDetectorKt.calculateZoom(r17);
            float r111 = TransformGestureDetectorKt.calculateRotation(r17);
            float r25 = r9;
            long r23 = TransformGestureDetectorKt.calculatePan(r17);
            if (r10 != 0) goto L40;
            r12 = r12 * r22;
            r13 = r13 + r111;
            r11 = Offset.plus-MK-Hz9U(r11, r23);
            float r112 = TransformGestureDetectorKt.calculateCentroidSize(r17, r6);
            Object r113 = r1;
            int r26 = 1;
            float r27 = Math.abs(1 - r12) * r112;
            float r114 = Math.abs(((3.1415927f * r13) * r112) / 180.0f);
            float r28 = Offset.getDistance-impl(r11);
            if (r27 > r25) goto L34;
            if (r114 > r25) goto L34;
            if (r28 > r25) goto L34;
        L41:
            if (r10 == 0) goto L60;
            long r115 = TransformGestureDetectorKt.calculateCentroid(r17, false);
            if (r8 == 0) goto L46;
            r111 = r110;
        L46:
            if (r111 == r110) goto L48;
        L52:
            int r29 = r8;
        L53:
            this.$onGesture.invoke(Offset.box-impl(r115), Offset.box-impl(r23), Boxing.boxFloat(r22), Boxing.boxFloat(r111));
        L54:
            List r30 = r17.getChanges();
            int r31 = r30.size();
            int r32 = 0;
        L55:
            if (r32 >= r31) goto L61;
            PointerInputChange r33 = (PointerInputChange) r30.get(r32);
            if (PointerEventKt.positionChanged(r33) == false) goto L59;
            r33.consume();
        L59:
            r32 = r32 + 1;
        L61:
            r8 = r29;
        L63:
            if (r21 != 0) goto L71;
            List r34 = r17.getChanges();
            int r35 = r34.size();
            int r36 = 0;
        L65:
            if (r36 >= r35) goto L71;
            if (((PointerInputChange) r34.get(r36)).getPressed() == true) goto L68;
            r36 = r36 + 1;
            goto L65
        L68:
            r9 = r25;
            r7 = r26;
            r3 = r16;
            r5 = r110;
            r1 = r113;
            r4 = 2;
            r6 = false;
        L14:
            this.L$0 = r14;
            this.F$0 = r13;
            this.F$1 = r12;
            this.J$0 = r11;
            this.I$0 = r10;
            this.F$2 = r9;
            this.I$1 = r8;
            this.label = r4;
            r16 = r3;
            r15 = AwaitPointerEventScope.awaitPointerEvent$default(r14, null, (Continuation) this, r7, null);
            if (r15 != r1) goto L17;
        L16:
            return r1;
        L71:
            return Unit.INSTANCE;
        L48:
            if (r22 != r16) goto L52;
            r29 = r8;
            if (Offset.equals-impl0(r23, Offset.Companion.getZero-F1C5BW0()) == true) goto L54;
        L60:
            r29 = r8;
        L34:
            if (this.$panZoomLock == true) goto L36;
        L38:
            r8 = 0;
        L39:
            r10 = 1;
            goto L41
        L36:
            if (r114 >= r25) goto L38;
            r8 = 1;
            goto L39
        L40:
            r113 = r1;
            r26 = 1;
            goto L41
        L62:
            r113 = r1;
            r26 = r7;
            r25 = r9;
            goto L63
        L23:
            r21 = r6;
            goto L24
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            r8 = this.I$1;
            r9 = this.F$2;
            r10 = this.I$0;
            r11 = this.J$0;
            r12 = this.F$1;
            r13 = this.F$0;
            r14 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r24);
            goto L14
        L10:
            ResultKt.throwOnFailure(r24);
            AwaitPointerEventScope r37 = (AwaitPointerEventScope) this.L$0;
            long r116 = Offset.Companion.getZero-F1C5BW0();
            float r38 = r37.getViewConfiguration().getTouchSlop();
            this.L$0 = r37;
            this.F$0 = 0.0f;
            this.F$1 = 1.0f;
            this.J$0 = r116;
            this.I$0 = 0;
            this.F$2 = r38;
            this.I$1 = 0;
            this.label = 1;
            if (TapGestureDetectorKt.awaitFirstDown$default(r37, false, null, (Continuation) this, 2, null) == r1) goto L16;
            r12 = 1.0f;
            r13 = 0.0f;
            r10 = 0;
            r11 = r116;
            r14 = r37;
            r9 = r38;
            r8 = 0;
            goto L14
        }
    }

    public static /* synthetic */ Object detectTransformGestures$default(PointerInputScope r0, boolean r1, Function4 r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return detectTransformGestures(r0, r1, r2, r3);
    }

    public static final Object detectTransformGestures(PointerInputScope r2, boolean r3, Function4<? super Offset, ? super Offset, ? super Float, ? super Float, Unit> r4, Continuation<? super Unit> r5) {
        Object r6 = ForEachGestureKt.awaitEachGesture(r2, new AnonymousClass2(r3, r4, null), r5);
        if (r6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r6;
    L6:
        return Unit.INSTANCE;
    }

    public static final float calculateRotation(PointerEvent r15) {
        List r0 = r15.getChanges();
        int r1 = r0.size();
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L3:
        int r5 = 1;
        if (r3 >= r1) goto L13;
        PointerInputChange r6 = (PointerInputChange) r0.get(r3);
        if (r6.getPreviousPressed() == true) goto L8;
    L10:
        r5 = 0;
    L11:
        r4 = r4 + r5;
        r3 = r3 + 1;
        goto L3
    L8:
        if (r6.getPressed() == false) goto L10;
    L13:
        if (r4 >= 2) goto L15;
        return 0.0f;
    L15:
        long r7 = calculateCentroid(r15, true);
        long r8 = calculateCentroid(r15, false);
        List r16 = r15.getChanges();
        int r9 = r16.size();
        float r10 = 0.0f;
        float r11 = 0.0f;
    L16:
        if (r2 >= r9) goto L30;
        PointerInputChange r12 = (PointerInputChange) r16.get(r2);
        if (r12.getPressed() == false) goto L28;
        if (r12.getPreviousPressed() == false) goto L28;
        long r13 = r12.getPosition-F1C5BW0();
        long r14 = Offset.minus-MK-Hz9U(r12.getPreviousPosition-F1C5BW0(), r8);
        long r17 = Offset.minus-MK-Hz9U(r13, r7);
        float r18 = m758anglek4lQ0M(r17) - m758anglek4lQ0M(r14);
        float r19 = Offset.getDistance-impl(Offset.plus-MK-Hz9U(r17, r14)) / 2.0f;
        if (r18 <= 180.0f) goto L25;
        r18 = r18 - 360.0f;
    L27:
        r11 = r11 + (r18 * r19);
        r10 = r10 + r19;
        goto L28
    L25:
        if (r18 >= (-180.0f)) goto L27;
        r18 = r18 + 360.0f;
    L28:
        r2 = r2 + 1;
        goto L16
    L30:
        if (r10 != 0.0f) goto L33;
        return 0.0f;
    L33:
        return r11 / r10;
    }

    public static final float calculateZoom(PointerEvent r3) {
        float r0 = calculateCentroidSize(r3, true);
        float r4 = calculateCentroidSize(r3, false);
        if (r0 != 0.0f) goto L6;
        return 1.0f;
    L6:
        if (r4 != 0.0f) goto L10;
        return 1.0f;
    L10:
        return r0 / r4;
    }

    public static final long calculatePan(PointerEvent r4) {
        long r0 = calculateCentroid(r4, true);
        if (Offset.equals-impl0(r0, Offset.Companion.getUnspecified-F1C5BW0()) == false) goto L7;
        return Offset.Companion.getZero-F1C5BW0();
    L7:
        return Offset.minus-MK-Hz9U(r0, calculateCentroid(r4, false));
    }

    public static /* synthetic */ float calculateCentroidSize$default(PointerEvent r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = true;
    L6:
        return calculateCentroidSize(r0, r1);
    }

    public static final float calculateCentroidSize(PointerEvent r8, boolean r9) {
        long r0 = calculateCentroid(r8, r9);
        float r3 = 0.0f;
        if (Offset.equals-impl0(r0, Offset.Companion.getUnspecified-F1C5BW0()) == false) goto L5;
        return 0.0f;
    L5:
        List r10 = r8.getChanges();
        int r2 = r10.size();
        int r4 = 0;
        int r5 = 0;
    L6:
        if (r4 >= r2) goto L17;
        PointerInputChange r6 = (PointerInputChange) r10.get(r4);
        if (r6.getPressed() == false) goto L15;
        if (r6.getPreviousPressed() == false) goto L15;
        if (r9 == false) goto L13;
        long r7 = r6.getPosition-F1C5BW0();
    L14:
        r3 = r3 + Offset.getDistance-impl(Offset.minus-MK-Hz9U(r7, r0));
        r5 = r5 + 1;
        goto L15
    L13:
        r7 = r6.getPreviousPosition-F1C5BW0();
    L15:
        r4 = r4 + 1;
        goto L6
    L17:
        return r3 / r5;
    }

    public static /* synthetic */ long calculateCentroid$default(PointerEvent r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = true;
    L6:
        return calculateCentroid(r0, r1);
    }

    public static final long calculateCentroid(PointerEvent r7, boolean r8) {
        long r0 = Offset.Companion.getZero-F1C5BW0();
        List r9 = r7.getChanges();
        int r2 = r9.size();
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r2) goto L13;
        PointerInputChange r5 = (PointerInputChange) r9.get(r3);
        if (r5.getPressed() == false) goto L12;
        if (r5.getPreviousPressed() == false) goto L12;
        if (r8 == false) goto L10;
        long r6 = r5.getPosition-F1C5BW0();
    L11:
        r0 = Offset.plus-MK-Hz9U(r0, r6);
        r4 = r4 + 1;
        goto L12
    L10:
        r6 = r5.getPreviousPosition-F1C5BW0();
    L12:
        r3 = r3 + 1;
        goto L3
    L13:
        if (r4 != 0) goto L17;
        return Offset.Companion.getUnspecified-F1C5BW0();
    L17:
        return Offset.div-tuRUvjQ(r0, r4);
    }

    /* JADX INFO: renamed from: angle-k-4lQ0M, reason: not valid java name */
    private static final float m758anglek4lQ0M(long r7) {
        int r0 = (int) (r7 >> 32);
        if (Float.intBitsToFloat(r0) != 0.0f) goto L8;
        if (Float.intBitsToFloat((int) (r7 & 4294967295L)) != 0.0f) goto L8;
        return 0.0f;
    L8:
        return ((-((float) Math.atan2(Float.intBitsToFloat(r0), Float.intBitsToFloat((int) (r7 & 4294967295L))))) * 180.0f) / 3.1415927f;
    }
}
