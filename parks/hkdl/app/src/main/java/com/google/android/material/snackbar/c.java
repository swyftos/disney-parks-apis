package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
class c {
    private static c e;
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper(), new a());
    private C0000c c;
    private C0000c d;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            c.this.d((C0000c) message.obj);
            return true;
        }
    }

    interface b {
        void a(int i);

        void show();
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.c$c, reason: collision with other inner class name */
    private static class C0000c {
        final WeakReference<b> a;
        int b;
        boolean c;

        C0000c(int i, b bVar) {
            this.a = new WeakReference<>(bVar);
            this.b = i;
        }

        boolean a(b bVar) {
            return bVar != null && this.a.get() == bVar;
        }
    }

    private c() {
    }

    private boolean a(C0000c c0000c, int i) {
        b bVar = c0000c.a.get();
        if (bVar == null) {
            return false;
        }
        this.b.removeCallbacksAndMessages(c0000c);
        bVar.a(i);
        return true;
    }

    static c c() {
        if (e == null) {
            e = new c();
        }
        return e;
    }

    private boolean f(b bVar) {
        C0000c c0000c = this.c;
        return c0000c != null && c0000c.a(bVar);
    }

    private boolean g(b bVar) {
        C0000c c0000c = this.d;
        return c0000c != null && c0000c.a(bVar);
    }

    private void l(C0000c c0000c) {
        int i = c0000c.b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        this.b.removeCallbacksAndMessages(c0000c);
        Handler handler = this.b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c0000c), i);
    }

    private void n() {
        C0000c c0000c = this.d;
        if (c0000c != null) {
            this.c = c0000c;
            this.d = null;
            b bVar = c0000c.a.get();
            if (bVar != null) {
                bVar.show();
            } else {
                this.c = null;
            }
        }
    }

    public void b(b bVar, int i) {
        synchronized (this.a) {
            try {
                if (f(bVar)) {
                    a(this.c, i);
                } else if (g(bVar)) {
                    a(this.d, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(C0000c c0000c) {
        synchronized (this.a) {
            try {
                if (this.c == c0000c || this.d == c0000c) {
                    a(c0000c, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(b bVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = f(bVar) || g(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public void h(b bVar) {
        synchronized (this.a) {
            try {
                if (f(bVar)) {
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

    public void i(b bVar) {
        synchronized (this.a) {
            try {
                if (f(bVar)) {
                    l(this.c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(b bVar) {
        synchronized (this.a) {
            try {
                if (f(bVar)) {
                    C0000c c0000c = this.c;
                    if (!c0000c.c) {
                        c0000c.c = true;
                        this.b.removeCallbacksAndMessages(c0000c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(b bVar) {
        synchronized (this.a) {
            try {
                if (f(bVar)) {
                    C0000c c0000c = this.c;
                    if (c0000c.c) {
                        c0000c.c = false;
                        l(c0000c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(int i, b bVar) {
        synchronized (this.a) {
            try {
                if (f(bVar)) {
                    C0000c c0000c = this.c;
                    c0000c.b = i;
                    this.b.removeCallbacksAndMessages(c0000c);
                    l(this.c);
                    return;
                }
                if (g(bVar)) {
                    this.d.b = i;
                } else {
                    this.d = new C0000c(i, bVar);
                }
                C0000c c0000c2 = this.c;
                if (c0000c2 == null || !a(c0000c2, 4)) {
                    this.c = null;
                    n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
