package bi0;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static final ThreadLocal<Charset> f = new a();
    protected int a;
    protected ByteBuffer b;
    protected int c;
    protected int d;
    c e = c.d();

    static class a extends ThreadLocal<Charset> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Charset initialValue() {
            return Charset.forName("UTF-8");
        }
    }

    protected int a(int i) {
        return i + this.b.getInt(i);
    }

    protected int b(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }

    protected String c(int i) {
        int i2 = i + this.b.getInt(i);
        return this.e.a(this.b, i2 + 4, this.b.getInt(i2));
    }

    protected int d(int i) {
        int i2 = i + this.a;
        return i2 + this.b.getInt(i2) + 4;
    }

    protected int e(int i) {
        int i2 = i + this.a;
        return this.b.getInt(i2 + this.b.getInt(i2));
    }
}
