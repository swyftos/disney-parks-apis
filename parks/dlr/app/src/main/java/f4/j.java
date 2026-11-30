package f4;

/* JADX INFO: loaded from: classes.dex */
class j extends p {
    public j(e4.e eVar) {
        super(eVar);
        eVar.f11210e.f();
        eVar.f11212f.f();
        this.f11498f = ((e4.h) eVar).w1();
    }

    private void q(f fVar) {
        this.f11500h.f11459k.add(fVar);
        fVar.f11460l.add(this.f11500h);
    }

    @Override // f4.p, f4.d
    public void a(d dVar) {
        f fVar = this.f11500h;
        if (fVar.f11451c && !fVar.f11458j) {
            this.f11500h.d((int) ((fVar.f11460l.get(0).f11455g * ((e4.h) this.f11494b).z1()) + 0.5f));
        }
    }

    @Override // f4.p
    void d() {
        e4.h hVar = (e4.h) this.f11494b;
        int iX1 = hVar.x1();
        int iY1 = hVar.y1();
        hVar.z1();
        if (hVar.w1() == 1) {
            if (iX1 != -1) {
                this.f11500h.f11460l.add(this.f11494b.f11207c0.f11210e.f11500h);
                this.f11494b.f11207c0.f11210e.f11500h.f11459k.add(this.f11500h);
                this.f11500h.f11454f = iX1;
            } else if (iY1 != -1) {
                this.f11500h.f11460l.add(this.f11494b.f11207c0.f11210e.f11501i);
                this.f11494b.f11207c0.f11210e.f11501i.f11459k.add(this.f11500h);
                this.f11500h.f11454f = -iY1;
            } else {
                f fVar = this.f11500h;
                fVar.f11450b = true;
                fVar.f11460l.add(this.f11494b.f11207c0.f11210e.f11501i);
                this.f11494b.f11207c0.f11210e.f11501i.f11459k.add(this.f11500h);
            }
            q(this.f11494b.f11210e.f11500h);
            q(this.f11494b.f11210e.f11501i);
            return;
        }
        if (iX1 != -1) {
            this.f11500h.f11460l.add(this.f11494b.f11207c0.f11212f.f11500h);
            this.f11494b.f11207c0.f11212f.f11500h.f11459k.add(this.f11500h);
            this.f11500h.f11454f = iX1;
        } else if (iY1 != -1) {
            this.f11500h.f11460l.add(this.f11494b.f11207c0.f11212f.f11501i);
            this.f11494b.f11207c0.f11212f.f11501i.f11459k.add(this.f11500h);
            this.f11500h.f11454f = -iY1;
        } else {
            f fVar2 = this.f11500h;
            fVar2.f11450b = true;
            fVar2.f11460l.add(this.f11494b.f11207c0.f11212f.f11501i);
            this.f11494b.f11207c0.f11212f.f11501i.f11459k.add(this.f11500h);
        }
        q(this.f11494b.f11212f.f11500h);
        q(this.f11494b.f11212f.f11501i);
    }

    @Override // f4.p
    public void e() {
        if (((e4.h) this.f11494b).w1() == 1) {
            this.f11494b.q1(this.f11500h.f11455g);
        } else {
            this.f11494b.r1(this.f11500h.f11455g);
        }
    }

    @Override // f4.p
    void f() {
        this.f11500h.c();
    }

    @Override // f4.p
    boolean m() {
        return false;
    }
}
