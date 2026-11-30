package y7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class w {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final androidx.media3.common.a g;
    public final int h;
    public final long[] i;
    public final long[] j;
    public final int k;
    private final x[] l;

    public w(int i, int i2, long j, long j2, long j3, long j4, androidx.media3.common.a aVar, int i3, x[] xVarArr, int i4, long[] jArr, long[] jArr2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = aVar;
        this.h = i3;
        this.l = xVarArr;
        this.k = i4;
        this.i = jArr;
        this.j = jArr2;
    }

    public w a(androidx.media3.common.a aVar) {
        return new w(this.a, this.b, this.c, this.d, this.e, this.f, aVar, this.h, this.l, this.k, this.i, this.j);
    }

    public x b(int i) {
        x[] xVarArr = this.l;
        if (xVarArr == null) {
            return null;
        }
        return xVarArr[i];
    }
}
