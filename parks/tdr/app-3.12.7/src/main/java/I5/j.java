package I5;

import W4.AbstractC2002j;
import W4.C2003k;
import W4.C2005m;
import W4.InterfaceC2001i;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class j {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final FilenameFilter f2853s = new FilenameFilter() { // from class: I5.i
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f2855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f2856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final J5.h f2857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0880h f2858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f2859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final N5.f f2860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C0873a f2861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final J5.c f2862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final F5.a f2863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final G5.a f2864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final D f2865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private p f2866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private P5.i f2867n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final C2003k<Boolean> f2868o = new C2003k<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final C2003k<Boolean> f2869p = new C2003k<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final C2003k<Void> f2870q = new C2003k<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final AtomicBoolean f2871r = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class a implements p.a {
        a() {
        }

        @Override // I5.p.a
        public void a(P5.i iVar, Thread thread, Throwable th) throws Throwable {
            j.this.F(iVar, thread, th);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class b implements Callable<AbstractC2002j<Void>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f2873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f2874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Thread f2875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ P5.i f2876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f2877e;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements InterfaceC2001i<P5.d, Void> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Executor f2879a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f2880b;

            a(Executor executor, String str) {
                this.f2879a = executor;
                this.f2880b = str;
            }

            @Override // W4.InterfaceC2001i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public AbstractC2002j<Void> a(P5.d dVar) throws Exception {
                if (dVar != null) {
                    return C2005m.h(j.this.K(), j.this.f2865l.v(this.f2879a, b.this.f2877e ? this.f2880b : null));
                }
                F5.f.f().k("Received null app settings, cannot send reports at crash time.");
                return C2005m.f(null);
            }
        }

        b(long j10, Throwable th, Thread thread, P5.i iVar, boolean z10) {
            this.f2873a = j10;
            this.f2874b = th;
            this.f2875c = thread;
            this.f2876d = iVar;
            this.f2877e = z10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC2002j<Void> call() throws Exception {
            long jE = j.E(this.f2873a);
            String strB = j.this.B();
            if (strB == null) {
                F5.f.f().d("Tried to write a fatal exception while no session was open.");
                return C2005m.f(null);
            }
            j.this.f2856c.a();
            j.this.f2865l.q(this.f2874b, this.f2875c, strB, jE);
            j.this.w(this.f2873a);
            j.this.t(this.f2876d);
            j.this.v(new C0878f(j.this.f2859f).toString());
            if (!j.this.f2855b.d()) {
                return C2005m.f(null);
            }
            Executor executorC = j.this.f2858e.c();
            return this.f2876d.a().t(executorC, new a(executorC, strB));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class c implements InterfaceC2001i<Void, Boolean> {
        c() {
        }

        @Override // W4.InterfaceC2001i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC2002j<Boolean> a(Void r10) throws Exception {
            return C2005m.f(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class d implements InterfaceC2001i<Boolean, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC2002j f2883a;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements Callable<AbstractC2002j<Void>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Boolean f2885a;

            /* JADX INFO: renamed from: I5.j$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CrashlyticsController.java */
            class C0045a implements InterfaceC2001i<P5.d, Void> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Executor f2887a;

                C0045a(Executor executor) {
                    this.f2887a = executor;
                }

                @Override // W4.InterfaceC2001i
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public AbstractC2002j<Void> a(P5.d dVar) throws Exception {
                    if (dVar == null) {
                        F5.f.f().k("Received null app settings at app startup. Cannot send cached reports");
                        return C2005m.f(null);
                    }
                    j.this.K();
                    j.this.f2865l.u(this.f2887a);
                    j.this.f2870q.e(null);
                    return C2005m.f(null);
                }
            }

            a(Boolean bool) {
                this.f2885a = bool;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AbstractC2002j<Void> call() throws Exception {
                if (this.f2885a.booleanValue()) {
                    F5.f.f().b("Sending cached crash reports...");
                    j.this.f2855b.c(this.f2885a.booleanValue());
                    Executor executorC = j.this.f2858e.c();
                    return d.this.f2883a.t(executorC, new C0045a(executorC));
                }
                F5.f.f().i("Deleting cached crash reports...");
                j.r(j.this.I());
                j.this.f2865l.t();
                j.this.f2870q.e(null);
                return C2005m.f(null);
            }
        }

        d(AbstractC2002j abstractC2002j) {
            this.f2883a = abstractC2002j;
        }

        @Override // W4.InterfaceC2001i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC2002j<Void> a(Boolean bool) throws Exception {
            return j.this.f2858e.i(new a(bool));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class e implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f2889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2890b;

        e(long j10, String str) {
            this.f2889a = j10;
            this.f2890b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (j.this.H()) {
                return null;
            }
            j.this.f2862i.g(this.f2889a, this.f2890b);
            return null;
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f2892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f2893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Thread f2894c;

        f(long j10, Throwable th, Thread thread) {
            this.f2892a = j10;
            this.f2893b = th;
            this.f2894c = thread;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.this.H()) {
                return;
            }
            long jE = j.E(this.f2892a);
            String strB = j.this.B();
            if (strB == null) {
                F5.f.f().k("Tried to write a non-fatal exception while no session was open.");
            } else {
                j.this.f2865l.r(this.f2893b, this.f2894c, strB, jE);
            }
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class g implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2896a;

        g(String str) {
            this.f2896a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            j.this.v(this.f2896a);
            return null;
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class h implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f2898a;

        h(long j10) {
            this.f2898a = j10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.f2898a);
            j.this.f2864k.a("_ae", bundle);
            return null;
        }
    }

    j(Context context, C0880h c0880h, v vVar, r rVar, N5.f fVar, m mVar, C0873a c0873a, J5.h hVar, J5.c cVar, D d10, F5.a aVar, G5.a aVar2) {
        this.f2854a = context;
        this.f2858e = c0880h;
        this.f2859f = vVar;
        this.f2855b = rVar;
        this.f2860g = fVar;
        this.f2856c = mVar;
        this.f2861h = c0873a;
        this.f2857d = hVar;
        this.f2862i = cVar;
        this.f2863j = aVar;
        this.f2864k = aVar2;
        this.f2865l = d10;
    }

    private static boolean A() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String B() {
        SortedSet<String> sortedSetM = this.f2865l.m();
        if (sortedSetM.isEmpty()) {
            return null;
        }
        return sortedSetM.first();
    }

    private static long C() {
        return E(System.currentTimeMillis());
    }

    static List<y> D(F5.g gVar, String str, N5.f fVar, byte[] bArr) {
        File fileO = fVar.o(str, "user-data");
        File fileO2 = fVar.o(str, "keys");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0877e("logs_file", "logs", bArr));
        arrayList.add(new u("crash_meta_file", "metadata", gVar.c()));
        arrayList.add(new u("session_meta_file", "session", gVar.f()));
        arrayList.add(new u("app_meta_file", "app", gVar.d()));
        arrayList.add(new u("device_meta_file", "device", gVar.a()));
        arrayList.add(new u("os_meta_file", "os", gVar.e()));
        arrayList.add(new u("minidump_file", "minidump", gVar.b()));
        arrayList.add(new u("user_meta_file", "user", fileO));
        arrayList.add(new u("keys_file", "keys", fileO2));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long E(long j10) {
        return j10 / 1000;
    }

    private AbstractC2002j<Void> J(long j10) {
        if (A()) {
            F5.f.f().k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return C2005m.f(null);
        }
        F5.f.f().b("Logging app exception event to Firebase Analytics");
        return C2005m.c(new ScheduledThreadPoolExecutor(1), new h(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC2002j<Void> K() {
        ArrayList arrayList = new ArrayList();
        for (File file : I()) {
            try {
                arrayList.add(J(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                F5.f.f().k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return C2005m.g(arrayList);
    }

    private AbstractC2002j<Boolean> O() {
        if (this.f2855b.d()) {
            F5.f.f().b("Automatic data collection is enabled. Allowing upload.");
            this.f2868o.e(Boolean.FALSE);
            return C2005m.f(Boolean.TRUE);
        }
        F5.f.f().b("Automatic data collection is disabled.");
        F5.f.f().i("Notifying that unsent reports are available.");
        this.f2868o.e(Boolean.TRUE);
        AbstractC2002j<TContinuationResult> abstractC2002jS = this.f2855b.g().s(new c());
        F5.f.f().b("Waiting for send/deleteUnsentReports to be called.");
        return I.f(abstractC2002jS, this.f2869p.a());
    }

    private void P(String str) {
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f2854a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f2865l.s(str, historicalProcessExitReasons, new J5.c(this.f2860g, str), J5.h.e(str, this.f2860g, this.f2858e));
        } else {
            F5.f.f().i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    private static K5.C.a o(v vVar, C0873a c0873a) {
        return K5.C.a.b(vVar.f(), c0873a.f2816e, c0873a.f2817f, vVar.a(), s.a(c0873a.f2814c).b(), c0873a.f2818g);
    }

    private static K5.C.b p() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return K5.C.b.c(C0879g.l(), Build.MODEL, Runtime.getRuntime().availableProcessors(), C0879g.s(), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), C0879g.x(), C0879g.m(), Build.MANUFACTURER, Build.PRODUCT);
    }

    private static K5.C.c q() {
        return K5.C.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, C0879g.y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(boolean z10, P5.i iVar) {
        ArrayList arrayList = new ArrayList(this.f2865l.m());
        if (arrayList.size() <= z10) {
            F5.f.f().i("No open sessions to be closed.");
            return;
        }
        String str = (String) arrayList.get(z10 ? 1 : 0);
        if (iVar.b().f9786b.f9794b) {
            P(str);
        } else {
            F5.f.f().i("ANR feature disabled.");
        }
        if (this.f2863j.d(str)) {
            y(str);
        }
        this.f2865l.i(C(), z10 != 0 ? (String) arrayList.get(0) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(String str) {
        long jC = C();
        F5.f.f().b("Opening a new session with ID " + str);
        this.f2863j.c(str, String.format(Locale.US, "Crashlytics Android SDK/%s", l.i()), jC, K5.C.b(o(this.f2859f, this.f2861h), q(), p()));
        this.f2862i.e(str);
        this.f2865l.n(str, jC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(long j10) {
        try {
            if (this.f2860g.e(".ae" + j10).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e10) {
            F5.f.f().l("Could not create app exception marker file.", e10);
        }
    }

    private void y(String str) {
        F5.f.f().i("Finalizing native report for session " + str);
        F5.g gVarA = this.f2863j.a(str);
        File fileB = gVarA.b();
        if (fileB == null || !fileB.exists()) {
            F5.f.f().k("No minidump data found for session " + str);
            return;
        }
        long jLastModified = fileB.lastModified();
        J5.c cVar = new J5.c(this.f2860g, str);
        File fileI = this.f2860g.i(str);
        if (!fileI.isDirectory()) {
            F5.f.f().k("Couldn't create directory to store native session files, aborting.");
            return;
        }
        w(jLastModified);
        List<y> listD = D(gVarA, str, this.f2860g, cVar.b());
        z.b(fileI, listD);
        F5.f.f().b("CrashlyticsController#finalizePreviousNativeSession");
        this.f2865l.h(str, listD);
        cVar.a();
    }

    void F(P5.i iVar, Thread thread, Throwable th) throws Throwable {
        G(iVar, thread, th, false);
    }

    synchronized void G(P5.i iVar, Thread thread, Throwable th, boolean z10) throws Throwable {
        j jVar;
        try {
            try {
                F5.f.f().b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
                jVar = this;
                try {
                    I.d(this.f2858e.i(jVar.new b(System.currentTimeMillis(), th, thread, iVar, z10)));
                } catch (TimeoutException unused) {
                    F5.f.f().d("Cannot send reports. Timed out while fetching settings.");
                } catch (Exception e10) {
                    F5.f.f().e("Error handling uncaught exception", e10);
                }
            } catch (Throwable th2) {
                th = th2;
                jVar = this;
                Throwable th3 = th;
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    boolean H() {
        p pVar = this.f2866m;
        return pVar != null && pVar.a();
    }

    List<File> I() {
        return this.f2860g.f(f2853s);
    }

    void L(String str) {
        this.f2858e.h(new g(str));
    }

    void M(String str) {
        this.f2857d.h(str);
    }

    AbstractC2002j<Void> N(AbstractC2002j<P5.d> abstractC2002j) {
        if (this.f2865l.l()) {
            F5.f.f().i("Crash reports are available to be sent.");
            return O().s(new d(abstractC2002j));
        }
        F5.f.f().i("No crash reports are available to be sent.");
        this.f2868o.e(Boolean.FALSE);
        return C2005m.f(null);
    }

    void Q(Thread thread, Throwable th) {
        this.f2858e.g(new f(System.currentTimeMillis(), th, thread));
    }

    void R(long j10, String str) {
        this.f2858e.h(new e(j10, str));
    }

    boolean s() {
        if (!this.f2856c.c()) {
            String strB = B();
            return strB != null && this.f2863j.d(strB);
        }
        F5.f.f().i("Found previous crash marker.");
        this.f2856c.d();
        return true;
    }

    void t(P5.i iVar) {
        u(false, iVar);
    }

    void x(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, P5.i iVar) {
        this.f2867n = iVar;
        L(str);
        p pVar = new p(new a(), iVar, uncaughtExceptionHandler, this.f2863j);
        this.f2866m = pVar;
        Thread.setDefaultUncaughtExceptionHandler(pVar);
    }

    boolean z(P5.i iVar) {
        this.f2858e.b();
        if (H()) {
            F5.f.f().k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        F5.f.f().i("Finalizing previously open sessions.");
        try {
            u(true, iVar);
            F5.f.f().i("Closed all previously open sessions.");
            return true;
        } catch (Exception e10) {
            F5.f.f().e("Unable to finalize previously open sessions.", e10);
            return false;
        }
    }
}
