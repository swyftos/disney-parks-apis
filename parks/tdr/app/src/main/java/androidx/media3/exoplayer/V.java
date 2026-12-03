package androidx.media3.exoplayer;

import N0.C0574a;

/* JADX INFO: compiled from: MediaPeriodInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.r.b f10237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f10245i;

    V(androidx.media3.exoplayer.source.r.b bVar, long j5, long j6, long j7, long j8, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8 = true;
        C0574a.a(!z7 || z5);
        C0574a.a(!z6 || z5);
        if (z4 && (z5 || z6 || z7)) {
            z8 = false;
        }
        C0574a.a(z8);
        this.f10237a = bVar;
        this.f10238b = j5;
        this.f10239c = j6;
        this.f10240d = j7;
        this.f10241e = j8;
        this.f10242f = z4;
        this.f10243g = z5;
        this.f10244h = z6;
        this.f10245i = z7;
    }

    public V a(long j5) {
        return j5 == this.f10239c ? this : new V(this.f10237a, this.f10238b, j5, this.f10240d, this.f10241e, this.f10242f, this.f10243g, this.f10244h, this.f10245i);
    }

    public V b(long j5) {
        return j5 == this.f10238b ? this : new V(this.f10237a, j5, this.f10239c, this.f10240d, this.f10241e, this.f10242f, this.f10243g, this.f10244h, this.f10245i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && V.class == obj.getClass()) {
            V v4 = (V) obj;
            if (this.f10238b == v4.f10238b && this.f10239c == v4.f10239c && this.f10240d == v4.f10240d && this.f10241e == v4.f10241e && this.f10242f == v4.f10242f && this.f10243g == v4.f10243g && this.f10244h == v4.f10244h && this.f10245i == v4.f10245i && N0.G.c(this.f10237a, v4.f10237a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f10237a.hashCode()) * 31) + ((int) this.f10238b)) * 31) + ((int) this.f10239c)) * 31) + ((int) this.f10240d)) * 31) + ((int) this.f10241e)) * 31) + (this.f10242f ? 1 : 0)) * 31) + (this.f10243g ? 1 : 0)) * 31) + (this.f10244h ? 1 : 0)) * 31) + (this.f10245i ? 1 : 0);
    }
}
