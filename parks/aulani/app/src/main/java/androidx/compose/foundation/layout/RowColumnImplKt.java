package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aF\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\u001d\u0010\u0018\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0019¢\u0006\u0002\b\u001a2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0082\b\u001ae\u0010\u001d\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\u001d\u0010\u0018\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0019¢\u0006\u0002\b\u001a2\u001d\u0010\u001e\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0019¢\u0006\u0002\b\u001a2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0082\b\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006\"\u001a\u0010\u0007\u001a\u00020\b*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u001a\u0010\u000b\u001a\u00020\f*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0013\u001a\u00020\f*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000e¨\u0006 "}, d2 = {"rowColumnParentData", "Landroidx/compose/foundation/layout/RowColumnParentData;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "getRowColumnParentData", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Landroidx/compose/foundation/layout/RowColumnParentData;", "Landroidx/compose/ui/layout/Placeable;", "(Landroidx/compose/ui/layout/Placeable;)Landroidx/compose/foundation/layout/RowColumnParentData;", "weight", "", "getWeight", "(Landroidx/compose/foundation/layout/RowColumnParentData;)F", "fill", "", "getFill", "(Landroidx/compose/foundation/layout/RowColumnParentData;)Z", "crossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "getCrossAxisAlignment", "(Landroidx/compose/foundation/layout/RowColumnParentData;)Landroidx/compose/foundation/layout/CrossAxisAlignment;", "isRelative", "intrinsicMainAxisSize", "", "children", "", "mainAxisSize", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "crossAxisAvailable", "mainAxisSpacing", "intrinsicCrossAxisSize", "crossAxisSize", "mainAxisAvailable", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RowColumnImplKt {
    public static final RowColumnParentData getRowColumnParentData(IntrinsicMeasurable r1) {
        Object r2 = r1.getParentData();
        if ((r2 instanceof RowColumnParentData) == true) goto L5;
        return null;
    L5:
        return (RowColumnParentData) r2;
    }

    public static final RowColumnParentData getRowColumnParentData(Placeable r1) {
        Object r2 = r1.getParentData();
        if ((r2 instanceof RowColumnParentData) == true) goto L5;
        return null;
    L5:
        return (RowColumnParentData) r2;
    }

    public static final float getWeight(RowColumnParentData r0) {
        if (r0 != null) goto L4;
        return 0.0f;
    L4:
        return r0.getWeight();
    }

    public static final boolean getFill(RowColumnParentData r0) {
        if (r0 != null) goto L4;
        return true;
    L4:
        return r0.getFill();
    }

    public static final CrossAxisAlignment getCrossAxisAlignment(RowColumnParentData r0) {
        if (r0 != null) goto L4;
        return null;
    L4:
        return r0.getCrossAxisAlignment();
    }

    public static final boolean isRelative(RowColumnParentData r0) {
        CrossAxisAlignment r1 = getCrossAxisAlignment(r0);
        if (r1 != null) goto L5;
        return false;
    L5:
        return r1.isRelative$foundation_layout();
    }

    private static final int intrinsicMainAxisSize(List<? extends IntrinsicMeasurable> r9, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> r10, int r11, int r12) {
        int r1 = 0;
        if (r9.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r0 = r9.size();
        int r3 = 0;
        int r4 = 0;
        float r5 = 0.0f;
    L6:
        if (r1 >= r0) goto L15;
        IntrinsicMeasurable r6 = r9.get(r1);
        float r7 = getWeight(getRowColumnParentData(r6));
        int r8 = ((Number) r10.invoke(r6, Integer.valueOf(r11))).intValue();
        if (r7 != 0.0f) goto L11;
        r4 = r4 + r8;
    L13:
        r1 = r1 + 1;
        goto L6
    L11:
        if (r7 <= 0.0f) goto L13;
        r5 = r5 + r7;
        r3 = Math.max(r3, Math.round(r8 / r7));
        goto L13
    L15:
        return (Math.round(r3 * r5) + r4) + ((r9.size() - 1) * r12);
    }

    private static final int intrinsicCrossAxisSize(List<? extends IntrinsicMeasurable> r11, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> r12, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> r13, int r14, int r15) {
        int r1 = 0;
        if (r11.isEmpty() == false) goto L5;
        return 0;
    L5:
        int r16 = Math.min((r11.size() - 1) * r15, r14);
        List<? extends IntrinsicMeasurable> r0 = r11;
        int r2 = r0.size();
        int r4 = 0;
        int r6 = 0;
        float r5 = 0.0f;
    L7:
        if (r4 >= r2) goto L19;
        IntrinsicMeasurable r8 = r11.get(r4);
        float r9 = getWeight(getRowColumnParentData(r8));
        if (r9 != 0.0f) goto L15;
        if (r14 != Integer.MAX_VALUE) goto L12;
        int r10 = Integer.MAX_VALUE;
    L13:
        int r7 = Math.min(((Number) r12.invoke(r8, Integer.MAX_VALUE)).intValue(), r10);
        r16 = r16 + r7;
        r6 = Math.max(r6, ((Number) r13.invoke(r8, Integer.valueOf(r7))).intValue());
    L17:
        r4 = r4 + 1;
        goto L7
    L12:
        r10 = r14 - r16;
        goto L13
    L15:
        if (r9 <= 0.0f) goto L17;
        r5 = r5 + r9;
        goto L17
    L19:
        if (r5 != 0.0f) goto L21;
        int r17 = 0;
    L24:
        int r18 = r0.size();
    L25:
        if (r1 >= r18) goto L33;
        IntrinsicMeasurable r19 = r11.get(r1);
        float r3 = getWeight(getRowColumnParentData(r19));
        if (r3 <= 0.0f) goto L32;
        if (r17 == Integer.MAX_VALUE) goto L30;
        int r20 = Math.round(r17 * r3);
    L31:
        r6 = Math.max(r6, ((Number) r13.invoke(r19, Integer.valueOf(r20))).intValue());
        goto L32
    L30:
        r20 = Integer.MAX_VALUE;
    L32:
        r1 = r1 + 1;
        goto L25
    L33:
        return r6;
    L21:
        if (r14 != Integer.MAX_VALUE) goto L23;
        r17 = Integer.MAX_VALUE;
        goto L24
    L23:
        r17 = Math.round(Math.max(r14 - r16, 0) / r5);
        goto L24
    }
}
