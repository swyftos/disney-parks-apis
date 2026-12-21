package A1;

import android.util.SparseArray;
import p042d1.J;
import p042d1.O;

/* JADX INFO: compiled from: SubtitleTranscodingExtractorOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t implements p042d1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p042d1.r f88a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.a f89b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<v> f90c = new SparseArray<>();

    public t(p042d1.r rVar, r.a aVar) {
        this.f88a = rVar;
        this.f89b = aVar;
    }

    public void a() {
        for (int i10 = 0; i10 < this.f90c.size(); i10++) {
            this.f90c.valueAt(i10).j();
        }
    }

    @Override // p042d1.r
    public void k(J j10) {
        this.f88a.k(j10);
    }

    @Override // p042d1.r
    public void n() {
        this.f88a.n();
    }

    @Override // p042d1.r
    public O s(int i10, int i11) {
        if (i11 != 3) {
            return this.f88a.s(i10, i11);
        }
        v vVar = this.f90c.get(i10);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this.f88a.s(i10, i11), this.f89b);
        this.f90c.put(i10, vVar2);
        return vVar2;
    }
}
