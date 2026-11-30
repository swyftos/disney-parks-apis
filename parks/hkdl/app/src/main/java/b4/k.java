package b4;

import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class k extends p {
    public k(a4.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f10027h.f9986k.add(fVar);
        fVar.f9987l.add(this.f10027h);
    }

    @Override // b4.p, b4.d
    public void a(d dVar) {
        a4.a aVar = (a4.a) this.f10021b;
        int iZ1 = aVar.z1();
        Iterator<f> it = this.f10027h.f9987l.iterator();
        int i6 = 0;
        int i7 = -1;
        while (it.hasNext()) {
            int i8 = it.next().f9982g;
            if (i7 == -1 || i8 < i7) {
                i7 = i8;
            }
            if (i6 < i8) {
                i6 = i8;
            }
        }
        if (iZ1 == 0 || iZ1 == 2) {
            this.f10027h.d(i7 + aVar.A1());
        } else {
            this.f10027h.d(i6 + aVar.A1());
        }
    }

    @Override // b4.p
    void d() {
        a4.e eVar = this.f10021b;
        if (eVar instanceof a4.a) {
            this.f10027h.f9977b = true;
            a4.a aVar = (a4.a) eVar;
            int iZ1 = aVar.z1();
            boolean zY1 = aVar.y1();
            int i6 = 0;
            if (iZ1 == 0) {
                this.f10027h.f9980e = f.a.LEFT;
                while (i6 < aVar.W0) {
                    a4.e eVar2 = aVar.V0[i6];
                    if (zY1 || eVar2.X() != 8) {
                        f fVar = eVar2.f428e.f10027h;
                        fVar.f9986k.add(this.f10027h);
                        this.f10027h.f9987l.add(fVar);
                    }
                    i6++;
                }
                q(this.f10021b.f428e.f10027h);
                q(this.f10021b.f428e.f10028i);
                return;
            }
            if (iZ1 == 1) {
                this.f10027h.f9980e = f.a.RIGHT;
                while (i6 < aVar.W0) {
                    a4.e eVar3 = aVar.V0[i6];
                    if (zY1 || eVar3.X() != 8) {
                        f fVar2 = eVar3.f428e.f10028i;
                        fVar2.f9986k.add(this.f10027h);
                        this.f10027h.f9987l.add(fVar2);
                    }
                    i6++;
                }
                q(this.f10021b.f428e.f10027h);
                q(this.f10021b.f428e.f10028i);
                return;
            }
            if (iZ1 == 2) {
                this.f10027h.f9980e = f.a.TOP;
                while (i6 < aVar.W0) {
                    a4.e eVar4 = aVar.V0[i6];
                    if (zY1 || eVar4.X() != 8) {
                        f fVar3 = eVar4.f430f.f10027h;
                        fVar3.f9986k.add(this.f10027h);
                        this.f10027h.f9987l.add(fVar3);
                    }
                    i6++;
                }
                q(this.f10021b.f430f.f10027h);
                q(this.f10021b.f430f.f10028i);
                return;
            }
            if (iZ1 != 3) {
                return;
            }
            this.f10027h.f9980e = f.a.BOTTOM;
            while (i6 < aVar.W0) {
                a4.e eVar5 = aVar.V0[i6];
                if (zY1 || eVar5.X() != 8) {
                    f fVar4 = eVar5.f430f.f10028i;
                    fVar4.f9986k.add(this.f10027h);
                    this.f10027h.f9987l.add(fVar4);
                }
                i6++;
            }
            q(this.f10021b.f430f.f10027h);
            q(this.f10021b.f430f.f10028i);
        }
    }

    @Override // b4.p
    public void e() {
        a4.e eVar = this.f10021b;
        if (eVar instanceof a4.a) {
            int iZ1 = ((a4.a) eVar).z1();
            if (iZ1 == 0 || iZ1 == 1) {
                this.f10021b.q1(this.f10027h.f9982g);
            } else {
                this.f10021b.r1(this.f10027h.f9982g);
            }
        }
    }

    @Override // b4.p
    void f() {
        this.f10022c = null;
        this.f10027h.c();
    }

    @Override // b4.p
    boolean m() {
        return false;
    }
}
