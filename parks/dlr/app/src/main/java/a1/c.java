package a1;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import p009p0.l3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u001a/\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0012\u001a\u00020\u0002*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lx3/b;", "constraints", "", "softWrap", "Lu3/v;", "overflow", "", "maxIntrinsicWidth", "a", "(JZIF)J", "", "c", "(JZIF)I", "maxLinesIn", "b", "(ZII)I", "d", "(I)Z", "isEllipsis", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final long a(long j6, boolean z5, int i6, float f6) {
        return x3.b.INSTANCE.b(0, c(j6, z5, i6, f6), 0, x3.b.k(j6));
    }

    public static final int b(boolean z5, int i6, int i7) {
        if (z5 || !d(i6)) {
            return RangesKt.coerceAtLeast(i7, 1);
        }
        return 1;
    }

    public static final int c(long j6, boolean z5, int i6, float f6) {
        int iL = ((z5 || d(i6)) && x3.b.h(j6)) ? x3.b.l(j6) : Integer.MAX_VALUE;
        return x3.b.n(j6) == iL ? iL : RangesKt.coerceIn(l3.a(f6), x3.b.n(j6), iL);
    }

    public static final boolean d(int i6) {
        u3.v.Companion companion = u3.v.INSTANCE;
        return u3.v.g(i6, companion.b()) || u3.v.g(i6, companion.d()) || u3.v.g(i6, companion.c());
    }
}
