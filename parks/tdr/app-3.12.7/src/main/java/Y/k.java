package Y;

import java.util.Iterator;

/* JADX INFO: compiled from: HelperReferences.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class k extends p {
    public k(X.e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f13543h.f13493k.add(fVar);
        fVar.f13494l.add(this.f13543h);
    }

    @Override // Y.p, Y.d
    public void a(d dVar) {
        X.a aVar = (X.a) this.f13537b;
        int iS1 = aVar.s1();
        Iterator<f> it = this.f13543h.f13494l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = it.next().f13489g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iS1 == 0 || iS1 == 2) {
            this.f13543h.d(i11 + aVar.t1());
        } else {
            this.f13543h.d(i10 + aVar.t1());
        }
    }

    @Override // Y.p
    void d() {
        X.e eVar = this.f13537b;
        if (eVar instanceof X.a) {
            this.f13543h.f13484b = true;
            X.a aVar = (X.a) eVar;
            int iS1 = aVar.s1();
            boolean zR1 = aVar.r1();
            int i10 = 0;
            if (iS1 == 0) {
                this.f13543h.f13487e = f.a.LEFT;
                while (i10 < aVar.f12998M0) {
                    X.e eVar2 = aVar.f12997L0[i10];
                    if (zR1 || eVar2.T() != 8) {
                        f fVar = eVar2.f12907e.f13543h;
                        fVar.f13493k.add(this.f13543h);
                        this.f13543h.f13494l.add(fVar);
                    }
                    i10++;
                }
                q(this.f13537b.f12907e.f13543h);
                q(this.f13537b.f12907e.f13544i);
                return;
            }
            if (iS1 == 1) {
                this.f13543h.f13487e = f.a.RIGHT;
                while (i10 < aVar.f12998M0) {
                    X.e eVar3 = aVar.f12997L0[i10];
                    if (zR1 || eVar3.T() != 8) {
                        f fVar2 = eVar3.f12907e.f13544i;
                        fVar2.f13493k.add(this.f13543h);
                        this.f13543h.f13494l.add(fVar2);
                    }
                    i10++;
                }
                q(this.f13537b.f12907e.f13543h);
                q(this.f13537b.f12907e.f13544i);
                return;
            }
            if (iS1 == 2) {
                this.f13543h.f13487e = f.a.TOP;
                while (i10 < aVar.f12998M0) {
                    X.e eVar4 = aVar.f12997L0[i10];
                    if (zR1 || eVar4.T() != 8) {
                        f fVar3 = eVar4.f12909f.f13543h;
                        fVar3.f13493k.add(this.f13543h);
                        this.f13543h.f13494l.add(fVar3);
                    }
                    i10++;
                }
                q(this.f13537b.f12909f.f13543h);
                q(this.f13537b.f12909f.f13544i);
                return;
            }
            if (iS1 != 3) {
                return;
            }
            this.f13543h.f13487e = f.a.BOTTOM;
            while (i10 < aVar.f12998M0) {
                X.e eVar5 = aVar.f12997L0[i10];
                if (zR1 || eVar5.T() != 8) {
                    f fVar4 = eVar5.f12909f.f13544i;
                    fVar4.f13493k.add(this.f13543h);
                    this.f13543h.f13494l.add(fVar4);
                }
                i10++;
            }
            q(this.f13537b.f12909f.f13543h);
            q(this.f13537b.f12909f.f13544i);
        }
    }

    @Override // Y.p
    public void e() {
        X.e eVar = this.f13537b;
        if (eVar instanceof X.a) {
            int iS1 = ((X.a) eVar).s1();
            if (iS1 == 0 || iS1 == 1) {
                this.f13537b.j1(this.f13543h.f13489g);
            } else {
                this.f13537b.k1(this.f13543h.f13489g);
            }
        }
    }

    @Override // Y.p
    void f() {
        this.f13538c = null;
        this.f13543h.c();
    }

    @Override // Y.p
    boolean m() {
        return false;
    }
}
