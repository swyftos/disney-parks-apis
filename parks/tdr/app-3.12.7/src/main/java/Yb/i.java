package Yb;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: OperatorDebounceWithTime.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class i<T> implements Tb.c.b<T, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f13835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TimeUnit f13836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Tb.f f13837c;

    /* JADX INFO: compiled from: OperatorDebounceWithTime.java */
    class a extends Tb.g<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final b<T> f13838e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Tb.g<?> f13839f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ic.d f13840g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Tb.f.a f13841h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ ec.c f13842i;

        /* JADX INFO: renamed from: Yb.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OperatorDebounceWithTime.java */
        class C0156a implements Xb.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f13844a;

            C0156a(int i10) {
                this.f13844a = i10;
            }

            @Override // Xb.a
            public void call() {
                a aVar = a.this;
                aVar.f13838e.b(this.f13844a, aVar.f13842i, aVar.f13839f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Tb.g gVar, ic.d dVar, Tb.f.a aVar, ec.c cVar) {
            super(gVar);
            this.f13840g = dVar;
            this.f13841h = aVar;
            this.f13842i = cVar;
            this.f13838e = new b<>();
            this.f13839f = this;
        }

        @Override // Tb.d
        public void a() {
            this.f13838e.c(this.f13842i, this);
        }

        @Override // Tb.d
        public void e(T t10) {
            int iD = this.f13838e.d(t10);
            ic.d dVar = this.f13840g;
            Tb.f.a aVar = this.f13841h;
            C0156a c0156a = new C0156a(iD);
            i iVar = i.this;
            dVar.a(aVar.e(c0156a, iVar.f13835a, iVar.f13836b));
        }

        @Override // Tb.g
        public void h() {
            i(Long.MAX_VALUE);
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            this.f13842i.onError(th);
            d();
            this.f13838e.a();
        }
    }

    /* JADX INFO: compiled from: OperatorDebounceWithTime.java */
    static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        T f13847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f13848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f13849d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f13850e;

        b() {
        }

        public synchronized void a() {
            this.f13846a++;
            this.f13847b = null;
            this.f13848c = false;
        }

        public void b(int i10, Tb.g<T> gVar, Tb.g<?> gVar2) {
            synchronized (this) {
                if (!this.f13850e && this.f13848c && i10 == this.f13846a) {
                    T t10 = this.f13847b;
                    this.f13847b = null;
                    this.f13848c = false;
                    this.f13850e = true;
                    try {
                        gVar.e(t10);
                        synchronized (this) {
                            try {
                                if (this.f13849d) {
                                    gVar.a();
                                } else {
                                    this.f13850e = false;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        Wb.a.f(th2, gVar2, t10);
                    }
                }
            }
        }

        public void c(Tb.g<T> gVar, Tb.g<?> gVar2) {
            synchronized (this) {
                try {
                    if (this.f13850e) {
                        this.f13849d = true;
                        return;
                    }
                    T t10 = this.f13847b;
                    boolean z10 = this.f13848c;
                    this.f13847b = null;
                    this.f13848c = false;
                    this.f13850e = true;
                    if (z10) {
                        try {
                            gVar.e(t10);
                        } catch (Throwable th) {
                            Wb.a.f(th, gVar2, t10);
                            return;
                        }
                    }
                    gVar.a();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public synchronized int d(T t10) {
            int i10;
            this.f13847b = t10;
            this.f13848c = true;
            i10 = this.f13846a + 1;
            this.f13846a = i10;
            return i10;
        }
    }

    public i(long j10, TimeUnit timeUnit, Tb.f fVar) {
        this.f13835a = j10;
        this.f13836b = timeUnit;
        this.f13837c = fVar;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super T> gVar) {
        Tb.f.a aVarA = this.f13837c.a();
        ec.c cVar = new ec.c(gVar);
        ic.d dVar = new ic.d();
        cVar.f(aVarA);
        cVar.f(dVar);
        return new a(gVar, dVar, aVarA, cVar);
    }
}
