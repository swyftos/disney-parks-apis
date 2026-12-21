package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: SnackbarManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static b f31329e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f31330a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f31331b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f31332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f31333d;

    /* JADX INFO: compiled from: SnackbarManager.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b.this.d((c) message.obj);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SnackbarManager.java */
    interface InterfaceC0300b {
        void a(int i10);

        void c();
    }

    /* JADX INFO: compiled from: SnackbarManager.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<InterfaceC0300b> f31335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f31336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f31337c;

        c(int i10, InterfaceC0300b interfaceC0300b) {
            this.f31335a = new WeakReference<>(interfaceC0300b);
            this.f31336b = i10;
        }

        boolean a(InterfaceC0300b interfaceC0300b) {
            return interfaceC0300b != null && this.f31335a.get() == interfaceC0300b;
        }
    }

    private b() {
    }

    private boolean a(c cVar, int i10) {
        InterfaceC0300b interfaceC0300b = cVar.f31335a.get();
        if (interfaceC0300b == null) {
            return false;
        }
        this.f31331b.removeCallbacksAndMessages(cVar);
        interfaceC0300b.a(i10);
        return true;
    }

    static b c() {
        if (f31329e == null) {
            f31329e = new b();
        }
        return f31329e;
    }

    private boolean f(InterfaceC0300b interfaceC0300b) {
        c cVar = this.f31332c;
        return cVar != null && cVar.a(interfaceC0300b);
    }

    private boolean g(InterfaceC0300b interfaceC0300b) {
        c cVar = this.f31333d;
        return cVar != null && cVar.a(interfaceC0300b);
    }

    private void l(c cVar) {
        int i10 = cVar.f31336b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? 1500 : 2750;
        }
        this.f31331b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f31331b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i10);
    }

    private void n() {
        c cVar = this.f31333d;
        if (cVar != null) {
            this.f31332c = cVar;
            this.f31333d = null;
            InterfaceC0300b interfaceC0300b = cVar.f31335a.get();
            if (interfaceC0300b != null) {
                interfaceC0300b.c();
            } else {
                this.f31332c = null;
            }
        }
    }

    public void b(InterfaceC0300b interfaceC0300b, int i10) {
        synchronized (this.f31330a) {
            try {
                if (f(interfaceC0300b)) {
                    a(this.f31332c, i10);
                } else if (g(interfaceC0300b)) {
                    a(this.f31333d, i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(c cVar) {
        synchronized (this.f31330a) {
            try {
                if (this.f31332c == cVar || this.f31333d == cVar) {
                    a(cVar, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(InterfaceC0300b interfaceC0300b) {
        boolean z10;
        synchronized (this.f31330a) {
            try {
                z10 = f(interfaceC0300b) || g(interfaceC0300b);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void h(InterfaceC0300b interfaceC0300b) {
        synchronized (this.f31330a) {
            try {
                if (f(interfaceC0300b)) {
                    this.f31332c = null;
                    if (this.f31333d != null) {
                        n();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(InterfaceC0300b interfaceC0300b) {
        synchronized (this.f31330a) {
            try {
                if (f(interfaceC0300b)) {
                    l(this.f31332c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(InterfaceC0300b interfaceC0300b) {
        synchronized (this.f31330a) {
            try {
                if (f(interfaceC0300b)) {
                    c cVar = this.f31332c;
                    if (!cVar.f31337c) {
                        cVar.f31337c = true;
                        this.f31331b.removeCallbacksAndMessages(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(InterfaceC0300b interfaceC0300b) {
        synchronized (this.f31330a) {
            try {
                if (f(interfaceC0300b)) {
                    c cVar = this.f31332c;
                    if (cVar.f31337c) {
                        cVar.f31337c = false;
                        l(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(int i10, InterfaceC0300b interfaceC0300b) {
        synchronized (this.f31330a) {
            try {
                if (f(interfaceC0300b)) {
                    c cVar = this.f31332c;
                    cVar.f31336b = i10;
                    this.f31331b.removeCallbacksAndMessages(cVar);
                    l(this.f31332c);
                    return;
                }
                if (g(interfaceC0300b)) {
                    this.f31333d.f31336b = i10;
                } else {
                    this.f31333d = new c(i10, interfaceC0300b);
                }
                c cVar2 = this.f31332c;
                if (cVar2 == null || !a(cVar2, 4)) {
                    this.f31332c = null;
                    n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
