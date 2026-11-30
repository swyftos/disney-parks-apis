package z0;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import p009o0.l3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u001a/\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0012\u001a\u00020\u0002*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lu3/b;", "constraints", "", "softWrap", "Lr3/v;", "overflow", "", "maxIntrinsicWidth", "a", "(JZIF)J", "", "c", "(JZIF)I", "maxLinesIn", "b", "(ZII)I", "d", "(I)Z", "isEllipsis", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final long a(long j6, boolean z6, int i6, float f6) {
        return u3.b.INSTANCE.b(0, c(j6, z6, i6, f6), 0, u3.b.k(j6));
    }

    public static final int b(boolean z6, int i6, int i7) {
        if (z6 || !d(i6)) {
            return RangesKt.coerceAtLeast(i7, 1);
        }
        return 1;
    }

    public static final int c(long j6, boolean z6, int i6, float f6) {
        int iL = ((z6 || d(i6)) && u3.b.h(j6)) ? u3.b.l(j6) : Integer.MAX_VALUE;
        return u3.b.n(j6) == iL ? iL : RangesKt.coerceIn(l3.a(f6), u3.b.n(j6), iL);
    }

    public static final boolean d(int i6) {
        r3.v.Companion companion = r3.v.INSTANCE;
        return r3.v.g(i6, companion.b()) || r3.v.g(i6, companion.d()) || r3.v.g(i6, companion.c());
    }
}
