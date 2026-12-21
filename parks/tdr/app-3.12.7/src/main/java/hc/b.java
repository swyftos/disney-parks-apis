package hc;

import java.util.ArrayList;

/* JADX INFO: compiled from: PublishSubject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class b<T> extends d<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final e<T> f34300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Yb.b<T> f34301d;

    /* JADX INFO: compiled from: PublishSubject.java */
    static class a implements Xb.b<e.c<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f34302a;

        a(e eVar) {
            this.f34302a = eVar;
        }

        @Override // Xb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e.c<T> cVar) {
            cVar.c(this.f34302a.e(), this.f34302a.f34311f);
        }
    }

    protected b(Tb.c.a<T> aVar, e<T> eVar) {
        super(aVar);
        this.f34301d = Yb.b.e();
        this.f34300c = eVar;
    }

    public static <T> b<T> B() {
        e eVar = new e();
        eVar.f34310e = new a(eVar);
        return new b<>(eVar, eVar);
    }

    @Override // Tb.d
    public void a() {
        if (this.f34300c.f34307b) {
            Object objB = this.f34301d.b();
            for (e.c<T> cVar : this.f34300c.j(objB)) {
                cVar.f(objB, this.f34300c.f34311f);
            }
        }
    }

    @Override // Tb.d
    public void e(T t10) {
        for (e.c<T> cVar : this.f34300c.g()) {
            cVar.e(t10);
        }
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        if (this.f34300c.f34307b) {
            Object objC = this.f34301d.c(th);
            ArrayList arrayList = null;
            for (e.c<T> cVar : this.f34300c.j(objC)) {
                try {
                    cVar.f(objC, this.f34300c.f34311f);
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
