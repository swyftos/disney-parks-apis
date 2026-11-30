package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J$\u0010\u000b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J$\u0010\f\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J$\u0010\u000e\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J$\u0010\u000f\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J$\u0010\u0010\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J$\u0010\u0011\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J$\u0010\u0012\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicMeasureBlocks;", "", "<init>", "()V", "HorizontalMinWidth", "", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "availableHeight", "mainAxisSpacing", "VerticalMinWidth", "HorizontalMinHeight", "availableWidth", "VerticalMinHeight", "HorizontalMaxWidth", "VerticalMaxWidth", "HorizontalMaxHeight", "VerticalMaxHeight", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IntrinsicMeasureBlocks {
    public static final int $stable = 0;
    public static final IntrinsicMeasureBlocks INSTANCE = null;

    static {
        INSTANCE = new IntrinsicMeasureBlocks();
    }

    private IntrinsicMeasureBlocks() {
    }

    public final int HorizontalMinWidth(List<? extends IntrinsicMeasurable> r9, int r10, int r11) {
        int r0 = 0;
        if (r9.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r8 = r9.size();
        int r2 = 0;
        int r3 = 0;
        float r4 = 0.0f;
    L6:
        if (r0 >= r8) goto L15;
        IntrinsicMeasurable r5 = r9.get(r0);
        float r6 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r5));
        int r7 = r5.minIntrinsicWidth(r10);
        if (r6 != 0.0f) goto L11;
        r3 = r3 + r7;
    L13:
        r0 = r0 + 1;
        goto L6
    L11:
        if (r6 <= 0.0f) goto L13;
        r4 = r4 + r6;
        r2 = Math.max(r2, Math.round(r7 / r6));
        goto L13
    L15:
        return (Math.round(r2 * r4) + r3) + ((r9.size() - 1) * r11);
    }

    public final int VerticalMinWidth(List<? extends IntrinsicMeasurable> r11, int r12, int r13) {
        int r0 = 0;
        if (r11.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r10 = Math.min((r11.size() - 1) * r13, r12);
        List<? extends IntrinsicMeasurable> r14 = r11;
        int r1 = r14.size();
        int r3 = 0;
        int r5 = 0;
        float r4 = 0.0f;
    L7:
        if (r3 >= r1) goto L19;
        IntrinsicMeasurable r7 = r11.get(r3);
        float r8 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r7));
        if (r8 != 0.0f) goto L15;
        if (r12 != Integer.MAX_VALUE) goto L12;
        int r9 = Integer.MAX_VALUE;
    L13:
        int r6 = Math.min(r7.maxIntrinsicHeight(Integer.MAX_VALUE), r9);
        r10 = r10 + r6;
        r5 = Math.max(r5, r7.minIntrinsicWidth(r6));
    L17:
        r3 = r3 + 1;
        goto L7
    L12:
        r9 = r12 - r10;
        goto L13
    L15:
        if (r8 <= 0.0f) goto L17;
        r4 = r4 + r8;
        goto L17
    L19:
        if (r4 != 0.0f) goto L21;
        int r15 = 0;
    L24:
        int r16 = r14.size();
    L25:
        if (r0 >= r16) goto L33;
        IntrinsicMeasurable r17 = r11.get(r0);
        float r2 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r17));
        if (r2 <= 0.0f) goto L32;
        if (r15 == Integer.MAX_VALUE) goto L30;
        int r18 = Math.round(r15 * r2);
    L31:
        r5 = Math.max(r5, r17.minIntrinsicWidth(r18));
        goto L32
    L30:
        r18 = Integer.MAX_VALUE;
    L32:
        r0 = r0 + 1;
        goto L25
    L33:
        return r5;
    L21:
        if (r12 != Integer.MAX_VALUE) goto L23;
        r15 = Integer.MAX_VALUE;
        goto L24
    L23:
        r15 = Math.round(Math.max(r12 - r10, 0) / r4);
        goto L24
    }

    public final int HorizontalMinHeight(List<? extends IntrinsicMeasurable> r11, int r12, int r13) {
        int r0 = 0;
        if (r11.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r10 = Math.min((r11.size() - 1) * r13, r12);
        List<? extends IntrinsicMeasurable> r14 = r11;
        int r1 = r14.size();
        int r3 = 0;
        int r5 = 0;
        float r4 = 0.0f;
    L7:
        if (r3 >= r1) goto L19;
        IntrinsicMeasurable r7 = r11.get(r3);
        float r8 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r7));
        if (r8 != 0.0f) goto L15;
        if (r12 != Integer.MAX_VALUE) goto L12;
        int r9 = Integer.MAX_VALUE;
    L13:
        int r6 = Math.min(r7.maxIntrinsicWidth(Integer.MAX_VALUE), r9);
        r10 = r10 + r6;
        r5 = Math.max(r5, r7.minIntrinsicHeight(r6));
    L17:
        r3 = r3 + 1;
        goto L7
    L12:
        r9 = r12 - r10;
        goto L13
    L15:
        if (r8 <= 0.0f) goto L17;
        r4 = r4 + r8;
        goto L17
    L19:
        if (r4 != 0.0f) goto L21;
        int r15 = 0;
    L24:
        int r16 = r14.size();
    L25:
        if (r0 >= r16) goto L33;
        IntrinsicMeasurable r17 = r11.get(r0);
        float r2 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r17));
        if (r2 <= 0.0f) goto L32;
        if (r15 == Integer.MAX_VALUE) goto L30;
        int r18 = Math.round(r15 * r2);
    L31:
        r5 = Math.max(r5, r17.minIntrinsicHeight(r18));
        goto L32
    L30:
        r18 = Integer.MAX_VALUE;
    L32:
        r0 = r0 + 1;
        goto L25
    L33:
        return r5;
    L21:
        if (r12 != Integer.MAX_VALUE) goto L23;
        r15 = Integer.MAX_VALUE;
        goto L24
    L23:
        r15 = Math.round(Math.max(r12 - r10, 0) / r4);
        goto L24
    }

    public final int VerticalMinHeight(List<? extends IntrinsicMeasurable> r9, int r10, int r11) {
        int r0 = 0;
        if (r9.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r8 = r9.size();
        int r2 = 0;
        int r3 = 0;
        float r4 = 0.0f;
    L6:
        if (r0 >= r8) goto L15;
        IntrinsicMeasurable r5 = r9.get(r0);
        float r6 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r5));
        int r7 = r5.minIntrinsicHeight(r10);
        if (r6 != 0.0f) goto L11;
        r3 = r3 + r7;
    L13:
        r0 = r0 + 1;
        goto L6
    L11:
        if (r6 <= 0.0f) goto L13;
        r4 = r4 + r6;
        r2 = Math.max(r2, Math.round(r7 / r6));
        goto L13
    L15:
        return (Math.round(r2 * r4) + r3) + ((r9.size() - 1) * r11);
    }

    public final int HorizontalMaxWidth(List<? extends IntrinsicMeasurable> r9, int r10, int r11) {
        int r0 = 0;
        if (r9.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r8 = r9.size();
        int r2 = 0;
        int r3 = 0;
        float r4 = 0.0f;
    L6:
        if (r0 >= r8) goto L15;
        IntrinsicMeasurable r5 = r9.get(r0);
        float r6 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r5));
        int r7 = r5.maxIntrinsicWidth(r10);
        if (r6 != 0.0f) goto L11;
        r3 = r3 + r7;
    L13:
        r0 = r0 + 1;
        goto L6
    L11:
        if (r6 <= 0.0f) goto L13;
        r4 = r4 + r6;
        r2 = Math.max(r2, Math.round(r7 / r6));
        goto L13
    L15:
        return (Math.round(r2 * r4) + r3) + ((r9.size() - 1) * r11);
    }

    public final int VerticalMaxWidth(List<? extends IntrinsicMeasurable> r11, int r12, int r13) {
        int r0 = 0;
        if (r11.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r10 = Math.min((r11.size() - 1) * r13, r12);
        List<? extends IntrinsicMeasurable> r14 = r11;
        int r1 = r14.size();
        int r3 = 0;
        int r5 = 0;
        float r4 = 0.0f;
    L7:
        if (r3 >= r1) goto L19;
        IntrinsicMeasurable r7 = r11.get(r3);
        float r8 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r7));
        if (r8 != 0.0f) goto L15;
        if (r12 != Integer.MAX_VALUE) goto L12;
        int r9 = Integer.MAX_VALUE;
    L13:
        int r6 = Math.min(r7.maxIntrinsicHeight(Integer.MAX_VALUE), r9);
        r10 = r10 + r6;
        r5 = Math.max(r5, r7.maxIntrinsicWidth(r6));
    L17:
        r3 = r3 + 1;
        goto L7
    L12:
        r9 = r12 - r10;
        goto L13
    L15:
        if (r8 <= 0.0f) goto L17;
        r4 = r4 + r8;
        goto L17
    L19:
        if (r4 != 0.0f) goto L21;
        int r15 = 0;
    L24:
        int r16 = r14.size();
    L25:
        if (r0 >= r16) goto L33;
        IntrinsicMeasurable r17 = r11.get(r0);
        float r2 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r17));
        if (r2 <= 0.0f) goto L32;
        if (r15 == Integer.MAX_VALUE) goto L30;
        int r18 = Math.round(r15 * r2);
    L31:
        r5 = Math.max(r5, r17.maxIntrinsicWidth(r18));
        goto L32
    L30:
        r18 = Integer.MAX_VALUE;
    L32:
        r0 = r0 + 1;
        goto L25
    L33:
        return r5;
    L21:
        if (r12 != Integer.MAX_VALUE) goto L23;
        r15 = Integer.MAX_VALUE;
        goto L24
    L23:
        r15 = Math.round(Math.max(r12 - r10, 0) / r4);
        goto L24
    }

    public final int HorizontalMaxHeight(List<? extends IntrinsicMeasurable> r11, int r12, int r13) {
        int r0 = 0;
        if (r11.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r10 = Math.min((r11.size() - 1) * r13, r12);
        List<? extends IntrinsicMeasurable> r14 = r11;
        int r1 = r14.size();
        int r3 = 0;
        int r5 = 0;
        float r4 = 0.0f;
    L7:
        if (r3 >= r1) goto L19;
        IntrinsicMeasurable r7 = r11.get(r3);
        float r8 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r7));
        if (r8 != 0.0f) goto L15;
        if (r12 != Integer.MAX_VALUE) goto L12;
        int r9 = Integer.MAX_VALUE;
    L13:
        int r6 = Math.min(r7.maxIntrinsicWidth(Integer.MAX_VALUE), r9);
        r10 = r10 + r6;
        r5 = Math.max(r5, r7.maxIntrinsicHeight(r6));
    L17:
        r3 = r3 + 1;
        goto L7
    L12:
        r9 = r12 - r10;
        goto L13
    L15:
        if (r8 <= 0.0f) goto L17;
        r4 = r4 + r8;
        goto L17
    L19:
        if (r4 != 0.0f) goto L21;
        int r15 = 0;
    L24:
        int r16 = r14.size();
    L25:
        if (r0 >= r16) goto L33;
        IntrinsicMeasurable r17 = r11.get(r0);
        float r2 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r17));
        if (r2 <= 0.0f) goto L32;
        if (r15 == Integer.MAX_VALUE) goto L30;
        int r18 = Math.round(r15 * r2);
    L31:
        r5 = Math.max(r5, r17.maxIntrinsicHeight(r18));
        goto L32
    L30:
        r18 = Integer.MAX_VALUE;
    L32:
        r0 = r0 + 1;
        goto L25
    L33:
        return r5;
    L21:
        if (r12 != Integer.MAX_VALUE) goto L23;
        r15 = Integer.MAX_VALUE;
        goto L24
    L23:
        r15 = Math.round(Math.max(r12 - r10, 0) / r4);
        goto L24
    }

    public final int VerticalMaxHeight(List<? extends IntrinsicMeasurable> r9, int r10, int r11) {
        int r0 = 0;
        if (r9.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r8 = r9.size();
        int r2 = 0;
        int r3 = 0;
        float r4 = 0.0f;
    L6:
        if (r0 >= r8) goto L15;
        IntrinsicMeasurable r5 = r9.get(r0);
        float r6 = RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(r5));
        int r7 = r5.maxIntrinsicHeight(r10);
        if (r6 != 0.0f) goto L11;
        r3 = r3 + r7;
    L13:
        r0 = r0 + 1;
        goto L6
    L11:
        if (r6 <= 0.0f) goto L13;
        r4 = r4 + r6;
        r2 = Math.max(r2, Math.round(r7 / r6));
        goto L13
    L15:
        return (Math.round(r2 * r4) + r3) + ((r9.size() - 1) * r11);
    }
}
