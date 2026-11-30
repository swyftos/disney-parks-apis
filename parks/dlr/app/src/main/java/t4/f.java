package t4;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Deprecated
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f21935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f21936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f21937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21938d;

    public interface a {
        void onCancel();
    }

    private void d() {
        while (this.f21938d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f21935a) {
                    return;
                }
                this.f21935a = true;
                this.f21938d = true;
                a aVar = this.f21936b;
                Object obj = this.f21937c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f21938d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f21938d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean b() {
        boolean z5;
        synchronized (this) {
            z5 = this.f21935a;
        }
        return z5;
    }

    public void c(a aVar) {
        synchronized (this) {
            try {
                d();
                if (this.f21936b == aVar) {
                    return;
                }
                this.f21936b = aVar;
                if (this.f21935a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
