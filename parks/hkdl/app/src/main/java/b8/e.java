package b8;

import com.google.common.collect.j0;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e {
    public final j0<y5.a> a;
    public final long b;
    public final long c;
    public final long d;

    public e(List<y5.a> list, long j, long j2) {
        this.a = j0.q(list);
        this.b = j;
        this.c = j2;
        long j3 = -9223372036854775807L;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L) {
            j3 = j + j2;
        }
        this.d = j3;
    }
}
