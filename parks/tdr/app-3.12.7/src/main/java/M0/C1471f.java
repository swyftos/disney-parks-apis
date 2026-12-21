package M0;

/* JADX INFO: renamed from: M0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConditionVariable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C1471f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1468c f7423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7424b;

    public C1471f() {
        this(InterfaceC1468c.f7416a);
    }

    public synchronized void a() throws InterruptedException {
        while (!this.f7424b) {
            wait();
        }
    }

    public synchronized void b() {
        boolean z10 = false;
        while (!this.f7424b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c() {
        boolean z10;
        z10 = this.f7424b;
        this.f7424b = false;
        return z10;
    }

    public synchronized boolean d() {
        return this.f7424b;
    }

    public synchronized boolean e() {
        if (this.f7424b) {
            return false;
        }
        this.f7424b = true;
        notifyAll();
        return true;
    }

    public C1471f(InterfaceC1468c interfaceC1468c) {
        this.f7423a = interfaceC1468c;
    }
}
