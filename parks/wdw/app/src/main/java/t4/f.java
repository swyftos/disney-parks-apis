package t4;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f21240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f21241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f21242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21243d;

    public interface a {
        void onCancel();
    }

    private void d() {
        while (this.f21243d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f21240a) {
                    return;
                }
                this.f21240a = true;
                this.f21243d = true;
                a aVar = this.f21241b;
                Object obj = this.f21242c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f21243d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f21243d = false;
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
            z5 = this.f21240a;
        }
        return z5;
    }

    public void c(a aVar) {
        synchronized (this) {
            try {
                d();
                if (this.f21241b == aVar) {
                    return;
                }
                this.f21241b = aVar;
                if (this.f21240a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
