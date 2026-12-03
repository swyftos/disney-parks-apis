package Y;

import java.util.Iterator;

/* JADX INFO: compiled from: HelperReferences.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class k extends p {
    public k(X.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f5248h.f5198k.add(fVar);
        fVar.f5199l.add(this.f5248h);
    }

    @Override // Y.p, Y.d
    public void a(d dVar) {
        X.a aVar = (X.a) this.f5242b;
        int iS1 = aVar.s1();
        Iterator<f> it = this.f5248h.f5199l.iterator();
        int i5 = 0;
        int i6 = -1;
        while (it.hasNext()) {
            int i7 = it.next().f5194g;
            if (i6 == -1 || i7 < i6) {
                i6 = i7;
            }
            if (i5 < i7) {
                i5 = i7;
            }
        }
        if (iS1 == 0 || iS1 == 2) {
            this.f5248h.d(i6 + aVar.t1());
        } else {
            this.f5248h.d(i5 + aVar.t1());
        }
    }

    @Override // Y.p
    void d() {
        X.e eVar = this.f5242b;
        if (eVar instanceof X.a) {
            this.f5248h.f5189b = true;
            X.a aVar = (X.a) eVar;
            int iS1 = aVar.s1();
            boolean zR1 = aVar.r1();
            int i5 = 0;
            if (iS1 == 0) {
                this.f5248h.f5192e = f.a.LEFT;
                while (i5 < aVar.f4916M0) {
                    X.e eVar2 = aVar.f4915L0[i5];
                    if (zR1 || eVar2.T() != 8) {
                        f fVar = eVar2.f4825e.f5248h;
                        fVar.f5198k.add(this.f5248h);
                        this.f5248h.f5199l.add(fVar);
                    }
                    i5++;
                }
                q(this.f5242b.f4825e.f5248h);
                q(this.f5242b.f4825e.f5249i);
                return;
            }
            if (iS1 == 1) {
                this.f5248h.f5192e = f.a.RIGHT;
                while (i5 < aVar.f4916M0) {
                    X.e eVar3 = aVar.f4915L0[i5];
                    if (zR1 || eVar3.T() != 8) {
                        f fVar2 = eVar3.f4825e.f5249i;
                        fVar2.f5198k.add(this.f5248h);
                        this.f5248h.f5199l.add(fVar2);
                    }
                    i5++;
                }
                q(this.f5242b.f4825e.f5248h);
                q(this.f5242b.f4825e.f5249i);
                return;
            }
            if (iS1 == 2) {
                this.f5248h.f5192e = f.a.TOP;
                while (i5 < aVar.f4916M0) {
                    X.e eVar4 = aVar.f4915L0[i5];
                    if (zR1 || eVar4.T() != 8) {
                        f fVar3 = eVar4.f4827f.f5248h;
                        fVar3.f5198k.add(this.f5248h);
                        this.f5248h.f5199l.add(fVar3);
                    }
                    i5++;
                }
                q(this.f5242b.f4827f.f5248h);
                q(this.f5242b.f4827f.f5249i);
                return;
            }
            if (iS1 != 3) {
                return;
            }
            this.f5248h.f5192e = f.a.BOTTOM;
            while (i5 < aVar.f4916M0) {
                X.e eVar5 = aVar.f4915L0[i5];
                if (zR1 || eVar5.T() != 8) {
                    f fVar4 = eVar5.f4827f.f5249i;
                    fVar4.f5198k.add(this.f5248h);
                    this.f5248h.f5199l.add(fVar4);
                }
                i5++;
            }
            q(this.f5242b.f4827f.f5248h);
            q(this.f5242b.f4827f.f5249i);
        }
    }

    @Override // Y.p
    public void e() {
        X.e eVar = this.f5242b;
        if (eVar instanceof X.a) {
            int iS1 = ((X.a) eVar).s1();
            if (iS1 == 0 || iS1 == 1) {
                this.f5242b.j1(this.f5248h.f5194g);
            } else {
                this.f5242b.k1(this.f5248h.f5194g);
            }
        }
    }

    @Override // Y.p
    void f() {
        this.f5243c = null;
        this.f5248h.c();
    }

    @Override // Y.p
    boolean m() {
        return false;
    }
}
