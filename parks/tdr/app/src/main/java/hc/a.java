package hc;

import java.util.ArrayList;

/* JADX INFO: compiled from: BehaviorSubject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a<T> extends d<T, T> {
    private static final Object[] e = new Object[0];
    private final e<T> c;
    private final Yb.b<T> d;

    /* JADX INFO: renamed from: hc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BehaviorSubject.java */
    static class C0082a implements Xb.b<e.c<T>> {
        final /* synthetic */ e a;

        C0082a(e eVar) {
            this.a = eVar;
        }

        @Override // Xb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e.c<T> cVar) {
            cVar.c(this.a.e(), this.a.f);
        }
    }

    protected a(Tb.c.a<T> aVar, e<T> eVar) {
        super(aVar);
        this.d = Yb.b.e();
        this.c = eVar;
    }

    public static <T> a<T> B() {
        return D(null, false);
    }

    public static <T> a<T> C(T t) {
        return D(t, true);
    }

    private static <T> a<T> D(T t, boolean z) {
        e eVar = new e();
        if (z) {
            eVar.i(Yb.b.e().f(t));
        }
        C0082a c0082a = new C0082a(eVar);
        eVar.d = c0082a;
        eVar.e = c0082a;
        return new a<>(eVar, eVar);
    }

    @Override // Tb.d
    public void a() {
        if (this.c.e() == null || this.c.b) {
            Object objB = this.d.b();
            for (e.c<T> cVar : this.c.j(objB)) {
                cVar.f(objB, this.c.f);
            }
        }
    }

    @Override // Tb.d
    public void e(T t) {
        if (this.c.e() == null || this.c.b) {
            Object objF = this.d.f(t);
            for (e.c<T> cVar : this.c.f(objF)) {
                cVar.f(objF, this.c.f);
            }
        }
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        if (this.c.e() == null || this.c.b) {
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
