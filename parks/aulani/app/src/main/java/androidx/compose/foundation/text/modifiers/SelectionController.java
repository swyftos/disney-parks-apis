package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate;
import androidx.compose.foundation.text.selection.Selectable;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SelectionController.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectionController;", "Landroidx/compose/runtime/RememberObserver;", "selectableId", "", "selectionRegistrar", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "backgroundSelectionColor", "Landroidx/compose/ui/graphics/Color;", "params", "Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "<init>", "(JLandroidx/compose/foundation/text/selection/SelectionRegistrar;JLandroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "selectable", "Landroidx/compose/foundation/text/selection/Selectable;", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "onRemembered", "", "onForgotten", "onAbandoned", "updateTextLayout", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "updateGlobalPosition", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "draw", "drawScope", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectionController implements RememberObserver {
    public static final int $stable = 8;
    private final long backgroundSelectionColor;
    private final Modifier modifier;
    private StaticTextSelectionParams params;
    private Selectable selectable;
    private final long selectableId;
    private final SelectionRegistrar selectionRegistrar;

    public static /* synthetic */ TextLayoutResult $r8$lambda$1CsZhpZKB4NbMpK1efVYqnIWsgQ(SelectionController r0) {
        return onRemembered$lambda$2(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$H-iRLcDwoT6EtFDlz7B85RzfRUk, reason: not valid java name */
    public static /* synthetic */ LayoutCoordinates m2022$r8$lambda$HiRLcDwoT6EtFDlz7B85RzfRUk(SelectionController r0) {
        return onRemembered$lambda$1(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$Ka6o-SsX8OqYDLv4FSaB9bBbxao, reason: not valid java name */
    public static /* synthetic */ LayoutCoordinates m2023$r8$lambda$Ka6oSsX8OqYDLv4FSaB9bBbxao(SelectionController r0) {
        return modifier$lambda$0(r0);
    }

    static {
    }

    public /* synthetic */ SelectionController(long r1, SelectionRegistrar r3, long r4, StaticTextSelectionParams r6, DefaultConstructorMarker r7) {
        this(r1, r3, r4, r6);
    }

    private SelectionController(long r1, SelectionRegistrar r3, long r4, StaticTextSelectionParams r6) {
        this.selectableId = r1;
        this.selectionRegistrar = r3;
        this.backgroundSelectionColor = r4;
        this.params = r6;
        this.modifier = PointerIconKt.pointerHoverIcon$default(SelectionControllerKt.access$makeSelectionModifier(r3, r1, new SelectionController$$ExternalSyntheticLambda2(this)), PointerIcon.Companion.getText(), false, 2, null);
    }

    public /* synthetic */ SelectionController(long r9, SelectionRegistrar r11, long r12, StaticTextSelectionParams r14, int r15, DefaultConstructorMarker r16) {
        if ((r15 & 8) == 0) goto L5;
        r14 = StaticTextSelectionParams.Companion.getEmpty();
    L5:
        this(r9, r11, r12, r14, null);
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    private static final LayoutCoordinates modifier$lambda$0(SelectionController r0) {
        return r0.params.getLayoutCoordinates();
    }

    public void onRemembered() {
        this.selectable = this.selectionRegistrar.subscribe(new MultiWidgetSelectionDelegate(this.selectableId, new SelectionController$$ExternalSyntheticLambda0(this), new SelectionController$$ExternalSyntheticLambda1(this)));
    }

    private static final LayoutCoordinates onRemembered$lambda$1(SelectionController r0) {
        return r0.params.getLayoutCoordinates();
    }

    private static final TextLayoutResult onRemembered$lambda$2(SelectionController r0) {
        return r0.params.getTextLayoutResult();
    }

    public void onForgotten() {
        Selectable r0 = this.selectable;
        if (r0 == null) goto L6;
        this.selectionRegistrar.unsubscribe(r0);
        this.selectable = null;
        return;
    }

    public void onAbandoned() {
        Selectable r0 = this.selectable;
        if (r0 == null) goto L6;
        this.selectionRegistrar.unsubscribe(r0);
        this.selectable = null;
        return;
    }

    public final void updateTextLayout(TextLayoutResult r4) {
        TextLayoutResult r0 = this.params.getTextLayoutResult();
        if (r0 != null) goto L5;
    L7:
        this.params = StaticTextSelectionParams.copy$default(this.params, null, r4, 1, null);
        return;
    L5:
        if (Intrinsics.areEqual(r0.getLayoutInput().getText(), r4.getLayoutInput().getText()) == true) goto L7;
        this.selectionRegistrar.notifySelectableChange(this.selectableId);
        goto L7
    }

    public final void updateGlobalPosition(LayoutCoordinates r4) {
        this.params = StaticTextSelectionParams.copy$default(this.params, r4, null, 2, null);
        this.selectionRegistrar.notifyPositionChange(this.selectableId);
    }

    public final void draw(DrawScope r15) {
        Selection r1 = this.selectionRegistrar.getSubselections().get(this.selectableId);
        if (r1 != null) goto L6;
        return;
    L6:
        if (r1.getHandlesCrossed() == true) goto L8;
        int r2 = r1.getStart().getOffset();
    L10:
        if (r1.getHandlesCrossed() == true) goto L12;
        int r3 = r1.getEnd().getOffset();
    L13:
        if (r2 == r3) goto L36;
        Selectable r4 = this.selectable;
        if (r4 == null) goto L18;
        int r5 = r4.getLastVisibleOffset();
    L19:
        int r6 = RangesKt.coerceAtMost(r2, r5);
        int r7 = RangesKt.coerceAtMost(r3, r5);
        Path r8 = this.params.getPathForRange(r6, r7);
        if (r8 != null) goto L23;
        return;
    L23:
        if (this.params.getShouldClip() == false) goto L31;
        float r9 = Float.intBitsToFloat((int) (r15.getSize-NH-jbRc() >> 32));
        float r10 = Float.intBitsToFloat((int) (r15.getSize-NH-jbRc() & 4294967295L));
        int r11 = ClipOp.Companion.getIntersect-rtfAjoo();
        DrawContext r12 = r15.getDrawContext();
        long r13 = r12.getSize-NH-jbRc();
        r12.getCanvas().save();
        r12.getTransform().clipRect-N_I0leg(0.0f, 0.0f, r9, r10, r11);     // Catch: Throwable -> L28
        DrawScope.drawPath-LG529CI$default(r15, r8, this.backgroundSelectionColor, 0.0f, null, null, 0, 60, null);     // Catch: Throwable -> L28
        r12.getCanvas().restore();
        r12.setSize-uvyYCjk(r13);
        return;
    L28:
        th = move-exception;
        r12.getCanvas().restore();
        r12.setSize-uvyYCjk(r13);
        throw th;
    L31:
        DrawScope.drawPath-LG529CI$default(r15, r8, this.backgroundSelectionColor, 0.0f, null, null, 0, 60, null);
        return;
    L18:
        r5 = 0;
        goto L19
    L36:
        return;
    L12:
        r3 = r1.getStart().getOffset();
        goto L13
    L8:
        r2 = r1.getEnd().getOffset();
        goto L10
    }
}
