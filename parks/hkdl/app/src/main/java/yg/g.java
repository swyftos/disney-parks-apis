package yg;

import android.annotation.SuppressLint;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class g extends ph.h<ug.f, v<?>> implements h {
    private h.a e;

    public g(long j) {
        super(j);
    }

    @Override // yg.h
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 40) {
            b();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // yg.h
    public void c(h.a aVar) {
        this.e = aVar;
    }

    @Override // yg.h
    public /* bridge */ /* synthetic */ v d(ug.f fVar, v vVar) {
        return (v) super.k(fVar, vVar);
    }

    @Override // yg.h
    public /* bridge */ /* synthetic */ v e(ug.f fVar) {
        return (v) super.l(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ph.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(v<?> vVar) {
        return vVar == null ? super.i(null) : vVar.getSize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ph.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(ug.f fVar, v<?> vVar) {
        h.a aVar = this.e;
        if (aVar == null || vVar == null) {
            return;
        }
        aVar.a(vVar);
    }
}
