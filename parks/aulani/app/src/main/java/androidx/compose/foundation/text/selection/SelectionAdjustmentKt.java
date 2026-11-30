package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectionAdjustment.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\u001a\u001c\u0010\u0006\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002\u001a4\u0010\u000b\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002\u001a\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\u001a,\u0010\u0015\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\u001a\u0014\u0010\u0017\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0000\u001a\u0014\u0010\u0018\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0002\u001a\u001c\u0010\u0019\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\tH\u0002¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"updateSelectionBoundary", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "info", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "previousSelectionAnchor", "isExpanding", "", "currentRawOffset", "", "isStart", "snapToWordBoundary", "currentLine", "currentOffset", "otherOffset", "crossed", "adjustToBoundaries", "Landroidx/compose/foundation/text/selection/Selection;", "layout", "boundaryFunction", "Landroidx/compose/foundation/text/selection/BoundaryFunction;", "anchorOnBoundary", "slot", "ensureAtLeastOneChar", "expandOneChar", "changeOffset", "newOffset", "foundation_release", "currentRawLine", "anchorSnappedToWordBoundary"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SelectionAdjustmentKt {
    /* JADX INFO: renamed from: $r8$lambda$cdrmv95VOxVqZ-3naG3SMsOi-rY, reason: not valid java name */
    public static /* synthetic */ int m2059$r8$lambda$cdrmv95VOxVqZ3naG3SMsOirY(SelectableInfo r0, int r1) {
        return updateSelectionBoundary$lambda$0(r0, r1);
    }

    public static /* synthetic */ Selection.AnchorInfo $r8$lambda$detVHnvfDg_kJt37Iwhx7np8h1Y(SelectableInfo r0, int r1, int r2, SelectionLayout r3, Lazy r4) {
        return updateSelectionBoundary$lambda$2(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ Selection access$adjustToBoundaries(SelectionLayout r0, BoundaryFunction r1) {
        return adjustToBoundaries(r0, r1);
    }

    public static final /* synthetic */ Selection.AnchorInfo access$updateSelectionBoundary(SelectionLayout r0, SelectableInfo r1, Selection.AnchorInfo r2) {
        return updateSelectionBoundary(r0, r1, r2);
    }

    private static final Selection.AnchorInfo updateSelectionBoundary(final SelectionLayout r9, final SelectableInfo r10, Selection.AnchorInfo r11) {
        if (r9.isStartHandle() == false) goto L5;
        int r0 = r10.getRawStartHandleOffset();
    L6:
        final int r3 = r0;
        if (r9.isStartHandle() == false) goto L9;
        int r1 = r9.getStartSlot();
    L11:
        if (r1 != r10.getSlot()) goto L13;
        final Lazy r6 = LazyKt.lazy(LazyThreadSafetyMode.NONE, new SelectionAdjustmentKt$$ExternalSyntheticLambda0(r10, r3));
        if (r9.isStartHandle() == false) goto L17;
        int r2 = r10.getRawEndHandleOffset();
    L18:
        final int r4 = r2;
        Lazy r12 = LazyKt.lazy(LazyThreadSafetyMode.NONE, new SelectionAdjustmentKt$$ExternalSyntheticLambda1(r10, r3, r4, r9, r6));
        if (r10.getSelectableId() != r11.getSelectableId()) goto L21;
        int r13 = r10.getRawPreviousHandleOffset();
        if (r3 != r13) goto L25;
        return r11;
    L25:
        int r14 = r10.getTextLayoutResult().getLineForOffset(r13);
        if (updateSelectionBoundary$lambda$1(r6) != r14) goto L28;
        int r15 = r11.getOffset();
        long r5 = r10.getTextLayoutResult().getWordBoundary--jx7JFs(r15);
        if (isExpanding(r10, r3, r9.isStartHandle()) == true) goto L34;
        return r10.anchorForOffset(r3);
    L34:
        if (r15 == TextRange.getStart-impl(r5)) goto L41;
        if (r15 == TextRange.getEnd-impl(r5)) goto L41;
        return r10.anchorForOffset(r3);
    L41:
        return updateSelectionBoundary$lambda$3(r12);
    L28:
        return updateSelectionBoundary$lambda$3(r12);
    L21:
        return updateSelectionBoundary$lambda$3(r12);
    L17:
        r2 = r10.getRawStartHandleOffset();
        goto L18
    L13:
        return r10.anchorForOffset(r3);
    L9:
        r1 = r9.getEndSlot();
        goto L11
    L5:
        r0 = r10.getRawEndHandleOffset();
        goto L6
    }

    private static final int updateSelectionBoundary$lambda$0(SelectableInfo r0, int r1) {
        return r0.getTextLayoutResult().getLineForOffset(r1);
    }

    private static final int updateSelectionBoundary$lambda$1(Lazy<Integer> r0) {
        return ((Number) r0.getValue()).intValue();
    }

    private static final Selection.AnchorInfo updateSelectionBoundary$lambda$3(Lazy<Selection.AnchorInfo> r0) {
        return (Selection.AnchorInfo) r0.getValue();
    }

    private static final Selection.AnchorInfo updateSelectionBoundary$lambda$2(SelectableInfo r6, int r7, int r8, SelectionLayout r9, Lazy r10) {
        int r1 = updateSelectionBoundary$lambda$1(r10);
        boolean r4 = r9.isStartHandle();
        if (r9.getCrossStatus() != CrossStatus.CROSSED) goto L5;
        boolean r11 = true;
    L7:
        return snapToWordBoundary(r6, r1, r7, r8, r4, r11);
    L5:
        r11 = false;
        goto L7
    }

    private static final boolean isExpanding(SelectableInfo r4, int r5, boolean r6) {
        if (r4.getRawPreviousHandleOffset() != (-1)) goto L6;
        return true;
    L6:
        if (r5 != r4.getRawPreviousHandleOffset()) goto L9;
        return false;
    L9:
        if (r4.getRawCrossStatus() != CrossStatus.CROSSED) goto L11;
        boolean r0 = true;
    L13:
        if ((r6 ^ r0) == false) goto L19;
        if (r5 >= r4.getRawPreviousHandleOffset()) goto L17;
        return true;
    L17:
        return false;
    L19:
        if (r5 <= r4.getRawPreviousHandleOffset()) goto L21;
        return true;
    L21:
        return false;
    L11:
        r0 = false;
        goto L13
    }

    private static final Selection.AnchorInfo snapToWordBoundary(SelectableInfo r5, int r6, int r7, int r8, boolean r9, boolean r10) {
        long r0 = r5.getTextLayoutResult().getWordBoundary--jx7JFs(r7);
        if (r5.getTextLayoutResult().getLineForOffset(TextRange.getStart-impl(r0)) != r6) goto L6;
        int r2 = TextRange.getStart-impl(r0);
    L10:
        if (r5.getTextLayoutResult().getLineForOffset(TextRange.getEnd-impl(r0)) != r6) goto L13;
        int r11 = TextRange.getEnd-impl(r0);
    L16:
        if (r2 == r8) goto L18;
        if (r11 != r8) goto L23;
        return r5.anchorForOffset(r2);
    L23:
        if ((r9 ^ r10) == false) goto L26;
        if (r7 <= r11) goto L29;
    L27:
        r2 = r11;
    L29:
        return r5.anchorForOffset(r2);
    L26:
        if (r7 < r2) goto L29;
    L18:
        return r5.anchorForOffset(r11);
    L13:
        if (r6 < r5.getTextLayoutResult().getLineCount()) goto L15;
        r11 = TextLayoutResult.getLineEnd$default(r5.getTextLayoutResult(), r5.getTextLayoutResult().getLineCount() - 1, false, 2, null);
        goto L16
    L15:
        r11 = TextLayoutResult.getLineEnd$default(r5.getTextLayoutResult(), r6, false, 2, null);
        goto L16
    L6:
        if (r6 < r5.getTextLayoutResult().getLineCount()) goto L8;
        r2 = r5.getTextLayoutResult().getLineStart(r5.getTextLayoutResult().getLineCount() - 1);
        goto L10
    L8:
        r2 = r5.getTextLayoutResult().getLineStart(r6);
        goto L10
    }

    private static final Selection adjustToBoundaries(SelectionLayout r6, BoundaryFunction r7) {
        if (r6.getCrossStatus() != CrossStatus.CROSSED) goto L5;
        boolean r0 = true;
    L7:
        return new Selection(anchorOnBoundary(r6.getStartInfo(), r0, true, r6.getStartSlot(), r7), anchorOnBoundary(r6.getEndInfo(), r0, false, r6.getEndSlot(), r7), r0);
    L5:
        r0 = false;
        goto L7
    }

    private static final Selection.AnchorInfo anchorOnBoundary(SelectableInfo r2, boolean r3, boolean r4, int r5, BoundaryFunction r6) {
        if (r4 == false) goto L4;
        int r0 = r2.getRawStartHandleOffset();
    L6:
        if (r5 != r2.getSlot()) goto L8;
        long r7 = r6.mo2038getBoundaryfzxv0v0(r2, r0);
        if ((r3 ^ r4) == false) goto L12;
        int r8 = TextRange.getStart-impl(r7);
    L14:
        return r2.anchorForOffset(r8);
    L12:
        r8 = TextRange.getEnd-impl(r7);
        goto L14
    L8:
        return r2.anchorForOffset(r0);
    L4:
        r0 = r2.getRawEndHandleOffset();
        goto L6
    }

    public static final Selection ensureAtLeastOneChar(Selection r3, SelectionLayout r4) {
        if (SelectionLayoutKt.isCollapsed(r3, r4) == false) goto L16;
        String r0 = r4.getCurrentInfo().getInputText();
        if (r4.getSize() <= 1) goto L8;
        return r3;
    L8:
        if (r4.getPreviousSelection() != null) goto L10;
        return r3;
    L10:
        if (r0.length() != 0) goto L13;
        return r3;
    L13:
        return expandOneChar(r3, r4);
    L16:
        return r3;
    }

    private static final Selection expandOneChar(Selection r9, SelectionLayout r10) {
        SelectableInfo r0 = r10.getCurrentInfo();
        String r1 = r0.getInputText();
        int r2 = r0.getRawStartHandleOffset();
        int r3 = r1.length();
        if (r2 != 0) goto L11;
        int r4 = StringHelpers_androidKt.findFollowingBreak(r1, 0);
        if (r10.isStartHandle() == false) goto L9;
        return Selection.copy$default(r9, changeOffset(r9.getStart(), r0, r4), null, true, 2, null);
    L9:
        return Selection.copy$default(r9, null, changeOffset(r9.getEnd(), r0, r4), false, 1, null);
    L11:
        if (r2 != r3) goto L18;
        int r5 = StringHelpers_androidKt.findPrecedingBreak(r1, r3);
        if (r10.isStartHandle() == false) goto L17;
        return Selection.copy$default(r9, changeOffset(r9.getStart(), r0, r5), null, false, 2, null);
    L17:
        return Selection.copy$default(r9, null, changeOffset(r9.getEnd(), r0, r5), true, 1, null);
    L18:
        Selection r6 = r10.getPreviousSelection();
        if (r6 != null) goto L21;
    L23:
        boolean r7 = false;
    L25:
        if ((r10.isStartHandle() ^ r7) == false) goto L27;
        int r8 = StringHelpers_androidKt.findPrecedingBreak(r1, r2);
    L29:
        if (r10.isStartHandle() == false) goto L33;
        return Selection.copy$default(r9, changeOffset(r9.getStart(), r0, r8), null, r7, 2, null);
    L33:
        return Selection.copy$default(r9, null, changeOffset(r9.getEnd(), r0, r8), r7, 1, null);
    L27:
        r8 = StringHelpers_androidKt.findFollowingBreak(r1, r2);
        goto L29
    L21:
        if (r6.getHandlesCrossed() != true) goto L23;
        r7 = true;
        goto L25
    }

    private static final Selection.AnchorInfo changeOffset(Selection.AnchorInfo r7, SelectableInfo r8, int r9) {
        return Selection.AnchorInfo.copy$default(r7, r8.getTextLayoutResult().getBidiRunDirection(r9), r9, 0, 4, null);
    }
}
