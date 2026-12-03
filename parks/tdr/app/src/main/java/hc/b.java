package hc;

import java.util.ArrayList;

/* JADX INFO: compiled from: PublishSubject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class b<T> extends d<T, T> {
    final e<T> c;
    private final Yb.b<T> d;

    /* JADX INFO: compiled from: PublishSubject.java */
    static class a implements Xb.b<e.c<T>> {
        final /* synthetic */ e a;

        a(e eVar) {
            this.a = eVar;
        }

        @Override // Xb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e.c<T> cVar) {
            cVar.c(this.a.e(), this.a.f);
        }
    }

    protected b(Tb.c.a<T> aVar, e<T> eVar) {
        super(aVar);
        this.d = Yb.b.e();
        this.c = eVar;
    }

    public static <T> b<T> B() {
        e eVar = new e();
        eVar.e = new a(eVar);
        return new b<>(eVar, eVar);
    }

    @Override // Tb.d
    public void a() {
        if (this.c.b) {
            Object objB = this.d.b();
            for (e.c<T> cVar : this.c.j(objB)) {
                cVar.f(objB, this.c.f);
            }
        }
    }

    @Override // Tb.d
    public void e(T t) {
        for (e.c<T> cVar : this.c.g()) {
            cVar.e(t);
        }
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        if (this.c.b) {
            Object objC = this.d.c(th);
            ArrayList arrayList = null;
            for (e.c<T> cVar : this.c.j(objC)) {
                try {
                    cVar.f(objC, this.c.f);
                } catch (Throwable th2) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
            Wb.a.c(arrayList);
        }
    }
}
