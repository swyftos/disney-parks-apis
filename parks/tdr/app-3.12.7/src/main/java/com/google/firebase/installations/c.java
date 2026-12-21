package com.google.firebase.installations;

import C5.t;
import W4.AbstractC2002j;
import W4.C2003k;
import W4.C2005m;
import Y5.i;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import com.google.firebase.installations.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c implements p021b6.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f31906m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadFactory f31907n = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.e f31908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p060e6.c f31909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p047d6.c f31910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f31911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t<p047d6.b> f31912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p021b6.h f31913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f31914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f31915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f31916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f31917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set<p034c6.a> f31918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<g> f31919l;

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f31920a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        @SuppressLint({"ThreadPoolCreation"})
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f31920a.getAndIncrement())));
        }
    }

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f31922b;

        static {
            int[] iArr = new int[e6.f.b.values().length];
            f31922b = iArr;
            try {
                iArr[e6.f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31922b[e6.f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31922b[e6.f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[e6.d.b.values().length];
            f31921a = iArr2;
            try {
                iArr2[e6.d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31921a[e6.d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    c(final com.google.firebase.e eVar, p007a6.b<i> bVar, ExecutorService executorService, Executor executor) {
        this(executorService, executor, eVar, new p060e6.c(eVar.j(), bVar), new p047d6.c(eVar), h.c(), new t(new p007a6.b() { // from class: b6.a
            @Override // p007a6.b
            public final Object get() {
                return c.g(eVar);
            }
        }), new p021b6.h());
    }

    private p047d6.d A(p047d6.d dVar) throws FirebaseInstallationsException {
        p060e6.d dVarD = this.f31909b.d(o(), dVar.d(), w(), p(), (dVar.d() == null || dVar.d().length() != 11) ? null : r().i());
        int i10 = b.f31921a[dVarD.e().ordinal()];
        if (i10 == 1) {
            return dVar.s(dVarD.c(), dVarD.d(), this.f31911d.b(), dVarD.b().c(), dVarD.b().d());
        }
        if (i10 == 2) {
            return dVar.q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
    }

    private void B(Exception exc) {
        synchronized (this.f31914g) {
            try {
                Iterator<g> it = this.f31919l.iterator();
                while (it.hasNext()) {
                    if (it.next().a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void C(p047d6.d dVar) {
        synchronized (this.f31914g) {
            try {
                Iterator<g> it = this.f31919l.iterator();
                while (it.hasNext()) {
                    if (it.next().b(dVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void D(String str) {
        this.f31917j = str;
    }

    private synchronized void E(p047d6.d dVar, p047d6.d dVar2) {
        if (this.f31918k.size() != 0 && !TextUtils.equals(dVar.d(), dVar2.d())) {
            Iterator<p034c6.a> it = this.f31918k.iterator();
            while (it.hasNext()) {
                it.next().a(dVar2.d());
            }
        }
    }

    public static /* synthetic */ p047d6.b g(com.google.firebase.e eVar) {
        return new p047d6.b(eVar);
    }

    private AbstractC2002j<f> h() {
        C2003k c2003k = new C2003k();
        j(new d(this.f31911d, c2003k));
        return c2003k.a();
    }

    private AbstractC2002j<String> i() {
        C2003k c2003k = new C2003k();
        j(new e(c2003k));
        return c2003k.a();
    }

    private void j(g gVar) {
        synchronized (this.f31914g) {
            this.f31919l.add(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Void k() throws FirebaseInstallationsException {
        D(null);
        p047d6.d dVarU = u();
        if (dVarU.k()) {
            this.f31909b.e(o(), dVarU.d(), w(), dVarU.f());
        }
        x(dVarU.r());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(boolean z10) {
        p047d6.d dVarA;
        p047d6.d dVarU = u();
        try {
            if (dVarU.i() || dVarU.l()) {
                dVarA = A(dVarU);
            } else {
                if (!z10 && !this.f31911d.f(dVarU)) {
                    return;
                }
                dVarA = n(dVarU);
            }
            x(dVarA);
            E(dVarU, dVarA);
            if (dVarA.k()) {
                D(dVarA.d());
            }
            if (dVarA.i()) {
                B(new FirebaseInstallationsException(FirebaseInstallationsException.a.BAD_CONFIG));
            } else if (dVarA.j()) {
                B(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                C(dVarA);
            }
        } catch (FirebaseInstallationsException e10) {
            B(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(final boolean z10) {
        p047d6.d dVarV = v();
        if (z10) {
            dVarV = dVarV.p();
        }
        C(dVarV);
        this.f31916i.execute(new Runnable() { // from class: b6.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f22752a.l(z10);
            }
        });
    }

    private p047d6.d n(p047d6.d dVar) throws FirebaseInstallationsException {
        p060e6.f fVarF = this.f31909b.f(o(), dVar.d(), w(), dVar.f());
        int i10 = b.f31922b[fVarF.b().ordinal()];
        if (i10 == 1) {
            return dVar.o(fVarF.c(), fVarF.d(), this.f31911d.b());
        }
        if (i10 == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i10 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
        }
        D(null);
        return dVar.r();
    }

    private synchronized String q() {
        return this.f31917j;
    }

    private p047d6.b r() {
        return this.f31912e.get();
    }

    public static c s() {
        return t(com.google.firebase.e.k());
    }

    public static c t(com.google.firebase.e eVar) {
        C2608m.b(eVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) eVar.i(p021b6.f.class);
    }

    private p047d6.d u() {
        p047d6.d dVarD;
        synchronized (f31906m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f31908a.j(), "generatefid.lock");
                try {
                    dVarD = this.f31910c.d();
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarD;
    }

    private p047d6.d v() {
        p047d6.d dVarD;
        synchronized (f31906m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f31908a.j(), "generatefid.lock");
                try {
                    dVarD = this.f31910c.d();
                    if (dVarD.j()) {
                        dVarD = this.f31910c.b(dVarD.t(z(dVarD)));
                    }
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarD;
    }

    private void x(p047d6.d dVar) {
        synchronized (f31906m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f31908a.j(), "generatefid.lock");
                try {
                    this.f31910c.b(dVar);
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void y() {
        C2608m.g(p(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C2608m.g(w(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C2608m.g(o(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C2608m.b(h.h(p()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C2608m.b(h.g(o()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String z(p047d6.d dVar) {
        if ((!this.f31908a.l().equals("CHIME_ANDROID_SDK") && !this.f31908a.t()) || !dVar.m()) {
            return this.f31913f.a();
        }
        String strF = r().f();
        return TextUtils.isEmpty(strF) ? this.f31913f.a() : strF;
    }

    @Override // p021b6.f
    public AbstractC2002j<f> a(final boolean z10) {
        y();
        AbstractC2002j<f> abstractC2002jH = h();
        this.f31915h.execute(new Runnable() { // from class: b6.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f22750a.m(z10);
            }
        });
        return abstractC2002jH;
    }

    @Override // p021b6.f
    public AbstractC2002j<Void> b() {
        return C2005m.c(this.f31915h, new Callable() { // from class: b6.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f22749a.k();
            }
        });
    }

    @Override // p021b6.f
    public AbstractC2002j<String> getId() {
        y();
        String strQ = q();
        if (strQ != null) {
            return C2005m.f(strQ);
        }
        AbstractC2002j<String> abstractC2002jI = i();
        this.f31915h.execute(new Runnable() { // from class: b6.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f22748a.m(false);
            }
        });
        return abstractC2002jI;
    }

    String o() {
        return this.f31908a.m().b();
    }

    String p() {
        return this.f31908a.m().c();
    }

    String w() {
        return this.f31908a.m().e();
    }

    @SuppressLint({"ThreadPoolCreation"})
    c(ExecutorService executorService, Executor executor, com.google.firebase.e eVar, p060e6.c cVar, p047d6.c cVar2, h hVar, t<p047d6.b> tVar, p021b6.h hVar2) {
        this.f31914g = new Object();
        this.f31918k = new HashSet();
        this.f31919l = new ArrayList();
        this.f31908a = eVar;
        this.f31909b = cVar;
        this.f31910c = cVar2;
        this.f31911d = hVar;
        this.f31912e = tVar;
        this.f31913f = hVar2;
        this.f31915h = executorService;
        this.f31916i = executor;
    }
}
