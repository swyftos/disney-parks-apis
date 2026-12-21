package Y;

/* JADX INFO: compiled from: GuidelineReference.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class j extends p {
    public j(X.e eVar) {
        super(eVar);
        eVar.f12907e.f();
        eVar.f12909f.f();
        this.f13541f = ((X.g) eVar).p1();
    }

    private void q(f fVar) {
        this.f13543h.f13493k.add(fVar);
        fVar.f13494l.add(this.f13543h);
    }

    @Override // Y.p, Y.d
    public void a(d dVar) {
        f fVar = this.f13543h;
        if (fVar.f13485c && !fVar.f13492j) {
            this.f13543h.d((int) ((fVar.f13494l.get(0).f13489g * ((X.g) this.f13537b).s1()) + 0.5f));
        }
    }

    @Override // Y.p
    void d() {
        X.g gVar = (X.g) this.f13537b;
        int iQ1 = gVar.q1();
        int iR1 = gVar.r1();
        gVar.s1();
        if (gVar.p1() == 1) {
            if (iQ1 != -1) {
                this.f13543h.f13494l.add(this.f13537b.f12900a0.f12907e.f13543h);
                this.f13537b.f12900a0.f12907e.f13543h.f13493k.add(this.f13543h);
                this.f13543h.f13488f = iQ1;
            } else if (iR1 != -1) {
                this.f13543h.f13494l.add(this.f13537b.f12900a0.f12907e.f13544i);
                this.f13537b.f12900a0.f12907e.f13544i.f13493k.add(this.f13543h);
                this.f13543h.f13488f = -iR1;
            } else {
                f fVar = this.f13543h;
                fVar.f13484b = true;
                fVar.f13494l.add(this.f13537b.f12900a0.f12907e.f13544i);
                this.f13537b.f12900a0.f12907e.f13544i.f13493k.add(this.f13543h);
            }
            q(this.f13537b.f12907e.f13543h);
            q(this.f13537b.f12907e.f13544i);
            return;
        }
        if (iQ1 != -1) {
            this.f13543h.f13494l.add(this.f13537b.f12900a0.f12909f.f13543h);
            this.f13537b.f12900a0.f12909f.f13543h.f13493k.add(this.f13543h);
            this.f13543h.f13488f = iQ1;
        } else if (iR1 != -1) {
            this.f13543h.f13494l.add(this.f13537b.f12900a0.f12909f.f13544i);
            this.f13537b.f12900a0.f12909f.f13544i.f13493k.add(this.f13543h);
            this.f13543h.f13488f = -iR1;
        } else {
            f fVar2 = this.f13543h;
            fVar2.f13484b = true;
            fVar2.f13494l.add(this.f13537b.f12900a0.f12909f.f13544i);
            this.f13537b.f12900a0.f12909f.f13544i.f13493k.add(this.f13543h);
        }
        q(this.f13537b.f12909f.f13543h);
        q(this.f13537b.f12909f.f13544i);
    }

    @Override // Y.p
    public void e() {
        if (((X.g) this.f13537b).p1() == 1) {
            this.f13537b.j1(this.f13543h.f13489g);
        } else {
            this.f13537b.k1(this.f13543h.f13489g);
        }
    }

    @Override // Y.p
    void f() {
        this.f13543h.c();
    }

    @Override // Y.p
    boolean m() {
        return false;
    }
}
