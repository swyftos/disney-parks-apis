package H1;

import B1.k;
import N0.G;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TtmlSubtitle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class h implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f1241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f1242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, g> f1243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, e> f1244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, String> f1245e;

    public h(c cVar, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        this.f1241a = cVar;
        this.f1244d = map2;
        this.f1245e = map3;
        this.f1243c = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f1242b = cVar.j();
    }

    @Override // B1.k
    public int a(long j5) {
        int iD = G.d(this.f1242b, j5, false, false);
        if (iD < this.f1242b.length) {
            return iD;
        }
        return -1;
    }

    @Override // B1.k
    public List<M0.a> b(long j5) {
        return this.f1241a.h(j5, this.f1243c, this.f1244d, this.f1245e);
    }

    @Override // B1.k
    public long g(int i5) {
        return this.f1242b[i5];
    }

    @Override // B1.k
    public int i() {
        return this.f1242b.length;
    }
}
