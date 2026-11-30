package com.google.firebase.installations;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import hc0.w;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class c implements tc0.e {
    private static final Object m = new Object();
    private static final ThreadFactory n = new a();
    private final ec0.e a;
    private final wc0.c b;
    private final vc0.c c;
    private final i d;
    private final w<vc0.b> e;
    private final tc0.g f;
    private final Object g;
    private final ExecutorService h;
    private final Executor i;
    private String j;
    private Set<uc0.a> k;
    private final List<h> l;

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

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[wc0.f.b.values().length];
            b = iArr;
            try {
                iArr[wc0.f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[wc0.f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[wc0.f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[wc0.d.b.values().length];
            a = iArr2;
            try {
                iArr2[wc0.d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[wc0.d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    c(final ec0.e eVar, sc0.b<qc0.i> bVar, ExecutorService executorService, Executor executor) {
        this(executorService, executor, eVar, new wc0.c(eVar.j(), bVar), new vc0.c(eVar), i.c(), new w(new sc0.b() { // from class: tc0.a
            @Override // sc0.b
            public final Object get() {
                return com.google.firebase.installations.c.e(eVar);
            }
        }), new tc0.g());
    }

    private synchronized void A(vc0.d dVar, vc0.d dVar2) {
        if (this.k.size() != 0 && !TextUtils.equals(dVar.d(), dVar2.d())) {
            Iterator<uc0.a> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().a(dVar2.d());
            }
        }
    }

    public static /* synthetic */ vc0.b e(ec0.e eVar) {
        return new vc0.b(eVar);
    }

    private Task<g> f() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        h(new e(this.d, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    private Task<String> g() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        h(new f(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    private void h(h hVar) {
        synchronized (this.g) {
            this.l.add(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(boolean z) {
        vc0.d dVarW;
        vc0.d dVarQ = q();
        try {
            if (dVarQ.i() || dVarQ.l()) {
                dVarW = w(dVarQ);
            } else {
                if (!z && !this.d.f(dVarQ)) {
                    return;
                }
                dVarW = k(dVarQ);
            }
            t(dVarW);
            A(dVarQ, dVarW);
            if (dVarW.k()) {
                z(dVarW.d());
            }
            if (dVarW.i()) {
                x(new d(d.a.BAD_CONFIG));
            } else if (dVarW.j()) {
                x(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                y(dVarW);
            }
        } catch (d e) {
            x(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(final boolean z) {
        vc0.d dVarR = r();
        if (z) {
            dVarR = dVarR.p();
        }
        y(dVarR);
        this.i.execute(new Runnable() { // from class: tc0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i(z);
            }
        });
    }

    private vc0.d k(vc0.d dVar) throws d {
        wc0.f fVarE = this.b.e(l(), dVar.d(), s(), dVar.f());
        int i = b.b[fVarE.b().ordinal()];
        if (i == 1) {
            return dVar.o(fVarE.c(), fVarE.d(), this.d.b());
        }
        if (i == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i != 3) {
            throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
        }
        z(null);
        return dVar.r();
    }

    private synchronized String n() {
        return this.j;
    }

    private vc0.b o() {
        return this.e.get();
    }

    public static c p(ec0.e eVar) {
        Preconditions.checkArgument(eVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) eVar.i(tc0.e.class);
    }

    private vc0.d q() {
        vc0.d dVarD;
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

    private vc0.d r() {
        vc0.d dVarD;
        synchronized (m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
                try {
                    dVarD = this.c.d();
                    if (dVarD.j()) {
                        dVarD = this.c.b(dVarD.t(v(dVarD)));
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

    private void t(vc0.d dVar) {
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

    private void u() {
        Preconditions.checkNotEmpty(m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(s(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(i.h(m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(i.g(l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String v(vc0.d dVar) {
        if ((!this.a.l().equals("CHIME_ANDROID_SDK") && !this.a.t()) || !dVar.m()) {
            return this.f.a();
        }
        String strF = o().f();
        return TextUtils.isEmpty(strF) ? this.f.a() : strF;
    }

    private vc0.d w(vc0.d dVar) throws d {
        wc0.d dVarD = this.b.d(l(), dVar.d(), s(), m(), (dVar.d() == null || dVar.d().length() != 11) ? null : o().i());
        int i = b.a[dVarD.e().ordinal()];
        if (i == 1) {
            return dVar.s(dVarD.c(), dVarD.d(), this.d.b(), dVarD.b().c(), dVarD.b().d());
        }
        if (i == 2) {
            return dVar.q("BAD CONFIG");
        }
        throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
    }

    private void x(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator<h> it = this.l.iterator();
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

    private void y(vc0.d dVar) {
        synchronized (this.g) {
            try {
                Iterator<h> it = this.l.iterator();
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

    private synchronized void z(String str) {
        this.j = str;
    }

    @Override // tc0.e
    public Task<g> a(final boolean z) {
        u();
        Task<g> taskF = f();
        this.h.execute(new Runnable() { // from class: tc0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.j(z);
            }
        });
        return taskF;
    }

    @Override // tc0.e
    public Task<String> getId() {
        u();
        String strN = n();
        if (strN != null) {
            return Tasks.forResult(strN);
        }
        Task<String> taskG = g();
        this.h.execute(new Runnable() { // from class: tc0.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.j(false);
            }
        });
        return taskG;
    }

    String l() {
        return this.a.m().b();
    }

    String m() {
        return this.a.m().c();
    }

    String s() {
        return this.a.m().e();
    }

    @SuppressLint({"ThreadPoolCreation"})
    c(ExecutorService executorService, Executor executor, ec0.e eVar, wc0.c cVar, vc0.c cVar2, i iVar, w<vc0.b> wVar, tc0.g gVar) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = eVar;
        this.b = cVar;
        this.c = cVar2;
        this.d = iVar;
        this.e = wVar;
        this.f = gVar;
        this.h = executorService;
        this.i = executor;
    }
}
