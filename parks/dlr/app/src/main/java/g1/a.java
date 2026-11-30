package g1;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "other", "a", "(II)I", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    public static final int a(int i6, int i7) {
        return i6 == Integer.MAX_VALUE ? i6 : RangesKt.coerceAtLeast(i6 - i7, 0);
    }
}
