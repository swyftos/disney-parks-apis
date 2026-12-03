package androidx.recyclerview.widget;

/* JADX INFO: compiled from: ViewInfoStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final S.k<RecyclerView.F, a> f11942a = new S.k<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final S.h<RecyclerView.F> f11943b = new S.h<>();

    /* JADX INFO: compiled from: ViewInfoStore.java */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static p062m0.e<a> f11944d = new p062m0.f(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.m.c f11946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.m.c f11947c;

        private a() {
        }

        static void a() {
            while (f11944d.b() != null) {
            }
        }

        static a b() {
            a aVarB = f11944d.b();
            return aVarB == null ? new a() : aVarB;
        }

        static void c(a aVar) {
            aVar.f11945a = 0;
            aVar.f11946b = null;
            aVar.f11947c = null;
            f11944d.a(aVar);
        }
    }

    /* JADX INFO: compiled from: ViewInfoStore.java */
    interface b {
        void a(RecyclerView.F f5, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void b(RecyclerView.F f5);

        void c(RecyclerView.F f5, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void d(RecyclerView.F f5, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);
    }

    A() {
    }

    private RecyclerView.m.c l(RecyclerView.F f5, int i5) {
        a aVarK;
        RecyclerView.m.c cVar;
        int iD = this.f11942a.d(f5);
        if (iD >= 0 && (aVarK = this.f11942a.k(iD)) != null) {
            int i6 = aVarK.f11945a;
            if ((i6 & i5) != 0) {
                int i7 = (~i5) & i6;
                aVarK.f11945a = i7;
                if (i5 == 4) {
                    cVar = aVarK.f11946b;
                } else {
                    if (i5 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarK.f11947c;
                }
                if ((i7 & 12) == 0) {
                    this.f11942a.h(iD);
                    a.c(aVarK);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.F f5, RecyclerView.m.c cVar) {
        a aVarB = this.f11942a.get(f5);
        if (aVarB == null) {
            aVarB = a.b();
            this.f11942a.put(f5, aVarB);
        }
        aVarB.f11945a |= 2;
        aVarB.f11946b = cVar;
    }

    void b(RecyclerView.F f5) {
        a aVarB = this.f11942a.get(f5);
        if (aVarB == null) {
            aVarB = a.b();
            this.f11942a.put(f5, aVarB);
        }
        aVarB.f11945a |= 1;
    }

    void c(long j5, RecyclerView.F f5) {
        this.f11943b.l(j5, f5);
    }

    void d(RecyclerView.F f5, RecyclerView.m.c cVar) {
        a aVarB = this.f11942a.get(f5);
        if (aVarB == null) {
            aVarB = a.b();
            this.f11942a.put(f5, aVarB);
        }
        aVarB.f11947c = cVar;
        aVarB.f11945a |= 8;
    }

    void e(RecyclerView.F f5, RecyclerView.m.c cVar) {
        a aVarB = this.f11942a.get(f5);
        if (aVarB == null) {
            aVarB = a.b();
            this.f11942a.put(f5, aVarB);
        }
        aVarB.f11946b = cVar;
        aVarB.f11945a |= 4;
    }

    void f() {
        this.f11942a.clear();
        this.f11943b.b();
    }

    RecyclerView.F g(long j5) {
        return this.f11943b.f(j5);
    }

    boolean h(RecyclerView.F f5) {
        a aVar = this.f11942a.get(f5);
        return (aVar == null || (aVar.f11945a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.F f5) {
        a aVar = this.f11942a.get(f5);
        return (aVar == null || (aVar.f11945a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.F f5) {
        p(f5);
    }

    RecyclerView.m.c m(RecyclerView.F f5) {
        return l(f5, 8);
    }

    RecyclerView.m.c n(RecyclerView.F f5) {
        return l(f5, 4);
    }

    void o(b bVar) {
        for (int size = this.f11942a.getSize() - 1; size >= 0; size--) {
            RecyclerView.F f5 = this.f11942a.f(size);
            a aVarH = this.f11942a.h(size);
            int i5 = aVarH.f11945a;
            if ((i5 & 3) == 3) {
                bVar.b(f5);
            } else if ((i5 & 1) != 0) {
                RecyclerView.m.c cVar = aVarH.f11946b;
                if (cVar == null) {
                    bVar.b(f5);
                } else {
                    bVar.c(f5, cVar, aVarH.f11947c);
                }
            } else if ((i5 & 14) == 14) {
                bVar.a(f5, aVarH.f11946b, aVarH.f11947c);
            } else if ((i5 & 12) == 12) {
                bVar.d(f5, aVarH.f11946b, aVarH.f11947c);
            } else if ((i5 & 4) != 0) {
                bVar.c(f5, aVarH.f11946b, null);
            } else if ((i5 & 8) != 0) {
                bVar.a(f5, aVarH.f11946b, aVarH.f11947c);
            }
            a.c(aVarH);
        }
    }

    void p(RecyclerView.F f5) {
        a aVar = this.f11942a.get(f5);
        if (aVar == null) {
            return;
        }
        aVar.f11945a &= -2;
    }

    void q(RecyclerView.F f5) {
        for (int iO = this.f11943b.o() - 1; iO >= 0; iO--) {
            if (f5 == this.f11943b.p(iO)) {
                this.f11943b.n(iO);
                break;
            }
        }
        a aVarRemove = this.f11942a.remove(f5);
        if (aVarRemove != null) {
            a.c(aVarRemove);
        }
    }
}
