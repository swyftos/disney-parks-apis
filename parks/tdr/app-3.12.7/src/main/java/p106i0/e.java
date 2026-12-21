package p106i0;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: CancellationSignal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Deprecated
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f34341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f34342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f34343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f34344d;

    /* JADX INFO: compiled from: CancellationSignal.java */
    public interface a {
        void a();
    }

    private void e() {
        while (this.f34344d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f34341a) {
                    return;
                }
                this.f34341a = true;
                this.f34344d = true;
                a aVar = this.f34342b;
                Object obj = this.f34343c;
                if (aVar != null) {
                    try {
                        aVar.a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f34344d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f34344d = false;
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
                if (this.f34343c == null) {
                    CancellationSignal cancellationSignal = new CancellationSignal();
                    this.f34343c = cancellationSignal;
                    if (this.f34341a) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.f34343c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public boolean c() {
        boolean z10;
        synchronized (this) {
            z10 = this.f34341a;
        }
        return z10;
    }

    public void d(a aVar) {
        synchronized (this) {
            try {
                e();
                if (this.f34342b == aVar) {
                    return;
                }
                this.f34342b = aVar;
                if (this.f34341a && aVar != null) {
                    aVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
