package L5;

import X4.AbstractC0766j;
import X4.C0767k;
import X4.C0769m;
import X4.InterfaceC0765i;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class j {
    static final FilenameFilter s = new FilenameFilter() { // from class: L5.i
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };
    private final Context a;
    private final r b;
    private final m c;
    private final M5.h d;
    private final C0224h e;
    private final v f;
    private final Q5.f g;
    private final C0217a h;
    private final M5.c i;
    private final I5.a j;
    private final J5.a k;
    private final D l;
    private p m;
    private S5.i n = null;
    final C0767k<Boolean> o = new C0767k<>();
    final C0767k<Boolean> p = new C0767k<>();
    final C0767k<Void> q = new C0767k<>();
    final AtomicBoolean r = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class a implements p.a {
        a() {
        }

        @Override // L5.p.a
        public void a(S5.i iVar, Thread thread, Throwable th) throws Throwable {
            j.this.F(iVar, thread, th);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class b implements Callable<AbstractC0766j<Void>> {
        final /* synthetic */ long a;
        final /* synthetic */ Throwable b;
        final /* synthetic */ Thread c;
        final /* synthetic */ S5.i d;
        final /* synthetic */ boolean e;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements InterfaceC0765i<S5.d, Void> {
            final /* synthetic */ Executor a;
            final /* synthetic */ String b;

            a(Executor executor, String str) {
                this.a = executor;
                this.b = str;
            }

            @Override // X4.InterfaceC0765i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public AbstractC0766j<Void> a(S5.d dVar) throws Exception {
                if (dVar != null) {
                    return C0769m.h(j.this.K(), j.this.l.v(this.a, b.this.e ? this.b : null));
                }
                I5.f.f().k("Received null app settings, cannot send reports at crash time.");
                return C0769m.f(null);
            }
        }

        b(long j, Throwable th, Thread thread, S5.i iVar, boolean z) {
            this.a = j;
            this.b = th;
            this.c = thread;
            this.d = iVar;
            this.e = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC0766j<Void> call() throws Exception {
            long jE = j.E(this.a);
            String strB = j.this.B();
            if (strB == null) {
                I5.f.f().d("Tried to write a fatal exception while no session was open.");
                return C0769m.f(null);
            }
            j.this.c.a();
            j.this.l.q(this.b, this.c, strB, jE);
            j.this.w(this.a);
            j.this.t(this.d);
            j.this.v(new C0222f(j.this.f).toString());
            if (!j.this.b.d()) {
                return C0769m.f(null);
            }
            Executor executorC = j.this.e.c();
            return this.d.a().t(executorC, new a(executorC, strB));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class c implements InterfaceC0765i<Void, Boolean> {
        c() {
        }

        @Override // X4.InterfaceC0765i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC0766j<Boolean> a(Void r1) throws Exception {
            return C0769m.f(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class d implements InterfaceC0765i<Boolean, Void> {
        final /* synthetic */ AbstractC0766j a;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements Callable<AbstractC0766j<Void>> {
            final /* synthetic */ Boolean a;

            /* JADX INFO: renamed from: L5.j$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CrashlyticsController.java */
            class C0009a implements InterfaceC0765i<S5.d, Void> {
                final /* synthetic */ Executor a;

                C0009a(Executor executor) {
                    this.a = executor;
                }

                @Override // X4.InterfaceC0765i
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public AbstractC0766j<Void> a(S5.d dVar) throws Exception {
                    if (dVar == null) {
                        I5.f.f().k("Received null app settings at app startup. Cannot send cached reports");
                        return C0769m.f(null);
                    }
                    j.this.K();
                    j.this.l.u(this.a);
                    j.this.q.e(null);
                    return C0769m.f(null);
                }
            }

            a(Boolean bool) {
                this.a = bool;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AbstractC0766j<Void> call() throws Exception {
                if (this.a.booleanValue()) {
                    I5.f.f().b("Sending cached crash reports...");
                    j.this.b.c(this.a.booleanValue());
                    Executor executorC = j.this.e.c();
                    return d.this.a.t(executorC, new C0009a(executorC));
                }
                I5.f.f().i("Deleting cached crash reports...");
                j.r(j.this.I());
                j.this.l.t();
                j.this.q.e(null);
                return C0769m.f(null);
            }
        }

        d(AbstractC0766j abstractC0766j) {
            this.a = abstractC0766j;
        }

        @Override // X4.InterfaceC0765i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC0766j<Void> a(Boolean bool) throws Exception {
            return j.this.e.i(new a(bool));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class e implements Callable<Void> {
        final /* synthetic */ long a;
        final /* synthetic */ String b;

        e(long j, String str) {
            this.a = j;
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (j.this.H()) {
                return null;
            }
            j.this.i.g(this.a, this.b);
            return null;
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class f implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ Throwable b;
        final /* synthetic */ Thread c;

        f(long j, Throwable th, Thread thread) {
            this.a = j;
            this.b = th;
            this.c = thread;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.this.H()) {
                return;
            }
            long jE = j.E(this.a);
            String strB = j.this.B();
            if (strB == null) {
                I5.f.f().k("Tried to write a non-fatal exception while no session was open.");
            } else {
                j.this.l.r(this.b, this.c, strB, jE);
            }
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class g implements Callable<Void> {
        final /* synthetic */ String a;

        g(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            j.this.v(this.a);
            return null;
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class h implements Callable<Void> {
        final /* synthetic */ long a;

        h(long j) {
            this.a = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.a);
            j.this.k.a("_ae", bundle);
            return null;
        }
    }

    j(Context context, C0224h c0224h, v vVar, r rVar, Q5.f fVar, m mVar, C0217a c0217a, M5.h hVar, M5.c cVar, D d2, I5.a aVar, J5.a aVar2) {
        this.a = context;
        this.e = c0224h;
        this.f = vVar;
        this.b = rVar;
        this.g = fVar;
        this.c = mVar;
        this.h = c0217a;
        this.d = hVar;
        this.i = cVar;
        this.j = aVar;
        this.k = aVar2;
        this.l = d2;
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
        SortedSet<String> sortedSetM = this.l.m();
        if (sortedSetM.isEmpty()) {
            return null;
        }
        return sortedSetM.first();
    }

    private static long C() {
        return E(System.currentTimeMillis());
    }

    static List<y> D(I5.g gVar, String str, Q5.f fVar, byte[] bArr) {
        File fileO = fVar.o(str, "user-data");
        File fileO2 = fVar.o(str, "keys");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0221e("logs_file", "logs", bArr));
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
    public static long E(long j) {
        return j / 1000;
    }

    private AbstractC0766j<Void> J(long j) {
        if (A()) {
            I5.f.f().k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return C0769m.f(null);
        }
        I5.f.f().b("Logging app exception event to Firebase Analytics");
        return C0769m.c(new ScheduledThreadPoolExecutor(1), new h(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC0766j<Void> K() {
        ArrayList arrayList = new ArrayList();
        for (File file : I()) {
            try {
                arrayList.add(J(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                I5.f.f().k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return C0769m.g(arrayList);
    }

    private AbstractC0766j<Boolean> O() {
        if (this.b.d()) {
            I5.f.f().b("Automatic data collection is enabled. Allowing upload.");
            this.o.e(Boolean.FALSE);
            return C0769m.f(Boolean.TRUE);
        }
        I5.f.f().b("Automatic data collection is disabled.");
        I5.f.f().i("Notifying that unsent reports are available.");
        this.o.e(Boolean.TRUE);
        AbstractC0766j<TContinuationResult> abstractC0766jS = this.b.g().s(new c());
        I5.f.f().b("Waiting for send/deleteUnsentReports to be called.");
        return I.f(abstractC0766jS, this.p.a());
    }

    private void P(String str) {
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.l.s(str, historicalProcessExitReasons, new M5.c(this.g, str), M5.h.e(str, this.g, this.e));
        } else {
            I5.f.f().i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    private static N5.C.a o(v vVar, C0217a c0217a) {
        return N5.C.a.b(vVar.f(), c0217a.e, c0217a.f, vVar.a(), s.a(c0217a.c).b(), c0217a.g);
    }

    private static N5.C.b p() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return N5.C.b.c(C0223g.l(), Build.MODEL, Runtime.getRuntime().availableProcessors(), C0223g.s(), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), C0223g.x(), C0223g.m(), Build.MANUFACTURER, Build.PRODUCT);
    }

    private static N5.C.c q() {
        return N5.C.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, C0223g.y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(boolean z, S5.i iVar) {
        ArrayList arrayList = new ArrayList(this.l.m());
        if (arrayList.size() <= z) {
            I5.f.f().i("No open sessions to be closed.");
            return;
        }
        String str = (String) arrayList.get(z ? 1 : 0);
        if (iVar.b().b.b) {
            P(str);
        } else {
            I5.f.f().i("ANR feature disabled.");
        }
        if (this.j.d(str)) {
            y(str);
        }
        this.l.i(C(), z != 0 ? (String) arrayList.get(0) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(String str) {
        long jC = C();
        I5.f.f().b("Opening a new session with ID " + str);
        this.j.c(str, String.format(Locale.US, "Crashlytics Android SDK/%s", l.i()), jC, N5.C.b(o(this.f, this.h), q(), p()));
        this.i.e(str);
        this.l.n(str, jC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(long j) {
        try {
            if (this.g.e(".ae" + j).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            I5.f.f().l("Could not create app exception marker file.", e2);
        }
    }

    private void y(String str) {
        I5.f.f().i("Finalizing native report for session " + str);
        I5.g gVarA = this.j.a(str);
        File fileB = gVarA.b();
        if (fileB == null || !fileB.exists()) {
            I5.f.f().k("No minidump data found for session " + str);
            return;
        }
        long jLastModified = fileB.lastModified();
        M5.c cVar = new M5.c(this.g, str);
        File fileI = this.g.i(str);
        if (!fileI.isDirectory()) {
            I5.f.f().k("Couldn't create directory to store native session files, aborting.");
            return;
        }
        w(jLastModified);
        List<y> listD = D(gVarA, str, this.g, cVar.b());
        z.b(fileI, listD);
        I5.f.f().b("CrashlyticsController#finalizePreviousNativeSession");
        this.l.h(str, listD);
        cVar.a();
    }

    void F(S5.i iVar, Thread thread, Throwable th) throws Throwable {
        G(iVar, thread, th, false);
    }

    synchronized void G(S5.i iVar, Thread thread, Throwable th, boolean z) throws Throwable {
        j jVar;
        try {
            try {
                I5.f.f().b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
                jVar = this;
                try {
                    I.d(this.e.i(jVar.new b(System.currentTimeMillis(), th, thread, iVar, z)));
                } catch (TimeoutException unused) {
                    I5.f.f().d("Cannot send reports. Timed out while fetching settings.");
                } catch (Exception e2) {
                    I5.f.f().e("Error handling uncaught exception", e2);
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
        p pVar = this.m;
        return pVar != null && pVar.a();
    }

    List<File> I() {
        return this.g.f(s);
    }

    void L(String str) {
        this.e.h(new g(str));
    }

    void M(String str) {
        this.d.h(str);
    }

    AbstractC0766j<Void> N(AbstractC0766j<S5.d> abstractC0766j) {
        if (this.l.l()) {
            I5.f.f().i("Crash reports are available to be sent.");
            return O().s(new d(abstractC0766j));
        }
        I5.f.f().i("No crash reports are available to be sent.");
        this.o.e(Boolean.FALSE);
        return C0769m.f(null);
    }

    void Q(Thread thread, Throwable th) {
        this.e.g(new f(System.currentTimeMillis(), th, thread));
    }

    void R(long j, String str) {
        this.e.h(new e(j, str));
    }

    boolean s() {
        if (!this.c.c()) {
            String strB = B();
            return strB != null && this.j.d(strB);
        }
        I5.f.f().i("Found previous crash marker.");
        this.c.d();
        return true;
    }

    void t(S5.i iVar) {
        u(false, iVar);
    }

    void x(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, S5.i iVar) {
        this.n = iVar;
        L(str);
        p pVar = new p(new a(), iVar, uncaughtExceptionHandler, this.j);
        this.m = pVar;
        Thread.setDefaultUncaughtExceptionHandler(pVar);
    }

    boolean z(S5.i iVar) {
        this.e.b();
        if (H()) {
            I5.f.f().k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        I5.f.f().i("Finalizing previously open sessions.");
        try {
            u(true, iVar);
            I5.f.f().i("Closed all previously open sessions.");
            return true;
        } catch (Exception e2) {
            I5.f.f().e("Unable to finalize previously open sessions.", e2);
            return false;
        }
    }
}
