package p068f1;

import M0.G;
import M0.m;
import M0.v;

/* JADX INFO: compiled from: AviStreamHeaderChunk.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33255f;

    private d(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f33250a = i10;
        this.f33251b = i11;
        this.f33252c = i12;
        this.f33253d = i13;
        this.f33254e = i14;
        this.f33255f = i15;
    }

    public static d c(v vVar) {
        int iU = vVar.u();
        vVar.V(12);
        int iU2 = vVar.u();
        int iU3 = vVar.u();
        int iU4 = vVar.u();
        vVar.V(4);
        int iU5 = vVar.u();
        int iU6 = vVar.u();
        vVar.V(8);
        return new d(iU, iU2, iU3, iU4, iU5, iU6);
    }

    public long a() {
        return G.U0(this.f33254e, ((long) this.f33252c) * 1000000, this.f33253d);
    }

    public int b() {
        int i10 = this.f33250a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        m.h("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f33250a));
        return -1;
    }

    @Override // p068f1.a
    public int getType() {
        return 1752331379;
    }
}
