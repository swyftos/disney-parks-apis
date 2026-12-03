package N0;

/* JADX INFO: renamed from: N0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConditionVariable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0579f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0576c f3076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3077b;

    public C0579f() {
        this(InterfaceC0576c.f3069a);
    }

    public synchronized void a() throws InterruptedException {
        while (!this.f3077b) {
            wait();
        }
    }

    public synchronized void b() {
        boolean z4 = false;
        while (!this.f3077b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z4 = true;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c() {
        boolean z4;
        z4 = this.f3077b;
        this.f3077b = false;
        return z4;
    }

    public synchronized boolean d() {
        return this.f3077b;
    }

    public synchronized boolean e() {
        if (this.f3077b) {
            return false;
        }
        this.f3077b = true;
        notifyAll();
        return true;
    }

    public C0579f(InterfaceC0576c interfaceC0576c) {
        this.f3076a = interfaceC0576c;
    }
}
