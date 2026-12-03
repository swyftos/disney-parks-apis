package L5;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class p implements Thread.UncaughtExceptionHandler {
    private final a a;
    private final S5.i b;
    private final Thread.UncaughtExceptionHandler c;
    private final I5.a d;
    private final AtomicBoolean e = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
    interface a {
        void a(S5.i iVar, Thread thread, Throwable th);
    }

    public p(a aVar, S5.i iVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, I5.a aVar2) {
        this.a = aVar;
        this.b = iVar;
        this.c = uncaughtExceptionHandler;
        this.d = aVar2;
    }

    private boolean b(Thread thread, Throwable th) {
        if (thread == null) {
            I5.f.f().d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            I5.f.f().d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.d.b()) {
            return true;
        }
        I5.f.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    boolean a() {
        return this.e.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.e.set(true);
        try {
            if (b(thread, th)) {
                this.a.a(this.b, thread, th);
            } else {
                I5.f.f().b("Uncaught exception will not be recorded by Crashlytics.");
            }
        } catch (Exception e) {
            I5.f.f().e("An error occurred in the uncaught exception handler", e);
        } finally {
            I5.f.f().b("Completed exception processing. Invoking default exception handler.");
            this.c.uncaughtException(thread, th);
            this.e.set(false);
        }
    }
}
