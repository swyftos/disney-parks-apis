package b4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class j extends p {
    public j(a4.e eVar) {
        super(eVar);
        eVar.f428e.f();
        eVar.f430f.f();
        this.f10025f = ((a4.h) eVar).w1();
    }

    private void q(f fVar) {
        this.f10027h.f9986k.add(fVar);
        fVar.f9987l.add(this.f10027h);
    }

    @Override // b4.p, b4.d
    public void a(d dVar) {
        f fVar = this.f10027h;
        if (fVar.f9978c && !fVar.f9985j) {
            this.f10027h.d((int) ((fVar.f9987l.get(0).f9982g * ((a4.h) this.f10021b).z1()) + 0.5f));
        }
    }

    @Override // b4.p
    void d() {
        a4.h hVar = (a4.h) this.f10021b;
        int iX1 = hVar.x1();
        int iY1 = hVar.y1();
        hVar.z1();
        if (hVar.w1() == 1) {
            if (iX1 != -1) {
                this.f10027h.f9987l.add(this.f10021b.f425c0.f428e.f10027h);
                this.f10021b.f425c0.f428e.f10027h.f9986k.add(this.f10027h);
                this.f10027h.f9981f = iX1;
            } else if (iY1 != -1) {
                this.f10027h.f9987l.add(this.f10021b.f425c0.f428e.f10028i);
                this.f10021b.f425c0.f428e.f10028i.f9986k.add(this.f10027h);
                this.f10027h.f9981f = -iY1;
            } else {
                f fVar = this.f10027h;
                fVar.f9977b = true;
                fVar.f9987l.add(this.f10021b.f425c0.f428e.f10028i);
                this.f10021b.f425c0.f428e.f10028i.f9986k.add(this.f10027h);
            }
            q(this.f10021b.f428e.f10027h);
            q(this.f10021b.f428e.f10028i);
            return;
        }
        if (iX1 != -1) {
            this.f10027h.f9987l.add(this.f10021b.f425c0.f430f.f10027h);
            this.f10021b.f425c0.f430f.f10027h.f9986k.add(this.f10027h);
            this.f10027h.f9981f = iX1;
        } else if (iY1 != -1) {
            this.f10027h.f9987l.add(this.f10021b.f425c0.f430f.f10028i);
            this.f10021b.f425c0.f430f.f10028i.f9986k.add(this.f10027h);
            this.f10027h.f9981f = -iY1;
        } else {
            f fVar2 = this.f10027h;
            fVar2.f9977b = true;
            fVar2.f9987l.add(this.f10021b.f425c0.f430f.f10028i);
            this.f10021b.f425c0.f430f.f10028i.f9986k.add(this.f10027h);
        }
        q(this.f10021b.f430f.f10027h);
        q(this.f10021b.f430f.f10028i);
    }

    @Override // b4.p
    public void e() {
        if (((a4.h) this.f10021b).w1() == 1) {
            this.f10021b.q1(this.f10027h.f9982g);
        } else {
            this.f10021b.r1(this.f10027h.f9982g);
        }
    }

    @Override // b4.p
    void f() {
        this.f10027h.c();
    }

    @Override // b4.p
    boolean m() {
        return false;
    }
}
