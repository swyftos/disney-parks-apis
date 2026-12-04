package Y;

/* JADX INFO: compiled from: GuidelineReference.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class j extends p {
    public j(X.e eVar) {
        super(eVar);
        eVar.f4825e.f();
        eVar.f4827f.f();
        this.f5246f = ((X.g) eVar).p1();
    }

    private void q(f fVar) {
        this.f5248h.f5198k.add(fVar);
        fVar.f5199l.add(this.f5248h);
    }

    @Override // Y.p, Y.d
    public void a(d dVar) {
        f fVar = this.f5248h;
        if (fVar.f5190c && !fVar.f5197j) {
            this.f5248h.d((int) ((fVar.f5199l.get(0).f5194g * ((X.g) this.f5242b).s1()) + 0.5f));
        }
    }

    @Override // Y.p
    void d() {
        X.g gVar = (X.g) this.f5242b;
        int iQ1 = gVar.q1();
        int iR1 = gVar.r1();
        gVar.s1();
        if (gVar.p1() == 1) {
            if (iQ1 != -1) {
                this.f5248h.f5199l.add(this.f5242b.f4818a0.f4825e.f5248h);
                this.f5242b.f4818a0.f4825e.f5248h.f5198k.add(this.f5248h);
                this.f5248h.f5193f = iQ1;
            } else if (iR1 != -1) {
                this.f5248h.f5199l.add(this.f5242b.f4818a0.f4825e.f5249i);
                this.f5242b.f4818a0.f4825e.f5249i.f5198k.add(this.f5248h);
                this.f5248h.f5193f = -iR1;
            } else {
                f fVar = this.f5248h;
                fVar.f5189b = true;
                fVar.f5199l.add(this.f5242b.f4818a0.f4825e.f5249i);
                this.f5242b.f4818a0.f4825e.f5249i.f5198k.add(this.f5248h);
            }
            q(this.f5242b.f4825e.f5248h);
            q(this.f5242b.f4825e.f5249i);
            return;
        }
        if (iQ1 != -1) {
            this.f5248h.f5199l.add(this.f5242b.f4818a0.f4827f.f5248h);
            this.f5242b.f4818a0.f4827f.f5248h.f5198k.add(this.f5248h);
            this.f5248h.f5193f = iQ1;
        } else if (iR1 != -1) {
            this.f5248h.f5199l.add(this.f5242b.f4818a0.f4827f.f5249i);
            this.f5242b.f4818a0.f4827f.f5249i.f5198k.add(this.f5248h);
            this.f5248h.f5193f = -iR1;
        } else {
            f fVar2 = this.f5248h;
            fVar2.f5189b = true;
            fVar2.f5199l.add(this.f5242b.f4818a0.f4827f.f5249i);
            this.f5242b.f4818a0.f4827f.f5249i.f5198k.add(this.f5248h);
        }
        q(this.f5242b.f4827f.f5248h);
        q(this.f5242b.f4827f.f5249i);
    }

    @Override // Y.p
    public void e() {
        if (((X.g) this.f5242b).p1() == 1) {
            this.f5242b.j1(this.f5248h.f5194g);
        } else {
            this.f5242b.k1(this.f5248h.f5194g);
        }
    }

    @Override // Y.p
    void f() {
        this.f5248h.c();
    }

    @Override // Y.p
    boolean m() {
        return false;
    }
}
