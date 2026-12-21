package p281v6;

import android.view.View;
import com.google.android.gms.maps.c;
import com.google.android.gms.maps.model.C3101f;
import com.google.android.gms.maps.model.g;

/* JADX INFO: compiled from: MarkerManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b extends p281v6.a<C3101f, a> implements c.d, c.g, c.h, c.b, c.e {

    /* JADX INFO: compiled from: MarkerManager.java */
    public class a extends v6.a.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c.d f57362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c.e f57363d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c.g f57364e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c.h f57365f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c.b f57366g;

        public a() {
            super();
        }

        public C3101f i(g gVar) {
            C3101f c3101fA = b.this.f57356a.a(gVar);
            super.a(c3101fA);
            return c3101fA;
        }

        public void j(c.d dVar) {
            this.f57362c = dVar;
        }

        public void k(c.e eVar) {
            this.f57363d = eVar;
        }

        public void l(c.g gVar) {
            this.f57364e = gVar;
        }
    }

    public b(c cVar) {
        super(cVar);
    }

    @Override // com.google.android.gms.maps.c.d
    public void a(C3101f c3101f) {
        a aVar = (a) this.f57358c.get(c3101f);
        if (aVar == null || aVar.f57362c == null) {
            return;
        }
        aVar.f57362c.a(c3101f);
    }

    @Override // com.google.android.gms.maps.c.b
    public View b(C3101f c3101f) {
        a aVar = (a) this.f57358c.get(c3101f);
        if (aVar == null || aVar.f57366g == null) {
            return null;
        }
        return aVar.f57366g.b(c3101f);
    }

    @Override // com.google.android.gms.maps.c.h
    public void c(C3101f c3101f) {
        a aVar = (a) this.f57358c.get(c3101f);
        if (aVar == null || aVar.f57365f == null) {
            return;
        }
        aVar.f57365f.c(c3101f);
    }

    @Override // com.google.android.gms.maps.c.h
    public void d(C3101f c3101f) {
        a aVar = (a) this.f57358c.get(c3101f);
        if (aVar == null || aVar.f57365f == null) {
            return;
        }
        aVar.f57365f.d(c3101f);
    }

    @Override // com.google.android.gms.maps.c.b
    public View e(C3101f c3101f) {
        a aVar = (a) this.f57358c.get(c3101f);
        if (aVar == null || aVar.f57366g == null) {
            return null;
        }
        return aVar.f57366g.e(c3101f);
    }

    @Override // com.google.android.gms.maps.c.g
    public boolean f(C3101f c3101f) {
        a aVar = (a) this.f57358c.get(c3101f);
        if (aVar == null || aVar.f57364e == null) {
            return false;
        }
        return aVar.f57364e.f(c3101f);
    }

    @Override // com.google.android.gms.maps.c.h
    public void g(C3101f c3101f) {
        a aVar = (a) this.f57358c.get(c3101f);
        if (aVar == null || aVar.f57365f == null) {
            return;
        }
        aVar.f57365f.g(c3101f);
    }

    @Override // com.google.android.gms.maps.c.e
    public void h(C3101f c3101f) {
        a aVar = (a) this.f57358c.get(c3101f);
        if (aVar == null || aVar.f57363d == null) {
            return;
        }
        aVar.f57363d.h(c3101f);
    }

    @Override // p281v6.a
    public /* bridge */ /* synthetic */ boolean i(C3101f c3101f) {
        return super.i(c3101f);
    }

    @Override // p281v6.a
    void k() {
        c cVar = this.f57356a;
        if (cVar != null) {
            cVar.r(this);
            this.f57356a.s(this);
            this.f57356a.u(this);
            this.f57356a.v(this);
            this.f57356a.k(this);
        }
    }

    public a l() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p281v6.a
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void j(C3101f c3101f) {
        c3101f.e();
    }
}
