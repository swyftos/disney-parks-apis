package g8;

import com.google.common.collect.v0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class e {
    public final v0<g6.a> a;
    public final long b;
    public final long c;
    public final long d;

    public e(List<g6.a> list, long j, long j2) {
        this.a = v0.r(list);
        this.b = j;
        this.c = j2;
        long j3 = -9223372036854775807L;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L) {
            j3 = j + j2;
        }
        this.d = j3;
    }
}
