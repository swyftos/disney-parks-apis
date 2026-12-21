package I5;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class p implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P5.i f2932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f2933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F5.a f2934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f2935e = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
    interface a {
        void a(P5.i iVar, Thread thread, Throwable th);
    }

    public p(a aVar, P5.i iVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, F5.a aVar2) {
        this.f2931a = aVar;
        this.f2932b = iVar;
        this.f2933c = uncaughtExceptionHandler;
        this.f2934d = aVar2;
    }

    private boolean b(Thread thread, Throwable th) {
        if (thread == null) {
            F5.f.f().d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            F5.f.f().d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f2934d.b()) {
            return true;
        }
        F5.f.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    boolean a() {
        return this.f2935e.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f2935e.set(true);
        try {
            if (b(thread, th)) {
                this.f2931a.a(this.f2932b, thread, th);
            } else {
                F5.f.f().b("Uncaught exception will not be recorded by Crashlytics.");
            }
        } catch (Exception e10) {
            F5.f.f().e("An error occurred in the uncaught exception handler", e10);
        } finally {
            F5.f.f().b("Completed exception processing. Invoking default exception handler.");
            this.f2933c.uncaughtException(thread, th);
            this.f2935e.set(false);
        }
    }
}
