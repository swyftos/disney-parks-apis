package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.ConnectionResult;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes30.dex */
class c {
    private static c e;
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper(), new a());
    private C0031c c;
    private C0031c d;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            c.this.d((C0031c) message.obj);
            return true;
        }
    }

    interface b {
        void a(int i);

        void show();
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.c$c, reason: collision with other inner class name */
    private static class C0031c {
        final WeakReference<b> a;
        int b;
        boolean c;

        C0031c(int i, b bVar) {
            this.a = new WeakReference<>(bVar);
            this.b = i;
        }

        boolean a(b bVar) {
            return bVar != null && this.a.get() == bVar;
        }
    }

    private c() {
    }

    private boolean a(C0031c c0031c, int i) {
        b bVar = c0031c.a.get();
        if (bVar == null) {
            return false;
        }
        this.b.removeCallbacksAndMessages(c0031c);
        bVar.a(i);
        return true;
    }

    static c c() {
        if (e == null) {
            e = new c();
        }
        return e;
    }

    private boolean g(b bVar) {
        C0031c c0031c = this.c;
        return c0031c != null && c0031c.a(bVar);
    }

    private boolean h(b bVar) {
        C0031c c0031c = this.d;
        return c0031c != null && c0031c.a(bVar);
    }

    private void m(C0031c c0031c) {
        int i = c0031c.b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED : 2750;
        }
        this.b.removeCallbacksAndMessages(c0031c);
        Handler handler = this.b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, c0031c), i);
    }

    private void o() {
        C0031c c0031c = this.d;
        if (c0031c != null) {
            this.c = c0031c;
            this.d = null;
            b bVar = c0031c.a.get();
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
                if (g(bVar)) {
                    a(this.c, i);
                } else if (h(bVar)) {
                    a(this.d, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(C0031c c0031c) {
        synchronized (this.a) {
            try {
                if (this.c == c0031c || this.d == c0031c) {
                    a(c0031c, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(b bVar) {
        boolean zG;
        synchronized (this.a) {
            zG = g(bVar);
        }
        return zG;
    }

    public boolean f(b bVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = g(bVar) || h(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public void i(b bVar) {
        synchronized (this.a) {
            try {
                if (g(bVar)) {
                    this.c = null;
                    if (this.d != null) {
                        o();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(b bVar) {
        synchronized (this.a) {
            try {
                if (g(bVar)) {
                    m(this.c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(b bVar) {
        synchronized (this.a) {
            try {
                if (g(bVar)) {
                    C0031c c0031c = this.c;
                    if (!c0031c.c) {
                        c0031c.c = true;
                        this.b.removeCallbacksAndMessages(c0031c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(b bVar) {
        synchronized (this.a) {
            try {
                if (g(bVar)) {
                    C0031c c0031c = this.c;
                    if (c0031c.c) {
                        c0031c.c = false;
                        m(c0031c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(int i, b bVar) {
        synchronized (this.a) {
            try {
                if (g(bVar)) {
                    C0031c c0031c = this.c;
                    c0031c.b = i;
                    this.b.removeCallbacksAndMessages(c0031c);
                    m(this.c);
                    return;
                }
                if (h(bVar)) {
                    this.d.b = i;
                } else {
                    this.d = new C0031c(i, bVar);
                }
                C0031c c0031c2 = this.c;
                if (c0031c2 == null || !a(c0031c2, 4)) {
                    this.c = null;
                    o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
