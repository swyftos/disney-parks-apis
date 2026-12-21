package p016b1;

import M0.C1466a;
import M0.m;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.media3.common.util.GlUtil;

/* JADX INFO: compiled from: PlaceholderSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f22510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f22511e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f22513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22514c;

    /* JADX INFO: compiled from: PlaceholderSurface.java */
    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.media3.common.util.a f22515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f22516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Error f22517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RuntimeException f22518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e f22519e;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void b(int i10) throws GlUtil.GlException {
            C1466a.e(this.f22515a);
            this.f22515a.h(i10);
            this.f22519e = new e(this, this.f22515a.g(), i10 != 0);
        }

        private void d() {
            C1466a.e(this.f22515a);
            this.f22515a.i();
        }

        public e a(int i10) {
            boolean z10;
            start();
            this.f22516b = new Handler(getLooper(), this);
            this.f22515a = new androidx.media3.common.util.a(this.f22516b);
            synchronized (this) {
                z10 = false;
                this.f22516b.obtainMessage(1, i10, 0).sendToTarget();
                while (this.f22519e == null && this.f22518d == null && this.f22517c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f22518d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f22517c;
            if (error == null) {
                return (e) C1466a.e(this.f22519e);
            }
            throw error;
        }

        public void c() {
            C1466a.e(this.f22516b);
            this.f22516b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return true;
                    }
                    try {
                        d();
                    } catch (Throwable th) {
                        try {
                            m.d("PlaceholderSurface", "Failed to release placeholder surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (GlUtil.GlException e10) {
                    m.d("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f22518d = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    m.d("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f22517c = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    m.d("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f22518d = e12;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }
    }

    private static int a(Context context) {
        if (GlUtil.i(context)) {
            return GlUtil.j() ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!f22511e) {
                f22510d = a(context);
                f22511e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f22510d != 0;
    }

    public static e c(Context context, boolean z10) {
        C1466a.g(!z10 || b(context));
        return new b().a(z10 ? f22510d : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f22513b) {
            try {
                if (!this.f22514c) {
                    this.f22513b.c();
                    this.f22514c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private e(b bVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f22513b = bVar;
        this.f22512a = z10;
    }
}
