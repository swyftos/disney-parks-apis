package bh;

import android.annotation.SuppressLint;
import zg.v;

/* JADX INFO: loaded from: classes13.dex */
public class g extends sh.h<xg.f, v<?>> implements h {
    private h.a e;

    public g(long j) {
        super(j);
    }

    @Override // bh.h
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 40) {
            b();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // bh.h
    public void c(h.a aVar) {
        this.e = aVar;
    }

    @Override // bh.h
    public /* bridge */ /* synthetic */ v d(xg.f fVar) {
        return (v) super.l(fVar);
    }

    @Override // bh.h
    public /* bridge */ /* synthetic */ v e(xg.f fVar, v vVar) {
        return (v) super.k(fVar, vVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // sh.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(v<?> vVar) {
        return vVar == null ? super.i(null) : vVar.getSize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // sh.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(xg.f fVar, v<?> vVar) {
        h.a aVar = this.e;
        if (aVar == null || vVar == null) {
            return;
        }
        aVar.a(vVar);
    }
}
