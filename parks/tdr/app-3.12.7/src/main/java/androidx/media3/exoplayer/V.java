package androidx.media3.exoplayer;

import M0.C1466a;

/* JADX INFO: compiled from: MediaPeriodInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.r.b f19589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f19592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f19594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f19595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f19596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f19597i;

    V(androidx.media3.exoplayer.source.r.b bVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = true;
        C1466a.a(!z13 || z11);
        C1466a.a(!z12 || z11);
        if (z10 && (z11 || z12 || z13)) {
            z14 = false;
        }
        C1466a.a(z14);
        this.f19589a = bVar;
        this.f19590b = j10;
        this.f19591c = j11;
        this.f19592d = j12;
        this.f19593e = j13;
        this.f19594f = z10;
        this.f19595g = z11;
        this.f19596h = z12;
        this.f19597i = z13;
    }

    public V a(long j10) {
        return j10 == this.f19591c ? this : new V(this.f19589a, this.f19590b, j10, this.f19592d, this.f19593e, this.f19594f, this.f19595g, this.f19596h, this.f19597i);
    }

    public V b(long j10) {
        return j10 == this.f19590b ? this : new V(this.f19589a, j10, this.f19591c, this.f19592d, this.f19593e, this.f19594f, this.f19595g, this.f19596h, this.f19597i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && V.class == obj.getClass()) {
            V v10 = (V) obj;
            if (this.f19590b == v10.f19590b && this.f19591c == v10.f19591c && this.f19592d == v10.f19592d && this.f19593e == v10.f19593e && this.f19594f == v10.f19594f && this.f19595g == v10.f19595g && this.f19596h == v10.f19596h && this.f19597i == v10.f19597i && M0.G.c(this.f19589a, v10.f19589a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f19589a.hashCode()) * 31) + ((int) this.f19590b)) * 31) + ((int) this.f19591c)) * 31) + ((int) this.f19592d)) * 31) + ((int) this.f19593e)) * 31) + (this.f19594f ? 1 : 0)) * 31) + (this.f19595g ? 1 : 0)) * 31) + (this.f19596h ? 1 : 0)) * 31) + (this.f19597i ? 1 : 0);
    }
}
