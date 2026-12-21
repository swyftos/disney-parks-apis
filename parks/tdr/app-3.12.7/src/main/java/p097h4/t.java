package p097h4;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import p071f4.c;
import p071f4.i;
import p071f4.j;
import p175n4.e;
import p188o4.r;
import p188o4.v;
import p227r4.a;

/* JADX INFO: compiled from: TransportRuntime.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class t implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile u f33975e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f33976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f33977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f33978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f33979d;

    @p139k7.a
    t(a aVar, a aVar2, e eVar, r rVar, v vVar) {
        this.f33976a = aVar;
        this.f33977b = aVar2;
        this.f33978c = eVar;
        this.f33979d = rVar;
        vVar.c();
    }

    private i b(n nVar) {
        return i.a().i(this.f33976a.a()).k(this.f33977b.a()).j(nVar.g()).h(new h(nVar.b(), nVar.d())).g(nVar.c().a()).d();
    }

    public static t c() {
        u uVar = f33975e;
        if (uVar != null) {
            return uVar.c();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<c> d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(c.b("proto"));
    }

    public static void f(Context context) {
        if (f33975e == null) {
            synchronized (t.class) {
                try {
                    if (f33975e == null) {
                        f33975e = e.h().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p097h4.s
    public void a(n nVar, j jVar) {
        this.f33978c.a(nVar.f().f(nVar.c().c()), b(nVar), jVar);
    }

    public r e() {
        return this.f33979d;
    }

    public i g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
