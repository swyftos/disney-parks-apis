package io.realm;

import io.realm.Z;
import io.realm.internal.OsObject;
import io.realm.internal.OsSharedRealm;
import io.realm.internal.UncheckedRow;
import java.util.List;

/* JADX INFO: compiled from: ProxyState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J<E extends Z> implements io.realm.internal.l.a {
    private static b i = new b();
    private E a;
    private io.realm.internal.q c;
    private OsObject d;
    private AbstractC1477a e;
    private boolean f;
    private List<String> g;
    private boolean b = true;
    private io.realm.internal.j<OsObject.b> h = new io.realm.internal.j<>();

    /* JADX INFO: compiled from: ProxyState.java */
    private static class b implements io.realm.internal.j.a<OsObject.b> {
        private b() {
        }

        @Override // io.realm.internal.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(OsObject.b bVar, Object obj) {
            bVar.a((Z) obj, null);
        }
    }

    public J(E e) {
        this.a = e;
    }

    private void h() {
        this.h.c(i);
    }

    private void i() {
        OsSharedRealm osSharedRealm = this.e.e;
        if (osSharedRealm == null || osSharedRealm.isClosed() || !this.c.v() || this.d != null) {
            return;
        }
        OsObject osObject = new OsObject(this.e.e, (UncheckedRow) this.c);
        this.d = osObject;
        osObject.setObserverPairs(this.h);
        this.h = null;
    }

    @Override // io.realm.internal.l.a
    public void a(io.realm.internal.q qVar) {
        this.c = qVar;
        h();
        if (qVar.v()) {
            i();
        }
    }

    public void b(Z z) {
        if (!AbstractC1490c0.Ym(z) || !AbstractC1490c0.Wm(z)) {
            throw new IllegalArgumentException("'value' is not a valid managed object.");
        }
        if (((io.realm.internal.o) z).wd().e() != e()) {
            throw new IllegalArgumentException("'value' belongs to a different Realm.");
        }
    }

    public boolean c() {
        return this.f;
    }

    public List<String> d() {
        return this.g;
    }

    public AbstractC1477a e() {
        return this.e;
    }

    public io.realm.internal.q f() {
        return this.c;
    }

    public boolean g() {
        return this.b;
    }

    public void j(boolean z) {
        this.f = z;
    }

    public void k() {
        this.b = false;
        this.g = null;
    }

    public void l(List<String> list) {
        this.g = list;
    }

    public void m(AbstractC1477a abstractC1477a) {
        this.e = abstractC1477a;
    }

    public void n(io.realm.internal.q qVar) {
        this.c = qVar;
    }
}
