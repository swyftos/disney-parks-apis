package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: SelectionLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0000\u001a\u0018\u0010\u0014\u001a\u00020\u000b*\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0000\"\u000e\u0010\u000f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"getTextFieldSelectionLayout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "layoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "rawStartHandleOffset", "", "rawEndHandleOffset", "rawPreviousHandleOffset", "previousSelectionRange", "Landroidx/compose/ui/text/TextRange;", "isStartOfSelection", "", "isStartHandle", "getTextFieldSelectionLayout-RcvT-LA", "(Landroidx/compose/ui/text/TextLayoutResult;IIIJZZ)Landroidx/compose/foundation/text/selection/SelectionLayout;", "UNASSIGNED_SLOT", "resolve2dDirection", "Landroidx/compose/foundation/text/selection/Direction;", "x", "y", "isCollapsed", "Landroidx/compose/foundation/text/selection/Selection;", "layout", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SelectionLayoutKt {
    public static final int UNASSIGNED_SLOT = -1;

    /* JADX INFO: compiled from: SelectionLayout.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[Direction.values().length];
            r0[Direction.BEFORE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[Direction.ON.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[Direction.AFTER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$7n12-Oo0IQn8GRs7Z7qlrftD8n0, reason: not valid java name */
    public static /* synthetic */ Unit m2072$r8$lambda$7n12Oo0IQn8GRs7Z7qlrftD8n0(Ref.BooleanRef r0, SelectableInfo r1) {
        return isCollapsed$lambda$0(r0, r1);
    }

    /* JADX INFO: renamed from: getTextFieldSelectionLayout-RcvT-LA, reason: not valid java name */
    public static final SelectionLayout m2073getTextFieldSelectionLayoutRcvTLA(TextLayoutResult r8, int r9, int r10, int r11, long r12, boolean r14, boolean r15) {
        if (r14 == false) goto L5;
        Selection r13 = null;
    L7:
        return new SingleSelectionLayout(r15, 1, 1, r13, new SelectableInfo(1, 1, r9, r10, r11, r8));
    L5:
        r13 = new Selection(new Selection.AnchorInfo(SelectionHelpersKt.getTextDirectionForOffset(r8, TextRange.getStart-impl(r12)), TextRange.getStart-impl(r12), 1), new Selection.AnchorInfo(SelectionHelpersKt.getTextDirectionForOffset(r8, TextRange.getEnd-impl(r12)), TextRange.getEnd-impl(r12), 1), TextRange.getReversed-impl(r12));
        goto L7
    }

    public static final Direction resolve2dDirection(Direction r3, Direction r4) {
        int r5 = WhenMappings.$EnumSwitchMapping$0[r4.ordinal()];
        if (r5 == 1) goto L24;
        if (r5 == 2) goto L11;
        if (r5 != 3) goto L10;
        return Direction.AFTER;
    L10:
        throw new NoWhenBranchMatchedException();
    L11:
        int r6 = WhenMappings.$EnumSwitchMapping$0[r3.ordinal()];
        if (r6 == 1) goto L22;
        if (r6 == 2) goto L20;
        if (r6 != 3) goto L18;
        return Direction.AFTER;
    L18:
        throw new NoWhenBranchMatchedException();
    L20:
        return Direction.ON;
    L22:
        return Direction.BEFORE;
    L24:
        return Direction.BEFORE;
    }

    public static final boolean isCollapsed(Selection r5, SelectionLayout r6) {
        if (r5 != null) goto L5;
        return true;
    L5:
        if (r6 != null) goto L8;
        return true;
    L8:
        if (r5.getStart().getSelectableId() != r5.getEnd().getSelectableId()) goto L14;
        if (r5.getStart().getOffset() != r5.getEnd().getOffset()) goto L12;
        return true;
    L12:
        return false;
    L14:
        if (r5.getHandlesCrossed() == false) goto L16;
        Selection.AnchorInfo r1 = r5.getStart();
    L18:
        if (r1.getOffset() == 0) goto L21;
        return false;
    L21:
        if (r5.getHandlesCrossed() == false) goto L23;
        Selection.AnchorInfo r7 = r5.getEnd();
    L25:
        if (r6.getFirstInfo().getTextLength() == r7.getOffset()) goto L27;
        return false;
    L27:
        final Ref.BooleanRef r8 = new Ref.BooleanRef();
        r8.element = true;
        r6.forEachMiddleInfo(new SelectionLayoutKt$$ExternalSyntheticLambda0(r8));
        return r8.element;
    L23:
        r7 = r5.getStart();
        goto L25
    L16:
        r1 = r5.getEnd();
        goto L18
    }

    private static final Unit isCollapsed$lambda$0(Ref.BooleanRef r0, SelectableInfo r1) {
        if (r1.getInputText().length() <= 0) goto L6;
        r0.element = false;
    L6:
        return Unit.INSTANCE;
    }
}
