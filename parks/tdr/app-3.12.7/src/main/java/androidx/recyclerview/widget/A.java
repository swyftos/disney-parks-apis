package androidx.recyclerview.widget;

/* JADX INFO: compiled from: ViewInfoStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final S.k<RecyclerView.F, a> f21294a = new S.k<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final S.h<RecyclerView.F> f21295b = new S.h<>();

    /* JADX INFO: compiled from: ViewInfoStore.java */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static p146l0.e<a> f21296d = new p146l0.f(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.m.c f21298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.m.c f21299c;

        private a() {
        }

        static void a() {
            while (f21296d.b() != null) {
            }
        }

        static a b() {
            a aVarB = f21296d.b();
            return aVarB == null ? new a() : aVarB;
        }

        static void c(a aVar) {
            aVar.f21297a = 0;
            aVar.f21298b = null;
            aVar.f21299c = null;
            f21296d.a(aVar);
        }
    }

    /* JADX INFO: compiled from: ViewInfoStore.java */
    interface b {
        void a(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void b(RecyclerView.F f10);

        void c(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void d(RecyclerView.F f10, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);
    }

    A() {
    }

    private RecyclerView.m.c l(RecyclerView.F f10, int i10) {
        a aVarJ;
        RecyclerView.m.c cVar;
        int iD = this.f21294a.d(f10);
        if (iD >= 0 && (aVarJ = this.f21294a.j(iD)) != null) {
            int i11 = aVarJ.f21297a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVarJ.f21297a = i12;
                if (i10 == 4) {
                    cVar = aVarJ.f21298b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarJ.f21299c;
                }
                if ((i12 & 12) == 0) {
                    this.f21294a.h(iD);
                    a.c(aVarJ);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.F f10, RecyclerView.m.c cVar) {
        a aVarB = this.f21294a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f21294a.put(f10, aVarB);
        }
        aVarB.f21297a |= 2;
        aVarB.f21298b = cVar;
    }

    void b(RecyclerView.F f10) {
        a aVarB = this.f21294a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f21294a.put(f10, aVarB);
        }
        aVarB.f21297a |= 1;
    }

    void c(long j10, RecyclerView.F f10) {
        this.f21295b.l(j10, f10);
    }

    void d(RecyclerView.F f10, RecyclerView.m.c cVar) {
        a aVarB = this.f21294a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f21294a.put(f10, aVarB);
        }
        aVarB.f21299c = cVar;
        aVarB.f21297a |= 8;
    }

    void e(RecyclerView.F f10, RecyclerView.m.c cVar) {
        a aVarB = this.f21294a.get(f10);
        if (aVarB == null) {
            aVarB = a.b();
            this.f21294a.put(f10, aVarB);
        }
        aVarB.f21298b = cVar;
        aVarB.f21297a |= 4;
    }

    void f() {
        this.f21294a.clear();
        this.f21295b.b();
    }

    RecyclerView.F g(long j10) {
        return this.f21295b.f(j10);
    }

    boolean h(RecyclerView.F f10) {
        a aVar = this.f21294a.get(f10);
        return (aVar == null || (aVar.f21297a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.F f10) {
        a aVar = this.f21294a.get(f10);
        return (aVar == null || (aVar.f21297a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.F f10) {
        p(f10);
    }

    RecyclerView.m.c m(RecyclerView.F f10) {
        return l(f10, 8);
    }

    RecyclerView.m.c n(RecyclerView.F f10) {
        return l(f10, 4);
    }

    void o(b bVar) {
        for (int size = this.f21294a.getSize() - 1; size >= 0; size--) {
            RecyclerView.F f10 = this.f21294a.f(size);
            a aVarH = this.f21294a.h(size);
            int i10 = aVarH.f21297a;
            if ((i10 & 3) == 3) {
                bVar.b(f10);
            } else if ((i10 & 1) != 0) {
                RecyclerView.m.c cVar = aVarH.f21298b;
                if (cVar == null) {
                    bVar.b(f10);
                } else {
                    bVar.c(f10, cVar, aVarH.f21299c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.a(f10, aVarH.f21298b, aVarH.f21299c);
            } else if ((i10 & 12) == 12) {
                bVar.d(f10, aVarH.f21298b, aVarH.f21299c);
            } else if ((i10 & 4) != 0) {
                bVar.c(f10, aVarH.f21298b, null);
            } else if ((i10 & 8) != 0) {
                bVar.a(f10, aVarH.f21298b, aVarH.f21299c);
            }
            a.c(aVarH);
        }
    }

    void p(RecyclerView.F f10) {
        a aVar = this.f21294a.get(f10);
        if (aVar == null) {
            return;
        }
        aVar.f21297a &= -2;
    }

    void q(RecyclerView.F f10) {
        for (int iO = this.f21295b.o() - 1; iO >= 0; iO--) {
            if (f10 == this.f21295b.p(iO)) {
                this.f21295b.n(iO);
                break;
            }
        }
        a aVarRemove = this.f21294a.remove(f10);
        if (aVarRemove != null) {
            a.c(aVarRemove);
        }
    }
}
