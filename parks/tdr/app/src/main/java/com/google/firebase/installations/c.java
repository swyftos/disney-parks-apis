package com.google.firebase.installations;

import F5.t;
import X4.AbstractC0766j;
import X4.C0767k;
import X4.C0769m;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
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
import p003b6.i;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c implements p011e6.f {
    private static final Object m = new Object();
    private static final ThreadFactory n = new a();
    private final com.google.firebase.e a;
    private final p020h6.c b;
    private final p017g6.c c;
    private final h d;
    private final t<p017g6.b> e;
    private final p011e6.h f;
    private final Object g;
    private final ExecutorService h;
    private final Executor i;
    private String j;
    private Set<p014f6.a> k;
    private final List<g> l;

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    class a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        @SuppressLint({"ThreadPoolCreation"})
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.a.getAndIncrement())));
        }
    }

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[h6.f.b.values().length];
            b = iArr;
            try {
                iArr[h6.f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[h6.f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[h6.f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[h6.d.b.values().length];
            a = iArr2;
            try {
                iArr2[h6.d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[h6.d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    c(final com.google.firebase.e eVar, p008d6.b<i> bVar, ExecutorService executorService, Executor executor) {
        this(executorService, executor, eVar, new p020h6.c(eVar.j(), bVar), new p017g6.c(eVar), h.c(), new t(new p008d6.b() { // from class: e6.a
            @Override // p008d6.b
            public final Object get() {
                return c.g(eVar);
            }
        }), new p011e6.h());
    }

    private p017g6.d A(p017g6.d dVar) throws FirebaseInstallationsException {
        p020h6.d dVarD = this.b.d(o(), dVar.d(), w(), p(), (dVar.d() == null || dVar.d().length() != 11) ? null : r().i());
        int i = b.a[dVarD.e().ordinal()];
        if (i == 1) {
            return dVar.s(dVarD.c(), dVarD.d(), this.d.b(), dVarD.b().c(), dVarD.b().d());
        }
        if (i == 2) {
            return dVar.q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
    }

    private void B(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator<g> it = this.l.iterator();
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

    private void C(p017g6.d dVar) {
        synchronized (this.g) {
            try {
                Iterator<g> it = this.l.iterator();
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
        this.j = str;
    }

    private synchronized void E(p017g6.d dVar, p017g6.d dVar2) {
        if (this.k.size() != 0 && !TextUtils.equals(dVar.d(), dVar2.d())) {
            Iterator<p014f6.a> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().a(dVar2.d());
            }
        }
    }

    public static /* synthetic */ p017g6.b g(com.google.firebase.e eVar) {
        return new p017g6.b(eVar);
    }

    private AbstractC0766j<f> h() {
        C0767k c0767k = new C0767k();
        j(new d(this.d, c0767k));
        return c0767k.a();
    }

    private AbstractC0766j<String> i() {
        C0767k c0767k = new C0767k();
        j(new e(c0767k));
        return c0767k.a();
    }

    private void j(g gVar) {
        synchronized (this.g) {
            this.l.add(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Void k() throws FirebaseInstallationsException {
        D(null);
        p017g6.d dVarU = u();
        if (dVarU.k()) {
            this.b.e(o(), dVarU.d(), w(), dVarU.f());
        }
        x(dVarU.r());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(boolean z) {
        p017g6.d dVarA;
        p017g6.d dVarU = u();
        try {
            if (dVarU.i() || dVarU.l()) {
                dVarA = A(dVarU);
            } else {
                if (!z && !this.d.f(dVarU)) {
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
        } catch (FirebaseInstallationsException e) {
            B(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(final boolean z) {
        p017g6.d dVarV = v();
        if (z) {
            dVarV = dVarV.p();
        }
        C(dVarV);
        this.i.execute(new Runnable() { // from class: e6.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.l(z);
            }
        });
    }

    private p017g6.d n(p017g6.d dVar) throws FirebaseInstallationsException {
        p020h6.f fVarF = this.b.f(o(), dVar.d(), w(), dVar.f());
        int i = b.b[fVarF.b().ordinal()];
        if (i == 1) {
            return dVar.o(fVarF.c(), fVarF.d(), this.d.b());
        }
        if (i == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
        }
        D(null);
        return dVar.r();
    }

    private synchronized String q() {
        return this.j;
    }

    private p017g6.b r() {
        return this.e.get();
    }

    public static c s() {
        return t(com.google.firebase.e.k());
    }

    public static c t(com.google.firebase.e eVar) {
        C0819m.b(eVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) eVar.i(p011e6.f.class);
    }

    private p017g6.d u() {
        p017g6.d dVarD;
        synchronized (m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
                try {
                    dVarD = this.c.d();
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

    private p017g6.d v() {
        p017g6.d dVarD;
        synchronized (m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
                try {
                    dVarD = this.c.d();
                    if (dVarD.j()) {
                        dVarD = this.c.b(dVarD.t(z(dVarD)));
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

    private void x(p017g6.d dVar) {
        synchronized (m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
                try {
                    this.c.b(dVar);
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
        C0819m.g(p(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C0819m.g(w(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C0819m.g(o(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C0819m.b(h.h(p()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C0819m.b(h.g(o()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String z(p017g6.d dVar) {
        if ((!this.a.l().equals("CHIME_ANDROID_SDK") && !this.a.t()) || !dVar.m()) {
            return this.f.a();
        }
        String strF = r().f();
        return TextUtils.isEmpty(strF) ? this.f.a() : strF;
    }

    @Override // p011e6.f
    public AbstractC0766j<f> a(final boolean z) {
        y();
        AbstractC0766j<f> abstractC0766jH = h();
        this.h.execute(new Runnable() { // from class: e6.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m(z);
            }
        });
        return abstractC0766jH;
    }

    @Override // p011e6.f
    public AbstractC0766j<Void> b() {
        return C0769m.c(this.h, new Callable() { // from class: e6.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.k();
            }
        });
    }

    @Override // p011e6.f
    public AbstractC0766j<String> getId() {
        y();
        String strQ = q();
        if (strQ != null) {
            return C0769m.f(strQ);
        }
        AbstractC0766j<String> abstractC0766jI = i();
        this.h.execute(new Runnable() { // from class: e6.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m(false);
            }
        });
        return abstractC0766jI;
    }

    String o() {
        return this.a.m().b();
    }

    String p() {
        return this.a.m().c();
    }

    String w() {
        return this.a.m().e();
    }

    @SuppressLint({"ThreadPoolCreation"})
    c(ExecutorService executorService, Executor executor, com.google.firebase.e eVar, p020h6.c cVar, p017g6.c cVar2, h hVar, t<p017g6.b> tVar, p011e6.h hVar2) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = eVar;
        this.b = cVar;
        this.c = cVar2;
        this.d = hVar;
        this.e = tVar;
        this.f = hVar2;
        this.h = executorService;
        this.i = executor;
    }
}
