package b1;

import j3.TextLayoutResult;
import j3.e3;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a#\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\t*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\u0011\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001a\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a#\u0010 \u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!¨\u0006$²\u0006\f\u0010\"\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"Lb1/s0;", "Lb1/y;", "info", "Lb1/a0$a;", "previousSelectionAnchor", "l", "(Lb1/s0;Lb1/y;Lb1/a0$a;)Lb1/a0$a;", "", "currentRawOffset", "", "isStart", "j", "(Lb1/y;IZ)Z", "currentLine", "currentOffset", "otherOffset", "crossed", "k", "(Lb1/y;IIIZZ)Lb1/a0$a;", "layout", "Lb1/k;", "boundaryFunction", "Lb1/a0;", "e", "(Lb1/s0;Lb1/k;)Lb1/a0;", "slot", "f", "(Lb1/y;ZZILb1/k;)Lb1/a0$a;", "h", "(Lb1/a0;Lb1/s0;)Lb1/a0;", "i", "newOffset", "g", "(Lb1/a0$a;Lb1/y;I)Lb1/a0$a;", "currentRawLine", "anchorSnappedToWordBoundary", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionAdjustment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAdjustment.kt\nandroidx/compose/foundation/text/selection/SelectionAdjustmentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,417:1\n1#2:418\n*E\n"})
public final class j0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Selection e(s0 s0Var, k kVar) {
        boolean z5 = s0Var.c() == m.CROSSED;
        return new Selection(f(s0Var.f(), z5, true, s0Var.getStartSlot(), kVar), f(s0Var.e(), z5, false, s0Var.getEndSlot(), kVar), z5);
    }

    private static final Selection.AnchorInfo f(y yVar, boolean z5, boolean z6, int i6, k kVar) {
        int rawStartHandleOffset = z6 ? yVar.getRawStartHandleOffset() : yVar.getRawEndHandleOffset();
        if (i6 != yVar.getSlot()) {
            return yVar.a(rawStartHandleOffset);
        }
        long jA = kVar.a(yVar, rawStartHandleOffset);
        return yVar.a(z5 ^ z6 ? e3.n(jA) : e3.i(jA));
    }

    private static final Selection.AnchorInfo g(Selection.AnchorInfo anchorInfo, y yVar, int i6) {
        return Selection.AnchorInfo.b(anchorInfo, yVar.getTextLayoutResult().c(i6), i6, 0L, 4, null);
    }

    @NotNull
    public static final Selection h(@NotNull Selection selection, @NotNull s0 s0Var) {
        if (u0.c(selection, s0Var)) {
            return (s0Var.getSize() > 1 || s0Var.getPreviousSelection() == null || s0Var.getInfo().c().length() == 0) ? selection : i(selection, s0Var);
        }
        return selection;
    }

    private static final Selection i(Selection selection, s0 s0Var) {
        y info = s0Var.getInfo();
        String strC = info.c();
        int rawStartHandleOffset = info.getRawStartHandleOffset();
        int length = strC.length();
        if (rawStartHandleOffset == 0) {
            int iC = p009p0.e3.c(strC, 0);
            return s0Var.getIsStartHandle() ? Selection.b(selection, g(selection.getStart(), info, iC), null, true, 2, null) : Selection.b(selection, null, g(selection.getEnd(), info, iC), false, 1, null);
        }
        if (rawStartHandleOffset == length) {
            int iD = p009p0.e3.d(strC, length);
            return s0Var.getIsStartHandle() ? Selection.b(selection, g(selection.getStart(), info, iD), null, false, 2, null) : Selection.b(selection, null, g(selection.getEnd(), info, iD), true, 1, null);
        }
        Selection previousSelection = s0Var.getPreviousSelection();
        boolean z5 = previousSelection != null && previousSelection.getHandlesCrossed();
        int iD2 = s0Var.getIsStartHandle() ^ z5 ? p009p0.e3.d(strC, rawStartHandleOffset) : p009p0.e3.c(strC, rawStartHandleOffset);
        return s0Var.getIsStartHandle() ? Selection.b(selection, g(selection.getStart(), info, iD2), null, z5, 2, null) : Selection.b(selection, null, g(selection.getEnd(), info, iD2), z5, 1, null);
    }

    private static final boolean j(y yVar, int i6, boolean z5) {
        if (yVar.getRawPreviousHandleOffset() == -1) {
            return true;
        }
        if (i6 == yVar.getRawPreviousHandleOffset()) {
            return false;
        }
        if (z5 ^ (yVar.d() == m.CROSSED)) {
            return i6 < yVar.getRawPreviousHandleOffset();
        }
        return i6 > yVar.getRawPreviousHandleOffset();
    }

    private static final Selection.AnchorInfo k(y yVar, int i6, int i7, int i8, boolean z5, boolean z6) {
        int iU;
        int iP;
        long jC = yVar.getTextLayoutResult().C(i7);
        if (yVar.getTextLayoutResult().q(e3.n(jC)) == i6) {
            iU = e3.n(jC);
        } else {
            iU = i6 >= yVar.getTextLayoutResult().n() ? yVar.getTextLayoutResult().u(yVar.getTextLayoutResult().n() - 1) : yVar.getTextLayoutResult().u(i6);
        }
        if (yVar.getTextLayoutResult().q(e3.i(jC)) == i6) {
            iP = e3.i(jC);
        } else {
            iP = i6 >= yVar.getTextLayoutResult().n() ? TextLayoutResult.p(yVar.getTextLayoutResult(), yVar.getTextLayoutResult().n() - 1, false, 2, null) : TextLayoutResult.p(yVar.getTextLayoutResult(), i6, false, 2, null);
        }
        if (iU == i8) {
            return yVar.a(iP);
        }
        if (iP == i8) {
            return yVar.a(iU);
        }
        if (!(z5 ^ z6) ? i7 >= iU : i7 > iP) {
            iU = iP;
        }
        return yVar.a(iU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Selection.AnchorInfo l(final s0 s0Var, final y yVar, Selection.AnchorInfo anchorInfo) {
        final int rawStartHandleOffset = s0Var.getIsStartHandle() ? yVar.getRawStartHandleOffset() : yVar.getRawEndHandleOffset();
        if ((s0Var.getIsStartHandle() ? s0Var.getStartSlot() : s0Var.getEndSlot()) != yVar.getSlot()) {
            return yVar.a(rawStartHandleOffset);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazy = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: b1.h0
            public final Object invoke() {
                return Integer.valueOf(j0.m(yVar, rawStartHandleOffset));
            }
        });
        final int rawEndHandleOffset = s0Var.getIsStartHandle() ? yVar.getRawEndHandleOffset() : yVar.getRawStartHandleOffset();
        Lazy lazy2 = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: b1.i0
            public final Object invoke() {
                return j0.o(yVar, rawStartHandleOffset, rawEndHandleOffset, s0Var, lazy);
            }
        });
        if (yVar.getSelectableId() != anchorInfo.getSelectableId()) {
            return p(lazy2);
        }
        int rawPreviousHandleOffset = yVar.getRawPreviousHandleOffset();
        if (rawStartHandleOffset == rawPreviousHandleOffset) {
            return anchorInfo;
        }
        if (n(lazy) != yVar.getTextLayoutResult().q(rawPreviousHandleOffset)) {
            return p(lazy2);
        }
        int offset = anchorInfo.getOffset();
        long jC = yVar.getTextLayoutResult().C(offset);
        if (j(yVar, rawStartHandleOffset, s0Var.getIsStartHandle())) {
            return (offset == e3.n(jC) || offset == e3.i(jC)) ? p(lazy2) : yVar.a(rawStartHandleOffset);
        }
        return yVar.a(rawStartHandleOffset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(y yVar, int i6) {
        return yVar.getTextLayoutResult().q(i6);
    }

    private static final int n(Lazy<Integer> lazy) {
        return ((Number) lazy.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Selection.AnchorInfo o(y yVar, int i6, int i7, s0 s0Var, Lazy lazy) {
        return k(yVar, n(lazy), i6, i7, s0Var.getIsStartHandle(), s0Var.c() == m.CROSSED);
    }

    private static final Selection.AnchorInfo p(Lazy<Selection.AnchorInfo> lazy) {
        return (Selection.AnchorInfo) lazy.getValue();
    }
}
