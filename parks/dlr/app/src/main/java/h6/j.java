package h6;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class j {
    private final g a;
    private boolean b;

    public j() {
        this(g.a);
    }

    public synchronized void a() throws InterruptedException {
        while (!this.b) {
            this.a.onThreadBlocked();
            wait();
        }
    }

    public synchronized void b() {
        boolean z = false;
        while (!this.b) {
            try {
                this.a.onThreadBlocked();
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c(long j) {
        try {
            if (j <= 0) {
                return this.b;
            }
            long jElapsedRealtime = this.a.elapsedRealtime();
            long j2 = j + jElapsedRealtime;
            if (j2 < jElapsedRealtime) {
                b();
            } else {
                boolean z = false;
                while (!this.b && jElapsedRealtime < j2) {
                    try {
                        this.a.onThreadBlocked();
                        wait(j2 - jElapsedRealtime);
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                    jElapsedRealtime = this.a.elapsedRealtime();
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean d() {
        boolean z;
        z = this.b;
        this.b = false;
        return z;
    }

    public synchronized boolean e() {
        return this.b;
    }

    public synchronized boolean f() {
        if (this.b) {
            return false;
        }
        this.b = true;
        notifyAll();
        return true;
    }

    public j(g gVar) {
        this.a = gVar;
    }
}
