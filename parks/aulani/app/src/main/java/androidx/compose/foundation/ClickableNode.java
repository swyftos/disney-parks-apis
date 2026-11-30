package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.Role;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0017\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001aH\u0016¢\u0006\u0004\b%\u0010&J\b\u0010'\u001a\u00020\u000fH\u0016JQ\u0010(\u001a\u00020\u000f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b)J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020,H\u0004¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010+\u001a\u00020,H\u0004¢\u0006\u0004\b0\u0010.R\u0014\u0010\u0012\u001a\u00020\u0007X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u0014R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Landroidx/compose/foundation/ClickableNode;", "Landroidx/compose/foundation/AbstractClickableNode;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "useLocalIndication", "", "enabled", "onClickLabel", "", "role", "Landroidx/compose/ui/semantics/Role;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;ZZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "isSuspendingPointerInputEnabled", "isSuspendingPointerInputEnabled$annotations", "()V", "createPointerInputNodeIfNeeded", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "getExtendedTouchPadding", "Landroidx/compose/ui/geometry/Size;", "size", "Landroidx/compose/ui/unit/IntSize;", "getExtendedTouchPadding-hWWAJMo", "(J)J", "downEvent", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "onCancelPointerInput", "update", "update-O2vRcR0", "onClickKeyDownEvent", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "onClickKeyDownEvent-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "onClickKeyUpEvent", "onClickKeyUpEvent-ZmokQxo", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ClickableNode extends AbstractClickableNode {
    public static final int $stable = 8;
    private PointerInputChange downEvent;
    private final boolean isSuspendingPointerInputEnabled;

    /* JADX INFO: renamed from: androidx.compose.foundation.ClickableNode$createPointerInputNodeIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements PointerInputEventHandler {
        final /* synthetic */ ClickableNode this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.ClickableNode$createPointerInputNodeIfNeeded$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Clickable.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "offset", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.ClickableNode$createPointerInputNodeIfNeeded$1$1", f = "Clickable.kt", i = {}, l = {959}, m = "invokeSuspend", n = {}, s = {})
        static final class C00081 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
            /* synthetic */ long J$0;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ClickableNode this$0;

            C00081(ClickableNode r1, Continuation<? super C00081> r2) {
                this.this$0 = r1;
                super(3, r2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4, Object r5) {
                return m408invoked4ec7I((PressGestureScope) r3, ((Offset) r4).unbox-impl(), (Continuation) r5);
            }

            /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
            public final Object m408invoked4ec7I(PressGestureScope r2, long r3, Continuation<? super Unit> r5) {
                C00081 r0 = new C00081(this.this$0, r5);
                r0.L$0 = r2;
                r0.J$0 = r3;
                return r0.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object r7) {
                Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int r1 = this.label;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                ResultKt.throwOnFailure(r7);
            L14:
                return Unit.INSTANCE;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                ResultKt.throwOnFailure(r7);
                PressGestureScope r8 = (PressGestureScope) this.L$0;
                long r3 = this.J$0;
                if (this.this$0.getEnabled() == false) goto L14;
                this.label = 1;
                if (this.this$0.m312handlePressInteractiond4ec7I(r8, r3, (Continuation) this) != r0) goto L14;
                return r0;
            }
        }

        public static /* synthetic */ Unit $r8$lambda$B5jNR97G4T1Cftnye006W661iqc(ClickableNode r0, Offset r1) {
            return invoke$lambda$0(r0, r1);
        }

        AnonymousClass1(ClickableNode r1) {
            this.this$0 = r1;
        }

        public final Object invoke(PointerInputScope r4, Continuation<? super Unit> r5) {
            C00081 r0 = new C00081(this.this$0, null);
            final ClickableNode r3 = this.this$0;
            Object r6 = TapGestureDetectorKt.detectTapAndPress(r4, r0, new ClickableNode$createPointerInputNodeIfNeeded$1$$ExternalSyntheticLambda0(r3), r5);
            if (r6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
            return r6;
        L6:
            return Unit.INSTANCE;
        }

        private static final Unit invoke$lambda$0(ClickableNode r0, Offset r1) {
            if (r0.getEnabled() == false) goto L6;
            r0.getOnClick().invoke();
        L6:
            return Unit.INSTANCE;
        }
    }

    static {
    }

    public /* synthetic */ ClickableNode(MutableInteractionSource r1, IndicationNodeFactory r2, boolean r3, boolean r4, String r5, Role r6, Function0 r7, DefaultConstructorMarker r8) {
        this(r1, r2, r3, r4, r5, r6, r7);
    }

    private static /* synthetic */ void isSuspendingPointerInputEnabled$annotations() {
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    /* JADX INFO: renamed from: onClickKeyDownEvent-ZmokQxo */
    protected final boolean mo315onClickKeyDownEventZmokQxo(KeyEvent r1) {
        return false;
    }

    private ClickableNode(MutableInteractionSource r10, IndicationNodeFactory r11, boolean r12, boolean r13, String r14, Role r15, Function0<Unit> r16) {
        super(r10, r11, r12, r13, r14, r15, r16, null);
        if (ComposeFoundationFlags.isDetectTapGesturesImmediateCoroutineDispatchEnabled == true) goto L5;
    L8:
        boolean r17 = true;
    L9:
        this.isSuspendingPointerInputEnabled = r17;
        return;
    L5:
        if (ComposeFoundationFlags.isNonSuspendingPointerInputInClickableEnabled == false) goto L8;
        r17 = false;
        goto L9
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public SuspendingPointerInputModifierNode createPointerInputNodeIfNeeded() {
        if (this.isSuspendingPointerInputEnabled == true) goto L5;
        return null;
    L5:
        return SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(new AnonymousClass1(this));
    }

    /* JADX INFO: renamed from: getExtendedTouchPadding-hWWAJMo, reason: not valid java name */
    private final long m406getExtendedTouchPaddinghWWAJMo(long r8) {
        long r0 = DelegatableNodeKt.requireDensity((DelegatableNode) this).toSize-XkaWNTQ(((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalViewConfiguration())).getMinimumTouchTargetSize-MYxV2XQ());
        float r2 = Math.max(0.0f, Float.intBitsToFloat((int) (r0 >> 32)) - ((int) (r8 >> 32))) / 2.0f;
        float r9 = Math.max(0.0f, Float.intBitsToFloat((int) (r0 & 4294967295L)) - ((int) (r8 & 4294967295L))) / 2.0f;
        long r1 = Float.floatToRawIntBits(r2);
        return Size.constructor-impl((((long) Float.floatToRawIntBits(r9)) & 4294967295L) | (r1 << 32));
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo318onPointerEventH0pRuoY(PointerEvent r7, PointerEventPass r8, long r9) {
        super.mo318onPointerEventH0pRuoY(r7, r8, r9);
        if (this.isSuspendingPointerInputEnabled == true) goto L62;
        int r2 = 0;
        if (r8 != PointerEventPass.Main) goto L36;
        PointerInputChange r10 = this.downEvent;
        if (r10 == null) goto L10;
        List r0 = r7.getChanges();
        int r3 = r0.size();
        int r4 = 0;
    L16:
        if (r4 >= r3) goto L30;
        if (PointerEventKt.changedToUp((PointerInputChange) r0.get(r4)) == false) goto L19;
        r4 = r4 + 1;
        goto L16
    L19:
        long r5 = m406getExtendedTouchPaddinghWWAJMo(r9);
        List r11 = r7.getChanges();
        int r12 = r11.size();
    L20:
        if (r2 >= r12) goto L58;
        PointerInputChange r1 = (PointerInputChange) r11.get(r2);
        if (r1.isConsumed() == true) goto L27;
        if (PointerEventKt.isOutOfBounds-jwHxaWs(r1, r9, r5) == true) goto L27;
        r2 = r2 + 1;
    L27:
        this.downEvent = null;
        handlePressInteractionCancel();
        return;
    L58:
        return;
    L30:
        ((PointerInputChange) r7.getChanges().get(0)).consume();
        if (getEnabled() == false) goto L33;
        m313handlePressInteractionReleasek4lQ0M(r10.getPosition-F1C5BW0());
        getOnClick().invoke();
    L33:
        this.downEvent = null;
        return;
    L10:
        if (TapGestureDetectorKt.isChangedToDown$default(r7, true, false, 2, null) == false) goto L48;
        PointerInputChange r13 = (PointerInputChange) r7.getChanges().get(0);
        r13.consume();
        this.downEvent = r13;
        if (getEnabled() == false) goto L59;
        m314handlePressInteractionStartk4lQ0M(r13.getPosition-F1C5BW0());
        return;
    L59:
        return;
    L48:
        return;
    L36:
        if (r8 == PointerEventPass.Final) goto L38;
        return;
    L38:
        if (this.downEvent == null) goto L61;
        List r14 = r7.getChanges();
        int r15 = r14.size();
    L40:
        if (r2 >= r15) goto L63;
        PointerInputChange r16 = (PointerInputChange) r14.get(r2);
        if (r16.isConsumed() == false) goto L47;
        if (Intrinsics.areEqual(r16, this.downEvent) == true) goto L47;
        this.downEvent = null;
        handlePressInteractionCancel();
        return;
    L47:
        r2 = r2 + 1;
        goto L40
    L63:
        return;
    L61:
        return;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public void onCancelPointerInput() {
        super.onCancelPointerInput();
        if (this.downEvent == null) goto L6;
        this.downEvent = null;
        handlePressInteractionCancel();
        return;
    }

    /* JADX INFO: renamed from: update-O2vRcR0, reason: not valid java name */
    public final void m407updateO2vRcR0(MutableInteractionSource r1, IndicationNodeFactory r2, boolean r3, boolean r4, String r5, Role r6, Function0<Unit> r7) {
        m320updateCommonO2vRcR0(r1, r2, r3, r4, r5, r6, r7);
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    /* JADX INFO: renamed from: onClickKeyUpEvent-ZmokQxo */
    protected final boolean mo316onClickKeyUpEventZmokQxo(KeyEvent r1) {
        getOnClick().invoke();
        return true;
    }
}
