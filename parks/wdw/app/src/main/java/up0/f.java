package up0;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends up0.a<f> {

    public static class b extends rp0.d<f, b> {
        public f k() {
            return new f(this);
        }
    }

    public static b K() {
        return new b();
    }

    public int M() {
        return this.b;
    }

    @Override // up0.a
    public byte[] b() {
        return n();
    }

    @Override // up0.a, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException(String.format("offset=%,d, length=%,d", Integer.valueOf(i), Integer.valueOf(i2)));
        }
        if (i2 == 0) {
            return;
        }
        H(bArr, i, i2);
    }

    private f(b bVar) {
        this(bVar.g());
    }

    @Deprecated
    public f(int i) {
        if (i >= 0) {
            a(i);
            return;
        }
        throw new IllegalArgumentException("Negative initial size: " + i);
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        F(i);
    }
}
