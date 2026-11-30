package g6;

import com.google.common.base.k;
import com.google.common.collect.g2;
import com.google.common.collect.y0;
import h6.q0;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class c {
    private static final g2<a> c = g2.natural().onResultOf(new k() { // from class: g6.b
        public final Object apply(Object obj) {
            return Integer.valueOf(((a) obj).r);
        }
    });
    public static final c d = new c(y0.x(), 0);
    private static final String e = q0.F0(0);
    private static final String f = q0.F0(1);
    public final y0<a> a;
    public final long b;

    public c(List<a> list, long j) {
        this.a = y0.F(c, list);
        this.b = j;
    }
}
