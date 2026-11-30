package a7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class n extends f {
    public final long j;

    public n(c6.g gVar, c6.k kVar, androidx.media3.common.a aVar, int i, Object obj, long j, long j2, long j3) {
        super(gVar, kVar, 1, aVar, i, obj, j, j2);
        com.google.common.base.p.s(aVar);
        this.j = j3;
    }

    public long g() {
        long j = this.j;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public abstract boolean h();
}
