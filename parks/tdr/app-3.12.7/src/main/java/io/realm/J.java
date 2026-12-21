package io.realm;

import io.realm.Z;
import io.realm.internal.OsObject;
import io.realm.internal.OsSharedRealm;
import io.realm.internal.UncheckedRow;
import java.util.List;

/* JADX INFO: compiled from: ProxyState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class J<E extends Z> implements io.realm.internal.l.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static b f34543i = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private E f34544a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.realm.internal.q f34546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private OsObject f34547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AbstractC3452a f34548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<String> f34550g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34545b = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private io.realm.internal.j<OsObject.b> f34551h = new io.realm.internal.j<>();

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

    public J(E e10) {
        this.f34544a = e10;
    }

    private void h() {
        this.f34551h.c(f34543i);
    }

    private void i() {
        OsSharedRealm osSharedRealm = this.f34548e.f34661e;
        if (osSharedRealm == null || osSharedRealm.isClosed() || !this.f34546c.v() || this.f34547d != null) {
            return;
        }
        OsObject osObject = new OsObject(this.f34548e.f34661e, (UncheckedRow) this.f34546c);
        this.f34547d = osObject;
        osObject.setObserverPairs(this.f34551h);
        this.f34551h = null;
    }

    @Override // io.realm.internal.l.a
    public void a(io.realm.internal.q qVar) {
        this.f34546c = qVar;
        h();
        if (qVar.v()) {
            i();
        }
    }

    public void b(Z z10) {
        if (!AbstractC3465c0.En(z10) || !AbstractC3465c0.Cn(z10)) {
            throw new IllegalArgumentException("'value' is not a valid managed object.");
        }
        if (((io.realm.internal.o) z10).Kd().e() != e()) {
            throw new IllegalArgumentException("'value' belongs to a different Realm.");
        }
    }

    public boolean c() {
        return this.f34549f;
    }

    public List<String> d() {
        return this.f34550g;
    }

    public AbstractC3452a e() {
        return this.f34548e;
    }

    public io.realm.internal.q f() {
        return this.f34546c;
    }

    public boolean g() {
        return this.f34545b;
    }

    public void j(boolean z10) {
        this.f34549f = z10;
    }

    public void k() {
        this.f34545b = false;
        this.f34550g = null;
    }

    public void l(List<String> list) {
        this.f34550g = list;
    }

    public void m(AbstractC3452a abstractC3452a) {
        this.f34548e = abstractC3452a;
    }

    public void n(io.realm.internal.q qVar) {
        this.f34546c = qVar;
    }
}
