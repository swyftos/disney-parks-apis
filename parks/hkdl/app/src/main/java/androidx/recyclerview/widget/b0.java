package androidx.recyclerview.widget;

import androidx.collection.l1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class b0 {
    final l1<RecyclerView.f0, a> a = new l1<>();
    final androidx.collection.b0<RecyclerView.f0> b = new androidx.collection.b0<>();

    static class a {
        static t4.g<a> d = new t4.h(20);
        int a;
        RecyclerView.n.c b;
        RecyclerView.n.c c;

        private a() {
        }

        static void a() {
            while (d.a() != null) {
            }
        }

        static a b() {
            a aVar = (a) d.a();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.a = 0;
            aVar.b = null;
            aVar.c = null;
            d.b(aVar);
        }
    }

    interface b {
        void a(RecyclerView.f0 f0Var, RecyclerView.n.c cVar, RecyclerView.n.c cVar2);

        void b(RecyclerView.f0 f0Var);

        void c(RecyclerView.f0 f0Var, RecyclerView.n.c cVar, RecyclerView.n.c cVar2);

        void d(RecyclerView.f0 f0Var, RecyclerView.n.c cVar, RecyclerView.n.c cVar2);
    }

    b0() {
    }

    private RecyclerView.n.c l(RecyclerView.f0 f0Var, int i) {
        a aVar;
        RecyclerView.n.c cVar;
        int iF = this.a.f(f0Var);
        if (iF >= 0 && (aVar = (a) this.a.m(iF)) != null) {
            int i2 = aVar.a;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                aVar.a = i3;
                if (i == 4) {
                    cVar = aVar.b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVar.c;
                }
                if ((i3 & 12) == 0) {
                    this.a.k(iF);
                    a.c(aVar);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.f0 f0Var, RecyclerView.n.c cVar) {
        a aVarB = (a) this.a.get(f0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(f0Var, aVarB);
        }
        aVarB.a |= 2;
        aVarB.b = cVar;
    }

    void b(RecyclerView.f0 f0Var) {
        a aVarB = (a) this.a.get(f0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(f0Var, aVarB);
        }
        aVarB.a |= 1;
    }

    void c(long j, RecyclerView.f0 f0Var) {
        this.b.j(j, f0Var);
    }

    void d(RecyclerView.f0 f0Var, RecyclerView.n.c cVar) {
        a aVarB = (a) this.a.get(f0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(f0Var, aVarB);
        }
        aVarB.c = cVar;
        aVarB.a |= 8;
    }

    void e(RecyclerView.f0 f0Var, RecyclerView.n.c cVar) {
        a aVarB = (a) this.a.get(f0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(f0Var, aVarB);
        }
        aVarB.b = cVar;
        aVarB.a |= 4;
    }

    void f() {
        this.a.clear();
        this.b.a();
    }

    RecyclerView.f0 g(long j) {
        return (RecyclerView.f0) this.b.d(j);
    }

    boolean h(RecyclerView.f0 f0Var) {
        a aVar = (a) this.a.get(f0Var);
        return (aVar == null || (aVar.a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.f0 f0Var) {
        a aVar = (a) this.a.get(f0Var);
        return (aVar == null || (aVar.a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.f0 f0Var) {
        p(f0Var);
    }

    RecyclerView.n.c m(RecyclerView.f0 f0Var) {
        return l(f0Var, 8);
    }

    RecyclerView.n.c n(RecyclerView.f0 f0Var) {
        return l(f0Var, 4);
    }

    void o(b bVar) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            RecyclerView.f0 f0Var = (RecyclerView.f0) this.a.i(size);
            a aVar = (a) this.a.k(size);
            int i = aVar.a;
            if ((i & 3) == 3) {
                bVar.b(f0Var);
            } else if ((i & 1) != 0) {
                RecyclerView.n.c cVar = aVar.b;
                if (cVar == null) {
                    bVar.b(f0Var);
                } else {
                    bVar.c(f0Var, cVar, aVar.c);
                }
            } else if ((i & 14) == 14) {
                bVar.a(f0Var, aVar.b, aVar.c);
            } else if ((i & 12) == 12) {
                bVar.d(f0Var, aVar.b, aVar.c);
            } else if ((i & 4) != 0) {
                bVar.c(f0Var, aVar.b, null);
            } else if ((i & 8) != 0) {
                bVar.a(f0Var, aVar.b, aVar.c);
            }
            a.c(aVar);
        }
    }

    void p(RecyclerView.f0 f0Var) {
        a aVar = (a) this.a.get(f0Var);
        if (aVar == null) {
            return;
        }
        aVar.a &= -2;
    }

    void q(RecyclerView.f0 f0Var) {
        for (int iN = this.b.n() - 1; iN >= 0; iN--) {
            if (f0Var == this.b.o(iN)) {
                this.b.m(iN);
                break;
            }
        }
        a aVar = (a) this.a.remove(f0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
