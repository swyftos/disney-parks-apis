package b1;

import j3.TextLayoutResult;
import j3.e3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\b*\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lj3/b3;", "layoutResult", "", "rawStartHandleOffset", "rawEndHandleOffset", "rawPreviousHandleOffset", "Lj3/e3;", "previousSelectionRange", "", "isStartOfSelection", "isStartHandle", "Lb1/s0;", "b", "(Lj3/b3;IIIJZZ)Lb1/s0;", "Lb1/a0;", "layout", "c", "(Lb1/a0;Lb1/s0;)Z", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class u0 {
    @NotNull
    public static final s0 b(@NotNull TextLayoutResult textLayoutResult, int i6, int i7, int i8, long j6, boolean z5, boolean z6) {
        return new SingleSelectionLayout(z6, 1, 1, z5 ? null : new Selection(new Selection.AnchorInfo(r0.a(textLayoutResult, e3.n(j6)), e3.n(j6), 1L), new Selection.AnchorInfo(r0.a(textLayoutResult, e3.i(j6)), e3.i(j6), 1L), e3.m(j6)), new y(1L, 1, i6, i7, i8, textLayoutResult));
    }

    public static final boolean c(@Nullable Selection selection, @Nullable s0 s0Var) {
        if (selection == null || s0Var == null) {
            return true;
        }
        if (selection.getStart().getSelectableId() == selection.getEnd().getSelectableId()) {
            return selection.getStart().getOffset() == selection.getEnd().getOffset();
        }
        if ((selection.getHandlesCrossed() ? selection.getStart() : selection.getEnd()).getOffset() != 0) {
            return false;
        }
        if (s0Var.h().l() != (selection.getHandlesCrossed() ? selection.getEnd() : selection.getStart()).getOffset()) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        s0Var.k(new Function1() { // from class: b1.t0
            public final Object invoke(Object obj) {
                return u0.d(booleanRef, (y) obj);
            }
        });
        return booleanRef.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Ref.BooleanRef booleanRef, y yVar) {
        if (yVar.c().length() > 0) {
            booleanRef.element = false;
        }
        return Unit.INSTANCE;
    }
}
