package B3;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: LruResourceCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g extends R3.h<p116x3.e, p126z3.c<?>> implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f251e;

    public g(long j5) {
        super(j5);
    }

    @Override // B3.h
    @SuppressLint({"InlinedApi"})
    public void a(int i5) {
        if (i5 >= 40) {
            b();
        } else if (i5 >= 20 || i5 == 15) {
            m(h() / 2);
        }
    }

    @Override // B3.h
    public /* bridge */ /* synthetic */ p126z3.c c(p116x3.e eVar) {
        return (p126z3.c) super.l(eVar);
    }

    @Override // B3.h
    public void d(h.a aVar) {
        this.f251e = aVar;
    }

    @Override // B3.h
    public /* bridge */ /* synthetic */ p126z3.c e(p116x3.e eVar, p126z3.c cVar) {
        return (p126z3.c) super.k(eVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // R3.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(p126z3.c<?> cVar) {
        return cVar == null ? super.i(null) : cVar.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // R3.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(p116x3.e eVar, p126z3.c<?> cVar) {
        h.a aVar = this.f251e;
        if (aVar == null || cVar == null) {
            return;
        }
        aVar.d(cVar);
    }
}
