package h1;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\f\u001a\u00020\u0000*\u0004\u0018\u00010\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\u00020\u0000*\u0004\u0018\u00010\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u000f"}, d2 = {"", "other", "d", "(II)I", "Lu2/n;", "", "b", "(Lu2/n;)Ljava/lang/Object;", "layoutId", "Landroidx/compose/ui/layout/v;", "c", "(Landroidx/compose/ui/layout/v;)I", "widthOrZero", "a", "heightOrZero", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class p1 {
    public static final int a(androidx.compose.ui.layout.v vVar) {
        if (vVar != null) {
            return vVar.getHeight();
        }
        return 0;
    }

    public static final Object b(u2.n nVar) {
        Object objE = nVar.e();
        u2.u uVar = objE instanceof u2.u ? (u2.u) objE : null;
        if (uVar != null) {
            return uVar.C1();
        }
        return null;
    }

    public static final int c(androidx.compose.ui.layout.v vVar) {
        if (vVar != null) {
            return vVar.getWidth();
        }
        return 0;
    }

    public static final int d(int i6, int i7) {
        return i6 == Integer.MAX_VALUE ? i6 : RangesKt.coerceAtLeast(i6 - i7, 0);
    }
}
