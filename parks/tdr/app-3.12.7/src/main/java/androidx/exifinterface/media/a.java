package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: ExifInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static SimpleDateFormat f18493T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private static SimpleDateFormat f18494U;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final d[] f18498Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final d[] f18499Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final d[] f18500a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final d[] f18501b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final d[] f18502c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final d f18503d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final d[] f18504e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final d[] f18505f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final d[] f18506g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final d[] f18507h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    static final d[][] f18508i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final d[] f18509j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final HashMap<Integer, d>[] f18510k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final HashMap<String, d>[] f18511l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final HashSet<String> f18512m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final HashMap<Integer, Integer> f18513n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    static final Charset f18514o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    static final byte[] f18515p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final byte[] f18516q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final Pattern f18517r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final Pattern f18518s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final Pattern f18519t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Pattern f18521u0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDescriptor f18528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f18529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, c>[] f18532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set<Integer> f18533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteOrder f18534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f18535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f18536j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f18537k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f18538l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f18539m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f18540n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f18541o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f18542p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f18543q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f18544r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f18545s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f18546t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final boolean f18520u = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final List<Integer> f18522v = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final List<Integer> f18523w = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f18524x = {8, 8, 8};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f18525y = {4};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f18526z = {8};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    static final byte[] f18474A = {-1, -40, -1};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final byte[] f18475B = {102, 116, 121, 112};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final byte[] f18476C = {109, 105, 102, 49};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final byte[] f18477D = {104, 101, 105, 99};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final byte[] f18478E = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final byte[] f18479F = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final byte[] f18480G = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final byte[] f18481H = {101, 88, 73, 102};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final byte[] f18482I = {73, 72, 68, 82};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final byte[] f18483J = {73, 69, 78, 68};

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final byte[] f18484K = {82, 73, 70, 70};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final byte[] f18485L = {87, 69, 66, 80};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final byte[] f18486M = {69, 88, 73, 70};

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final byte[] f18487N = {-99, 1, 42};

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final byte[] f18488O = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private static final byte[] f18489P = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static final byte[] f18490Q = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private static final byte[] f18491R = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final byte[] f18492S = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    static final String[] f18495V = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    static final int[] f18496W = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    static final byte[] f18497X = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ByteOrder f18550e = ByteOrder.LITTLE_ENDIAN;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ByteOrder f18551f = ByteOrder.BIG_ENDIAN;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DataInputStream f18552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteOrder f18553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f18554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f18555d;

        b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        }

        public int a() {
            return this.f18554c;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f18552a.available();
        }

        public long c() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        public void h(ByteOrder byteOrder) {
            this.f18553b = byteOrder;
        }

        public void i(int i10) throws IOException {
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i10 - i11;
                int iSkip = (int) this.f18552a.skip(i12);
                if (iSkip <= 0) {
                    if (this.f18555d == null) {
                        this.f18555d = new byte[8192];
                    }
                    iSkip = this.f18552a.read(this.f18555d, 0, Math.min(8192, i12));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i10 + " bytes.");
                    }
                }
                i11 += iSkip;
            }
            this.f18554c += i11;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f18554c++;
            return this.f18552a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f18554c++;
            return this.f18552a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f18554c++;
            int i10 = this.f18552a.read();
            if (i10 >= 0) {
                return (byte) i10;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f18554c += 2;
            return this.f18552a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i10, int i11) throws IOException {
            this.f18554c += i11;
            this.f18552a.readFully(bArr, i10, i11);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f18554c += 4;
            int i10 = this.f18552a.read();
            int i11 = this.f18552a.read();
            int i12 = this.f18552a.read();
            int i13 = this.f18552a.read();
            if ((i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f18553b;
            if (byteOrder == f18550e) {
                return (i13 << 24) + (i12 << 16) + (i11 << 8) + i10;
            }
            if (byteOrder == f18551f) {
                return (i10 << 24) + (i11 << 16) + (i12 << 8) + i13;
            }
            throw new IOException("Invalid byte order: " + this.f18553b);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f18554c += 8;
            int i10 = this.f18552a.read();
            int i11 = this.f18552a.read();
            int i12 = this.f18552a.read();
            int i13 = this.f18552a.read();
            int i14 = this.f18552a.read();
            int i15 = this.f18552a.read();
            int i16 = this.f18552a.read();
            int i17 = this.f18552a.read();
            if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f18553b;
            if (byteOrder == f18550e) {
                return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + (((long) i12) << 16) + (((long) i11) << 8) + ((long) i10);
            }
            if (byteOrder == f18551f) {
                return (((long) i10) << 56) + (((long) i11) << 48) + (((long) i12) << 40) + (((long) i13) << 32) + (((long) i14) << 24) + (((long) i15) << 16) + (((long) i16) << 8) + ((long) i17);
            }
            throw new IOException("Invalid byte order: " + this.f18553b);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i10;
            this.f18554c += 2;
            int i11 = this.f18552a.read();
            int i12 = this.f18552a.read();
            if ((i11 | i12) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f18553b;
            if (byteOrder == f18550e) {
                i10 = (i12 << 8) + i11;
            } else {
                if (byteOrder != f18551f) {
                    throw new IOException("Invalid byte order: " + this.f18553b);
                }
                i10 = (i11 << 8) + i12;
            }
            return (short) i10;
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f18554c += 2;
            return this.f18552a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f18554c++;
            return this.f18552a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f18554c += 2;
            int i10 = this.f18552a.read();
            int i11 = this.f18552a.read();
            if ((i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f18553b;
            if (byteOrder == f18550e) {
                return (i11 << 8) + i10;
            }
            if (byteOrder == f18551f) {
                return (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f18553b);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i10) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        b(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            this.f18553b = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f18552a = dataInputStream;
            dataInputStream.mark(0);
            this.f18554c = 0;
            this.f18553b = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f18552a.read(bArr, i10, i11);
            this.f18554c += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f18554c += bArr.length;
            this.f18552a.readFully(bArr);
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f18556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f18557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f18558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f18559d;

        c(int i10, int i11, byte[] bArr) {
            this(i10, i11, -1L, bArr);
        }

        public static c a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new c(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f18514o0);
            return new c(1, bytes.length, bytes);
        }

        public static c b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f18496W[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d10 : dArr) {
                byteBufferWrap.putDouble(d10);
            }
            return new c(12, dArr.length, byteBufferWrap.array());
        }

        public static c c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f18496W[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putInt(i10);
            }
            return new c(9, iArr.length, byteBufferWrap.array());
        }

        public static c d(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f18496W[10] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f18564a);
                byteBufferWrap.putInt((int) eVar.f18565b);
            }
            return new c(10, eVarArr.length, byteBufferWrap.array());
        }

        public static c e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f18514o0);
            return new c(2, bytes.length, bytes);
        }

        public static c f(long j10, ByteOrder byteOrder) {
            return g(new long[]{j10}, byteOrder);
        }

        public static c g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f18496W[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j10 : jArr) {
                byteBufferWrap.putInt((int) j10);
            }
            return new c(4, jArr.length, byteBufferWrap.array());
        }

        public static c h(e eVar, ByteOrder byteOrder) {
            return i(new e[]{eVar}, byteOrder);
        }

        public static c i(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f18496W[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f18564a);
                byteBufferWrap.putInt((int) eVar.f18565b);
            }
            return new c(5, eVarArr.length, byteBufferWrap.array());
        }

        public static c j(int i10, ByteOrder byteOrder) {
            return k(new int[]{i10}, byteOrder);
        }

        public static c k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f18496W[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i10 : iArr) {
                byteBufferWrap.putShort((short) i10);
            }
            return new c(3, iArr.length, byteBufferWrap.array());
        }

        public double l(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objO instanceof String) {
                return Double.parseDouble((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objO;
            if (eVarArr.length == 1) {
                return eVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int m(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objO instanceof String) {
                return Integer.parseInt((String) objO);
            }
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objO instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objO;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String n(ByteOrder byteOrder) throws Throwable {
            Object objO = o(byteOrder);
            if (objO == null) {
                return null;
            }
            if (objO instanceof String) {
                return (String) objO;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objO instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objO;
            while (i10 < eVarArr.length) {
                sb2.append(eVarArr[i10].f18564a);
                sb2.append('/');
                sb2.append(eVarArr[i10].f18565b);
                i10++;
                if (i10 != eVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Code duplicated, block: B:162:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0030: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:49), block:B:17:0x0030 */
        Object o(ByteOrder byteOrder) throws Throwable {
            b bVar;
            InputStream inputStream;
            byte b10;
            byte b11;
            int length = 0;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(this.f18559d);
                    try {
                        bVar.h(byteOrder);
                        switch (this.f18556a) {
                            case 1:
                            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                                byte[] bArr = this.f18559d;
                                if (bArr.length != 1 || (b10 = bArr[0]) < 0 || b10 > 1) {
                                    String str = new String(bArr, a.f18514o0);
                                    try {
                                        bVar.close();
                                        return str;
                                    } catch (IOException e10) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                        return str;
                                    }
                                }
                                String str2 = new String(new char[]{(char) (b10 + 48)});
                                try {
                                    bVar.close();
                                    return str2;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                    return str2;
                                }
                            case 2:
                            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                                if (this.f18557b >= a.f18497X.length) {
                                    int i10 = 0;
                                    while (true) {
                                        byte[] bArr2 = a.f18497X;
                                        if (i10 >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (this.f18559d[i10] == bArr2[i10]) {
                                            i10++;
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                while (length < this.f18557b && (b11 = this.f18559d[length]) != 0) {
                                    if (b11 >= 32) {
                                        sb2.append((char) b11);
                                    } else {
                                        sb2.append('?');
                                    }
                                    length++;
                                }
                                String string = sb2.toString();
                                try {
                                    bVar.close();
                                    return string;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                    return string;
                                }
                            case 3:
                                int[] iArr = new int[this.f18557b];
                                while (length < this.f18557b) {
                                    iArr[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return iArr;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                    return iArr;
                                }
                            case 4:
                                long[] jArr = new long[this.f18557b];
                                while (length < this.f18557b) {
                                    jArr[length] = bVar.c();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return jArr;
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                    return jArr;
                                }
                            case 5:
                                e[] eVarArr = new e[this.f18557b];
                                while (length < this.f18557b) {
                                    eVarArr[length] = new e(bVar.c(), bVar.c());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return eVarArr;
                                } catch (IOException e15) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                                    return eVarArr;
                                }
                            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                                int[] iArr2 = new int[this.f18557b];
                                while (length < this.f18557b) {
                                    iArr2[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return iArr2;
                                } catch (IOException e16) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                                    return iArr2;
                                }
                            case 9:
                                int[] iArr3 = new int[this.f18557b];
                                while (length < this.f18557b) {
                                    iArr3[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return iArr3;
                                } catch (IOException e17) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                                    return iArr3;
                                }
                            case 10:
                                e[] eVarArr2 = new e[this.f18557b];
                                while (length < this.f18557b) {
                                    eVarArr2[length] = new e(bVar.readInt(), bVar.readInt());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return eVarArr2;
                                } catch (IOException e18) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e18);
                                    return eVarArr2;
                                }
                            case 11:
                                double[] dArr = new double[this.f18557b];
                                while (length < this.f18557b) {
                                    dArr[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return dArr;
                                } catch (IOException e19) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                                    return dArr;
                                }
                            case 12:
                                double[] dArr2 = new double[this.f18557b];
                                while (length < this.f18557b) {
                                    dArr2[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    return dArr2;
                                } catch (IOException e20) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e20);
                                    return dArr2;
                                }
                            default:
                                try {
                                    bVar.close();
                                    return null;
                                } catch (IOException e21) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e21);
                                    return null;
                                }
                        }
                    } catch (IOException e22) {
                        e = e22;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e23) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e23);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e24) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e24);
                        }
                    }
                    throw th;
                }
            } catch (IOException e25) {
                e = e25;
                bVar = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public String toString() {
            return "(" + a.f18495V[this.f18556a] + ", data length:" + this.f18559d.length + ")";
        }

        c(int i10, int i11, long j10, byte[] bArr) {
            this.f18556a = i10;
            this.f18557b = i11;
            this.f18558c = j10;
            this.f18559d = bArr;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f18564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f18565b;

        e(double d10) {
            this((long) (d10 * 10000.0d), 10000L);
        }

        public double a() {
            return this.f18564a / this.f18565b;
        }

        public String toString() {
            return this.f18564a + "/" + this.f18565b;
        }

        e(long j10, long j11) {
            if (j11 == 0) {
                this.f18564a = 0L;
                this.f18565b = 1L;
            } else {
                this.f18564a = j10;
                this.f18565b = j11;
            }
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        f18498Y = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f18499Z = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        f18500a0 = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f18501b0 = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f18502c0 = dVarArr5;
        f18503d0 = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        f18504e0 = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f18505f0 = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        f18506g0 = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        f18507h0 = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        f18508i0 = dVarArr10;
        f18509j0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f18510k0 = new HashMap[dVarArr10.length];
        f18511l0 = new HashMap[dVarArr10.length];
        f18512m0 = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f18513n0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f18514o0 = charsetForName;
        f18515p0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f18516q0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f18493T = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f18494U = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            d[][] dVarArr11 = f18508i0;
            if (i10 >= dVarArr11.length) {
                HashMap<Integer, Integer> map = f18513n0;
                d[] dVarArr12 = f18509j0;
                map.put(Integer.valueOf(dVarArr12[0].f18560a), 5);
                map.put(Integer.valueOf(dVarArr12[1].f18560a), 1);
                map.put(Integer.valueOf(dVarArr12[2].f18560a), 2);
                map.put(Integer.valueOf(dVarArr12[3].f18560a), 3);
                map.put(Integer.valueOf(dVarArr12[4].f18560a), 7);
                map.put(Integer.valueOf(dVarArr12[5].f18560a), 8);
                f18517r0 = Pattern.compile(".*[1-9].*");
                f18518s0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f18519t0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f18521u0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f18510k0[i10] = new HashMap<>();
            f18511l0[i10] = new HashMap<>();
            for (d dVar : dVarArr11[i10]) {
                f18510k0[i10].put(Integer.valueOf(dVar.f18560a), dVar);
                f18511l0[i10].put(dVar.f18561b, dVar);
            }
            i10++;
        }
    }

    public a(String str) throws Throwable {
        d[][] dVarArr = f18508i0;
        this.f18532f = new HashMap[dVarArr.length];
        this.f18533g = new HashSet(dVarArr.length);
        this.f18534h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        w(str);
    }

    private boolean A(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderL = L(bVar2);
                this.f18534h = byteOrderL;
                bVar2.h(byteOrderL);
                short s10 = bVar2.readShort();
                boolean z10 = s10 == 20306 || s10 == 21330;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean B(byte[] bArr) throws IOException {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f18480G;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean C(byte[] bArr) throws IOException {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i10 = 0; i10 < bytes.length; i10++) {
            if (bArr[i10] != bytes[i10]) {
                return false;
            }
        }
        return true;
    }

    private boolean D(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderL = L(bVar2);
                this.f18534h = byteOrderL;
                bVar2.h(byteOrderL);
                boolean z10 = bVar2.readShort() == 85;
                bVar2.close();
                return z10;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean E(FileDescriptor fileDescriptor) {
        try {
            androidx.exifinterface.media.b.a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f18520u) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    private boolean F(HashMap map) throws IOException {
        c cVar;
        int iM;
        c cVar2 = (c) map.get("BitsPerSample");
        if (cVar2 != null) {
            int[] iArr = (int[]) cVar2.o(this.f18534h);
            int[] iArr2 = f18524x;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f18530d == 3 && (cVar = (c) map.get("PhotometricInterpretation")) != null && (((iM = cVar.m(this.f18534h)) == 1 && Arrays.equals(iArr, f18526z)) || (iM == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f18520u) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    private boolean G(HashMap map) throws IOException {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m(this.f18534h) <= 512 && cVar2.m(this.f18534h) <= 512;
    }

    private boolean H(byte[] bArr) throws IOException {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f18484K;
            if (i10 >= bArr2.length) {
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = f18485L;
                    if (i11 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f18484K.length + i11 + 4] != bArr3[i11]) {
                        return false;
                    }
                    i11++;
                }
            } else {
                if (bArr[i10] != bArr2[i10]) {
                    return false;
                }
                i10++;
            }
        }
    }

    private void I(InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i10 = 0; i10 < f18508i0.length; i10++) {
            try {
                try {
                    this.f18532f[i10] = new HashMap<>();
                } catch (IOException | UnsupportedOperationException e10) {
                    boolean z10 = f18520u;
                    if (z10) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e10);
                    }
                    a();
                    if (z10) {
                        K();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                a();
                if (f18520u) {
                    K();
                }
                throw th;
            }
        }
        if (!this.f18531e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f18530d = k(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (S(this.f18530d)) {
            f fVar = new f(inputStream);
            if (this.f18531e) {
                r(fVar);
            } else {
                int i11 = this.f18530d;
                if (i11 == 12) {
                    h(fVar);
                } else if (i11 == 7) {
                    l(fVar);
                } else if (i11 == 10) {
                    q(fVar);
                } else {
                    o(fVar);
                }
            }
            fVar.k(this.f18542p);
            R(fVar);
        } else {
            b bVar = new b(inputStream);
            int i12 = this.f18530d;
            if (i12 == 4) {
                i(bVar, 0, 0);
            } else if (i12 == 13) {
                m(bVar);
            } else if (i12 == 9) {
                n(bVar);
            } else if (i12 == 14) {
                s(bVar);
            }
        }
        a();
        if (f18520u) {
            K();
        }
    }

    private void J(b bVar) throws IOException {
        ByteOrder byteOrderL = L(bVar);
        this.f18534h = byteOrderL;
        bVar.h(byteOrderL);
        int unsignedShort = bVar.readUnsignedShort();
        int i10 = this.f18530d;
        if (i10 != 7 && i10 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i11 = bVar.readInt();
        if (i11 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i11);
        }
        int i12 = i11 - 8;
        if (i12 > 0) {
            bVar.i(i12);
        }
    }

    private void K() {
        for (int i10 = 0; i10 < this.f18532f.length; i10++) {
            Log.d("ExifInterface", "The size of tag group[" + i10 + "]: " + this.f18532f[i10].size());
            for (Map.Entry<String, c> entry : this.f18532f[i10].entrySet()) {
                c value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.n(this.f18534h) + "'");
            }
        }
    }

    private ByteOrder L(b bVar) throws IOException {
        short s10 = bVar.readShort();
        if (s10 == 18761) {
            if (f18520u) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            if (f18520u) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    private void M(byte[] bArr, int i10) throws IOException {
        f fVar = new f(bArr);
        J(fVar);
        N(fVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:113:0x0303  */
    /* JADX WARN: Code duplicated, block: B:140:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0131  */
    /* JADX WARN: Code duplicated, block: B:47:0x0136  */
    /* JADX WARN: Code duplicated, block: B:49:0x013c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0142  */
    /* JADX WARN: Code duplicated, block: B:54:0x015b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0169  */
    /* JADX WARN: Code duplicated, block: B:58:0x0170  */
    /* JADX WARN: Code duplicated, block: B:60:0x0173  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01db  */
    /* JADX WARN: Code duplicated, block: B:71:0x01fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:74:0x0202 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0204  */
    /* JADX WARN: Code duplicated, block: B:77:0x0208  */
    /* JADX WARN: Code duplicated, block: B:82:0x0215  */
    /* JADX WARN: Code duplicated, block: B:83:0x021a  */
    /* JADX WARN: Code duplicated, block: B:84:0x021f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0226  */
    /* JADX WARN: Code duplicated, block: B:89:0x023d  */
    /* JADX WARN: Code duplicated, block: B:91:0x024a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0255 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0257  */
    /* JADX WARN: Code duplicated, block: B:94:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x027b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0294  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c1  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0142, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01db, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x0257, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x027b, please report this as an issue */
    private void N(f fVar, int i10) throws IOException {
        int i11;
        d dVar;
        long j10;
        boolean z10;
        boolean z11;
        d dVar2;
        Integer num;
        int unsignedShort;
        long jC;
        int i12;
        this.f18533g.add(Integer.valueOf(fVar.f18554c));
        short s10 = fVar.readShort();
        if (f18520u) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s10));
        }
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (s11 < s10) {
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i13 = fVar.readInt();
            long jA = ((long) fVar.a()) + 4;
            d dVar3 = f18510k0[i10].get(Integer.valueOf(unsignedShort2));
            boolean z12 = f18520u;
            if (z12) {
                i11 = 4;
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i10), Integer.valueOf(unsignedShort2), dVar3 != null ? dVar3.f18561b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i13)));
            } else {
                i11 = 4;
            }
            if (dVar3 != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f18496W;
                    if (unsignedShort3 < iArr.length) {
                        if (dVar3.a(unsignedShort3)) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = dVar3.f18562c;
                            }
                            dVar = dVar3;
                            j10 = ((long) i13) * ((long) iArr[unsignedShort3]);
                            if (j10 < 0 || j10 > 2147483647L) {
                                if (z12) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i13);
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        } else if (z12) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f18495V[unsignedShort3] + ") is unexpected for tag: " + dVar3.f18561b);
                        }
                    }
                    if (z10) {
                        if (j10 > 4) {
                            i12 = fVar.readInt();
                            if (z12) {
                                Log.d("ExifInterface", "seek to data offset: " + i12);
                            }
                            if (this.f18530d == 7) {
                                dVar2 = dVar;
                                z11 = z12;
                                if ("MakerNote".equals(dVar2.f18561b)) {
                                    this.f18543q = i12;
                                } else if (i10 != 6 && "ThumbnailImage".equals(dVar2.f18561b)) {
                                    this.f18544r = i12;
                                    this.f18545s = i13;
                                    c cVarJ = c.j(6, this.f18534h);
                                    c cVarF = c.f(this.f18544r, this.f18534h);
                                    c cVarF2 = c.f(this.f18545s, this.f18534h);
                                    this.f18532f[i11].put("Compression", cVarJ);
                                    this.f18532f[i11].put("JPEGInterchangeFormat", cVarF);
                                    this.f18532f[i11].put("JPEGInterchangeFormatLength", cVarF2);
                                }
                            } else {
                                z11 = z12;
                                dVar2 = dVar;
                            }
                            fVar.k(i12);
                        } else {
                            z11 = z12;
                            unsignedShort2 = unsignedShort2;
                            i13 = i13;
                            dVar2 = dVar;
                        }
                        num = f18513n0.get(Integer.valueOf(unsignedShort2));
                        if (z11) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == i11) {
                                    jC = fVar.c();
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = fVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = fVar.readInt();
                                } else {
                                    jC = -1;
                                }
                                if (z11) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jC), dVar2.f18561b));
                                }
                                if (jC > 0) {
                                    if (!this.f18533g.contains(Integer.valueOf((int) jC))) {
                                        fVar.k(jC);
                                        N(fVar, num.intValue());
                                    } else if (z11) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jC + ")");
                                    }
                                } else if (z11) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jC);
                                }
                                fVar.k(jA);
                            } else {
                                unsignedShort = fVar.readUnsignedShort();
                            }
                            jC = unsignedShort;
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jC), dVar2.f18561b));
                            }
                            if (jC > 0) {
                                if (!this.f18533g.contains(Integer.valueOf((int) jC))) {
                                    fVar.k(jC);
                                    N(fVar, num.intValue());
                                } else if (z11) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jC + ")");
                                }
                            } else if (z11) {
                                Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jC);
                            }
                            fVar.k(jA);
                        } else {
                            int iA = fVar.a() + this.f18542p;
                            byte[] bArr = new byte[(int) j10];
                            fVar.readFully(bArr);
                            c cVar = new c(unsignedShort3, i13, iA, bArr);
                            this.f18532f[i10].put(dVar2.f18561b, cVar);
                            if ("DNGVersion".equals(dVar2.f18561b)) {
                                this.f18530d = 3;
                            }
                            if (((!"Make".equals(dVar2.f18561b) || "Model".equals(dVar2.f18561b)) && cVar.n(this.f18534h).contains("PENTAX")) || ("Compression".equals(dVar2.f18561b) && cVar.m(this.f18534h) == 65535)) {
                                this.f18530d = 8;
                            }
                            if (fVar.a() != jA) {
                                fVar.k(jA);
                            }
                        }
                    } else {
                        fVar.k(jA);
                    }
                    s11 = (short) (s11 + 1);
                    s10 = s10;
                }
                dVar = dVar3;
                if (z12) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j10 = 0;
                z10 = false;
                if (z10) {
                    fVar.k(jA);
                } else {
                    if (j10 > 4) {
                        i12 = fVar.readInt();
                        if (z12) {
                            Log.d("ExifInterface", "seek to data offset: " + i12);
                        }
                        if (this.f18530d == 7) {
                            dVar2 = dVar;
                            z11 = z12;
                            if ("MakerNote".equals(dVar2.f18561b)) {
                                this.f18543q = i12;
                            } else if (i10 != 6) {
                            }
                        } else {
                            z11 = z12;
                            dVar2 = dVar;
                        }
                        fVar.k(i12);
                    } else {
                        z11 = z12;
                        unsignedShort2 = unsignedShort2;
                        i13 = i13;
                        dVar2 = dVar;
                    }
                    num = f18513n0.get(Integer.valueOf(unsignedShort2));
                    if (z11) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == i11) {
                                jC = fVar.c();
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = fVar.readInt();
                            } else {
                                unsignedShort = fVar.readShort();
                            }
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jC), dVar2.f18561b));
                            }
                            if (jC > 0) {
                                if (!this.f18533g.contains(Integer.valueOf((int) jC))) {
                                    fVar.k(jC);
                                    N(fVar, num.intValue());
                                } else if (z11) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jC + ")");
                                }
                            } else if (z11) {
                                Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jC);
                            }
                            fVar.k(jA);
                        } else {
                            unsignedShort = fVar.readUnsignedShort();
                        }
                        jC = unsignedShort;
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jC), dVar2.f18561b));
                        }
                        if (jC > 0) {
                            if (!this.f18533g.contains(Integer.valueOf((int) jC))) {
                                fVar.k(jC);
                                N(fVar, num.intValue());
                            } else if (z11) {
                                Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jC + ")");
                            }
                        } else if (z11) {
                            Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jC);
                        }
                        fVar.k(jA);
                    } else {
                        int iA2 = fVar.a() + this.f18542p;
                        byte[] bArr2 = new byte[(int) j10];
                        fVar.readFully(bArr2);
                        c cVar2 = new c(unsignedShort3, i13, iA2, bArr2);
                        this.f18532f[i10].put(dVar2.f18561b, cVar2);
                        if ("DNGVersion".equals(dVar2.f18561b)) {
                            this.f18530d = 3;
                        }
                        if (!"Make".equals(dVar2.f18561b)) {
                        }
                        this.f18530d = 8;
                        if (fVar.a() != jA) {
                            fVar.k(jA);
                        }
                    }
                }
                s11 = (short) (s11 + 1);
                s10 = s10;
            } else if (z12) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            dVar = dVar3;
            j10 = 0;
            z10 = false;
            if (z10) {
                fVar.k(jA);
            } else {
                if (j10 > 4) {
                    i12 = fVar.readInt();
                    if (z12) {
                        Log.d("ExifInterface", "seek to data offset: " + i12);
                    }
                    if (this.f18530d == 7) {
                        dVar2 = dVar;
                        z11 = z12;
                        if ("MakerNote".equals(dVar2.f18561b)) {
                            this.f18543q = i12;
                        } else if (i10 != 6) {
                        }
                    } else {
                        z11 = z12;
                        dVar2 = dVar;
                    }
                    fVar.k(i12);
                } else {
                    z11 = z12;
                    unsignedShort2 = unsignedShort2;
                    i13 = i13;
                    dVar2 = dVar;
                }
                num = f18513n0.get(Integer.valueOf(unsignedShort2));
                if (z11) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i11) {
                            jC = fVar.c();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = fVar.readInt();
                        } else {
                            unsignedShort = fVar.readShort();
                        }
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jC), dVar2.f18561b));
                        }
                        if (jC > 0) {
                            if (!this.f18533g.contains(Integer.valueOf((int) jC))) {
                                fVar.k(jC);
                                N(fVar, num.intValue());
                            } else if (z11) {
                                Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jC + ")");
                            }
                        } else if (z11) {
                            Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jC);
                        }
                        fVar.k(jA);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    jC = unsignedShort;
                    if (z11) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jC), dVar2.f18561b));
                    }
                    if (jC > 0) {
                        if (!this.f18533g.contains(Integer.valueOf((int) jC))) {
                            fVar.k(jC);
                            N(fVar, num.intValue());
                        } else if (z11) {
                            Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jC + ")");
                        }
                    } else if (z11) {
                        Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + jC);
                    }
                    fVar.k(jA);
                } else {
                    int iA3 = fVar.a() + this.f18542p;
                    byte[] bArr3 = new byte[(int) j10];
                    fVar.readFully(bArr3);
                    c cVar3 = new c(unsignedShort3, i13, iA3, bArr3);
                    this.f18532f[i10].put(dVar2.f18561b, cVar3);
                    if ("DNGVersion".equals(dVar2.f18561b)) {
                        this.f18530d = 3;
                    }
                    if (!"Make".equals(dVar2.f18561b)) {
                    }
                    this.f18530d = 8;
                    if (fVar.a() != jA) {
                        fVar.k(jA);
                    }
                }
            }
            s11 = (short) (s11 + 1);
            s10 = s10;
        }
        int i14 = fVar.readInt();
        boolean z13 = f18520u;
        if (z13) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i14)));
        }
        long j11 = i14;
        if (j11 <= 0) {
            if (z13) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        if (this.f18533g.contains(Integer.valueOf(i14))) {
            if (z13) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i14);
                return;
            }
            return;
        }
        fVar.k(j11);
        if (this.f18532f[4].isEmpty()) {
            N(fVar, 4);
        } else if (this.f18532f[5].isEmpty()) {
            N(fVar, 5);
        }
    }

    private void O(int i10, String str, String str2) {
        if (this.f18532f[i10].isEmpty() || this.f18532f[i10].get(str) == null) {
            return;
        }
        HashMap<String, c> map = this.f18532f[i10];
        map.put(str2, map.get(str));
        this.f18532f[i10].remove(str);
    }

    private void P(f fVar, int i10) throws Throwable {
        c cVar = this.f18532f[i10].get("ImageLength");
        c cVar2 = this.f18532f[i10].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            c cVar3 = this.f18532f[i10].get("JPEGInterchangeFormat");
            c cVar4 = this.f18532f[i10].get("JPEGInterchangeFormatLength");
            if (cVar3 == null || cVar4 == null) {
                return;
            }
            int iM = cVar3.m(this.f18534h);
            int iM2 = cVar3.m(this.f18534h);
            fVar.k(iM);
            byte[] bArr = new byte[iM2];
            fVar.read(bArr);
            i(new b(bArr), iM, i10);
        }
    }

    private void R(b bVar) throws Throwable {
        HashMap<String, c> map = this.f18532f[4];
        c cVar = map.get("Compression");
        if (cVar == null) {
            this.f18541o = 6;
            u(bVar, map);
            return;
        }
        int iM = cVar.m(this.f18534h);
        this.f18541o = iM;
        if (iM != 1) {
            if (iM == 6) {
                u(bVar, map);
                return;
            } else if (iM != 7) {
                return;
            }
        }
        if (F(map)) {
            v(bVar, map);
        }
    }

    private static boolean S(int i10) {
        return (i10 == 4 || i10 == 9 || i10 == 13 || i10 == 14) ? false : true;
    }

    private void T(int i10, int i11) throws Throwable {
        if (this.f18532f[i10].isEmpty() || this.f18532f[i11].isEmpty()) {
            if (f18520u) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = this.f18532f[i10].get("ImageLength");
        c cVar2 = this.f18532f[i10].get("ImageWidth");
        c cVar3 = this.f18532f[i11].get("ImageLength");
        c cVar4 = this.f18532f[i11].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (f18520u) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (f18520u) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM = cVar.m(this.f18534h);
        int iM2 = cVar2.m(this.f18534h);
        int iM3 = cVar3.m(this.f18534h);
        int iM4 = cVar4.m(this.f18534h);
        if (iM >= iM3 || iM2 >= iM4) {
            return;
        }
        HashMap<String, c>[] mapArr = this.f18532f;
        HashMap<String, c> map = mapArr[i10];
        mapArr[i10] = mapArr[i11];
        mapArr[i11] = map;
    }

    private void U(f fVar, int i10) throws Throwable {
        c cVarJ;
        c cVarJ2;
        c cVar = this.f18532f[i10].get("DefaultCropSize");
        c cVar2 = this.f18532f[i10].get("SensorTopBorder");
        c cVar3 = this.f18532f[i10].get("SensorLeftBorder");
        c cVar4 = this.f18532f[i10].get("SensorBottomBorder");
        c cVar5 = this.f18532f[i10].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 == null || cVar3 == null || cVar4 == null || cVar5 == null) {
                P(fVar, i10);
                return;
            }
            int iM = cVar2.m(this.f18534h);
            int iM2 = cVar4.m(this.f18534h);
            int iM3 = cVar5.m(this.f18534h);
            int iM4 = cVar3.m(this.f18534h);
            if (iM2 <= iM || iM3 <= iM4) {
                return;
            }
            c cVarJ3 = c.j(iM2 - iM, this.f18534h);
            c cVarJ4 = c.j(iM3 - iM4, this.f18534h);
            this.f18532f[i10].put("ImageLength", cVarJ3);
            this.f18532f[i10].put("ImageWidth", cVarJ4);
            return;
        }
        if (cVar.f18556a == 5) {
            e[] eVarArr = (e[]) cVar.o(this.f18534h);
            if (eVarArr == null || eVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                return;
            }
            cVarJ = c.h(eVarArr[0], this.f18534h);
            cVarJ2 = c.h(eVarArr[1], this.f18534h);
        } else {
            int[] iArr = (int[]) cVar.o(this.f18534h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            cVarJ = c.j(iArr[0], this.f18534h);
            cVarJ2 = c.j(iArr[1], this.f18534h);
        }
        this.f18532f[i10].put("ImageWidth", cVarJ);
        this.f18532f[i10].put("ImageLength", cVarJ2);
    }

    private void V() throws Throwable {
        T(0, 5);
        T(0, 4);
        T(5, 4);
        c cVar = this.f18532f[1].get("PixelXDimension");
        c cVar2 = this.f18532f[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f18532f[0].put("ImageWidth", cVar);
            this.f18532f[0].put("ImageLength", cVar2);
        }
        if (this.f18532f[4].isEmpty() && G(this.f18532f[5])) {
            HashMap<String, c>[] mapArr = this.f18532f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (!G(this.f18532f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        O(0, "ThumbnailOrientation", "Orientation");
        O(0, "ThumbnailImageLength", "ImageLength");
        O(0, "ThumbnailImageWidth", "ImageWidth");
        O(5, "ThumbnailOrientation", "Orientation");
        O(5, "ThumbnailImageLength", "ImageLength");
        O(5, "ThumbnailImageWidth", "ImageWidth");
        O(4, "Orientation", "ThumbnailOrientation");
        O(4, "ImageLength", "ThumbnailImageLength");
        O(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private void a() {
        String strD = d("DateTimeOriginal");
        if (strD != null && d("DateTime") == null) {
            this.f18532f[0].put("DateTime", c.e(strD));
        }
        if (d("ImageWidth") == null) {
            this.f18532f[0].put("ImageWidth", c.f(0L, this.f18534h));
        }
        if (d("ImageLength") == null) {
            this.f18532f[0].put("ImageLength", c.f(0L, this.f18534h));
        }
        if (d("Orientation") == null) {
            this.f18532f[0].put("Orientation", c.f(0L, this.f18534h));
        }
        if (d("LightSource") == null) {
            this.f18532f[1].put("LightSource", c.f(0L, this.f18534h));
        }
    }

    private static double b(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d10 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d11 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d12 = d10 + (d11 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d12;
            }
            return -d12;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    private c g(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f18520u) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < f18508i0.length; i10++) {
            c cVar = this.f18532f[i10].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    private void h(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i10;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                androidx.exifinterface.media.b.C0216b.a(mediaMetadataRetriever, new C0215a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f18532f[0].put("ImageWidth", c.j(Integer.parseInt(strExtractMetadata), this.f18534h));
                }
                if (strExtractMetadata2 != null) {
                    this.f18532f[0].put("ImageLength", c.j(Integer.parseInt(strExtractMetadata2), this.f18534h));
                }
                if (strExtractMetadata3 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata3);
                    if (i11 == 90) {
                        i10 = 6;
                    } else if (i11 != 180) {
                        i10 = i11 != 270 ? 1 : 8;
                    } else {
                        i10 = 3;
                    }
                    this.f18532f[0].put("Orientation", c.j(i10, this.f18534h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i12 = Integer.parseInt(strExtractMetadata4);
                    int i13 = Integer.parseInt(strExtractMetadata5);
                    if (i13 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.k(i12);
                    byte[] bArr = new byte[6];
                    if (fVar.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i14 = i12 + 6;
                    int i15 = i13 - 6;
                    if (!Arrays.equals(bArr, f18515p0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i15];
                    if (fVar.read(bArr2) != i15) {
                        throw new IOException("Can't read exif");
                    }
                    this.f18542p = i14;
                    M(bArr2, 0);
                }
                if (f18520u) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private void i(androidx.exifinterface.media.a.b r21, int r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.a.i(androidx.exifinterface.media.a$b, int, int):void");
    }

    private int k(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (z(bArr)) {
            return 4;
        }
        if (C(bArr)) {
            return 9;
        }
        if (y(bArr)) {
            return 12;
        }
        if (A(bArr)) {
            return 7;
        }
        if (D(bArr)) {
            return 10;
        }
        if (B(bArr)) {
            return 13;
        }
        return H(bArr) ? 14 : 0;
    }

    private void l(f fVar) throws Throwable {
        int i10;
        int i11;
        o(fVar);
        c cVar = this.f18532f[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f18559d);
            fVar2.h(this.f18534h);
            byte[] bArr = f18478E;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.k(0L);
            byte[] bArr3 = f18479F;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.k(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.k(12L);
            }
            N(fVar2, 6);
            c cVar2 = this.f18532f[7].get("PreviewImageStart");
            c cVar3 = this.f18532f[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.f18532f[5].put("JPEGInterchangeFormat", cVar2);
                this.f18532f[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = this.f18532f[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.o(this.f18534h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i12 = iArr[2];
                int i13 = iArr[0];
                if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                    return;
                }
                int i14 = (i12 - i13) + 1;
                int i15 = (i10 - i11) + 1;
                if (i14 < i15) {
                    int i16 = i14 + i15;
                    i15 = i16 - i15;
                    i14 = i16 - i15;
                }
                c cVarJ = c.j(i14, this.f18534h);
                c cVarJ2 = c.j(i15, this.f18534h);
                this.f18532f[0].put("ImageWidth", cVarJ);
                this.f18532f[0].put("ImageLength", cVarJ2);
            }
        }
    }

    private void m(b bVar) throws Throwable {
        if (f18520u) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.h(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f18480G;
        bVar.i(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i10 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i11 = length + 8;
                if (i11 == 16 && !Arrays.equals(bArr2, f18482I)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f18483J)) {
                    return;
                }
                if (Arrays.equals(bArr2, f18481H)) {
                    byte[] bArr3 = new byte[i10];
                    if (bVar.read(bArr3) != i10) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.b.a(bArr2));
                    }
                    int i12 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i12) {
                        this.f18542p = i11;
                        M(bArr3, 0);
                        V();
                        R(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i12 + ", calculated CRC value: " + crc32.getValue());
                }
                int i13 = i10 + 4;
                bVar.i(i13);
                length = i11 + i13;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void n(b bVar) throws Throwable {
        boolean z10 = f18520u;
        if (z10) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.i(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        int i12 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i11];
        bVar.i(i10 - bVar.a());
        bVar.read(bArr4);
        i(new b(bArr4), i10, 5);
        bVar.i(i12 - bVar.a());
        bVar.h(ByteOrder.BIG_ENDIAN);
        int i13 = bVar.readInt();
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i13);
        }
        for (int i14 = 0; i14 < i13; i14++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f18503d0.f18560a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                c cVarJ = c.j(s10, this.f18534h);
                c cVarJ2 = c.j(s11, this.f18534h);
                this.f18532f[0].put("ImageLength", cVarJ);
                this.f18532f[0].put("ImageWidth", cVarJ2);
                if (f18520u) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s10) + ", width: " + ((int) s11));
                    return;
                }
                return;
            }
            bVar.i(unsignedShort2);
        }
    }

    private void o(f fVar) throws Throwable {
        c cVar;
        J(fVar);
        N(fVar, 0);
        U(fVar, 0);
        U(fVar, 5);
        U(fVar, 4);
        V();
        if (this.f18530d != 8 || (cVar = this.f18532f[1].get("MakerNote")) == null) {
            return;
        }
        f fVar2 = new f(cVar.f18559d);
        fVar2.h(this.f18534h);
        fVar2.i(6);
        N(fVar2, 9);
        c cVar2 = this.f18532f[9].get("ColorSpace");
        if (cVar2 != null) {
            this.f18532f[1].put("ColorSpace", cVar2);
        }
    }

    private void q(f fVar) throws Throwable {
        if (f18520u) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        o(fVar);
        c cVar = this.f18532f[0].get("JpgFromRaw");
        if (cVar != null) {
            i(new b(cVar.f18559d), (int) cVar.f18558c, 5);
        }
        c cVar2 = this.f18532f[0].get("ISO");
        c cVar3 = this.f18532f[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        this.f18532f[1].put("PhotographicSensitivity", cVar2);
    }

    private void r(f fVar) throws IOException {
        byte[] bArr = f18515p0;
        fVar.i(bArr.length);
        byte[] bArr2 = new byte[fVar.available()];
        fVar.readFully(bArr2);
        this.f18542p = bArr.length;
        M(bArr2, 0);
    }

    private void s(b bVar) throws Throwable {
        if (f18520u) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.h(ByteOrder.LITTLE_ENDIAN);
        bVar.i(f18484K.length);
        int i10 = bVar.readInt() + 8;
        byte[] bArr = f18485L;
        bVar.i(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i11 = bVar.readInt();
                int i12 = length + 8;
                if (Arrays.equals(f18486M, bArr2)) {
                    byte[] bArr3 = new byte[i11];
                    if (bVar.read(bArr3) == i11) {
                        this.f18542p = i12;
                        M(bArr3, 0);
                        R(new b(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.b.a(bArr2));
                    }
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                length = i12 + i11;
                if (length == i10) {
                    return;
                }
                if (length > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.i(i11);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private static Pair<Integer, Integer> t(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairT = t(strArrSplit[0]);
            if (((Integer) pairT.first).intValue() == 2) {
                return pairT;
            }
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                Pair<Integer, Integer> pairT2 = t(strArrSplit[i10]);
                int iIntValue = (((Integer) pairT2.first).equals(pairT.first) || ((Integer) pairT2.second).equals(pairT.first)) ? ((Integer) pairT.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairT.second).intValue() == -1 || !(((Integer) pairT2.first).equals(pairT.second) || ((Integer) pairT2.second).equals(pairT.second))) ? -1 : ((Integer) pairT.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairT = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairT = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairT;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j10 = Long.parseLong(str);
                    if (j10 < 0 || j10 > 65535) {
                        return j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                    }
                    return new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j11 >= 0 && j12 >= 0) {
                    if (j11 <= 2147483647L && j12 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    private void u(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iM = cVar.m(this.f18534h);
        int iM2 = cVar2.m(this.f18534h);
        if (this.f18530d == 7) {
            iM += this.f18543q;
        }
        if (iM > 0 && iM2 > 0) {
            this.f18535i = true;
            if (this.f18527a == null && this.f18529c == null && this.f18528b == null) {
                byte[] bArr = new byte[iM2];
                bVar.skip(iM);
                bVar.read(bArr);
                this.f18540n = bArr;
            }
            this.f18538l = iM;
            this.f18539m = iM2;
        }
        if (f18520u) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM + ", length: " + iM2);
        }
    }

    private void v(b bVar, HashMap map) throws IOException {
        c cVar = (c) map.get("StripOffsets");
        c cVar2 = (c) map.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] jArrC = androidx.exifinterface.media.b.c(cVar.o(this.f18534h));
        long[] jArrC2 = androidx.exifinterface.media.b.c(cVar2.o(this.f18534h));
        if (jArrC == null || jArrC.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrC2 == null || jArrC2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrC.length != jArrC2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j10 = 0;
        for (long j11 : jArrC2) {
            j10 += j11;
        }
        int i10 = (int) j10;
        byte[] bArr = new byte[i10];
        this.f18537k = true;
        this.f18536j = true;
        this.f18535i = true;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < jArrC.length; i13++) {
            int i14 = (int) jArrC[i13];
            int i15 = (int) jArrC2[i13];
            if (i13 < jArrC.length - 1 && i14 + i15 != jArrC[i13 + 1]) {
                this.f18537k = false;
            }
            int i16 = i14 - i11;
            if (i16 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            long j12 = i16;
            if (bVar.skip(j12) != j12) {
                Log.d("ExifInterface", "Failed to skip " + i16 + " bytes.");
                return;
            }
            int i17 = i11 + i16;
            byte[] bArr2 = new byte[i15];
            if (bVar.read(bArr2) != i15) {
                Log.d("ExifInterface", "Failed to read " + i15 + " bytes.");
                return;
            }
            i11 = i17 + i15;
            System.arraycopy(bArr2, 0, bArr, i12, i15);
            i12 += i15;
        }
        this.f18540n = bArr;
        if (this.f18537k) {
            this.f18538l = (int) jArrC[0];
            this.f18539m = i10;
        }
    }

    private void w(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f18529c = null;
        this.f18527a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (E(fileInputStream2.getFD())) {
                    this.f18528b = fileInputStream2.getFD();
                } else {
                    this.f18528b = null;
                }
                I(fileInputStream2);
                androidx.exifinterface.media.b.b(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                androidx.exifinterface.media.b.b(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean x(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = f18515p0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i10 = 0;
        while (true) {
            byte[] bArr3 = f18515p0;
            if (i10 >= bArr3.length) {
                return true;
            }
            if (bArr2[i10] != bArr3[i10]) {
                return false;
            }
            i10++;
        }
    }

    private boolean y(byte[] bArr) throws Throwable {
        long j10;
        b bVar = null;
        try {
            try {
                b bVar2 = new b(bArr);
                try {
                    long length = bVar2.readInt();
                    byte[] bArr2 = new byte[4];
                    bVar2.read(bArr2);
                    if (!Arrays.equals(bArr2, f18475B)) {
                        bVar2.close();
                        return false;
                    }
                    if (length == 1) {
                        length = bVar2.readLong();
                        j10 = 16;
                        if (length < 16) {
                            bVar2.close();
                            return false;
                        }
                    } else {
                        j10 = 8;
                    }
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    long j11 = length - j10;
                    if (j11 < 8) {
                        bVar2.close();
                        return false;
                    }
                    byte[] bArr3 = new byte[4];
                    boolean z10 = false;
                    boolean z11 = false;
                    for (long j12 = 0; j12 < j11 / 4; j12++) {
                        if (bVar2.read(bArr3) != 4) {
                            bVar2.close();
                            return false;
                        }
                        if (j12 != 1) {
                            if (Arrays.equals(bArr3, f18476C)) {
                                z10 = true;
                            } else if (Arrays.equals(bArr3, f18477D)) {
                                z11 = true;
                            }
                            if (z10 && z11) {
                                bVar2.close();
                                return true;
                            }
                        }
                    }
                    bVar2.close();
                } catch (Exception e10) {
                    e = e10;
                    bVar = bVar2;
                    if (f18520u) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar != null) {
                        bVar.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    bVar = bVar2;
                    if (bVar != null) {
                        bVar.close();
                    }
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean z(byte[] bArr) throws IOException {
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f18474A;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
            i10++;
        }
    }

    public void Q(String str, String str2) {
        d dVar;
        int i10;
        int i11;
        int i12;
        String str3;
        int i13;
        String str4 = str;
        String strReplaceAll = str2;
        if (str4 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        String str5 = "ExifInterface";
        if (("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) && strReplaceAll != null) {
            boolean zFind = f18519t0.matcher(strReplaceAll).find();
            boolean zFind2 = f18521u0.matcher(strReplaceAll).find();
            if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if ("ISOSpeedRatings".equals(str4)) {
            if (f18520u) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str4 = "PhotographicSensitivity";
        }
        int i14 = 2;
        int i15 = 1;
        if (strReplaceAll != null && f18512m0.contains(str4)) {
            if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = f18518s0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = new e(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
            }
        }
        int i16 = 0;
        int i17 = 0;
        while (i17 < f18508i0.length) {
            if ((i17 != 4 || this.f18535i) && (dVar = f18511l0[i17].get(str4)) != null) {
                if (strReplaceAll != null) {
                    Pair<Integer, Integer> pairT = t(strReplaceAll);
                    if (dVar.f18562c == ((Integer) pairT.first).intValue() || dVar.f18562c == ((Integer) pairT.second).intValue()) {
                        i10 = dVar.f18562c;
                    } else {
                        int i18 = dVar.f18563d;
                        if (i18 == -1 || !(i18 == ((Integer) pairT.first).intValue() || dVar.f18563d == ((Integer) pairT.second).intValue())) {
                            int i19 = dVar.f18562c;
                            if (i19 == i15 || i19 == 7 || i19 == i14) {
                                i10 = i19;
                            } else if (f18520u) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Given tag (");
                                sb2.append(str4);
                                sb2.append(") value didn't match with one of expected formats: ");
                                String[] strArr = f18495V;
                                sb2.append(strArr[dVar.f18562c]);
                                sb2.append(dVar.f18563d == -1 ? "" : ", " + strArr[dVar.f18563d]);
                                sb2.append(" (guess: ");
                                sb2.append(strArr[((Integer) pairT.first).intValue()]);
                                sb2.append(((Integer) pairT.second).intValue() != -1 ? ", " + strArr[((Integer) pairT.second).intValue()] : "");
                                sb2.append(")");
                                Log.d(str5, sb2.toString());
                            }
                        } else {
                            i10 = dVar.f18563d;
                        }
                    }
                    switch (i10) {
                        case 1:
                            i11 = i16;
                            i12 = i17;
                            str3 = str5;
                            i13 = i15;
                            this.f18532f[i12].put(str4, c.a(strReplaceAll));
                            break;
                        case 2:
                        case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                            i11 = i16;
                            i12 = i17;
                            str3 = str5;
                            i13 = i15;
                            this.f18532f[i12].put(str4, c.e(strReplaceAll));
                            break;
                        case 3:
                            i11 = i16;
                            i12 = i17;
                            str3 = str5;
                            i13 = i15;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i20 = i11; i20 < strArrSplit.length; i20++) {
                                iArr[i20] = Integer.parseInt(strArrSplit[i20]);
                            }
                            this.f18532f[i12].put(str4, c.k(iArr, this.f18534h));
                            break;
                        case 4:
                            i11 = i16;
                            i12 = i17;
                            str3 = str5;
                            i13 = i15;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i21 = i11; i21 < strArrSplit2.length; i21++) {
                                jArr[i21] = Long.parseLong(strArrSplit2[i21]);
                            }
                            this.f18532f[i12].put(str4, c.g(jArr, this.f18534h));
                            break;
                        case 5:
                            i11 = i16;
                            i13 = i15;
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            e[] eVarArr = new e[strArrSplit3.length];
                            int i22 = i11;
                            while (i22 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i22].split("/", -1);
                                eVarArr[i22] = new e((long) Double.parseDouble(strArrSplit4[i11]), (long) Double.parseDouble(strArrSplit4[i13]));
                                i22++;
                                str5 = str5;
                                i17 = i17;
                            }
                            i12 = i17;
                            str3 = str5;
                            this.f18532f[i12].put(str4, c.i(eVarArr, this.f18534h));
                            break;
                        case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                        case 11:
                        default:
                            if (f18520u) {
                                Log.d(str5, "Data format isn't one of expected formats: " + i10);
                            }
                            break;
                        case 9:
                            i11 = i16;
                            i13 = i15;
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i23 = i11; i23 < strArrSplit5.length; i23++) {
                                iArr2[i23] = Integer.parseInt(strArrSplit5[i23]);
                            }
                            this.f18532f[i17].put(str4, c.c(iArr2, this.f18534h));
                            i12 = i17;
                            str3 = str5;
                            break;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            e[] eVarArr2 = new e[strArrSplit6.length];
                            int i24 = i16;
                            while (i24 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i24].split("/", -1);
                                eVarArr2[i24] = new e((long) Double.parseDouble(strArrSplit7[i16]), (long) Double.parseDouble(strArrSplit7[i15]));
                                i24++;
                                i16 = i16;
                                i15 = i15;
                                strArrSplit6 = strArrSplit6;
                            }
                            i11 = i16;
                            i13 = i15;
                            this.f18532f[i17].put(str4, c.d(eVarArr2, this.f18534h));
                            i12 = i17;
                            str3 = str5;
                            break;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i25 = i16; i25 < strArrSplit8.length; i25++) {
                                dArr[i25] = Double.parseDouble(strArrSplit8[i25]);
                            }
                            this.f18532f[i17].put(str4, c.b(dArr, this.f18534h));
                            break;
                    }
                } else {
                    this.f18532f[i17].remove(str4);
                }
                i11 = i16;
                i12 = i17;
                str3 = str5;
                i13 = i15;
            } else {
                i11 = i16;
                i12 = i17;
                str3 = str5;
                i13 = i15;
            }
            i17 = i12 + 1;
            i16 = i11;
            str5 = str3;
            i15 = i13;
            i14 = 2;
        }
    }

    public double c(double d10) {
        double dE = e("GPSAltitude", -1.0d);
        int iF = f("GPSAltitudeRef", -1);
        if (dE < 0.0d || iF < 0) {
            return d10;
        }
        return dE * ((double) (iF != 1 ? 1 : -1));
    }

    public String d(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarG = g(str);
        if (cVarG != null) {
            if (!f18512m0.contains(str)) {
                return cVarG.n(this.f18534h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = cVarG.f18556a;
                if (i10 != 5 && i10 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + cVarG.f18556a);
                    return null;
                }
                e[] eVarArr = (e[]) cVarG.o(this.f18534h);
                if (eVarArr == null || eVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                    return null;
                }
                e eVar = eVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (eVar.f18564a / eVar.f18565b));
                e eVar2 = eVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (eVar2.f18564a / eVar2.f18565b));
                e eVar3 = eVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f18564a / eVar3.f18565b)));
            }
            try {
                return Double.toString(cVarG.l(this.f18534h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public double e(String str, double d10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarG = g(str);
        if (cVarG != null) {
            try {
                return cVarG.l(this.f18534h);
            } catch (NumberFormatException unused) {
            }
        }
        return d10;
    }

    public int f(String str, int i10) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarG = g(str);
        if (cVarG != null) {
            try {
                return cVarG.m(this.f18534h);
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public double[] j() {
        String strD = d("GPSLatitude");
        String strD2 = d("GPSLatitudeRef");
        String strD3 = d("GPSLongitude");
        String strD4 = d("GPSLongitudeRef");
        if (strD == null || strD2 == null || strD3 == null || strD4 == null) {
            return null;
        }
        try {
            return new double[]{b(strD, strD2), b(strD3, strD4)};
        } catch (IllegalArgumentException unused) {
            Log.w("ExifInterface", "Latitude/longitude values are not parsable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strD, strD2, strD3, strD4));
            return null;
        }
    }

    public int p() {
        switch (f("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                return 270;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 90;
            default:
                return 0;
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    private static class f extends b {
        f(byte[] bArr) throws IOException {
            super(bArr);
            this.f18552a.mark(Integer.MAX_VALUE);
        }

        public void k(long j10) throws IOException {
            int i10 = this.f18554c;
            if (i10 > j10) {
                this.f18554c = 0;
                this.f18552a.reset();
            } else {
                j10 -= (long) i10;
            }
            i((int) j10);
        }

        f(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f18552a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX INFO: compiled from: ExifInterface.java */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f18560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f18561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f18562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f18563d;

        d(String str, int i10, int i11) {
            this.f18561b = str;
            this.f18560a = i10;
            this.f18562c = i11;
            this.f18563d = -1;
        }

        boolean a(int i10) {
            int i11;
            int i12 = this.f18562c;
            if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f18563d) == i10) {
                return true;
            }
            if ((i12 == 4 || i11 == 4) && i10 == 3) {
                return true;
            }
            if ((i12 == 9 || i11 == 9) && i10 == 8) {
                return true;
            }
            return (i12 == 12 || i11 == 12) && i10 == 11;
        }

        d(String str, int i10, int i11, int i12) {
            this.f18561b = str;
            this.f18560a = i10;
            this.f18562c = i11;
            this.f18563d = i12;
        }
    }

    public a(InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public a(InputStream inputStream, int i10) throws IOException {
        d[][] dVarArr = f18508i0;
        this.f18532f = new HashMap[dVarArr.length];
        this.f18533g = new HashSet(dVarArr.length);
        this.f18534h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f18527a = null;
            if (i10 == 1) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, f18515p0.length);
                if (!x(bufferedInputStream)) {
                    Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                    return;
                }
                this.f18531e = true;
                this.f18529c = null;
                this.f18528b = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f18529c = (AssetManager.AssetInputStream) inputStream;
                this.f18528b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (E(fileInputStream.getFD())) {
                    this.f18529c = null;
                    this.f18528b = fileInputStream.getFD();
                } else {
                    this.f18529c = null;
                    this.f18528b = null;
                }
            } else {
                this.f18529c = null;
                this.f18528b = null;
            }
            I(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }

    /* JADX INFO: renamed from: androidx.exifinterface.media.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExifInterface.java */
    class C0215a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f18547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f18548b;

        C0215a(f fVar) {
            this.f18548b = fVar;
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j10, byte[] bArr, int i10, int i11) throws IOException {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f18547a;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.f18548b.available())) {
                        return -1;
                    }
                    this.f18548b.k(j10);
                    this.f18547a = j10;
                }
                if (i11 > this.f18548b.available()) {
                    i11 = this.f18548b.available();
                }
                int i12 = this.f18548b.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f18547a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f18547a = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }
}
