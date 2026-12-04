package p117y;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: ExifAttribute.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Charset f21415e = StandardCharsets.US_ASCII;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String[] f21416f = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int[] f21417g = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final byte[] f21418h = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f21422d;

    g(int i5, int i6, byte[] bArr) {
        this(i5, i6, -1L, bArr);
    }

    public static g a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new g(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(f21415e);
        return new g(1, bytes.length, bytes);
    }

    public static g b(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f21417g[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d5 : dArr) {
            byteBufferWrap.putDouble(d5);
        }
        return new g(12, dArr.length, byteBufferWrap.array());
    }

    public static g c(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f21417g[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i5 : iArr) {
            byteBufferWrap.putInt(i5);
        }
        return new g(9, iArr.length, byteBufferWrap.array());
    }

    public static g d(k[] kVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f21417g[10] * kVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (k kVar : kVarArr) {
            byteBufferWrap.putInt((int) kVar.b());
            byteBufferWrap.putInt((int) kVar.a());
        }
        return new g(10, kVarArr.length, byteBufferWrap.array());
    }

    public static g e(String str) {
        byte[] bytes = (str + (char) 0).getBytes(f21415e);
        return new g(2, bytes.length, bytes);
    }

    public static g f(long j5, ByteOrder byteOrder) {
        return g(new long[]{j5}, byteOrder);
    }

    public static g g(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f21417g[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j5 : jArr) {
            byteBufferWrap.putInt((int) j5);
        }
        return new g(4, jArr.length, byteBufferWrap.array());
    }

    public static g h(k[] kVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f21417g[5] * kVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (k kVar : kVarArr) {
            byteBufferWrap.putInt((int) kVar.b());
            byteBufferWrap.putInt((int) kVar.a());
        }
        return new g(5, kVarArr.length, byteBufferWrap.array());
    }

    public static g i(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f21417g[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i5 : iArr) {
            byteBufferWrap.putShort((short) i5);
        }
        return new g(3, iArr.length, byteBufferWrap.array());
    }

    public int j() {
        return f21417g[this.f21419a] * this.f21420b;
    }

    public String toString() {
        return "(" + f21416f[this.f21419a] + ", data length:" + this.f21422d.length + ")";
    }

    g(int i5, int i6, long j5, byte[] bArr) {
        this.f21419a = i5;
        this.f21420b = i6;
        this.f21421c = j5;
        this.f21422d = bArr;
    }
}
