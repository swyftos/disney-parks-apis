package p080z6;

import android.view.View;
import com.google.android.gms.maps.c;
import com.google.android.gms.maps.model.C1312f;
import com.google.android.gms.maps.model.g;

/* JADX INFO: compiled from: MarkerManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b extends p080z6.a<C1312f, a> implements c.d, c.g, c.h, c.b, c.e {

    /* JADX INFO: compiled from: MarkerManager.java */
    public class a extends z6.a.b {
        private c.d c;
        private c.e d;
        private c.g e;
        private c.h f;
        private c.b g;

        public a() {
            super();
        }

        public C1312f i(g gVar) {
            C1312f c1312fA = b.this.a.a(gVar);
            super.a(c1312fA);
            return c1312fA;
        }

        public void j(c.d dVar) {
            this.c = dVar;
        }

        public void k(c.e eVar) {
            this.d = eVar;
        }

        public void l(c.g gVar) {
            this.e = gVar;
        }
    }

    public b(c cVar) {
        super(cVar);
    }

    @Override // com.google.android.gms.maps.c.d
    public void a(C1312f c1312f) {
        a aVar = (a) this.c.get(c1312f);
        if (aVar == null || aVar.c == null) {
            return;
        }
        aVar.c.a(c1312f);
    }

    @Override // com.google.android.gms.maps.c.b
    public View b(C1312f c1312f) {
        a aVar = (a) this.c.get(c1312f);
        if (aVar == null || aVar.g == null) {
            return null;
        }
        return aVar.g.b(c1312f);
    }

    @Override // com.google.android.gms.maps.c.h
    public void c(C1312f c1312f) {
        a aVar = (a) this.c.get(c1312f);
        if (aVar == null || aVar.f == null) {
            return;
        }
        aVar.f.c(c1312f);
    }

    @Override // com.google.android.gms.maps.c.h
    public void d(C1312f c1312f) {
        a aVar = (a) this.c.get(c1312f);
        if (aVar == null || aVar.f == null) {
            return;
        }
        aVar.f.d(c1312f);
    }

    @Override // com.google.android.gms.maps.c.b
    public View e(C1312f c1312f) {
        a aVar = (a) this.c.get(c1312f);
        if (aVar == null || aVar.g == null) {
            return null;
        }
        return aVar.g.e(c1312f);
    }

    @Override // com.google.android.gms.maps.c.g
    public boolean f(C1312f c1312f) {
        a aVar = (a) this.c.get(c1312f);
        if (aVar == null || aVar.e == null) {
            return false;
        }
        return aVar.e.f(c1312f);
    }

    @Override // com.google.android.gms.maps.c.h
    public void g(C1312f c1312f) {
        a aVar = (a) this.c.get(c1312f);
        if (aVar == null || aVar.f == null) {
            return;
        }
        aVar.f.g(c1312f);
    }

    @Override // com.google.android.gms.maps.c.e
    public void h(C1312f c1312f) {
        a aVar = (a) this.c.get(c1312f);
        if (aVar == null || aVar.d == null) {
            return;
        }
        aVar.d.h(c1312f);
    }

    @Override // p080z6.a
    public /* bridge */ /* synthetic */ boolean i(C1312f c1312f) {
        return super.i(c1312f);
    }

    @Override // p080z6.a
    void k() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.r(this);
            this.a.s(this);
            this.a.u(this);
            this.a.v(this);
            this.a.k(this);
        }
    }

    public a l() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p080z6.a
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void j(C1312f c1312f) {
        c1312f.e();
    }
}
