package A3;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: LruResourceCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g extends Q3.h<p291w3.e, p317y3.c<?>> implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f145e;

    public g(long j10) {
        super(j10);
    }

    @Override // A3.h
    @SuppressLint({"InlinedApi"})
    public void a(int i10) {
        if (i10 >= 40) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            m(h() / 2);
        }
    }

    @Override // A3.h
    public /* bridge */ /* synthetic */ p317y3.c c(p291w3.e eVar) {
        return (p317y3.c) super.l(eVar);
    }

    @Override // A3.h
    public /* bridge */ /* synthetic */ p317y3.c d(p291w3.e eVar, p317y3.c cVar) {
        return (p317y3.c) super.k(eVar, cVar);
    }

    @Override // A3.h
    public void e(h.a aVar) {
        this.f145e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Q3.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(p317y3.c<?> cVar) {
        return cVar == null ? super.i(null) : cVar.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Q3.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(p291w3.e eVar, p317y3.c<?> cVar) {
        h.a aVar = this.f145e;
        if (aVar == null || cVar == null) {
            return;
        }
        aVar.a(cVar);
    }
}
