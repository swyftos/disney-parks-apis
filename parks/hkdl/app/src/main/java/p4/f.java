package p4;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Deprecated
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f20907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f20908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f20909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20910d;

    public interface a {
        void onCancel();
    }

    private void d() {
        while (this.f20910d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f20907a) {
                    return;
                }
                this.f20907a = true;
                this.f20910d = true;
                a aVar = this.f20908b;
                Object obj = this.f20909c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f20910d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f20910d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean b() {
        boolean z6;
        synchronized (this) {
            z6 = this.f20907a;
        }
        return z6;
    }

    public void c(a aVar) {
        synchronized (this) {
            try {
                d();
                if (this.f20908b == aVar) {
                    return;
                }
                this.f20908b = aVar;
                if (this.f20907a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
