package hc;

import java.util.ArrayList;

/* JADX INFO: compiled from: BehaviorSubject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a<T> extends d<T, T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object[] f34296e = new Object[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e<T> f34297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Yb.b<T> f34298d;

    /* JADX INFO: renamed from: hc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BehaviorSubject.java */
    static class C0340a implements Xb.b<e.c<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f34299a;

        C0340a(e eVar) {
            this.f34299a = eVar;
        }

        @Override // Xb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e.c<T> cVar) {
            cVar.c(this.f34299a.e(), this.f34299a.f34311f);
        }
    }

    protected a(Tb.c.a<T> aVar, e<T> eVar) {
        super(aVar);
        this.f34298d = Yb.b.e();
        this.f34297c = eVar;
    }

    public static <T> a<T> B() {
        return D(null, false);
    }

    public static <T> a<T> C(T t10) {
        return D(t10, true);
    }

    private static <T> a<T> D(T t10, boolean z10) {
        e eVar = new e();
        if (z10) {
            eVar.i(Yb.b.e().f(t10));
        }
        C0340a c0340a = new C0340a(eVar);
        eVar.f34309d = c0340a;
        eVar.f34310e = c0340a;
        return new a<>(eVar, eVar);
    }

    @Override // Tb.d
    public void a() {
        if (this.f34297c.e() == null || this.f34297c.f34307b) {
            Object objB = this.f34298d.b();
            for (e.c<T> cVar : this.f34297c.j(objB)) {
                cVar.f(objB, this.f34297c.f34311f);
            }
        }
    }

    @Override // Tb.d
    public void e(T t10) {
        if (this.f34297c.e() == null || this.f34297c.f34307b) {
            Object objF = this.f34298d.f(t10);
            for (e.c<T> cVar : this.f34297c.f(objF)) {
                cVar.f(objF, this.f34297c.f34311f);
            }
        }
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        if (this.f34297c.e() == null || this.f34297c.f34307b) {
            Object objC = this.f34298d.c(th);
            ArrayList arrayList = null;
            for (e.c<T> cVar : this.f34297c.j(objC)) {
                try {
                    cVar.f(objC, this.f34297c.f34311f);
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
