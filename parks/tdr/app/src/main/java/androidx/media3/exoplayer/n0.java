package androidx.media3.exoplayer;

import N0.C0574a;
import N0.InterfaceC0576c;
import android.os.Looper;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: PlayerMessage.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f10960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0576c f10962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final K0.E f10963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f10965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Looper f10966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f10968i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f10969j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f10972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f10973n;

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface a {
        void d(n0 n0Var);
    }

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface b {
        void y(int i5, Object obj) throws ExoPlaybackException;
    }

    public n0(a aVar, b bVar, K0.E e5, int i5, InterfaceC0576c interfaceC0576c, Looper looper) {
        this.f10961b = aVar;
        this.f10960a = bVar;
        this.f10963d = e5;
        this.f10966g = looper;
        this.f10962c = interfaceC0576c;
        this.f10967h = i5;
    }

    public synchronized boolean a(long j5) throws InterruptedException, TimeoutException {
        boolean z4;
        try {
            C0574a.g(this.f10970k);
            C0574a.g(this.f10966g.getThread() != Thread.currentThread());
            long jC = this.f10962c.c() + j5;
            while (true) {
                z4 = this.f10972m;
                if (z4 || j5 <= 0) {
                    break;
                }
                this.f10962c.f();
                wait(j5);
                j5 = jC - this.f10962c.c();
            }
            if (!z4) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10971l;
    }

    public boolean b() {
        return this.f10969j;
    }

    public Looper c() {
        return this.f10966g;
    }

    public int d() {
        return this.f10967h;
    }

    public Object e() {
        return this.f10965f;
    }

    public long f() {
        return this.f10968i;
    }

    public b g() {
        return this.f10960a;
    }

    public K0.E h() {
        return this.f10963d;
    }

    public int i() {
        return this.f10964e;
    }

    public synchronized boolean j() {
        return this.f10973n;
    }

    public synchronized void k(boolean z4) {
        this.f10971l = z4 | this.f10971l;
        this.f10972m = true;
        notifyAll();
    }

    public n0 l() {
        C0574a.g(!this.f10970k);
        if (this.f10968i == -9223372036854775807L) {
            C0574a.a(this.f10969j);
        }
        this.f10970k = true;
        this.f10961b.d(this);
        return this;
    }

    public n0 m(Object obj) {
        C0574a.g(!this.f10970k);
        this.f10965f = obj;
        return this;
    }

    public n0 n(int i5) {
        C0574a.g(!this.f10970k);
        this.f10964e = i5;
        return this;
    }
}
