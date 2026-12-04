package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.n;
import androidx.camera.core.q;
import java.util.concurrent.Executor;
import p112x.S;

/* JADX INFO: compiled from: SafeCloseImageReaderProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class q implements S {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S f7631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Surface f7632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e.a f7633f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7628a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7629b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7630c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e.a f7634g = new e.a() { // from class: u.b0
        @Override // androidx.camera.core.e.a
        public final void b(n nVar) {
            q.k(this.f19984a, nVar);
        }
    };

    public q(S s5) {
        this.f7631d = s5;
        this.f7632e = s5.a();
    }

    public static /* synthetic */ void b(q qVar, S.a aVar, S s5) {
        qVar.getClass();
        aVar.a(qVar);
    }

    public static /* synthetic */ void k(q qVar, n nVar) {
        e.a aVar;
        synchronized (qVar.f7628a) {
            try {
                int i5 = qVar.f7629b - 1;
                qVar.f7629b = i5;
                if (qVar.f7630c && i5 == 0) {
                    qVar.close();
                }
                aVar = qVar.f7633f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.b(nVar);
        }
    }

    private n o(n nVar) {
        if (nVar == null) {
            return null;
        }
        this.f7629b++;
        s sVar = new s(nVar);
        sVar.a(this.f7634g);
        return sVar;
    }

    @Override // p112x.S
    public Surface a() {
        Surface surfaceA;
        synchronized (this.f7628a) {
            surfaceA = this.f7631d.a();
        }
        return surfaceA;
    }

    @Override // p112x.S
    public n c() {
        n nVarO;
        synchronized (this.f7628a) {
            nVarO = o(this.f7631d.c());
        }
        return nVarO;
    }

    @Override // p112x.S
    public void close() {
        synchronized (this.f7628a) {
            try {
                Surface surface = this.f7632e;
                if (surface != null) {
                    surface.release();
                }
                this.f7631d.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p112x.S
    public int d() {
        int iD;
        synchronized (this.f7628a) {
            iD = this.f7631d.d();
        }
        return iD;
    }

    @Override // p112x.S
    public void e() {
        synchronized (this.f7628a) {
            this.f7631d.e();
        }
    }

    @Override // p112x.S
    public void f(final S.a aVar, Executor executor) {
        synchronized (this.f7628a) {
            this.f7631d.f(new S.a() { // from class: u.a0
                @Override // x.S.a
                public final void a(S s5) {
                    q.b(this.f19980a, aVar, s5);
                }
            }, executor);
        }
    }

    @Override // p112x.S
    public int g() {
        int iG;
        synchronized (this.f7628a) {
            iG = this.f7631d.g();
        }
        return iG;
    }

    @Override // p112x.S
    public int h() {
        int iH;
        synchronized (this.f7628a) {
            iH = this.f7631d.h();
        }
        return iH;
    }

    @Override // p112x.S
    public n i() {
        n nVarO;
        synchronized (this.f7628a) {
            nVarO = o(this.f7631d.i());
        }
        return nVarO;
    }

    @Override // p112x.S
    public int j() {
        int iJ;
        synchronized (this.f7628a) {
            iJ = this.f7631d.j();
        }
        return iJ;
    }

    public int l() {
        int iH;
        synchronized (this.f7628a) {
            iH = this.f7631d.h() - this.f7629b;
        }
        return iH;
    }

    public void m() {
        synchronized (this.f7628a) {
            try {
                this.f7630c = true;
                this.f7631d.e();
                if (this.f7629b == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(e.a aVar) {
        synchronized (this.f7628a) {
            this.f7633f = aVar;
        }
    }
}
