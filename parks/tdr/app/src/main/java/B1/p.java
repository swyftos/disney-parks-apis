package B1;

import N0.C0574a;
import java.util.List;

/* JADX INFO: compiled from: SubtitleOutputBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class p extends Q0.e implements k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f185f;

    @Override // B1.k
    public int a(long j5) {
        return ((k) C0574a.e(this.f184e)).a(j5 - this.f185f);
    }

    @Override // B1.k
    public List<M0.a> b(long j5) {
        return ((k) C0574a.e(this.f184e)).b(j5 - this.f185f);
    }

    @Override // B1.k
    public long g(int i5) {
        return ((k) C0574a.e(this.f184e)).g(i5) + this.f185f;
    }

    @Override // B1.k
    public int i() {
        return ((k) C0574a.e(this.f184e)).i();
    }

    @Override // Q0.e, Q0.a
    public void k() {
        super.k();
        this.f184e = null;
    }

    public void t(long j5, k kVar, long j6) {
        this.f3742b = j5;
        this.f184e = kVar;
        if (j6 != Long.MAX_VALUE) {
            j5 = j6;
        }
        this.f185f = j5;
    }
}
