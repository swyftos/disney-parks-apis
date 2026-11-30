package c7;

import com.google.common.base.s;

/* JADX INFO: loaded from: classes13.dex */
public abstract class n extends f {
    public final long j;

    public n(j6.f fVar, j6.j jVar, androidx.media3.common.a aVar, int i, Object obj, long j, long j2, long j3) {
        super(fVar, jVar, 1, aVar, i, obj, j, j2);
        s.s(aVar);
        this.j = j3;
    }

    public long e() {
        long j = this.j;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public abstract boolean f();
}
