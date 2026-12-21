package G1;

import A1.k;
import M0.G;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TtmlSubtitle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class h implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f2305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f2306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, g> f2307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, e> f2308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, String> f2309e;

    public h(c cVar, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        this.f2305a = cVar;
        this.f2308d = map2;
        this.f2309e = map3;
        this.f2307c = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f2306b = cVar.j();
    }

    @Override // A1.k
    public int a(long j10) {
        int iD = G.d(this.f2306b, j10, false, false);
        if (iD < this.f2306b.length) {
            return iD;
        }
        return -1;
    }

    @Override // A1.k
    public List<L0.a> b(long j10) {
        return this.f2305a.h(j10, this.f2307c, this.f2308d, this.f2309e);
    }

    @Override // A1.k
    public long g(int i10) {
        return this.f2306b[i10];
    }

    @Override // A1.k
    public int i() {
        return this.f2306b.length;
    }
}
