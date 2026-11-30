package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: OffsetMappingCalculator.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Landroidx/compose/foundation/text/input/internal/OffsetMappingCalculator;", "", "<init>", "()V", "ops", "Landroidx/compose/foundation/text/input/internal/OpArray;", "[I", "opsSize", "", "recordEditOperation", "", "sourceStart", "sourceEnd", "newLength", "mapFromSource", "Landroidx/compose/ui/text/TextRange;", "offset", "mapFromSource--jx7JFs", "(I)J", "mapFromDest", "mapFromDest--jx7JFs", "map", "fromSource", "", "map-fzxv0v0", "(IZ)J", "mapStep", "opOffset", "untransformedLen", "transformedLen", "mapStep-C6u-MEY", "(IIIIZ)J", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OffsetMappingCalculator {
    public static final int $stable = 8;
    private int[] ops;
    private int opsSize;

    static {
    }

    public OffsetMappingCalculator() {
        this.ops = OpArray.m1817constructorimpl(10);
    }

    public final void recordEditOperation(int r5, int r6, int r7) {
        if (r7 < 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == true) goto L8;
        InlineClassHelperKt.throwIllegalArgumentException("Expected newLen to be ≥ 0, was " + r7);
    L8:
        int r8 = Math.min(r5, r6);
        int r9 = Math.max(r8, r6) - r8;
        if (r9 >= 2) goto L12;
        if (r9 != r7) goto L12;
        return;
    L12:
        int r2 = this.opsSize + 1;
        if (r2 <= OpArray.m1824getSizeimpl(this.ops)) goto L15;
        this.ops = OpArray.m1819copyOfpSmdads(this.ops, Math.max(r2 * 2, OpArray.m1824getSizeimpl(this.ops) * 2));
    L15:
        OpArray.m1826setimpl(this.ops, this.opsSize, r8, r9, r7);
        this.opsSize = r2;
        return;
    L5:
        r1 = false;
        goto L6
    }

    /* JADX INFO: renamed from: mapFromSource--jx7JFs, reason: not valid java name */
    public final long m1815mapFromSourcejx7JFs(int r2) {
        return m1812mapfzxv0v0(r2, true);
    }

    /* JADX INFO: renamed from: mapFromDest--jx7JFs, reason: not valid java name */
    public final long m1814mapFromDestjx7JFs(int r2) {
        return m1812mapfzxv0v0(r2, false);
    }

    /* JADX INFO: renamed from: map-fzxv0v0, reason: not valid java name */
    private final long m1812mapfzxv0v0(int r13, boolean r14) {
        int[] r0 = this.ops;
        int r1 = this.opsSize;
        if (r1 < 0) goto L13;
        if (r14 == true) goto L9;
        int r2 = r1 - 1;
        int r3 = r13;
    L7:
        if ((-1) >= r2) goto L12;
        int r4 = r2 * 3;
        int r5 = r0[r4];
        int r6 = r0[r4 + 1];
        int r7 = r0[r4 + 2];
        OffsetMappingCalculator r8 = this;
        boolean r9 = r14;
        long r10 = r8.m1813mapStepC6uMEY(r3, r5, r6, r7, r9);
        long r12 = r8.m1813mapStepC6uMEY(r13, r5, r6, r7, r9);
        r3 = Math.min(TextRange.getStart-impl(r10), TextRange.getStart-impl(r12));
        r13 = Math.max(TextRange.getEnd-impl(r10), TextRange.getEnd-impl(r12));
        r2 = r2 - 1;
        OffsetMappingCalculator this = r8;
        r14 = r9;
    L12:
        int r11 = r13;
        r13 = r3;
    L15:
        return TextRangeKt.TextRange(r13, r11);
    L9:
        int r15 = 0;
        r3 = r13;
    L10:
        if (r15 >= r1) goto L12;
        int r16 = r15 * 3;
        int r17 = r0[r16];
        int r18 = r0[r16 + 1];
        int r19 = r0[r16 + 2];
        long r20 = m1813mapStepC6uMEY(r3, r17, r18, r19, r14);
        long r110 = m1813mapStepC6uMEY(r13, r17, r18, r19, r14);
        r3 = Math.min(TextRange.getStart-impl(r20), TextRange.getStart-impl(r110));
        r13 = Math.max(TextRange.getEnd-impl(r20), TextRange.getEnd-impl(r110));
        r15 = r15 + 1;
        goto L10
    L13:
        r11 = r13;
        goto L15
    }

    /* JADX INFO: renamed from: mapStep-C6u-MEY, reason: not valid java name */
    private final long m1813mapStepC6uMEY(int r1, int r2, int r3, int r4, boolean r5) {
        if (r5 == false) goto L4;
        int r0 = r3;
    L5:
        if (r5 == false) goto L7;
        r3 = r4;
    L7:
        if (r1 < r2) goto L9;
        if (r1 != r2) goto L17;
        if (r0 != 0) goto L15;
        return TextRangeKt.TextRange(r2, r3 + r2);
    L15:
        return TextRangeKt.TextRange(r2);
    L17:
        if (r1 >= (r2 + r0)) goto L24;
        if (r3 != 0) goto L22;
        return TextRangeKt.TextRange(r2);
    L22:
        return TextRangeKt.TextRange(r2, r3 + r2);
    L24:
        return TextRangeKt.TextRange((r1 - r0) + r3);
    L9:
        return TextRangeKt.TextRange(r1);
    L4:
        r0 = r4;
        goto L5
    }
}
