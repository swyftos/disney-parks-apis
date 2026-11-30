package c7;

import com.google.common.base.s;

/* JADX INFO: loaded from: classes13.dex */
public abstract class a extends n {
    public final long k;
    public final long l;
    private c m;
    private int[] n;

    public a(j6.f fVar, j6.j jVar, androidx.media3.common.a aVar, int i, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(fVar, jVar, aVar, i, obj, j, j2, j5);
        this.k = j3;
        this.l = j4;
    }

    public final int g(int i) {
        return ((int[]) s.s(this.n))[i];
    }

    protected final c h() {
        return (c) s.s(this.m);
    }

    public void i(c cVar) {
        this.m = cVar;
        this.n = cVar.a();
    }
}
