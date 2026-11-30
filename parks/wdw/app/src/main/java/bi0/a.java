package bi0;

import com.newrelic.agent.android.api.v1.Defaults;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    ByteBuffer a;
    int b;
    int c;
    int[] d;
    int e;
    boolean f;
    boolean g;
    int h;
    int[] i;
    int j;
    int k;
    boolean l;
    AbstractC0000a m;
    final c n;

    /* JADX INFO: renamed from: bi0.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0000a {
        public abstract ByteBuffer a(int i);

        public void b(ByteBuffer byteBuffer) {
        }
    }

    public static final class b extends AbstractC0000a {
        public static final b a = new b();

        @Override // bi0.a.AbstractC0000a
        public ByteBuffer a(int i) {
            return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    public a(int i, AbstractC0000a abstractC0000a, ByteBuffer byteBuffer, c cVar) {
        this.c = 1;
        this.d = null;
        this.e = 0;
        this.f = false;
        this.g = false;
        this.i = new int[16];
        this.j = 0;
        this.k = 0;
        this.l = false;
        i = i <= 0 ? 1 : i;
        this.b = i;
        this.m = abstractC0000a;
        if (byteBuffer != null) {
            this.a = byteBuffer;
            byteBuffer.clear();
            this.a.order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.a = abstractC0000a.a(i);
        }
        this.n = cVar;
    }

    static ByteBuffer u(ByteBuffer byteBuffer, AbstractC0000a abstractC0000a) {
        int iCapacity = byteBuffer.capacity();
        if (((-1073741824) & iCapacity) != 0) {
            throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
        }
        int i = iCapacity == 0 ? 1 : iCapacity << 1;
        byteBuffer.position(0);
        ByteBuffer byteBufferA = abstractC0000a.a(i);
        byteBufferA.position(i - iCapacity);
        byteBufferA.put(byteBuffer);
        return byteBufferA;
    }

    public void A(byte b2) {
        ByteBuffer byteBuffer = this.a;
        int i = this.b - 1;
        this.b = i;
        byteBuffer.put(i, b2);
    }

    public void B(double d) {
        ByteBuffer byteBuffer = this.a;
        int i = this.b - 8;
        this.b = i;
        byteBuffer.putDouble(i, d);
    }

    public void C(int i) {
        ByteBuffer byteBuffer = this.a;
        int i2 = this.b - 4;
        this.b = i2;
        byteBuffer.putInt(i2, i);
    }

    public void D(long j) {
        ByteBuffer byteBuffer = this.a;
        int i = this.b - 8;
        this.b = i;
        byteBuffer.putLong(i, j);
    }

    public void E(short s) {
        ByteBuffer byteBuffer = this.a;
        int i = this.b - 2;
        this.b = i;
        byteBuffer.putShort(i, s);
    }

    public void F(int i, int i2) {
        int iCapacity = this.a.capacity() - i;
        if (this.a.getShort((iCapacity - this.a.getInt(iCapacity)) + i2) != 0) {
            return;
        }
        throw new AssertionError("FlatBuffers: field " + i2 + " must be set");
    }

    public void G(int i) {
        this.d[i] = w();
    }

    public void H(int i) {
        v();
        int[] iArr = this.d;
        if (iArr == null || iArr.length < i) {
            this.d = new int[i];
        }
        this.e = i;
        Arrays.fill(this.d, 0, i, 0);
        this.f = true;
        this.h = w();
    }

    public void I(int i, int i2, int i3) {
        v();
        this.k = i2;
        int i4 = i * i2;
        y(4, i4);
        y(i3, i4);
        this.f = true;
    }

    public void a(int i, boolean z, boolean z2) {
        if (this.l || z != z2) {
            b(z);
            G(i);
        }
    }

    public void b(boolean z) {
        y(1, 0);
        z(z);
    }

    public void c(byte b2) {
        y(1, 0);
        A(b2);
    }

    public void d(int i, byte b2, int i2) {
        if (this.l || b2 != i2) {
            c(b2);
            G(i);
        }
    }

    public void e(double d) {
        y(8, 0);
        B(d);
    }

    public void f(int i, double d, double d2) {
        if (this.l || d != d2) {
            e(d);
            G(i);
        }
    }

    public void g(int i) {
        y(4, 0);
        C(i);
    }

    public void h(int i, int i2, int i3) {
        if (this.l || i2 != i3) {
            g(i2);
            G(i);
        }
    }

    public void i(int i, long j, long j2) {
        if (this.l || j != j2) {
            j(j);
            G(i);
        }
    }

    public void j(long j) {
        y(8, 0);
        D(j);
    }

    public void k(int i) {
        y(4, 0);
        C((w() - i) + 4);
    }

    public void l(int i, int i2, int i3) {
        if (this.l || i2 != i3) {
            k(i2);
            G(i);
        }
    }

    public void m(short s) {
        y(2, 0);
        E(s);
    }

    public int n(CharSequence charSequence) {
        int iC = this.n.c(charSequence);
        c((byte) 0);
        I(1, iC, 1);
        ByteBuffer byteBuffer = this.a;
        int i = this.b - iC;
        this.b = i;
        byteBuffer.position(i);
        this.n.b(charSequence, this.a);
        return q();
    }

    public ByteBuffer o() {
        t();
        return this.a;
    }

    public int p() {
        int i;
        if (this.d == null || !this.f) {
            throw new AssertionError("FlatBuffers: endObject called without startObject");
        }
        g(0);
        int iW = w();
        int i2 = this.e - 1;
        while (i2 >= 0 && this.d[i2] == 0) {
            i2--;
        }
        for (int i3 = i2; i3 >= 0; i3--) {
            int i4 = this.d[i3];
            m((short) (i4 != 0 ? iW - i4 : 0));
        }
        m((short) (iW - this.h));
        m((short) ((i2 + 3) * 2));
        int i5 = 0;
        loop2: while (true) {
            if (i5 >= this.j) {
                i = 0;
                break;
            }
            int iCapacity = this.a.capacity() - this.i[i5];
            int i6 = this.b;
            short s = this.a.getShort(iCapacity);
            if (s == this.a.getShort(i6)) {
                int i7 = 2;
                while (true) {
                    if (i7 >= s) {
                        i = this.i[i5];
                        break loop2;
                    }
                    if (this.a.getShort(iCapacity + i7) != this.a.getShort(i6 + i7)) {
                        break;
                    }
                    i7 += 2;
                }
            }
            i5++;
        }
        if (i != 0) {
            int iCapacity2 = this.a.capacity() - iW;
            this.b = iCapacity2;
            this.a.putInt(iCapacity2, i - iW);
        } else {
            int i8 = this.j;
            int[] iArr = this.i;
            if (i8 == iArr.length) {
                this.i = Arrays.copyOf(iArr, i8 * 2);
            }
            int[] iArr2 = this.i;
            int i9 = this.j;
            this.j = i9 + 1;
            iArr2[i9] = w();
            ByteBuffer byteBuffer = this.a;
            byteBuffer.putInt(byteBuffer.capacity() - iW, w() - iW);
        }
        this.f = false;
        return iW;
    }

    public int q() {
        if (!this.f) {
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        this.f = false;
        C(this.k);
        return w();
    }

    public void r(int i) {
        s(i, false);
    }

    protected void s(int i, boolean z) {
        y(this.c, (z ? 4 : 0) + 4);
        k(i);
        if (z) {
            g(this.a.capacity() - this.b);
        }
        this.a.position(this.b);
        this.g = true;
    }

    public void t() {
        if (!this.g) {
            throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
    }

    public void v() {
        if (this.f) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
    }

    public int w() {
        return this.a.capacity() - this.b;
    }

    public void x(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            ByteBuffer byteBuffer = this.a;
            int i3 = this.b - 1;
            this.b = i3;
            byteBuffer.put(i3, (byte) 0);
        }
    }

    public void y(int i, int i2) {
        if (i > this.c) {
            this.c = i;
        }
        int i3 = ((~((this.a.capacity() - this.b) + i2)) + 1) & (i - 1);
        while (this.b < i3 + i + i2) {
            int iCapacity = this.a.capacity();
            ByteBuffer byteBuffer = this.a;
            ByteBuffer byteBufferU = u(byteBuffer, this.m);
            this.a = byteBufferU;
            if (byteBuffer != byteBufferU) {
                this.m.b(byteBuffer);
            }
            this.b += this.a.capacity() - iCapacity;
        }
        x(i3);
    }

    public void z(boolean z) {
        ByteBuffer byteBuffer = this.a;
        int i = this.b - 1;
        this.b = i;
        byteBuffer.put(i, z ? (byte) 1 : (byte) 0);
    }

    public a(int i) {
        this(i, b.a, null, c.d());
    }

    public a() {
        this(Defaults.RESPONSE_BODY_LIMIT);
    }
}
