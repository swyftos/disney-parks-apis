package I5;

import W4.AbstractC2002j;
import W4.C2005m;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.e f2902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f2903c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private m f2906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private m f2907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j f2909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final v f2910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final N5.f f2911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final H5.b f2912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final G5.a f2913m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ExecutorService f2914n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C0880h f2915o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final F5.a f2916p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f2905e = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A f2904d = new A();

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class a implements Callable<AbstractC2002j<Void>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ P5.i f2917a;

        a(P5.i iVar) {
            this.f2917a = iVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC2002j<Void> call() throws Exception {
            return l.this.f(this.f2917a);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ P5.i f2919a;

        b(P5.i iVar) {
            this.f2919a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.f(this.f2919a);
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
                boolean zD = l.this.f2906f.d();
                if (!zD) {
                    F5.f.f().k("Initialization marker file was not properly removed.");
                }
                return Boolean.valueOf(zD);
            } catch (Exception e10) {
                F5.f.f().e("Problem encountered deleting Crashlytics initialization marker.", e10);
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
            return Boolean.valueOf(l.this.f2909i.s());
        }
    }

    public l(com.google.firebase.e eVar, v vVar, F5.a aVar, r rVar, H5.b bVar, G5.a aVar2, N5.f fVar, ExecutorService executorService) {
        this.f2902b = eVar;
        this.f2903c = rVar;
        this.f2901a = eVar.j();
        this.f2910j = vVar;
        this.f2916p = aVar;
        this.f2912l = bVar;
        this.f2913m = aVar2;
        this.f2914n = executorService;
        this.f2911k = fVar;
        this.f2915o = new C0880h(executorService);
    }

    private void d() {
        try {
            this.f2908h = Boolean.TRUE.equals((Boolean) I.d(this.f2915o.h(new d())));
        } catch (Exception unused) {
            this.f2908h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC2002j<Void> f(P5.i iVar) {
        n();
        try {
            this.f2912l.a(new H5.a() { // from class: I5.k
                @Override // H5.a
                public final void a(String str) {
                    this.f2900a.k(str);
                }
            });
            if (!iVar.b().f9786b.f9793a) {
                F5.f.f().b("Collection of crash reports disabled in Crashlytics settings.");
                return C2005m.e(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.f2909i.z(iVar)) {
                F5.f.f().k("Previous sessions could not be finalized.");
            }
            return this.f2909i.N(iVar.a());
        } catch (Exception e10) {
            F5.f.f().e("Crashlytics encountered a problem during asynchronous initialization.", e10);
            return C2005m.e(e10);
        } finally {
            m();
        }
    }

    private void h(P5.i iVar) {
        Future<?> futureSubmit = this.f2914n.submit(new b(iVar));
        F5.f.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            F5.f.f().e("Crashlytics was interrupted during initialization.", e10);
        } catch (ExecutionException e11) {
            F5.f.f().e("Crashlytics encountered a problem during initialization.", e11);
        } catch (TimeoutException e12) {
            F5.f.f().e("Crashlytics timed out during initialization.", e12);
        }
    }

    public static String i() {
        return "18.2.12";
    }

    static boolean j(String str, boolean z10) {
        if (!z10) {
            F5.f.f().i("Configured not to require a build ID.");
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
        return this.f2906f.c();
    }

    public AbstractC2002j<Void> g(P5.i iVar) {
        return I.e(this.f2914n, new a(iVar));
    }

    public void k(String str) {
        this.f2909i.R(System.currentTimeMillis() - this.f2905e, str);
    }

    public void l(Throwable th) {
        this.f2909i.Q(Thread.currentThread(), th);
    }

    void m() {
        this.f2915o.h(new c());
    }

    void n() {
        this.f2915o.b();
        this.f2906f.a();
        F5.f.f().i("Initialization marker file was created.");
    }

    public boolean o(C0873a c0873a, P5.i iVar) {
        if (!j(c0873a.f2813b, C0879g.k(this.f2901a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        }
        String string = new C0878f(this.f2910j).toString();
        try {
            this.f2907g = new m("crash_marker", this.f2911k);
            this.f2906f = new m("initialization_marker", this.f2911k);
            J5.h hVar = new J5.h(string, this.f2911k, this.f2915o);
            J5.c cVar = new J5.c(this.f2911k);
            this.f2909i = new j(this.f2901a, this.f2915o, this.f2910j, this.f2903c, this.f2911k, this.f2907g, c0873a, hVar, cVar, D.g(this.f2901a, this.f2910j, this.f2911k, c0873a, cVar, hVar, new Q5.a(1024, new Q5.c(10)), iVar, this.f2904d), this.f2916p, this.f2913m);
            boolean zE = e();
            d();
            this.f2909i.x(string, Thread.getDefaultUncaughtExceptionHandler(), iVar);
            if (!zE || !C0879g.c(this.f2901a)) {
                F5.f.f().b("Successfully configured exception handler.");
                return true;
            }
            F5.f.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            h(iVar);
            return false;
        } catch (Exception e10) {
            F5.f.f().e("Crashlytics was not started due to an exception during initialization", e10);
            this.f2909i = null;
            return false;
        }
    }

    public void p(String str) {
        this.f2909i.M(str);
    }
}
