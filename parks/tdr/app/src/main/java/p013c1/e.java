package p013c1;

import N0.C0574a;
import N0.m;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.media3.common.util.GlUtil;

/* JADX INFO: compiled from: PlaceholderSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f13627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f13628e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13631c;

    /* JADX INFO: compiled from: PlaceholderSurface.java */
    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.media3.common.util.a f13632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f13633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Error f13634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RuntimeException f13635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e f13636e;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void b(int i5) throws GlUtil.GlException {
            C0574a.e(this.f13632a);
            this.f13632a.h(i5);
            this.f13636e = new e(this, this.f13632a.g(), i5 != 0);
        }

        private void d() {
            C0574a.e(this.f13632a);
            this.f13632a.i();
        }

        public e a(int i5) {
            boolean z4;
            start();
            this.f13633b = new Handler(getLooper(), this);
            this.f13632a = new androidx.media3.common.util.a(this.f13633b);
            synchronized (this) {
                z4 = false;
                this.f13633b.obtainMessage(1, i5, 0).sendToTarget();
                while (this.f13636e == null && this.f13635d == null && this.f13634c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z4 = true;
                    }
                }
            }
            if (z4) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f13635d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f13634c;
            if (error == null) {
                return (e) C0574a.e(this.f13636e);
            }
            throw error;
        }

        public void c() {
            C0574a.e(this.f13633b);
            this.f13633b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i5 = message.what;
            try {
                if (i5 != 1) {
                    if (i5 != 2) {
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
                } catch (GlUtil.GlException e5) {
                    m.d("PlaceholderSurface", "Failed to initialize placeholder surface", e5);
                    this.f13635d = new IllegalStateException(e5);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e6) {
                    m.d("PlaceholderSurface", "Failed to initialize placeholder surface", e6);
                    this.f13634c = e6;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e7) {
                    m.d("PlaceholderSurface", "Failed to initialize placeholder surface", e7);
                    this.f13635d = e7;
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
            if (!f13628e) {
                f13627d = a(context);
                f13628e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f13627d != 0;
    }

    public static e c(Context context, boolean z4) {
        C0574a.g(!z4 || b(context));
        return new b().a(z4 ? f13627d : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f13630b) {
            try {
                if (!this.f13631c) {
                    this.f13630b.c();
                    this.f13631c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private e(b bVar, SurfaceTexture surfaceTexture, boolean z4) {
        super(surfaceTexture);
        this.f13630b = bVar;
        this.f13629a = z4;
    }
}
