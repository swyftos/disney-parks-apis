package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: Transformable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J2\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ'\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\b\u0010#\u001a\u00020\u0015H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Landroidx/compose/foundation/gestures/TransformableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "state", "Landroidx/compose/foundation/gestures/TransformableState;", "canPan", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "", "lockRotationOnZoomPan", "enabled", "<init>", "(Landroidx/compose/foundation/gestures/TransformableState;Lkotlin/jvm/functions/Function1;ZZ)V", "updatedCanPan", "channel", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/TransformEvent;", "scrollConfig", "Landroidx/compose/foundation/gestures/ScrollConfig;", "onAttach", "", "pointerInputNode", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "pointerInputModifierMouse", "update", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "onCancelPointerInput", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class TransformableNode extends DelegatingNode implements PointerInputModifierNode, CompositionLocalConsumerModifierNode {
    private Function1<? super Offset, Boolean> canPan;
    private final Channel<TransformEvent> channel;
    private boolean enabled;
    private boolean lockRotationOnZoomPan;
    private PointerInputModifierNode pointerInputModifierMouse;
    private final SuspendingPointerInputModifierNode pointerInputNode;
    private ScrollConfig scrollConfig;
    private TransformableState state;
    private final Function1<Offset, Boolean> updatedCanPan;

    /* JADX INFO: renamed from: $r8$lambda$t6-MQmO8X4ADKO5PLoOjsnb4w_Q, reason: not valid java name */
    public static /* synthetic */ boolean m762$r8$lambda$t6MQmO8X4ADKO5PLoOjsnb4w_Q(TransformableNode r0, Offset r1) {
        return updatedCanPan$lambda$0(r0, r1);
    }

    public static final /* synthetic */ Channel access$getChannel$p(TransformableNode r0) {
        return r0.channel;
    }

    public static final /* synthetic */ boolean access$getEnabled$p(TransformableNode r0) {
        return r0.enabled;
    }

    public static final /* synthetic */ boolean access$getLockRotationOnZoomPan$p(TransformableNode r0) {
        return r0.lockRotationOnZoomPan;
    }

    public static final /* synthetic */ TransformableState access$getState$p(TransformableNode r0) {
        return r0.state;
    }

    public static final /* synthetic */ Function1 access$getUpdatedCanPan$p(TransformableNode r0) {
        return r0.updatedCanPan;
    }

    public TransformableNode(TransformableState r1, Function1<? super Offset, Boolean> r2, boolean r3, boolean r4) {
        this.state = r1;
        this.canPan = r2;
        this.lockRotationOnZoomPan = r3;
        this.enabled = r4;
        this.updatedCanPan = new TransformableNode$$ExternalSyntheticLambda0(this);
        this.channel = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.pointerInputNode = delegate((DelegatableNode) SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(new TransformableNode$pointerInputNode$1(this)));
    }

    private static final boolean updatedCanPan$lambda$0(TransformableNode r0, Offset r1) {
        return ((Boolean) r0.canPan.invoke(r1)).booleanValue();
    }

    public void onAttach() {
        super.onAttach();
        this.scrollConfig = AndroidScrollable_androidKt.platformScrollConfig(this);
    }

    public final void update(TransformableState r1, Function1<? super Offset, Boolean> r2, boolean r3, boolean r4) {
        this.canPan = r2;
        if (Intrinsics.areEqual(this.state, r1) == true) goto L5;
    L10:
        this.state = r1;
        this.enabled = r4;
        this.lockRotationOnZoomPan = r3;
        this.pointerInputNode.resetPointerInputHandler();
        return;
    L5:
        if (this.enabled != r4) goto L10;
        if (this.lockRotationOnZoomPan != r3) goto L10;
    }

    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
    public void m763onPointerEventH0pRuoY(PointerEvent r7, PointerEventPass r8, long r9) {
        final ScrollConfig r0 = this.scrollConfig;
        if (this.enabled == false) goto L13;
        List r1 = r7.getChanges();
        int r2 = r1.size();
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L13;
        if (PointerType.equals-impl0(((PointerInputChange) r1.get(r3)).getType-T8wyACA(), PointerType.Companion.getMouse-T8wyACA()) == true) goto L8;
        r3 = r3 + 1;
        goto L5
    L8:
        if (r0 == null) goto L13;
        if (this.pointerInputModifierMouse != null) goto L13;
        this.pointerInputModifierMouse = delegate((DelegatableNode) SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(new TransformableNode$onPointerEvent$2(this, r0)));
    L13:
        this.pointerInputNode.onPointerEvent-H0pRuoY(r7, r8, r9);
        PointerInputModifierNode r6 = this.pointerInputModifierMouse;
        if (r6 == null) goto L19;
        r6.onPointerEvent-H0pRuoY(r7, r8, r9);
        return;
    }

    public void onCancelPointerInput() {
        this.pointerInputNode.onCancelPointerInput();
        PointerInputModifierNode r1 = this.pointerInputModifierMouse;
        if (r1 == null) goto L6;
        r1.onCancelPointerInput();
        return;
    }
}
