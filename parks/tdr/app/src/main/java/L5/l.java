package L5;

import X4.AbstractC0766j;
import X4.C0769m;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CrashlyticsCore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class l {
    private final Context a;
    private final com.google.firebase.e b;
    private final r c;
    private m f;
    private m g;
    private boolean h;
    private j i;
    private final v j;
    private final Q5.f k;
    public final K5.b l;
    private final J5.a m;
    private final ExecutorService n;
    private final C0224h o;
    private final I5.a p;
    private final long e = System.currentTimeMillis();
    private final A d = new A();

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class a implements Callable<AbstractC0766j<Void>> {
        final /* synthetic */ S5.i a;

        a(S5.i iVar) {
            this.a = iVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC0766j<Void> call() throws Exception {
            return l.this.f(this.a);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class b implements Runnable {
        final /* synthetic */ S5.i a;

        b(S5.i iVar) {
            this.a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.f(this.a);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class c implements Callable<Boolean> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            try {
                boolean zD = l.this.f.d();
                if (!zD) {
                    I5.f.f().k("Initialization marker file was not properly removed.");
                }
                return Boolean.valueOf(zD);
            } catch (Exception e) {
                I5.f.f().e("Problem encountered deleting Crashlytics initialization marker.", e);
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class d implements Callable<Boolean> {
        d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            return Boolean.valueOf(l.this.i.s());
        }
    }

    public l(com.google.firebase.e eVar, v vVar, I5.a aVar, r rVar, K5.b bVar, J5.a aVar2, Q5.f fVar, ExecutorService executorService) {
        this.b = eVar;
        this.c = rVar;
        this.a = eVar.j();
        this.j = vVar;
        this.p = aVar;
        this.l = bVar;
        this.m = aVar2;
        this.n = executorService;
        this.k = fVar;
        this.o = new C0224h(executorService);
    }

    private void d() {
        try {
            this.h = Boolean.TRUE.equals((Boolean) I.d(this.o.h(new d())));
        } catch (Exception unused) {
            this.h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC0766j<Void> f(S5.i iVar) {
        n();
        try {
            this.l.a(new K5.a() { // from class: L5.k
                @Override // K5.a
                public final void a(String str) {
                    this.a.k(str);
                }
            });
            if (!iVar.b().b.a) {
                I5.f.f().b("Collection of crash reports disabled in Crashlytics settings.");
                return C0769m.e(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.i.z(iVar)) {
                I5.f.f().k("Previous sessions could not be finalized.");
            }
            return this.i.N(iVar.a());
        } catch (Exception e) {
            I5.f.f().e("Crashlytics encountered a problem during asynchronous initialization.", e);
            return C0769m.e(e);
        } finally {
            m();
        }
    }

    private void h(S5.i iVar) {
        Future<?> futureSubmit = this.n.submit(new b(iVar));
        I5.f.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            I5.f.f().e("Crashlytics was interrupted during initialization.", e);
        } catch (ExecutionException e2) {
            I5.f.f().e("Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            I5.f.f().e("Crashlytics timed out during initialization.", e3);
        }
    }

    public static String i() {
        return "18.2.12";
    }

    static boolean j(String str, boolean z) {
        if (!z) {
            I5.f.f().i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    boolean e() {
        return this.f.c();
    }

    public AbstractC0766j<Void> g(S5.i iVar) {
        return I.e(this.n, new a(iVar));
    }

    public void k(String str) {
        this.i.R(System.currentTimeMillis() - this.e, str);
    }

    public void l(Throwable th) {
        this.i.Q(Thread.currentThread(), th);
    }

    void m() {
        this.o.h(new c());
    }

    void n() {
        this.o.b();
        this.f.a();
        I5.f.f().i("Initialization marker file was created.");
    }

    public boolean o(C0217a c0217a, S5.i iVar) {
        if (!j(c0217a.b, C0223g.k(this.a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        }
        String string = new C0222f(this.j).toString();
        try {
            this.g = new m("crash_marker", this.k);
            this.f = new m("initialization_marker", this.k);
            M5.h hVar = new M5.h(string, this.k, this.o);
            M5.c cVar = new M5.c(this.k);
            this.i = new j(this.a, this.o, this.j, this.c, this.k, this.g, c0217a, hVar, cVar, D.g(this.a, this.j, this.k, c0217a, cVar, hVar, new T5.a(1024, new T5.c(10)), iVar, this.d), this.p, this.m);
            boolean zE = e();
            d();
            this.i.x(string, Thread.getDefaultUncaughtExceptionHandler(), iVar);
            if (!zE || !C0223g.c(this.a)) {
                I5.f.f().b("Successfully configured exception handler.");
                return true;
            }
            I5.f.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            h(iVar);
            return false;
        } catch (Exception e) {
            I5.f.f().e("Crashlytics was not started due to an exception during initialization", e);
            this.i = null;
            return false;
        }
    }

    public void p(String str) {
        this.i.M(str);
    }
}
