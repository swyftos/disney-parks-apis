package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.n;
import androidx.camera.core.q;
import java.util.concurrent.Executor;
import p300x.S;

/* JADX INFO: compiled from: SafeCloseImageReaderProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class q implements S {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S f16983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Surface f16984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e.a f16985f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f16980a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16981b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16982c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e.a f16986g = new e.a() { // from class: u.b0
        @Override // androidx.camera.core.e.a
        public final void b(n nVar) {
            q.k(this.f54665a, nVar);
        }
    };

    public q(S s10) {
        this.f16983d = s10;
        this.f16984e = s10.a();
    }

    public static /* synthetic */ void b(q qVar, S.a aVar, S s10) {
        qVar.getClass();
        aVar.a(qVar);
    }

    public static /* synthetic */ void k(q qVar, n nVar) {
        e.a aVar;
        synchronized (qVar.f16980a) {
            try {
                int i10 = qVar.f16981b - 1;
                qVar.f16981b = i10;
                if (qVar.f16982c && i10 == 0) {
                    qVar.close();
                }
                aVar = qVar.f16985f;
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
        this.f16981b++;
        s sVar = new s(nVar);
        sVar.a(this.f16986g);
        return sVar;
    }

    @Override // p300x.S
    public Surface a() {
        Surface surfaceA;
        synchronized (this.f16980a) {
            surfaceA = this.f16983d.a();
        }
        return surfaceA;
    }

    @Override // p300x.S
    public n c() {
        n nVarO;
        synchronized (this.f16980a) {
            nVarO = o(this.f16983d.c());
        }
        return nVarO;
    }

    @Override // p300x.S
    public void close() {
        synchronized (this.f16980a) {
            try {
                Surface surface = this.f16984e;
                if (surface != null) {
                    surface.release();
                }
                this.f16983d.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p300x.S
    public int d() {
        int iD;
        synchronized (this.f16980a) {
            iD = this.f16983d.d();
        }
        return iD;
    }

    @Override // p300x.S
    public void e() {
        synchronized (this.f16980a) {
            this.f16983d.e();
        }
    }

    @Override // p300x.S
    public void f(final S.a aVar, Executor executor) {
        synchronized (this.f16980a) {
            this.f16983d.f(new S.a() { // from class: u.a0
                @Override // x.S.a
                public final void a(S s10) {
                    q.b(this.f54661a, aVar, s10);
                }
            }, executor);
        }
    }

    @Override // p300x.S
    public int g() {
        int iG;
        synchronized (this.f16980a) {
            iG = this.f16983d.g();
        }
        return iG;
    }

    @Override // p300x.S
    public int h() {
        int iH;
        synchronized (this.f16980a) {
            iH = this.f16983d.h();
        }
        return iH;
    }

    @Override // p300x.S
    public n i() {
        n nVarO;
        synchronized (this.f16980a) {
            nVarO = o(this.f16983d.i());
        }
        return nVarO;
    }

    @Override // p300x.S
    public int j() {
        int iJ;
        synchronized (this.f16980a) {
            iJ = this.f16983d.j();
        }
        return iJ;
    }

    public int l() {
        int iH;
        synchronized (this.f16980a) {
            iH = this.f16983d.h() - this.f16981b;
        }
        return iH;
    }

    public void m() {
        synchronized (this.f16980a) {
            try {
                this.f16982c = true;
                this.f16983d.e();
                if (this.f16981b == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(e.a aVar) {
        synchronized (this.f16980a) {
            this.f16985f = aVar;
        }
    }
}
