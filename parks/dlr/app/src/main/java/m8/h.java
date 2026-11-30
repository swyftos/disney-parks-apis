package m8;

import g8.k;
import h6.q0;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class h implements k {
    private final c a;
    private final long[] b;
    private final Map<String, g> c;
    private final Map<String, e> d;
    private final Map<String, String> e;

    public h(c cVar, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        this.a = cVar;
        this.d = map2;
        this.e = map3;
        this.c = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.b = cVar.j();
    }

    @Override // g8.k
    public List<g6.a> getCues(long j) {
        return this.a.h(j, this.c, this.d, this.e);
    }

    @Override // g8.k
    public long getEventTime(int i) {
        return this.b[i];
    }

    @Override // g8.k
    public int getEventTimeCount() {
        return this.b.length;
    }

    @Override // g8.k
    public int getNextEventTimeIndex(long j) {
        int iD = q0.d(this.b, j, false, false);
        if (iD < this.b.length) {
            return iD;
        }
        return -1;
    }
}
