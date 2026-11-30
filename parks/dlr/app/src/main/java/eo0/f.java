package eo0;

/* JADX INFO: loaded from: classes34.dex */
public final class f extends eo0.a<f> {

    public static class b extends bo0.d<f, b> {
        public f k() {
            return new f(this);
        }
    }

    public static b H() {
        return new b();
    }

    public int K() {
        return this.b;
    }

    @Override // eo0.a
    public byte[] b() {
        return n();
    }

    @Override // eo0.a, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException(String.format("offset=%,d, length=%,d", Integer.valueOf(i), Integer.valueOf(i2)));
        }
        if (i2 == 0) {
            return;
        }
        D(bArr, i, i2);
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
        w(i);
    }
}
