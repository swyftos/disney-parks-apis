package com.google.firebase.crashlytics;

import I5.d;
import I5.f;
import L5.C0217a;
import L5.C0223g;
import L5.l;
import L5.r;
import L5.t;
import L5.v;
import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0759c;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.firebase.e;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: FirebaseCrashlytics.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    final l a;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FirebaseCrashlytics.java */
    class C0071a implements InterfaceC0759c<Void, Object> {
        C0071a() {
        }

        @Override // X4.InterfaceC0759c
        public Object a(AbstractC0766j<Void> abstractC0766j) throws Exception {
            if (abstractC0766j.r()) {
                return null;
            }
            f.f().e("Error fetching settings.", abstractC0766j.m());
            return null;
        }
    }

    /* JADX INFO: compiled from: FirebaseCrashlytics.java */
    class b implements Callable<Void> {
        final /* synthetic */ boolean a;
        final /* synthetic */ l b;
        final /* synthetic */ S5.f c;

        b(boolean z, l lVar, S5.f fVar) {
            this.a = z;
            this.b = lVar;
            this.c = fVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (!this.a) {
                return null;
            }
            this.b.g(this.c);
            return null;
        }
    }

    private a(l lVar) {
        this.a = lVar;
    }

    public static a a() {
        a aVar = (a) e.k().i(a.class);
        if (aVar != null) {
            return aVar;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    static a b(e eVar, p011e6.f fVar, p008d6.a<I5.a> aVar, p008d6.a<C5.a> aVar2) {
        Context contextJ = eVar.j();
        String packageName = contextJ.getPackageName();
        f.f().g("Initializing Firebase Crashlytics " + l.i() + " for " + packageName);
        Q5.f fVar2 = new Q5.f(contextJ);
        r rVar = new r(eVar);
        v vVar = new v(contextJ, packageName, fVar, rVar);
        d dVar = new d(aVar);
        H5.d dVar2 = new H5.d(aVar2);
        l lVar = new l(eVar, vVar, dVar, rVar, dVar2.e(), dVar2.d(), fVar2, t.c("Crashlytics Exception Handler"));
        String strC = eVar.m().c();
        String strN = C0223g.n(contextJ);
        f.f().b("Mapping file ID is: " + strN);
        try {
            C0217a c0217aA = C0217a.a(contextJ, vVar, strC, strN, new I5.e(contextJ));
            f.f().i("Installer package name is: " + c0217aA.c);
            ExecutorService executorServiceC = t.c("com.google.firebase.crashlytics.startup");
            S5.f fVarL = S5.f.l(contextJ, strC, vVar, new P5.b(), c0217aA.e, c0217aA.f, fVar2, rVar);
            fVarL.p(executorServiceC).k(executorServiceC, new C0071a());
            C0769m.c(executorServiceC, new b(lVar.o(c0217aA, fVarL), lVar, fVarL));
            return new a(lVar);
        } catch (PackageManager.NameNotFoundException e) {
            f.f().e("Error retrieving app package info.", e);
            return null;
        }
    }

    public void c(String str) {
        this.a.k(str);
    }

    public void d(Throwable th) {
        if (th == null) {
            f.f().k("A null value was passed to recordException. Ignoring.");
        } else {
            this.a.l(th);
        }
    }

    public void e(String str) {
        this.a.p(str);
    }
}
