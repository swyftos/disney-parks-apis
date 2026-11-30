package b8;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class q extends e6.g implements k {
    private k e;
    private long f;

    @Override // b8.k
    public long b(int i) {
        return ((k) com.google.common.base.p.s(this.e)).b(i) + this.f;
    }

    @Override // b8.k
    public int c() {
        return ((k) com.google.common.base.p.s(this.e)).c();
    }

    @Override // b8.k
    public int d(long j) {
        return ((k) com.google.common.base.p.s(this.e)).d(j - this.f);
    }

    @Override // b8.k
    public List<y5.a> e(long j) {
        return ((k) com.google.common.base.p.s(this.e)).e(j - this.f);
    }

    public void g() {
        super.g();
        this.e = null;
    }

    public void s(long j, k kVar, long j2) {
        ((e6.g) this).b = j;
        this.e = kVar;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.f = j;
    }
}
