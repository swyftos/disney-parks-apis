package androidx.media3.exoplayer.offline;

import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    public final DownloadRequest a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final int g;
    final s6.k h;

    public c(DownloadRequest downloadRequest, int i, long j, long j2, long j3, int i2, int i3) {
        this(downloadRequest, i, j, j2, j3, i2, i3, new s6.k());
    }

    public long a() {
        return this.h.a;
    }

    public float b() {
        return this.h.b;
    }

    public boolean c() {
        int i = this.b;
        return i == 3 || i == 4;
    }

    public c(DownloadRequest downloadRequest, int i, long j, long j2, long j3, int i2, int i3, s6.k kVar) {
        p.s(kVar);
        boolean z = false;
        p.d((i3 == 0) == (i != 4));
        if (i2 != 0) {
            if (i != 2 && i != 0) {
                z = true;
            }
            p.d(z);
        }
        this.a = downloadRequest;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = i2;
        this.g = i3;
        this.h = kVar;
    }
}
