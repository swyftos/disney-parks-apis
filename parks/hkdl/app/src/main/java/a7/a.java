package a7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class a extends n {
    public final long k;
    public final long l;
    private c m;
    private int[] n;

    public a(c6.g gVar, c6.k kVar, androidx.media3.common.a aVar, int i, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(gVar, kVar, aVar, i, obj, j, j2, j5);
        this.k = j3;
        this.l = j4;
    }

    public final int i(int i) {
        return ((int[]) com.google.common.base.p.s(this.n))[i];
    }

    protected final c j() {
        return (c) com.google.common.base.p.s(this.m);
    }

    public void k(c cVar) {
        this.m = cVar;
        this.n = cVar.a();
    }
}
