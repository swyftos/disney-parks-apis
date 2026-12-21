package com.google.firebase.crashlytics;

import F5.d;
import F5.f;
import I5.C0873a;
import I5.C0879g;
import I5.l;
import I5.r;
import I5.t;
import I5.v;
import W4.AbstractC2002j;
import W4.C2005m;
import W4.InterfaceC1995c;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.firebase.e;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: FirebaseCrashlytics.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final l f31817a;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FirebaseCrashlytics.java */
    class C0305a implements InterfaceC1995c<Void, Object> {
        C0305a() {
        }

        @Override // W4.InterfaceC1995c
        public Object a(AbstractC2002j<Void> abstractC2002j) throws Exception {
            if (abstractC2002j.r()) {
                return null;
            }
            f.f().e("Error fetching settings.", abstractC2002j.m());
            return null;
        }
    }

    /* JADX INFO: compiled from: FirebaseCrashlytics.java */
    class b implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f31818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f31819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ P5.f f31820c;

        b(boolean z10, l lVar, P5.f fVar) {
            this.f31818a = z10;
            this.f31819b = lVar;
            this.f31820c = fVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (!this.f31818a) {
                return null;
            }
            this.f31819b.g(this.f31820c);
            return null;
        }
    }

    private a(l lVar) {
        this.f31817a = lVar;
    }

    public static a a() {
        a aVar = (a) e.k().i(a.class);
        if (aVar != null) {
            return aVar;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    static a b(e eVar, p021b6.f fVar, p007a6.a<F5.a> aVar, p007a6.a<p332z5.a> aVar2) {
        Context contextJ = eVar.j();
        String packageName = contextJ.getPackageName();
        f.f().g("Initializing Firebase Crashlytics " + l.i() + " for " + packageName);
        N5.f fVar2 = new N5.f(contextJ);
        r rVar = new r(eVar);
        v vVar = new v(contextJ, packageName, fVar, rVar);
        d dVar = new d(aVar);
        E5.d dVar2 = new E5.d(aVar2);
        l lVar = new l(eVar, vVar, dVar, rVar, dVar2.e(), dVar2.d(), fVar2, t.c("Crashlytics Exception Handler"));
        String strC = eVar.m().c();
        String strN = C0879g.n(contextJ);
        f.f().b("Mapping file ID is: " + strN);
        try {
            C0873a c0873aA = C0873a.a(contextJ, vVar, strC, strN, new F5.e(contextJ));
            f.f().i("Installer package name is: " + c0873aA.f2814c);
            ExecutorService executorServiceC = t.c("com.google.firebase.crashlytics.startup");
            P5.f fVarL = P5.f.l(contextJ, strC, vVar, new M5.b(), c0873aA.f2816e, c0873aA.f2817f, fVar2, rVar);
            fVarL.p(executorServiceC).k(executorServiceC, new C0305a());
            C2005m.c(executorServiceC, new b(lVar.o(c0873aA, fVarL), lVar, fVarL));
            return new a(lVar);
        } catch (PackageManager.NameNotFoundException e10) {
            f.f().e("Error retrieving app package info.", e10);
            return null;
        }
    }

    public void c(String str) {
        this.f31817a.k(str);
    }

    public void d(Throwable th) {
        if (th == null) {
            f.f().k("A null value was passed to recordException. Ignoring.");
        } else {
            this.f31817a.l(th);
        }
    }

    public void e(String str) {
        this.f31817a.p(str);
    }
}
