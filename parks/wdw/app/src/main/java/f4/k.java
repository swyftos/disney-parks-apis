package f4;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class k extends p {
    public k(e4.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f11262h.f11221k.add(fVar);
        fVar.f11222l.add(this.f11262h);
    }

    @Override // f4.p, f4.d
    public void a(d dVar) {
        e4.a aVar = (e4.a) this.f11256b;
        int iZ1 = aVar.z1();
        Iterator<f> it = this.f11262h.f11222l.iterator();
        int i6 = 0;
        int i7 = -1;
        while (it.hasNext()) {
            int i8 = it.next().f11217g;
            if (i7 == -1 || i8 < i7) {
                i7 = i8;
            }
            if (i6 < i8) {
                i6 = i8;
            }
        }
        if (iZ1 == 0 || iZ1 == 2) {
            this.f11262h.d(i7 + aVar.A1());
        } else {
            this.f11262h.d(i6 + aVar.A1());
        }
    }

    @Override // f4.p
    void d() {
        e4.e eVar = this.f11256b;
        if (eVar instanceof e4.a) {
            this.f11262h.f11212b = true;
            e4.a aVar = (e4.a) eVar;
            int iZ1 = aVar.z1();
            boolean zY1 = aVar.y1();
            int i6 = 0;
            if (iZ1 == 0) {
                this.f11262h.f11215e = f.a.LEFT;
                while (i6 < aVar.W0) {
                    e4.e eVar2 = aVar.V0[i6];
                    if (zY1 || eVar2.X() != 8) {
                        f fVar = eVar2.f10977e.f11262h;
                        fVar.f11221k.add(this.f11262h);
                        this.f11262h.f11222l.add(fVar);
                    }
                    i6++;
                }
                q(this.f11256b.f10977e.f11262h);
                q(this.f11256b.f10977e.f11263i);
                return;
            }
            if (iZ1 == 1) {
                this.f11262h.f11215e = f.a.RIGHT;
                while (i6 < aVar.W0) {
                    e4.e eVar3 = aVar.V0[i6];
                    if (zY1 || eVar3.X() != 8) {
                        f fVar2 = eVar3.f10977e.f11263i;
                        fVar2.f11221k.add(this.f11262h);
                        this.f11262h.f11222l.add(fVar2);
                    }
                    i6++;
                }
                q(this.f11256b.f10977e.f11262h);
                q(this.f11256b.f10977e.f11263i);
                return;
            }
            if (iZ1 == 2) {
                this.f11262h.f11215e = f.a.TOP;
                while (i6 < aVar.W0) {
                    e4.e eVar4 = aVar.V0[i6];
                    if (zY1 || eVar4.X() != 8) {
                        f fVar3 = eVar4.f10979f.f11262h;
                        fVar3.f11221k.add(this.f11262h);
                        this.f11262h.f11222l.add(fVar3);
                    }
                    i6++;
                }
                q(this.f11256b.f10979f.f11262h);
                q(this.f11256b.f10979f.f11263i);
                return;
            }
            if (iZ1 != 3) {
                return;
            }
            this.f11262h.f11215e = f.a.BOTTOM;
            while (i6 < aVar.W0) {
                e4.e eVar5 = aVar.V0[i6];
                if (zY1 || eVar5.X() != 8) {
                    f fVar4 = eVar5.f10979f.f11263i;
                    fVar4.f11221k.add(this.f11262h);
                    this.f11262h.f11222l.add(fVar4);
                }
                i6++;
            }
            q(this.f11256b.f10979f.f11262h);
            q(this.f11256b.f10979f.f11263i);
        }
    }

    @Override // f4.p
    public void e() {
        e4.e eVar = this.f11256b;
        if (eVar instanceof e4.a) {
            int iZ1 = ((e4.a) eVar).z1();
            if (iZ1 == 0 || iZ1 == 1) {
                this.f11256b.q1(this.f11262h.f11217g);
            } else {
                this.f11256b.r1(this.f11262h.f11217g);
            }
        }
    }

    @Override // f4.p
    void f() {
        this.f11257c = null;
        this.f11262h.c();
    }

    @Override // f4.p
    boolean m() {
        return false;
    }
}
