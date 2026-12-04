package B1;

import android.util.SparseArray;
import p023e1.J;
import p023e1.O;

/* JADX INFO: compiled from: SubtitleTranscodingExtractorOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t implements p023e1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p023e1.r f194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.a f195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<v> f196c = new SparseArray<>();

    public t(p023e1.r rVar, r.a aVar) {
        this.f194a = rVar;
        this.f195b = aVar;
    }

    public void a() {
        for (int i5 = 0; i5 < this.f196c.size(); i5++) {
            this.f196c.valueAt(i5).j();
        }
    }

    @Override // p023e1.r
    public void n() {
        this.f194a.n();
    }

    @Override // p023e1.r
    public void q(J j5) {
        this.f194a.q(j5);
    }

    @Override // p023e1.r
    public O s(int i5, int i6) {
        if (i6 != 3) {
            return this.f194a.s(i5, i6);
        }
        v vVar = this.f196c.get(i5);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this.f194a.s(i5, i6), this.f195b);
        this.f196c.put(i5, vVar2);
        return vVar2;
    }
}
