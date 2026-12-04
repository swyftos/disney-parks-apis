package p047j0;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: CancellationSignal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Deprecated
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f17843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f17844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f17845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17846d;

    /* JADX INFO: compiled from: CancellationSignal.java */
    public interface a {
        void a();
    }

    private void e() {
        while (this.f17846d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f17843a) {
                    return;
                }
                this.f17843a = true;
                this.f17846d = true;
                a aVar = this.f17844b;
                Object obj = this.f17845c;
                if (aVar != null) {
                    try {
                        aVar.a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f17846d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f17846d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Object b() {
        Object obj;
        synchronized (this) {
            try {
                if (this.f17845c == null) {
                    CancellationSignal cancellationSignal = new CancellationSignal();
                    this.f17845c = cancellationSignal;
                    if (this.f17843a) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.f17845c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public boolean c() {
        boolean z4;
        synchronized (this) {
            z4 = this.f17843a;
        }
        return z4;
    }

    public void d(a aVar) {
        synchronized (this) {
            try {
                e();
                if (this.f17844b == aVar) {
                    return;
                }
                this.f17844b = aVar;
                if (this.f17843a && aVar != null) {
                    aVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
