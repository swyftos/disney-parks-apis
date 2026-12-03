package i4;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: TransportRuntime.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class t implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile u f17812e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s4.a f17813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s4.a f17814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o4.e f17815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p4.r f17816d;

    @o7.a
    t(s4.a aVar, s4.a aVar2, o4.e eVar, p4.r rVar, p4.v vVar) {
        this.f17813a = aVar;
        this.f17814b = aVar2;
        this.f17815c = eVar;
        this.f17816d = rVar;
        vVar.c();
    }

    private i b(n nVar) {
        return i.a().i(this.f17813a.a()).k(this.f17814b.a()).j(nVar.g()).h(new h(nVar.b(), nVar.d())).g(nVar.c().a()).d();
    }

    public static t c() {
        u uVar = f17812e;
        if (uVar != null) {
            return uVar.c();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<g4.c> d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(g4.c.b("proto"));
    }

    public static void f(Context context) {
        if (f17812e == null) {
            synchronized (t.class) {
                try {
                    if (f17812e == null) {
                        f17812e = e.h().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // i4.s
    public void a(n nVar, g4.j jVar) {
        this.f17815c.a(nVar.f().f(nVar.c().c()), b(nVar), jVar);
    }

    public p4.r e() {
        return this.f17816d;
    }

    public g4.i g(f fVar) {
        return new p(d(fVar), o.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
