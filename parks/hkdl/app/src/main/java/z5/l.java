package z5;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f24841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24842b;

    public l() {
        this(i.f24790a);
    }

    public synchronized void a() throws InterruptedException {
        while (!this.f24842b) {
            this.f24841a.b();
            wait();
        }
    }

    public synchronized boolean b(long j6) throws InterruptedException {
        try {
            if (j6 <= 0) {
                return this.f24842b;
            }
            long jElapsedRealtime = this.f24841a.elapsedRealtime();
            long j7 = j6 + jElapsedRealtime;
            if (j7 < jElapsedRealtime) {
                a();
            } else {
                while (!this.f24842b && jElapsedRealtime < j7) {
                    this.f24841a.b();
                    wait(j7 - jElapsedRealtime);
                    jElapsedRealtime = this.f24841a.elapsedRealtime();
                }
            }
            return this.f24842b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void c() {
        boolean z6 = false;
        while (!this.f24842b) {
            try {
                this.f24841a.b();
                wait();
            } catch (InterruptedException unused) {
                z6 = true;
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean d(long j6) {
        try {
            if (j6 <= 0) {
                return this.f24842b;
            }
            long jElapsedRealtime = this.f24841a.elapsedRealtime();
            long j7 = j6 + jElapsedRealtime;
            if (j7 < jElapsedRealtime) {
                c();
            } else {
                boolean z6 = false;
                while (!this.f24842b && jElapsedRealtime < j7) {
                    try {
                        this.f24841a.b();
                        wait(j7 - jElapsedRealtime);
                    } catch (InterruptedException unused) {
                        z6 = true;
                    }
                    jElapsedRealtime = this.f24841a.elapsedRealtime();
                }
                if (z6) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.f24842b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean e() {
        boolean z6;
        z6 = this.f24842b;
        this.f24842b = false;
        return z6;
    }

    public synchronized boolean f() {
        return this.f24842b;
    }

    public synchronized boolean g() {
        if (this.f24842b) {
            return false;
        }
        this.f24842b = true;
        notifyAll();
        return true;
    }

    public l(i iVar) {
        this.f24841a = iVar;
    }
}
