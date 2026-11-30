package f4;

/* JADX INFO: loaded from: classes.dex */
class j extends p {
    public j(e4.e eVar) {
        super(eVar);
        eVar.f10977e.f();
        eVar.f10979f.f();
        this.f11260f = ((e4.h) eVar).w1();
    }

    private void q(f fVar) {
        this.f11262h.f11221k.add(fVar);
        fVar.f11222l.add(this.f11262h);
    }

    @Override // f4.p, f4.d
    public void a(d dVar) {
        f fVar = this.f11262h;
        if (fVar.f11213c && !fVar.f11220j) {
            this.f11262h.d((int) ((fVar.f11222l.get(0).f11217g * ((e4.h) this.f11256b).z1()) + 0.5f));
        }
    }

    @Override // f4.p
    void d() {
        e4.h hVar = (e4.h) this.f11256b;
        int iX1 = hVar.x1();
        int iY1 = hVar.y1();
        hVar.z1();
        if (hVar.w1() == 1) {
            if (iX1 != -1) {
                this.f11262h.f11222l.add(this.f11256b.f10974c0.f10977e.f11262h);
                this.f11256b.f10974c0.f10977e.f11262h.f11221k.add(this.f11262h);
                this.f11262h.f11216f = iX1;
            } else if (iY1 != -1) {
                this.f11262h.f11222l.add(this.f11256b.f10974c0.f10977e.f11263i);
                this.f11256b.f10974c0.f10977e.f11263i.f11221k.add(this.f11262h);
                this.f11262h.f11216f = -iY1;
            } else {
                f fVar = this.f11262h;
                fVar.f11212b = true;
                fVar.f11222l.add(this.f11256b.f10974c0.f10977e.f11263i);
                this.f11256b.f10974c0.f10977e.f11263i.f11221k.add(this.f11262h);
            }
            q(this.f11256b.f10977e.f11262h);
            q(this.f11256b.f10977e.f11263i);
            return;
        }
        if (iX1 != -1) {
            this.f11262h.f11222l.add(this.f11256b.f10974c0.f10979f.f11262h);
            this.f11256b.f10974c0.f10979f.f11262h.f11221k.add(this.f11262h);
            this.f11262h.f11216f = iX1;
        } else if (iY1 != -1) {
            this.f11262h.f11222l.add(this.f11256b.f10974c0.f10979f.f11263i);
            this.f11256b.f10974c0.f10979f.f11263i.f11221k.add(this.f11262h);
            this.f11262h.f11216f = -iY1;
        } else {
            f fVar2 = this.f11262h;
            fVar2.f11212b = true;
            fVar2.f11222l.add(this.f11256b.f10974c0.f10979f.f11263i);
            this.f11256b.f10974c0.f10979f.f11263i.f11221k.add(this.f11262h);
        }
        q(this.f11256b.f10979f.f11262h);
        q(this.f11256b.f10979f.f11263i);
    }

    @Override // f4.p
    public void e() {
        if (((e4.h) this.f11256b).w1() == 1) {
            this.f11256b.q1(this.f11262h.f11217g);
        } else {
            this.f11256b.r1(this.f11262h.f11217g);
        }
    }

    @Override // f4.p
    void f() {
        this.f11262h.c();
    }

    @Override // f4.p
    boolean m() {
        return false;
    }
}
