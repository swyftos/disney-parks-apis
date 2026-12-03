package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: SnackbarManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class b {
    private static b e;
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper(), new a());
    private c c;
    private c d;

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
    interface InterfaceC0066b {
        void a(int i);

        void c();
    }

    /* JADX INFO: compiled from: SnackbarManager.java */
    private static class c {
        final WeakReference<InterfaceC0066b> a;
        int b;
        boolean c;

        c(int i, InterfaceC0066b interfaceC0066b) {
            this.a = new WeakReference<>(interfaceC0066b);
            this.b = i;
        }

        boolean a(InterfaceC0066b interfaceC0066b) {
            return interfaceC0066b != null && this.a.get() == interfaceC0066b;
        }
    }

    private b() {
    }

    private boolean a(c cVar, int i) {
        InterfaceC0066b interfaceC0066b = cVar.a.get();
        if (interfaceC0066b == null) {
            return false;
        }
        this.b.removeCallbacksAndMessages(cVar);
        interfaceC0066b.a(i);
        return true;
    }

    static b c() {
        if (e == null) {
            e = new b();
        }
        return e;
    }

    private boolean f(InterfaceC0066b interfaceC0066b) {
        c cVar = this.c;
        return cVar != null && cVar.a(interfaceC0066b);
    }

    private boolean g(InterfaceC0066b interfaceC0066b) {
        c cVar = this.d;
        return cVar != null && cVar.a(interfaceC0066b);
    }

    private void l(c cVar) {
        int i = cVar.b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        this.b.removeCallbacksAndMessages(cVar);
        Handler handler = this.b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i);
    }

    private void n() {
        c cVar = this.d;
        if (cVar != null) {
            this.c = cVar;
            this.d = null;
            InterfaceC0066b interfaceC0066b = cVar.a.get();
            if (interfaceC0066b != null) {
                interfaceC0066b.c();
            } else {
                this.c = null;
            }
        }
    }

    public void b(InterfaceC0066b interfaceC0066b, int i) {
        synchronized (this.a) {
            try {
                if (f(interfaceC0066b)) {
                    a(this.c, i);
                } else if (g(interfaceC0066b)) {
                    a(this.d, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(c cVar) {
        synchronized (this.a) {
            try {
                if (this.c == cVar || this.d == cVar) {
                    a(cVar, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(InterfaceC0066b interfaceC0066b) {
        boolean z;
        synchronized (this.a) {
            try {
                z = f(interfaceC0066b) || g(interfaceC0066b);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public void h(InterfaceC0066b interfaceC0066b) {
        synchronized (this.a) {
            try {
                if (f(interfaceC0066b)) {
                    this.c = null;
                    if (this.d != null) {
                        n();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(InterfaceC0066b interfaceC0066b) {
        synchronized (this.a) {
            try {
                if (f(interfaceC0066b)) {
                    l(this.c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(InterfaceC0066b interfaceC0066b) {
        synchronized (this.a) {
            try {
                if (f(interfaceC0066b)) {
                    c cVar = this.c;
                    if (!cVar.c) {
                        cVar.c = true;
                        this.b.removeCallbacksAndMessages(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(InterfaceC0066b interfaceC0066b) {
        synchronized (this.a) {
            try {
                if (f(interfaceC0066b)) {
                    c cVar = this.c;
                    if (cVar.c) {
                        cVar.c = false;
                        l(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(int i, InterfaceC0066b interfaceC0066b) {
        synchronized (this.a) {
            try {
                if (f(interfaceC0066b)) {
                    c cVar = this.c;
                    cVar.b = i;
                    this.b.removeCallbacksAndMessages(cVar);
                    l(this.c);
                    return;
                }
                if (g(interfaceC0066b)) {
                    this.d.b = i;
                } else {
                    this.d = new c(i, interfaceC0066b);
                }
                c cVar2 = this.c;
                if (cVar2 == null || !a(cVar2, 4)) {
                    this.c = null;
                    n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
