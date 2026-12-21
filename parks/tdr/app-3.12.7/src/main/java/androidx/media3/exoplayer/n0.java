package androidx.media3.exoplayer;

import M0.C1466a;
import M0.InterfaceC1468c;
import android.os.Looper;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: PlayerMessage.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f20312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f20313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1468c f20314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final J0.E f20315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f20317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Looper f20318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f20319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f20320i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20321j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20322k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f20323l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f20324m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f20325n;

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface a {
        void d(n0 n0Var);
    }

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface b {
        void A(int i10, Object obj) throws ExoPlaybackException;
    }

    public n0(a aVar, b bVar, J0.E e10, int i10, InterfaceC1468c interfaceC1468c, Looper looper) {
        this.f20313b = aVar;
        this.f20312a = bVar;
        this.f20315d = e10;
        this.f20318g = looper;
        this.f20314c = interfaceC1468c;
        this.f20319h = i10;
    }

    public synchronized boolean a(long j10) throws InterruptedException, TimeoutException {
        boolean z10;
        try {
            C1466a.g(this.f20322k);
            C1466a.g(this.f20318g.getThread() != Thread.currentThread());
            long jC = this.f20314c.c() + j10;
            while (true) {
                z10 = this.f20324m;
                if (z10 || j10 <= 0) {
                    break;
                }
                this.f20314c.f();
                wait(j10);
                j10 = jC - this.f20314c.c();
            }
            if (!z10) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f20323l;
    }

    public boolean b() {
        return this.f20321j;
    }

    public Looper c() {
        return this.f20318g;
    }

    public int d() {
        return this.f20319h;
    }

    public Object e() {
        return this.f20317f;
    }

    public long f() {
        return this.f20320i;
    }

    public b g() {
        return this.f20312a;
    }

    public J0.E h() {
        return this.f20315d;
    }

    public int i() {
        return this.f20316e;
    }

    public synchronized boolean j() {
        return this.f20325n;
    }

    public synchronized void k(boolean z10) {
        this.f20323l = z10 | this.f20323l;
        this.f20324m = true;
        notifyAll();
    }

    public n0 l() {
        C1466a.g(!this.f20322k);
        if (this.f20320i == -9223372036854775807L) {
            C1466a.a(this.f20321j);
        }
        this.f20322k = true;
        this.f20313b.d(this);
        return this;
    }

    public n0 m(Object obj) {
        C1466a.g(!this.f20322k);
        this.f20317f = obj;
        return this;
    }

    public n0 n(int i10) {
        C1466a.g(!this.f20322k);
        this.f20316e = i10;
        return this;
    }
}
