package f6;

import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m0 implements f0 {
    private final z5.i a;
    private boolean b;
    private long c;
    private long d;
    private x5.y e = x5.y.d;

    public m0(z5.i iVar) {
        this.a = iVar;
    }

    public void a(long j) {
        this.c = j;
        if (this.b) {
            this.d = this.a.elapsedRealtime();
        }
    }

    @Override // f6.f0
    public void b(x5.y yVar) {
        if (this.b) {
            a(h());
        }
        this.e = yVar;
    }

    @Override // f6.f0
    public x5.y c() {
        return this.e;
    }

    public void d() {
        if (this.b) {
            return;
        }
        this.d = this.a.elapsedRealtime();
        this.b = true;
    }

    public void e() {
        if (this.b) {
            a(h());
            this.b = false;
        }
    }

    @Override // f6.f0
    public long h() {
        long j = this.c;
        if (!this.b) {
            return j;
        }
        long jElapsedRealtime = this.a.elapsedRealtime() - this.d;
        x5.y yVar = this.e;
        return j + (yVar.a == 1.0f ? t0.U0(jElapsedRealtime) : yVar.a(jElapsedRealtime));
    }
}
