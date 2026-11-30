package bo0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class f extends bo0.a<f> {

    public static class b extends yn0.d<f, b> {
        public f k() {
            return new f(this);
        }
    }

    public static b s() {
        return new b();
    }

    @Override // bo0.a
    public byte[] b() {
        return f();
    }

    @Override // bo0.a, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException(String.format("offset=%,d, length=%,d", Integer.valueOf(i), Integer.valueOf(i2)));
        }
        if (i2 == 0) {
            return;
        }
        q(bArr, i, i2);
    }

    public int y() {
        return this.b;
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
        l(i);
    }
}
