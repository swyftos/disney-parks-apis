package androidx.recyclerview.widget;

import androidx.collection.l1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class b0 {
    final l1<RecyclerView.g0, a> a = new l1<>();
    final androidx.collection.b0<RecyclerView.g0> b = new androidx.collection.b0<>();

    static class a {
        static x4.g<a> d = new x4.h(20);
        int a;
        RecyclerView.n.c b;
        RecyclerView.n.c c;

        private a() {
        }

        static void a() {
            while (d.acquire() != null) {
            }
        }

        static a b() {
            a aVar = (a) d.acquire();
            return aVar == null ? new a() : aVar;
        }

        static void c(a aVar) {
            aVar.a = 0;
            aVar.b = null;
            aVar.c = null;
            d.a(aVar);
        }
    }

    interface b {
        void a(RecyclerView.g0 g0Var, RecyclerView.n.c cVar, RecyclerView.n.c cVar2);

        void b(RecyclerView.g0 g0Var);

        void c(RecyclerView.g0 g0Var, RecyclerView.n.c cVar, RecyclerView.n.c cVar2);

        void d(RecyclerView.g0 g0Var, RecyclerView.n.c cVar, RecyclerView.n.c cVar2);
    }

    b0() {
    }

    private RecyclerView.n.c l(RecyclerView.g0 g0Var, int i) {
        a aVar;
        RecyclerView.n.c cVar;
        int iE = this.a.e(g0Var);
        if (iE >= 0 && (aVar = (a) this.a.m(iE)) != null) {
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
                    this.a.k(iE);
                    a.c(aVar);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.g0 g0Var, RecyclerView.n.c cVar) {
        a aVarB = (a) this.a.get(g0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(g0Var, aVarB);
        }
        aVarB.a |= 2;
        aVarB.b = cVar;
    }

    void b(RecyclerView.g0 g0Var) {
        a aVarB = (a) this.a.get(g0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(g0Var, aVarB);
        }
        aVarB.a |= 1;
    }

    void c(long j, RecyclerView.g0 g0Var) {
        this.b.h(j, g0Var);
    }

    void d(RecyclerView.g0 g0Var, RecyclerView.n.c cVar) {
        a aVarB = (a) this.a.get(g0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(g0Var, aVarB);
        }
        aVarB.c = cVar;
        aVarB.a |= 8;
    }

    void e(RecyclerView.g0 g0Var, RecyclerView.n.c cVar) {
        a aVarB = (a) this.a.get(g0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(g0Var, aVarB);
        }
        aVarB.b = cVar;
        aVarB.a |= 4;
    }

    void f() {
        this.a.clear();
        this.b.a();
    }

    RecyclerView.g0 g(long j) {
        return (RecyclerView.g0) this.b.d(j);
    }

    boolean h(RecyclerView.g0 g0Var) {
        a aVar = (a) this.a.get(g0Var);
        return (aVar == null || (aVar.a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.g0 g0Var) {
        a aVar = (a) this.a.get(g0Var);
        return (aVar == null || (aVar.a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.g0 g0Var) {
        p(g0Var);
    }

    RecyclerView.n.c m(RecyclerView.g0 g0Var) {
        return l(g0Var, 8);
    }

    RecyclerView.n.c n(RecyclerView.g0 g0Var) {
        return l(g0Var, 4);
    }

    void o(b bVar) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            RecyclerView.g0 g0Var = (RecyclerView.g0) this.a.i(size);
            a aVar = (a) this.a.k(size);
            int i = aVar.a;
            if ((i & 3) == 3) {
                bVar.b(g0Var);
            } else if ((i & 1) != 0) {
                RecyclerView.n.c cVar = aVar.b;
                if (cVar == null) {
                    bVar.b(g0Var);
                } else {
                    bVar.c(g0Var, cVar, aVar.c);
                }
            } else if ((i & 14) == 14) {
                bVar.a(g0Var, aVar.b, aVar.c);
            } else if ((i & 12) == 12) {
                bVar.d(g0Var, aVar.b, aVar.c);
            } else if ((i & 4) != 0) {
                bVar.c(g0Var, aVar.b, null);
            } else if ((i & 8) != 0) {
                bVar.a(g0Var, aVar.b, aVar.c);
            }
            a.c(aVar);
        }
    }

    void p(RecyclerView.g0 g0Var) {
        a aVar = (a) this.a.get(g0Var);
        if (aVar == null) {
            return;
        }
        aVar.a &= -2;
    }

    void q(RecyclerView.g0 g0Var) {
        for (int iL = this.b.l() - 1; iL >= 0; iL--) {
            if (g0Var == this.b.n(iL)) {
                this.b.k(iL);
                break;
            }
        }
        a aVar = (a) this.a.remove(g0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
