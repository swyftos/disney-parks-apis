package Yb;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: OperatorDebounceWithTime.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class i<T> implements Tb.c.b<T, T> {
    final long a;
    final TimeUnit b;
    final Tb.f c;

    /* JADX INFO: compiled from: OperatorDebounceWithTime.java */
    class a extends Tb.g<T> {
        final b<T> e;
        final Tb.g<?> f;
        final /* synthetic */ ic.d g;
        final /* synthetic */ Tb.f.a h;
        final /* synthetic */ ec.c i;

        /* JADX INFO: renamed from: Yb.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OperatorDebounceWithTime.java */
        class C0057a implements Xb.a {
            final /* synthetic */ int a;

            C0057a(int i) {
                this.a = i;
            }

            @Override // Xb.a
            public void call() {
                a aVar = a.this;
                aVar.e.b(this.a, aVar.i, aVar.f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Tb.g gVar, ic.d dVar, Tb.f.a aVar, ec.c cVar) {
            super(gVar);
            this.g = dVar;
            this.h = aVar;
            this.i = cVar;
            this.e = new b<>();
            this.f = this;
        }

        @Override // Tb.d
        public void a() {
            this.e.c(this.i, this);
        }

        @Override // Tb.d
        public void e(T t) {
            int iD = this.e.d(t);
            ic.d dVar = this.g;
            Tb.f.a aVar = this.h;
            C0057a c0057a = new C0057a(iD);
            i iVar = i.this;
            dVar.a(aVar.e(c0057a, iVar.a, iVar.b));
        }

        @Override // Tb.g
        public void h() {
            i(Long.MAX_VALUE);
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            this.i.onError(th);
            d();
            this.e.a();
        }
    }

    /* JADX INFO: compiled from: OperatorDebounceWithTime.java */
    static final class b<T> {
        int a;
        T b;
        boolean c;
        boolean d;
        boolean e;

        b() {
        }

        public synchronized void a() {
            this.a++;
            this.b = null;
            this.c = false;
        }

        public void b(int i, Tb.g<T> gVar, Tb.g<?> gVar2) {
            synchronized (this) {
                if (!this.e && this.c && i == this.a) {
                    T t = this.b;
                    this.b = null;
                    this.c = false;
                    this.e = true;
                    try {
                        gVar.e(t);
                        synchronized (this) {
                            try {
                                if (this.d) {
                                    gVar.a();
                                } else {
                                    this.e = false;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        Wb.a.f(th2, gVar2, t);
                    }
                }
            }
        }

        public void c(Tb.g<T> gVar, Tb.g<?> gVar2) {
            synchronized (this) {
                try {
                    if (this.e) {
                        this.d = true;
                        return;
                    }
                    T t = this.b;
                    boolean z = this.c;
                    this.b = null;
                    this.c = false;
                    this.e = true;
                    if (z) {
                        try {
                            gVar.e(t);
                        } catch (Throwable th) {
                            Wb.a.f(th, gVar2, t);
                            return;
                        }
                    }
                    gVar.a();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public synchronized int d(T t) {
            int i;
            this.b = t;
            this.c = true;
            i = this.a + 1;
            this.a = i;
            return i;
        }
    }

    public i(long j, TimeUnit timeUnit, Tb.f fVar) {
        this.a = j;
        this.b = timeUnit;
        this.c = fVar;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super T> gVar) {
        Tb.f.a aVarA = this.c.a();
        ec.c cVar = new ec.c(gVar);
        ic.d dVar = new ic.d();
        cVar.f(aVarA);
        cVar.f(dVar);
        return new a(gVar, dVar, aVarA, cVar);
    }
}
