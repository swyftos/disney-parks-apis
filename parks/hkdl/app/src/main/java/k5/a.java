package k5;

import android.content.res.AssetManager;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import com.baidu.location.LocationClient;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a {
    private static final SimpleDateFormat V;
    private static final SimpleDateFormat W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final e[] f19431a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final e[] f19432b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final e[] f19433c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final e[] f19434d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final e[] f19435e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final e f19436f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final e[] f19437g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final e[] f19438h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final e[] f19439i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final e[] f19440j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    static final e[][] f19441k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final e[] f19442l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final HashMap<Integer, e>[] f19443m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final HashMap<String, e>[] f19444n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Set<String> f19445o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final HashMap<Integer, Integer> f19446p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final Charset f19447q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    static final byte[] f19448r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final byte[] f19449s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final Pattern f19450t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Pattern f19451u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final Pattern f19452v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final Pattern f19454w0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDescriptor f19459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f19460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f19462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, d>[] f19463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set<Integer> f19464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteOrder f19465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f19469l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f19470m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f19471n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f19472o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f19473p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f19474q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f19475r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f19476s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f19477t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f19478u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f19479v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final boolean f19453w = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<Integer> f19455x = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List<Integer> f19456y = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f19457z = {8, 8, 8};
    public static final int[] A = {4};
    public static final int[] B = {8};
    static final byte[] C = {-1, -40, -1};
    private static final byte[] D = {102, 116, 121, 112};
    private static final byte[] E = {109, 105, 102, 49};
    private static final byte[] F = {104, 101, 105, 99};
    private static final byte[] G = {97, 118, 105, 102};
    private static final byte[] H = {97, 118, 105, 115};
    private static final byte[] I = {79, 76, 89, 77, 80, 0};
    private static final byte[] J = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] K = {-119, 80, 78, 71, 13, 10, 26, 10};
    static final byte[] L = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
    private static final byte[] M = {82, 73, 70, 70};
    private static final byte[] N = {87, 69, 66, 80};
    private static final byte[] O = {69, 88, 73, 70};
    private static final byte[] P = {-99, 1, 42};
    private static final byte[] Q = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] R = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] S = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] T = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] U = "ANMF".getBytes(Charset.defaultCharset());
    private static final String[] X = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    private static final int[] Y = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    private static final byte[] Z = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: renamed from: k5.a$a, reason: collision with other inner class name */
    class C0239a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f19480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f19481b;

        C0239a(g gVar) {
            this.f19481b = gVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j6, byte[] bArr, int i6, int i7) throws IOException {
            if (i7 == 0) {
                return 0;
            }
            if (j6 < 0) {
                return -1;
            }
            try {
                long j7 = this.f19480a;
                if (j7 != j6) {
                    if (j7 >= 0 && j6 >= j7 + ((long) this.f19481b.available())) {
                        return -1;
                    }
                    this.f19481b.q(j6);
                    this.f19480a = j6;
                }
                if (i7 > this.f19481b.available()) {
                    i7 = this.f19481b.available();
                }
                int i8 = this.f19481b.read(bArr, i6, i7);
                if (i8 >= 0) {
                    this.f19480a += (long) i8;
                    return i8;
                }
            } catch (IOException unused) {
            }
            this.f19480a = -1L;
            return -1;
        }
    }

    private static class c extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DataOutputStream f19488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteOrder f19489b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f19488a = new DataOutputStream(outputStream);
            this.f19489b = byteOrder;
        }

        public void a(ByteOrder byteOrder) {
            this.f19489b = byteOrder;
        }

        public void b(int i6) throws IOException {
            this.f19488a.write(i6);
        }

        public void f(int i6) throws IOException {
            ByteOrder byteOrder = this.f19489b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f19488a.write(i6 & 255);
                this.f19488a.write((i6 >>> 8) & 255);
                this.f19488a.write((i6 >>> 16) & 255);
                this.f19488a.write((i6 >>> 24) & 255);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f19488a.write((i6 >>> 24) & 255);
                this.f19488a.write((i6 >>> 16) & 255);
                this.f19488a.write((i6 >>> 8) & 255);
                this.f19488a.write(i6 & 255);
            }
        }

        public void i(short s6) throws IOException {
            ByteOrder byteOrder = this.f19489b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f19488a.write(s6 & 255);
                this.f19488a.write((s6 >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f19488a.write((s6 >>> 8) & 255);
                this.f19488a.write(s6 & 255);
            }
        }

        public void k(long j6) throws IOException {
            if (j6 > 4294967295L) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
            }
            f((int) j6);
        }

        public void l(int i6) throws IOException {
            if (i6 > 65535) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
            }
            i((short) i6);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f19488a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i6, int i7) throws IOException {
            this.f19488a.write(bArr, i6, i7);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f19492c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f19493d;

        d(int i6, int i7, byte[] bArr) {
            this(i6, i7, -1L, bArr);
        }

        public static d a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f19447q0);
            return new d(1, bytes.length, bytes);
        }

        public static d b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.Y[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d7 : dArr) {
                byteBufferWrap.putDouble(d7);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        public static d c(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.Y[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i6 : iArr) {
                byteBufferWrap.putInt(i6);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        public static d d(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.Y[10] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f19498a);
                byteBufferWrap.putInt((int) fVar.f19499b);
            }
            return new d(10, fVarArr.length, byteBufferWrap.array());
        }

        public static d e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f19447q0);
            return new d(2, bytes.length, bytes);
        }

        public static d f(long j6, ByteOrder byteOrder) {
            return g(new long[]{j6}, byteOrder);
        }

        public static d g(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.Y[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j6 : jArr) {
                byteBufferWrap.putInt((int) j6);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        public static d h(f fVar, ByteOrder byteOrder) {
            return i(new f[]{fVar}, byteOrder);
        }

        public static d i(f[] fVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.Y[5] * fVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (f fVar : fVarArr) {
                byteBufferWrap.putInt((int) fVar.f19498a);
                byteBufferWrap.putInt((int) fVar.f19499b);
            }
            return new d(5, fVarArr.length, byteBufferWrap.array());
        }

        public static d j(int i6, ByteOrder byteOrder) {
            return k(new int[]{i6}, byteOrder);
        }

        public static d k(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.Y[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i6 : iArr) {
                byteBufferWrap.putShort((short) i6);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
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
            if (!(objO instanceof f[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            f[] fVarArr = (f[]) objO;
            if (fVarArr.length == 1) {
                return fVarArr[0].a();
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
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            if (objO instanceof long[]) {
                long[] jArr = (long[]) objO;
                while (i6 < jArr.length) {
                    sb.append(jArr[i6]);
                    i6++;
                    if (i6 != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objO instanceof int[]) {
                int[] iArr = (int[]) objO;
                while (i6 < iArr.length) {
                    sb.append(iArr[i6]);
                    i6++;
                    if (i6 != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objO instanceof double[]) {
                double[] dArr = (double[]) objO;
                while (i6 < dArr.length) {
                    sb.append(dArr[i6]);
                    i6++;
                    if (i6 != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objO instanceof f[])) {
                return null;
            }
            f[] fVarArr = (f[]) objO;
            while (i6 < fVarArr.length) {
                sb.append(fVarArr[i6].f19498a);
                sb.append('/');
                sb.append(fVarArr[i6].f19499b);
                i6++;
                if (i6 != fVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        Object o(ByteOrder byteOrder) throws Throwable {
            Throwable th;
            b bVar;
            byte b7;
            byte b8;
            b bVar2 = null;
            try {
                bVar = new b(this.f19493d);
                try {
                    bVar.k(byteOrder);
                    int length = 0;
                    switch (this.f19490a) {
                        case 1:
                        case 6:
                            byte[] bArr = this.f19493d;
                            if (bArr.length != 1 || (b7 = bArr[0]) < 0 || b7 > 1) {
                                String str = new String(bArr, a.f19447q0);
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused) {
                                }
                                return str;
                            }
                            String str2 = new String(new char[]{(char) (b7 + 48)});
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused2) {
                            }
                            return str2;
                        case 2:
                        case 7:
                            if (this.f19491b >= a.Z.length) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= a.Z.length) {
                                        length = a.Z.length;
                                    } else if (this.f19493d[i6] == a.Z[i6]) {
                                        i6++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < this.f19491b && (b8 = this.f19493d[length]) != 0) {
                                if (b8 >= 32) {
                                    sb.append((char) b8);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            String string = sb.toString();
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused3) {
                            }
                            return string;
                        case 3:
                            int[] iArr = new int[this.f19491b];
                            while (length < this.f19491b) {
                                iArr[length] = bVar.readUnsignedShort();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused4) {
                            }
                            return iArr;
                        case 4:
                            long[] jArr = new long[this.f19491b];
                            while (length < this.f19491b) {
                                jArr[length] = bVar.i();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused5) {
                            }
                            return jArr;
                        case 5:
                            f[] fVarArr = new f[this.f19491b];
                            while (length < this.f19491b) {
                                fVarArr[length] = new f(bVar.i(), bVar.i(), null);
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused6) {
                            }
                            return fVarArr;
                        case 8:
                            int[] iArr2 = new int[this.f19491b];
                            while (length < this.f19491b) {
                                iArr2[length] = bVar.readShort();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused7) {
                            }
                            return iArr2;
                        case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                            int[] iArr3 = new int[this.f19491b];
                            while (length < this.f19491b) {
                                iArr3[length] = bVar.readInt();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused8) {
                            }
                            return iArr3;
                        case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                            f[] fVarArr2 = new f[this.f19491b];
                            while (length < this.f19491b) {
                                fVarArr2[length] = new f(bVar.readInt(), bVar.readInt(), null);
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused9) {
                            }
                            return fVarArr2;
                        case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                            double[] dArr = new double[this.f19491b];
                            while (length < this.f19491b) {
                                dArr[length] = bVar.readFloat();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused10) {
                            }
                            return dArr;
                        case 12:
                            double[] dArr2 = new double[this.f19491b];
                            while (length < this.f19491b) {
                                dArr2[length] = bVar.readDouble();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused11) {
                            }
                            return dArr2;
                        default:
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused12) {
                            }
                            return null;
                    }
                } catch (IOException unused13) {
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (IOException unused14) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    bVar2 = bVar;
                    if (bVar2 == null) {
                        throw th;
                    }
                    try {
                        bVar2.close();
                        throw th;
                    } catch (IOException unused15) {
                        throw th;
                    }
                }
            } catch (IOException unused16) {
                bVar = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public int p() {
            return a.Y[this.f19490a] * this.f19491b;
        }

        public String toString() {
            return "(" + a.X[this.f19490a] + ", data length:" + this.f19493d.length + ")";
        }

        d(int i6, int i7, long j6, byte[] bArr) {
            this.f19490a = i6;
            this.f19491b = i7;
            this.f19492c = j6;
            this.f19493d = bArr;
        }
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f19498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f19499b;

        /* synthetic */ f(long j6, long j7, C0239a c0239a) {
            this(j6, j7);
        }

        public static f b(double d7) {
            long j6;
            long j7;
            long j8 = 1;
            if (d7 >= 9.223372036854776E18d || d7 <= -9.223372036854776E18d) {
                return new f(d7 > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
            }
            double dAbs = Math.abs(d7);
            long j9 = 0;
            long j10 = 1;
            double d8 = dAbs;
            long j11 = 0;
            while (true) {
                double d9 = d8 % 1.0d;
                long j12 = (long) (d8 - d9);
                j6 = j11 + (j12 * j8);
                j7 = (j12 * j9) + j10;
                d8 = 1.0d / d9;
                long j13 = j8;
                if (Math.abs(dAbs - (j6 / j7)) <= 1.0E-8d * dAbs) {
                    break;
                }
                j10 = j9;
                j8 = j6;
                j11 = j13;
                j9 = j7;
            }
            if (d7 < 0.0d) {
                j6 = -j6;
            }
            return new f(j6, j7);
        }

        public double a() {
            return this.f19498a / this.f19499b;
        }

        public String toString() {
            return this.f19498a + "/" + this.f19499b;
        }

        private f(long j6, long j7) {
            if (j7 == 0) {
                this.f19498a = 0L;
                this.f19499b = 1L;
            } else {
                this.f19498a = j6;
                this.f19499b = j7;
            }
        }
    }

    static {
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        f19431a0 = eVarArr;
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f19432b0 = eVarArr2;
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        f19433c0 = eVarArr3;
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        f19434d0 = eVarArr4;
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f19435e0 = eVarArr5;
        f19436f0 = new e("StripOffsets", 273, 3);
        e[] eVarArr6 = {new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)};
        f19437g0 = eVarArr6;
        e[] eVarArr7 = {new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)};
        f19438h0 = eVarArr7;
        e[] eVarArr8 = {new e("AspectFrame", 4371, 3)};
        f19439i0 = eVarArr8;
        e[] eVarArr9 = {new e("ColorSpace", 55, 3)};
        f19440j0 = eVarArr9;
        e[][] eVarArr10 = {eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, eVarArr6, eVarArr7, eVarArr8, eVarArr9};
        f19441k0 = eVarArr10;
        f19442l0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f19443m0 = new HashMap[eVarArr10.length];
        f19444n0 = new HashMap[eVarArr10.length];
        f19445o0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f19446p0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f19447q0 = charsetForName;
        f19448r0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f19449s0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        V = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        W = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i6 = 0;
        while (true) {
            e[][] eVarArr11 = f19441k0;
            if (i6 >= eVarArr11.length) {
                HashMap<Integer, Integer> map = f19446p0;
                e[] eVarArr12 = f19442l0;
                map.put(Integer.valueOf(eVarArr12[0].f19494a), 5);
                map.put(Integer.valueOf(eVarArr12[1].f19494a), 1);
                map.put(Integer.valueOf(eVarArr12[2].f19494a), 2);
                map.put(Integer.valueOf(eVarArr12[3].f19494a), 3);
                map.put(Integer.valueOf(eVarArr12[4].f19494a), 7);
                map.put(Integer.valueOf(eVarArr12[5].f19494a), 8);
                f19450t0 = Pattern.compile(".*[1-9].*");
                f19451u0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f19452v0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f19454w0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f19443m0[i6] = new HashMap<>();
            f19444n0[i6] = new HashMap<>();
            for (e eVar : eVarArr11[i6]) {
                f19443m0[i6].put(Integer.valueOf(eVar.f19494a), eVar);
                f19444n0[i6].put(eVar.f19495b, eVar);
            }
            i6++;
        }
    }

    public a(String str) throws Throwable {
        e[][] eVarArr = f19441k0;
        this.f19463f = new HashMap[eVarArr.length];
        this.f19464g = new HashSet(eVarArr.length);
        this.f19465h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        G(str);
    }

    private void B(b bVar) throws Throwable {
        if (f19453w) {
            Objects.toString(bVar);
        }
        bVar.k(ByteOrder.LITTLE_ENDIAN);
        bVar.l(M.length);
        int i6 = bVar.readInt() + 8;
        byte[] bArr = N;
        bVar.l(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i7 = bVar.readInt();
                int i8 = length + 8;
                if (Arrays.equals(O, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i7];
                    bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f19448r0;
                    if (k5.b.f(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i7);
                    }
                    this.f19473p = i8;
                    X(bArrCopyOfRange, 0);
                    k0(new b(bArrCopyOfRange));
                    return;
                }
                if (i7 % 2 == 1) {
                    i7++;
                }
                length = i8 + i7;
                if (length == i6) {
                    return;
                }
                if (length > i6) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.l(i7);
            } catch (EOFException e7) {
                throw new IOException("Encountered corrupt WebP file.", e7);
            }
        }
    }

    private static int C(int i6) {
        if (i6 != 4) {
            return (i6 == 9 || i6 == 15 || i6 == 12 || i6 == 13) ? 2 : 1;
        }
        return 3;
    }

    private static Pair<Integer, Integer> D(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairD = D(strArrSplit[0]);
            if (((Integer) pairD.first).intValue() == 2) {
                return pairD;
            }
            for (int i6 = 1; i6 < strArrSplit.length; i6++) {
                Pair<Integer, Integer> pairD2 = D(strArrSplit[i6]);
                int iIntValue = (((Integer) pairD2.first).equals(pairD.first) || ((Integer) pairD2.second).equals(pairD.first)) ? ((Integer) pairD.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairD.second).intValue() == -1 || !(((Integer) pairD2.first).equals(pairD.second) || ((Integer) pairD2.second).equals(pairD.second))) ? -1 : ((Integer) pairD.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairD = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairD = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairD;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j6 = Long.parseLong(str);
                    if (j6 < 0 || j6 > 65535) {
                        return j6 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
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
                long j7 = (long) Double.parseDouble(strArrSplit2[0]);
                long j8 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j7 >= 0 && j8 >= 0) {
                    if (j7 <= 2147483647L && j8 <= 2147483647L) {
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

    private void E(b bVar, HashMap<String, d> map) throws Throwable {
        d dVar = map.get("JPEGInterchangeFormat");
        d dVar2 = map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iM = dVar.m(this.f19465h);
        int iM2 = dVar2.m(this.f19465h);
        if (this.f19461d == 7) {
            iM += this.f19474q;
        }
        if (iM <= 0 || iM2 <= 0) {
            return;
        }
        this.f19466i = true;
        if (this.f19458a == null && this.f19460c == null && this.f19459b == null) {
            byte[] bArr = new byte[iM2];
            bVar.l(iM);
            bVar.readFully(bArr);
            this.f19471n = bArr;
        }
        this.f19469l = iM;
        this.f19470m = iM2;
    }

    private void F(b bVar, HashMap<String, d> map) throws IOException {
        d dVar = map.get("StripOffsets");
        d dVar2 = map.get("StripByteCounts");
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrC = k5.b.c(dVar.o(this.f19465h));
        long[] jArrC2 = k5.b.c(dVar2.o(this.f19465h));
        if (jArrC == null || jArrC.length == 0 || jArrC2 == null || jArrC2.length == 0 || jArrC.length != jArrC2.length) {
            return;
        }
        long j6 = 0;
        for (long j7 : jArrC2) {
            j6 += j7;
        }
        int i6 = (int) j6;
        byte[] bArr = new byte[i6];
        this.f19468k = true;
        this.f19467j = true;
        this.f19466i = true;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < jArrC.length; i9++) {
            int i10 = (int) jArrC[i9];
            int i11 = (int) jArrC2[i9];
            if (i9 < jArrC.length - 1 && i10 + i11 != jArrC[i9 + 1]) {
                this.f19468k = false;
            }
            int i12 = i10 - i7;
            if (i12 < 0) {
                return;
            }
            try {
                bVar.l(i12);
                int i13 = i7 + i12;
                byte[] bArr2 = new byte[i11];
                bVar.readFully(bArr2);
                i7 = i13 + i11;
                System.arraycopy(bArr2, 0, bArr, i8, i11);
                i8 += i11;
            } catch (EOFException unused) {
                return;
            }
        }
        this.f19471n = bArr;
        if (this.f19468k) {
            this.f19469l = (int) jArrC[0];
            this.f19470m = i6;
        }
    }

    private void G(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f19460c = null;
        this.f19458a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (O(fileInputStream2.getFD())) {
                    this.f19459b = fileInputStream2.getFD();
                } else {
                    this.f19459b = null;
                }
                T(fileInputStream2);
                k5.b.b(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                k5.b.b(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private int I(byte[] bArr) throws Throwable {
        long j6;
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                long length = bVar2.readInt();
                byte[] bArr2 = new byte[4];
                bVar2.readFully(bArr2);
                if (!Arrays.equals(bArr2, D)) {
                    bVar2.close();
                    return 0;
                }
                if (length == 1) {
                    length = bVar2.readLong();
                    j6 = 16;
                    if (length < 16) {
                        bVar2.close();
                        return 0;
                    }
                } else {
                    j6 = 8;
                }
                if (length > bArr.length) {
                    length = bArr.length;
                }
                long j7 = length - j6;
                if (j7 < 8) {
                    bVar2.close();
                    return 0;
                }
                byte[] bArr3 = new byte[4];
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                for (long j8 = 0; j8 < j7 / 4; j8++) {
                    try {
                        bVar2.readFully(bArr3);
                        if (j8 != 1) {
                            if (Arrays.equals(bArr3, E)) {
                                z6 = true;
                            } else if (Arrays.equals(bArr3, F)) {
                                z7 = true;
                            } else if (Arrays.equals(bArr3, G) || Arrays.equals(bArr3, H)) {
                                z8 = true;
                            }
                            if (!z6) {
                                continue;
                            } else {
                                if (z7) {
                                    bVar2.close();
                                    return 12;
                                }
                                if (z8) {
                                    bVar2.close();
                                    return 15;
                                }
                            }
                        }
                    } catch (EOFException unused) {
                        bVar2.close();
                        return 0;
                    }
                }
                bVar2.close();
            } catch (Exception unused2) {
                bVar = bVar2;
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
        } catch (Exception unused3) {
        } catch (Throwable th2) {
            th = th2;
        }
        return 0;
    }

    private static boolean J(byte[] bArr) throws IOException {
        int i6 = 0;
        while (true) {
            byte[] bArr2 = C;
            if (i6 >= bArr2.length) {
                return true;
            }
            if (bArr[i6] != bArr2[i6]) {
                return false;
            }
            i6++;
        }
    }

    private boolean K(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderW = W(bVar2);
                this.f19465h = byteOrderW;
                bVar2.k(byteOrderW);
                short s6 = bVar2.readShort();
                boolean z6 = s6 == 20306 || s6 == 21330;
                bVar2.close();
                return z6;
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

    private boolean L(byte[] bArr) throws IOException {
        int i6 = 0;
        while (true) {
            byte[] bArr2 = K;
            if (i6 >= bArr2.length) {
                return true;
            }
            if (bArr[i6] != bArr2[i6]) {
                return false;
            }
            i6++;
        }
    }

    private boolean M(byte[] bArr) throws IOException {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i6 = 0; i6 < bytes.length; i6++) {
            if (bArr[i6] != bytes[i6]) {
                return false;
            }
        }
        return true;
    }

    private boolean N(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderW = W(bVar2);
                this.f19465h = byteOrderW;
                bVar2.k(byteOrderW);
                boolean z6 = bVar2.readShort() == 85;
                bVar2.close();
                return z6;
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

    private static boolean O(FileDescriptor fileDescriptor) {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean P(HashMap<String, d> map) throws Throwable {
        d dVar;
        d dVar2 = map.get("BitsPerSample");
        if (dVar2 == null) {
            return false;
        }
        int[] iArr = (int[]) dVar2.o(this.f19465h);
        int[] iArr2 = f19457z;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.f19461d != 3 || (dVar = map.get("PhotometricInterpretation")) == null) {
            return false;
        }
        int iM = dVar.m(this.f19465h);
        return (iM == 1 && Arrays.equals(iArr, B)) || (iM == 6 && Arrays.equals(iArr, iArr2));
    }

    private static boolean Q(int i6) {
        return i6 == 4 || i6 == 13 || i6 == 14;
    }

    private boolean R(HashMap<String, d> map) {
        d dVar = map.get("ImageLength");
        d dVar2 = map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.m(this.f19465h) <= 512 && dVar2.m(this.f19465h) <= 512;
    }

    private boolean S(byte[] bArr) throws IOException {
        int i6 = 0;
        while (true) {
            byte[] bArr2 = M;
            if (i6 >= bArr2.length) {
                int i7 = 0;
                while (true) {
                    byte[] bArr3 = N;
                    if (i7 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[M.length + i7 + 4] != bArr3[i7]) {
                        return false;
                    }
                    i7++;
                }
            } else {
                if (bArr[i6] != bArr2[i6]) {
                    return false;
                }
                i6++;
            }
        }
    }

    private void T(InputStream inputStream) throws Throwable {
        for (int i6 = 0; i6 < f19441k0.length; i6++) {
            try {
                try {
                    this.f19463f[i6] = new HashMap<>();
                } catch (IOException | UnsupportedOperationException unused) {
                    boolean z6 = f19453w;
                    e();
                    if (z6) {
                        V();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                e();
                if (f19453w) {
                    V();
                }
                throw th;
            }
        }
        if (!this.f19462e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f19461d = r(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (l0(this.f19461d)) {
            g gVar = new g(inputStream);
            if (!this.f19462e) {
                int i7 = this.f19461d;
                if (i7 == 12 || i7 == 15) {
                    o(gVar, i7);
                } else if (i7 == 7) {
                    s(gVar);
                } else if (i7 == 10) {
                    x(gVar);
                } else {
                    v(gVar);
                }
            } else if (!y(gVar)) {
                e();
                if (f19453w) {
                    V();
                    return;
                }
                return;
            }
            gVar.q(this.f19473p);
            k0(gVar);
        } else {
            b bVar = new b(inputStream);
            int i8 = this.f19461d;
            if (i8 == 4) {
                p(bVar, 0, 0);
            } else if (i8 == 13) {
                t(bVar);
            } else if (i8 == 9) {
                u(bVar);
            } else if (i8 == 14) {
                B(bVar);
            }
        }
        e();
        if (f19453w) {
            V();
        }
    }

    private void U(b bVar) throws IOException {
        ByteOrder byteOrderW = W(bVar);
        this.f19465h = byteOrderW;
        bVar.k(byteOrderW);
        int unsignedShort = bVar.readUnsignedShort();
        int i6 = this.f19461d;
        if (i6 != 7 && i6 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i7 = bVar.readInt();
        if (i7 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i7);
        }
        int i8 = i7 - 8;
        if (i8 > 0) {
            bVar.l(i8);
        }
    }

    private void V() throws Throwable {
        for (int i6 = 0; i6 < this.f19463f.length; i6++) {
            this.f19463f[i6].size();
            for (Map.Entry<String, d> entry : this.f19463f[i6].entrySet()) {
                d value = entry.getValue();
                entry.getKey();
                value.toString();
                value.n(this.f19465h);
            }
        }
    }

    private ByteOrder W(b bVar) throws IOException {
        short s6 = bVar.readShort();
        if (s6 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s6 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s6));
    }

    private void X(byte[] bArr, int i6) throws IOException {
        g gVar = new g(bArr);
        U(gVar);
        Y(gVar, i6);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:71:0x015f  */
    /* JADX WARN: Code duplicated, block: B:81:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x019c  */
    /* JADX WARN: Code duplicated, block: B:84:0x01af  */
    private void Y(g gVar, int i6) throws IOException {
        int i7;
        long j6;
        boolean z6;
        int unsignedShort;
        long jI;
        this.f19464g.add(Integer.valueOf(gVar.b()));
        short s6 = gVar.readShort();
        if (s6 <= 0) {
            return;
        }
        short s7 = 0;
        while (s7 < s6) {
            int unsignedShort2 = gVar.readUnsignedShort();
            int unsignedShort3 = gVar.readUnsignedShort();
            int i8 = gVar.readInt();
            long jB = ((long) gVar.b()) + 4;
            e eVar = f19443m0[i6].get(Integer.valueOf(unsignedShort2));
            boolean z7 = f19453w;
            if (z7) {
                i7 = 4;
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i6), Integer.valueOf(unsignedShort2), eVar != null ? eVar.f19495b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i8));
            } else {
                i7 = 4;
            }
            if (eVar != null && unsignedShort3 > 0) {
                int[] iArr = Y;
                if (unsignedShort3 >= iArr.length) {
                    j6 = 0;
                } else if (eVar.a(unsignedShort3)) {
                    if (unsignedShort3 == 7) {
                        unsignedShort3 = eVar.f19496c;
                    }
                    j6 = ((long) i8) * ((long) iArr[unsignedShort3]);
                    z6 = j6 >= 0 && j6 <= 2147483647L;
                } else {
                    if (z7) {
                        String str = X[unsignedShort3];
                    }
                    j6 = 0;
                }
            } else {
                j6 = 0;
            }
            if (z6) {
                if (j6 > 4) {
                    int i9 = gVar.readInt();
                    if (this.f19461d == 7) {
                        if ("MakerNote".equals(eVar.f19495b)) {
                            this.f19474q = i9;
                        } else if (i6 == 6 && "ThumbnailImage".equals(eVar.f19495b)) {
                            this.f19475r = i9;
                            this.f19476s = i8;
                            d dVarJ = d.j(6, this.f19465h);
                            d dVarF = d.f(this.f19475r, this.f19465h);
                            d dVarF2 = d.f(this.f19476s, this.f19465h);
                            this.f19463f[i7].put("Compression", dVarJ);
                            this.f19463f[i7].put("JPEGInterchangeFormat", dVarF);
                            this.f19463f[i7].put("JPEGInterchangeFormatLength", dVarF2);
                        }
                    }
                    gVar.q(i9);
                } else {
                    z7 = z7;
                    unsignedShort2 = unsignedShort2;
                }
                Integer num = f19446p0.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i7) {
                            jI = gVar.i();
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = gVar.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = gVar.readInt();
                        } else {
                            jI = -1;
                        }
                        if (z7) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(jI), eVar.f19495b);
                        }
                        if (jI > 0 || (gVar.a() != -1 && jI >= gVar.a())) {
                            if (z7) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Skip jump into the IFD since its offset is invalid: ");
                                sb.append(jI);
                                if (gVar.a() != -1) {
                                    gVar.a();
                                }
                            }
                        } else if (!this.f19464g.contains(Integer.valueOf((int) jI))) {
                            gVar.q(jI);
                            Y(gVar, num.intValue());
                        }
                        gVar.q(jB);
                    } else {
                        unsignedShort = gVar.readUnsignedShort();
                    }
                    jI = unsignedShort;
                    if (z7) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(jI), eVar.f19495b);
                    }
                    if (jI > 0) {
                        if (z7) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Skip jump into the IFD since its offset is invalid: ");
                            sb2.append(jI);
                            if (gVar.a() != -1) {
                                gVar.a();
                            }
                        }
                    } else if (z7) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Skip jump into the IFD since its offset is invalid: ");
                        sb3.append(jI);
                        if (gVar.a() != -1) {
                            gVar.a();
                        }
                    }
                    gVar.q(jB);
                } else {
                    int iB = gVar.b() + this.f19473p;
                    byte[] bArr = new byte[(int) j6];
                    gVar.readFully(bArr);
                    d dVar = new d(unsignedShort3, i8, iB, bArr);
                    this.f19463f[i6].put(eVar.f19495b, dVar);
                    if ("DNGVersion".equals(eVar.f19495b)) {
                        this.f19461d = 3;
                    }
                    if ((("Make".equals(eVar.f19495b) || "Model".equals(eVar.f19495b)) && dVar.n(this.f19465h).contains("PENTAX")) || ("Compression".equals(eVar.f19495b) && dVar.m(this.f19465h) == 65535)) {
                        this.f19461d = 8;
                    }
                    if (gVar.b() != jB) {
                        gVar.q(jB);
                    }
                }
            } else {
                gVar.q(jB);
                s7 = s7;
            }
            s7 = (short) (s7 + 1);
            s6 = s6;
        }
        int i10 = gVar.readInt();
        if (f19453w) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i10));
        }
        long j7 = i10;
        if (j7 <= 0 || this.f19464g.contains(Integer.valueOf(i10))) {
            return;
        }
        gVar.q(j7);
        if (this.f19463f[4].isEmpty()) {
            Y(gVar, 4);
        } else if (this.f19463f[5].isEmpty()) {
            Y(gVar, 5);
        }
    }

    private void Z(String str) {
        for (int i6 = 0; i6 < f19441k0.length; i6++) {
            this.f19463f[i6].remove(str);
        }
    }

    private void a0(int i6, String str, String str2) {
        if (this.f19463f[i6].isEmpty() || this.f19463f[i6].get(str) == null) {
            return;
        }
        HashMap<String, d> map = this.f19463f[i6];
        map.put(str2, map.get(str));
        this.f19463f[i6].remove(str);
    }

    private void b0(g gVar, int i6) throws Throwable {
        d dVar = this.f19463f[i6].get("ImageLength");
        d dVar2 = this.f19463f[i6].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f19463f[i6].get("JPEGInterchangeFormat");
            d dVar4 = this.f19463f[i6].get("JPEGInterchangeFormatLength");
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int iM = dVar3.m(this.f19465h);
            int iM2 = dVar3.m(this.f19465h);
            gVar.q(iM);
            byte[] bArr = new byte[iM2];
            gVar.readFully(bArr);
            p(new b(bArr), iM, i6);
        }
    }

    private void d0(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr;
        if (f19453w) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        b bVar = new b(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.b(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.b(-40);
        cVar.b(-1);
        cVar.b(-31);
        this.f19473p = q0(cVar);
        if (this.f19478u != null) {
            cVar.write(-1);
            cVar.b(-31);
            byte[] bArr2 = f19449s0;
            cVar.l(bArr2.length + 2 + this.f19478u.f19493d.length);
            cVar.write(bArr2);
            cVar.write(this.f19478u.f19493d);
            this.f19479v = true;
        }
        byte[] bArr3 = new byte[4096];
        while (bVar.readByte() == -1) {
            byte b7 = bVar.readByte();
            if (b7 == -39 || b7 == -38) {
                cVar.b(-1);
                cVar.b(b7);
                k5.b.d(bVar, cVar);
                return;
            }
            if (b7 != -31) {
                cVar.b(-1);
                cVar.b(b7);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.l(unsignedShort);
                int i6 = unsignedShort - 2;
                if (i6 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i6 > 0) {
                    int i7 = bVar.read(bArr3, 0, Math.min(i6, 4096));
                    if (i7 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i7);
                    i6 -= i7;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int length = unsignedShort2 - 2;
                if (length < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr4 = f19449s0;
                if (length >= bArr4.length) {
                    bArr = new byte[bArr4.length];
                } else {
                    byte[] bArr5 = f19448r0;
                    bArr = length >= bArr5.length ? new byte[bArr5.length] : null;
                }
                if (bArr != null) {
                    bVar.readFully(bArr);
                    if (k5.b.f(bArr, f19448r0) || k5.b.f(bArr, bArr4)) {
                        bVar.l(length - bArr.length);
                    }
                }
                cVar.b(-1);
                cVar.b(b7);
                cVar.l(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    cVar.write(bArr);
                }
                while (length > 0) {
                    int i8 = bVar.read(bArr3, 0, Math.min(length, 4096));
                    if (i8 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i8);
                    length -= i8;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    private void e() {
        String strK = k("DateTimeOriginal");
        if (strK != null && k("DateTime") == null) {
            this.f19463f[0].put("DateTime", d.e(strK));
        }
        if (k("ImageWidth") == null) {
            this.f19463f[0].put("ImageWidth", d.f(0L, this.f19465h));
        }
        if (k("ImageLength") == null) {
            this.f19463f[0].put("ImageLength", d.f(0L, this.f19465h));
        }
        if (k("Orientation") == null) {
            this.f19463f[0].put("Orientation", d.f(0L, this.f19465h));
        }
        if (k("LightSource") == null) {
            this.f19463f[1].put("LightSource", d.f(0L, this.f19465h));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:42:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x006e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0027 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005b -> B:10:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0027
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void e0(java.io.InputStream r9, java.io.OutputStream r10) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = k5.a.f19453w
            if (r0 == 0) goto La
            java.util.Objects.toString(r9)
            java.util.Objects.toString(r10)
        La:
            k5.a$b r0 = new k5.a$b
            r0.<init>(r9)
            k5.a$c r9 = new k5.a$c
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = k5.a.K
            int r10 = r10.length
            k5.b.e(r0, r9, r10)
            k5.a$d r10 = r8.f19478u
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L26
            boolean r10 = r8.f19479v
            if (r10 == 0) goto L5b
        L26:
            r10 = r1
        L27:
            if (r1 != 0) goto L30
            if (r10 == 0) goto L2c
            goto L30
        L2c:
            k5.b.d(r0, r9)
            return
        L30:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L5d
            r9.f(r3)
            r9.f(r4)
            int r3 = r3 + 4
            k5.b.e(r0, r9, r3)
            int r3 = r8.f19473p
            if (r3 != 0) goto L50
            r8.r0(r9)
            r1 = r2
        L50:
            k5.a$d r3 = r8.f19478u
            if (r3 == 0) goto L27
            boolean r3 = r8.f19479v
            if (r3 != 0) goto L27
            r8.s0(r9)
        L5b:
            r10 = r2
            goto L27
        L5d:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L6e
            if (r1 == 0) goto L6e
            r8.r0(r9)
            int r3 = r3 + 4
            r0.l(r3)
            r1 = r2
            goto L27
        L6e:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto La0
            byte[] r5 = k5.a.L
            int r6 = r5.length
            if (r3 < r6) goto La0
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto L93
            k5.a$d r10 = r8.f19478u
            if (r10 == 0) goto L8f
            r8.s0(r9)
        L8f:
            r0.l(r6)
            goto L5b
        L93:
            r9.f(r3)
            r9.f(r4)
            r9.write(r7)
            k5.b.e(r0, r9, r6)
            goto L27
        La0:
            r9.f(r3)
            r9.f(r4)
            int r3 = r3 + 4
            k5.b.e(r0, r9, r3)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: k5.a.e0(java.io.InputStream, java.io.OutputStream):void");
    }

    private String f(double d7) {
        long j6 = (long) d7;
        double d8 = d7 - j6;
        long j7 = (long) (d8 * 60.0d);
        return j6 + "/1," + j7 + "/1," + Math.round((d8 - (j7 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01f6 A[Catch: all -> 0x0061, Exception -> 0x0065, TryCatch #5 {Exception -> 0x0065, all -> 0x0061, blocks: (B:7:0x0032, B:9:0x003e, B:11:0x0052, B:12:0x0054, B:80:0x01da, B:82:0x01f6, B:83:0x01ff, B:19:0x0069, B:21:0x0078, B:23:0x0080, B:25:0x0084, B:28:0x0094, B:30:0x009f, B:31:0x00a4, B:32:0x00a6, B:36:0x00b4, B:37:0x00b9, B:38:0x00bd, B:39:0x00c9, B:41:0x00d1, B:45:0x00df, B:47:0x00e7, B:50:0x00ee, B:52:0x00fd, B:54:0x010d, B:69:0x0169, B:71:0x0175, B:72:0x017c, B:74:0x01b6, B:79:0x01d3, B:76:0x01c4, B:78:0x01cc, B:55:0x0121, B:56:0x0128, B:57:0x0129, B:59:0x0133, B:61:0x0139, B:65:0x0152, B:66:0x015a, B:67:0x0161), top: B:98:0x0032 }] */
    private void f0(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iQ0;
        boolean z6;
        if (f19453w) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = M;
        k5.b.e(bVar, cVar, bArr.length);
        int i11 = bVar.readInt();
        byte[] bArr2 = N;
        bVar.l(bArr2.length);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                    int i12 = this.f19473p;
                    if (i12 == 0) {
                        byte[] bArr3 = new byte[4];
                        bVar.readFully(bArr3);
                        byte[] bArr4 = Q;
                        boolean z7 = true;
                        if (Arrays.equals(bArr3, bArr4)) {
                            int i13 = bVar.readInt();
                            byte[] bArr5 = new byte[i13 % 2 == 1 ? i13 + 1 : i13];
                            bVar.readFully(bArr5);
                            byte b7 = (byte) (bArr5[0] | 8);
                            bArr5[0] = b7;
                            boolean z8 = ((b7 >> 1) & 1) == 1;
                            cVar2.write(bArr4);
                            cVar2.f(i13);
                            cVar2.write(bArr5);
                            if (z8) {
                                h(bVar, cVar2, T, null);
                                while (true) {
                                    byte[] bArr6 = new byte[4];
                                    try {
                                        bVar.readFully(bArr6);
                                        z6 = !Arrays.equals(bArr6, U);
                                    } catch (EOFException unused) {
                                        z6 = true;
                                    }
                                    if (z6) {
                                        break;
                                    } else {
                                        i(bVar, cVar2, bArr6);
                                    }
                                }
                                iQ0 = q0(cVar2);
                            } else {
                                h(bVar, cVar2, S, R);
                                iQ0 = q0(cVar2);
                            }
                        } else {
                            byte[] bArr7 = S;
                            if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, R)) {
                                int i14 = bVar.readInt();
                                int i15 = i14 % 2 == 1 ? i14 + 1 : i14;
                                byte[] bArr8 = new byte[3];
                                if (Arrays.equals(bArr3, bArr7)) {
                                    bVar.readFully(bArr8);
                                    byte[] bArr9 = new byte[3];
                                    bVar.readFully(bArr9);
                                    if (!Arrays.equals(P, bArr9)) {
                                        throw new IOException("Error checking VP8 signature");
                                    }
                                    i9 = bVar.readInt();
                                    i6 = -1;
                                    i8 = (i9 >> 16) & 16383;
                                    i7 = i15 - 10;
                                    i10 = i9 & 16383;
                                    z7 = false;
                                } else {
                                    i6 = -1;
                                    if (!Arrays.equals(bArr3, R)) {
                                        i7 = i15;
                                        i8 = 0;
                                        i9 = 0;
                                        z7 = false;
                                        i10 = 0;
                                    } else {
                                        if (bVar.readByte() != 47) {
                                            throw new IOException("Error checking VP8L signature");
                                        }
                                        i9 = bVar.readInt();
                                        int i16 = (i9 & 16383) + 1;
                                        int i17 = ((i9 & 268419072) >>> 14) + 1;
                                        if ((i9 & 268435456) == 0) {
                                            z7 = false;
                                        }
                                        i7 = i15 - 5;
                                        i10 = i16;
                                        i8 = i17;
                                    }
                                }
                                cVar2.write(bArr4);
                                cVar2.f(10);
                                byte[] bArr10 = new byte[10];
                                if (z7) {
                                    bArr10[0] = (byte) (bArr10[0] | 16);
                                }
                                bArr10[0] = (byte) (bArr10[0] | 8);
                                int i18 = i10 - 1;
                                int i19 = i8 - 1;
                                bArr10[4] = (byte) i18;
                                bArr10[5] = (byte) (i18 >> 8);
                                bArr10[6] = (byte) (i18 >> 16);
                                bArr10[7] = (byte) i19;
                                bArr10[8] = (byte) (i19 >> 8);
                                bArr10[9] = (byte) (i19 >> 16);
                                cVar2.write(bArr10);
                                cVar2.write(bArr3);
                                cVar2.f(i14);
                                if (Arrays.equals(bArr3, bArr7)) {
                                    cVar2.write(bArr8);
                                    cVar2.write(P);
                                    cVar2.f(i9);
                                } else if (Arrays.equals(bArr3, R)) {
                                    cVar2.write(47);
                                    cVar2.f(i9);
                                }
                                k5.b.e(bVar, cVar2, i7);
                                iQ0 = q0(cVar2);
                            } else {
                                iQ0 = -1;
                                i6 = -1;
                            }
                        }
                        k5.b.e(bVar, cVar2, (i11 + 8) - bVar.b());
                        int size = byteArrayOutputStream2.size();
                        byte[] bArr11 = N;
                        cVar.f(size + bArr11.length);
                        cVar.write(bArr11);
                        if (iQ0 != i6) {
                            this.f19473p = cVar.f19488a.size() + iQ0;
                        }
                        byteArrayOutputStream2.writeTo(cVar);
                        k5.b.d(bVar, cVar);
                        k5.b.b(byteArrayOutputStream2);
                    }
                    k5.b.e(bVar, cVar2, (i12 - ((bArr.length + 4) + bArr2.length)) - 8);
                    bVar.l(4);
                    int i20 = bVar.readInt();
                    if (i20 % 2 != 0) {
                        i20++;
                    }
                    bVar.l(i20);
                    iQ0 = q0(cVar2);
                    i6 = -1;
                    k5.b.e(bVar, cVar2, (i11 + 8) - bVar.b());
                    int size2 = byteArrayOutputStream2.size();
                    byte[] bArr12 = N;
                    cVar.f(size2 + bArr12.length);
                    cVar.write(bArr12);
                    if (iQ0 != i6) {
                        this.f19473p = cVar.f19488a.size() + iQ0;
                    }
                    byteArrayOutputStream2.writeTo(cVar);
                    k5.b.d(bVar, cVar);
                    k5.b.b(byteArrayOutputStream2);
                } catch (Exception e7) {
                    e = e7;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    k5.b.b(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static double g(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d7 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d8 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d9 = d7 + (d8 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d9;
            }
            return -d9;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    private void h(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            bVar.readFully(bArr3);
            i(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    private void i(b bVar, c cVar, byte[] bArr) throws IOException {
        int i6 = bVar.readInt();
        cVar.write(bArr);
        cVar.f(i6);
        if (i6 % 2 == 1) {
            i6++;
        }
        k5.b.e(bVar, cVar, i6);
    }

    private void k0(b bVar) throws Throwable {
        HashMap<String, d> map = this.f19463f[4];
        d dVar = map.get("Compression");
        if (dVar == null) {
            this.f19472o = 6;
            E(bVar, map);
            return;
        }
        int iM = dVar.m(this.f19465h);
        this.f19472o = iM;
        if (iM != 1) {
            if (iM == 6) {
                E(bVar, map);
                return;
            } else if (iM != 7) {
                return;
            }
        }
        if (P(map)) {
            F(bVar, map);
        }
    }

    private static boolean l0(int i6) {
        return (i6 == 4 || i6 == 9 || i6 == 13 || i6 == 14) ? false : true;
    }

    private void m0(int i6, int i7) throws Throwable {
        if (this.f19463f[i6].isEmpty() || this.f19463f[i7].isEmpty()) {
            return;
        }
        d dVar = this.f19463f[i6].get("ImageLength");
        d dVar2 = this.f19463f[i6].get("ImageWidth");
        d dVar3 = this.f19463f[i7].get("ImageLength");
        d dVar4 = this.f19463f[i7].get("ImageWidth");
        if (dVar == null || dVar2 == null || dVar3 == null || dVar4 == null) {
            return;
        }
        int iM = dVar.m(this.f19465h);
        int iM2 = dVar2.m(this.f19465h);
        int iM3 = dVar3.m(this.f19465h);
        int iM4 = dVar4.m(this.f19465h);
        if (iM >= iM3 || iM2 >= iM4) {
            return;
        }
        HashMap<String, d>[] mapArr = this.f19463f;
        HashMap<String, d> map = mapArr[i6];
        mapArr[i6] = mapArr[i7];
        mapArr[i7] = map;
    }

    private d n(String str) {
        d dVar;
        d dVar2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && C(this.f19461d) == 2 && (dVar2 = this.f19478u) != null) {
            return dVar2;
        }
        for (int i6 = 0; i6 < f19441k0.length; i6++) {
            d dVar3 = this.f19463f[i6].get(str);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        if (!"Xmp".equals(str) || (dVar = this.f19478u) == null) {
            return null;
        }
        return dVar;
    }

    private static void n0(CRC32 crc32, int i6) {
        crc32.update(i6 >>> 24);
        crc32.update(i6 >>> 16);
        crc32.update(i6 >>> 8);
        crc32.update(i6);
    }

    private void o(g gVar, int i6) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i7;
        int i8 = Build.VERSION.SDK_INT;
        if (i6 == 15 && i8 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                k5.b.a.a(mediaMetadataRetriever, new C0239a(gVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f19463f[0].put("ImageWidth", d.j(Integer.parseInt(strExtractMetadata), this.f19465h));
                }
                if (strExtractMetadata3 != null) {
                    this.f19463f[0].put("ImageLength", d.j(Integer.parseInt(strExtractMetadata3), this.f19465h));
                }
                if (strExtractMetadata2 != null) {
                    int i9 = Integer.parseInt(strExtractMetadata2);
                    if (i9 == 90) {
                        i7 = 6;
                    } else if (i9 != 180) {
                        i7 = i9 != 270 ? 1 : 8;
                    } else {
                        i7 = 3;
                    }
                    this.f19463f[0].put("Orientation", d.j(i7, this.f19465h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i10 = Integer.parseInt(strExtractMetadata4);
                    int i11 = Integer.parseInt(strExtractMetadata5);
                    if (i11 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.q(i10);
                    byte[] bArr = new byte[6];
                    gVar.readFully(bArr);
                    int i12 = i10 + 6;
                    int i13 = i11 - 6;
                    if (!Arrays.equals(bArr, f19448r0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i13];
                    gVar.readFully(bArr2);
                    this.f19473p = i12;
                    X(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i14 = Integer.parseInt(strExtractMetadata8);
                    int i15 = Integer.parseInt(strExtractMetadata9);
                    long j6 = i14;
                    gVar.q(j6);
                    byte[] bArr3 = new byte[i15];
                    gVar.readFully(bArr3);
                    this.f19478u = new d(1, i15, j6, bArr3);
                    this.f19479v = true;
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e7) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e7);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
                throw th;
            } catch (IOException unused2) {
                throw th;
            }
        }
    }

    private void o0(g gVar, int i6) throws Throwable {
        d dVarJ;
        d dVarJ2;
        d dVar = this.f19463f[i6].get("DefaultCropSize");
        d dVar2 = this.f19463f[i6].get("SensorTopBorder");
        d dVar3 = this.f19463f[i6].get("SensorLeftBorder");
        d dVar4 = this.f19463f[i6].get("SensorBottomBorder");
        d dVar5 = this.f19463f[i6].get("SensorRightBorder");
        if (dVar != null) {
            if (dVar.f19490a == 5) {
                f[] fVarArr = (f[]) dVar.o(this.f19465h);
                if (fVarArr == null || fVarArr.length != 2) {
                    Arrays.toString(fVarArr);
                    return;
                } else {
                    dVarJ = d.h(fVarArr[0], this.f19465h);
                    dVarJ2 = d.h(fVarArr[1], this.f19465h);
                }
            } else {
                int[] iArr = (int[]) dVar.o(this.f19465h);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    dVarJ = d.j(iArr[0], this.f19465h);
                    dVarJ2 = d.j(iArr[1], this.f19465h);
                }
            }
            this.f19463f[i6].put("ImageWidth", dVarJ);
            this.f19463f[i6].put("ImageLength", dVarJ2);
            return;
        }
        if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
            b0(gVar, i6);
            return;
        }
        int iM = dVar2.m(this.f19465h);
        int iM2 = dVar4.m(this.f19465h);
        int iM3 = dVar5.m(this.f19465h);
        int iM4 = dVar3.m(this.f19465h);
        if (iM2 <= iM || iM3 <= iM4) {
            return;
        }
        d dVarJ3 = d.j(iM2 - iM, this.f19465h);
        d dVarJ4 = d.j(iM3 - iM4, this.f19465h);
        this.f19463f[i6].put("ImageLength", dVarJ3);
        this.f19463f[i6].put("ImageWidth", dVarJ4);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x010d A[LOOP:0: B:10:0x0024->B:55:0x010d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x005d. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0060. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0063. Please report as an issue. */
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
    private void p(k5.a.b r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k5.a.p(k5.a$b, int, int):void");
    }

    private void p0() throws Throwable {
        m0(0, 5);
        m0(0, 4);
        m0(5, 4);
        d dVar = this.f19463f[1].get("PixelXDimension");
        d dVar2 = this.f19463f[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            this.f19463f[0].put("ImageWidth", dVar);
            this.f19463f[0].put("ImageLength", dVar2);
        }
        if (this.f19463f[4].isEmpty() && R(this.f19463f[5])) {
            HashMap<String, d>[] mapArr = this.f19463f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        R(this.f19463f[4]);
        a0(0, "ThumbnailOrientation", "Orientation");
        a0(0, "ThumbnailImageLength", "ImageLength");
        a0(0, "ThumbnailImageWidth", "ImageWidth");
        a0(5, "ThumbnailOrientation", "Orientation");
        a0(5, "ThumbnailImageLength", "ImageLength");
        a0(5, "ThumbnailImageWidth", "ImageWidth");
        a0(4, "Orientation", "ThumbnailOrientation");
        a0(4, "ImageLength", "ThumbnailImageLength");
        a0(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private int q0(c cVar) throws IOException {
        long j6;
        e[][] eVarArr = f19441k0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : f19442l0) {
            Z(eVar.f19495b);
        }
        if (this.f19466i) {
            if (this.f19467j) {
                Z("StripOffsets");
                Z("StripByteCounts");
            } else {
                Z("JPEGInterchangeFormat");
                Z("JPEGInterchangeFormatLength");
            }
        }
        for (int i6 = 0; i6 < f19441k0.length; i6++) {
            Iterator<Map.Entry<String, d>> it = this.f19463f[i6].entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue() == null) {
                    it.remove();
                }
            }
        }
        long j7 = 0;
        if (!this.f19463f[1].isEmpty()) {
            this.f19463f[0].put(f19442l0[1].f19495b, d.f(0L, this.f19465h));
        }
        if (!this.f19463f[2].isEmpty()) {
            this.f19463f[0].put(f19442l0[2].f19495b, d.f(0L, this.f19465h));
        }
        if (!this.f19463f[3].isEmpty()) {
            this.f19463f[1].put(f19442l0[3].f19495b, d.f(0L, this.f19465h));
        }
        if (this.f19466i) {
            if (this.f19467j) {
                this.f19463f[4].put("StripOffsets", d.j(0, this.f19465h));
                this.f19463f[4].put("StripByteCounts", d.j(this.f19470m, this.f19465h));
            } else {
                this.f19463f[4].put("JPEGInterchangeFormat", d.f(0L, this.f19465h));
                this.f19463f[4].put("JPEGInterchangeFormatLength", d.f(this.f19470m, this.f19465h));
            }
        }
        for (int i7 = 0; i7 < f19441k0.length; i7++) {
            Iterator<Map.Entry<String, d>> it2 = this.f19463f[i7].entrySet().iterator();
            int i8 = 0;
            while (it2.hasNext()) {
                int iP = it2.next().getValue().p();
                if (iP > 4) {
                    i8 += iP;
                }
            }
            iArr2[i7] = iArr2[i7] + i8;
        }
        int size = 8;
        for (int i9 = 0; i9 < f19441k0.length; i9++) {
            if (!this.f19463f[i9].isEmpty()) {
                iArr[i9] = size;
                size += (this.f19463f[i9].size() * 12) + 6 + iArr2[i9];
            }
        }
        if (this.f19466i) {
            if (this.f19467j) {
                this.f19463f[4].put("StripOffsets", d.j(size, this.f19465h));
            } else {
                this.f19463f[4].put("JPEGInterchangeFormat", d.f(size, this.f19465h));
            }
            this.f19469l = size;
            size += this.f19470m;
        }
        if (this.f19461d == 4) {
            size += 8;
        }
        if (f19453w) {
            for (int i10 = 0; i10 < f19441k0.length; i10++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i10), Integer.valueOf(iArr[i10]), Integer.valueOf(this.f19463f[i10].size()), Integer.valueOf(iArr2[i10]), Integer.valueOf(size));
            }
        }
        if (!this.f19463f[1].isEmpty()) {
            this.f19463f[0].put(f19442l0[1].f19495b, d.f(iArr[1], this.f19465h));
        }
        if (!this.f19463f[r13].isEmpty()) {
            this.f19463f[0].put(f19442l0[r13].f19495b, d.f(iArr[2], this.f19465h));
        }
        if (!this.f19463f[r14].isEmpty()) {
            this.f19463f[1].put(f19442l0[r14].f19495b, d.f(iArr[3], this.f19465h));
        }
        int i11 = this.f19461d;
        if (i11 == 4) {
            if (size > 65535) {
                throw new IllegalStateException("Size of exif data (" + size + " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)");
            }
            cVar.l(size);
            cVar.write(f19448r0);
        } else if (i11 == 13) {
            cVar.f(size);
            cVar.f(1700284774);
        } else if (i11 == 14) {
            cVar.write(O);
            cVar.f(size);
        }
        int size2 = cVar.f19488a.size();
        cVar.i(this.f19465h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.a(this.f19465h);
        cVar.l(42);
        cVar.k(8L);
        int i12 = 0;
        while (i12 < f19441k0.length) {
            if (this.f19463f[i12].isEmpty()) {
                j6 = j7;
            } else {
                cVar.l(this.f19463f[i12].size());
                int size3 = iArr[i12] + 2 + (this.f19463f[i12].size() * 12) + 4;
                for (Map.Entry<String, d> entry : this.f19463f[i12].entrySet()) {
                    int i13 = f19444n0[i12].get(entry.getKey()).f19494a;
                    d value = entry.getValue();
                    int iP2 = value.p();
                    cVar.l(i13);
                    cVar.l(value.f19490a);
                    cVar.f(value.f19491b);
                    if (iP2 > 4) {
                        cVar.k(size3);
                        size3 += iP2;
                    } else {
                        cVar.write(value.f19493d);
                        if (iP2 < 4) {
                            while (iP2 < 4) {
                                cVar.b(0);
                                iP2++;
                            }
                        }
                    }
                }
                if (i12 != 0 || this.f19463f[4].isEmpty()) {
                    j6 = 0;
                    cVar.k(0L);
                } else {
                    cVar.k(iArr[4]);
                    j6 = 0;
                }
                Iterator<Map.Entry<String, d>> it3 = this.f19463f[i12].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = it3.next().getValue().f19493d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
            i12++;
            j7 = j6;
        }
        if (this.f19466i) {
            cVar.write(A());
        }
        if (this.f19461d == 14 && size % 2 == 1) {
            cVar.b(0);
        }
        cVar.a(ByteOrder.BIG_ENDIAN);
        return size2;
    }

    private int r(BufferedInputStream bufferedInputStream) throws Throwable {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (J(bArr)) {
            return 4;
        }
        if (M(bArr)) {
            return 9;
        }
        int I2 = I(bArr);
        if (I2 != 0) {
            return I2;
        }
        if (K(bArr)) {
            return 7;
        }
        if (N(bArr)) {
            return 10;
        }
        if (L(bArr)) {
            return 13;
        }
        return S(bArr) ? 14 : 0;
    }

    private void r0(c cVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f19473p = cVar.f19488a.size() + q0(new c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        cVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        cVar.f((int) crc32.getValue());
    }

    private void s(g gVar) throws Throwable {
        int i6;
        int i7;
        v(gVar);
        d dVar = this.f19463f[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f19493d);
            gVar2.k(this.f19465h);
            byte[] bArr = I;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.q(0L);
            byte[] bArr3 = J;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.q(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.q(12L);
            }
            Y(gVar2, 6);
            d dVar2 = this.f19463f[7].get("PreviewImageStart");
            d dVar3 = this.f19463f[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                this.f19463f[5].put("JPEGInterchangeFormat", dVar2);
                this.f19463f[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = this.f19463f[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.o(this.f19465h);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i8 = iArr[2];
                int i9 = iArr[0];
                if (i8 <= i9 || (i6 = iArr[3]) <= (i7 = iArr[1])) {
                    return;
                }
                int i10 = (i8 - i9) + 1;
                int i11 = (i6 - i7) + 1;
                if (i10 < i11) {
                    int i12 = i10 + i11;
                    i11 = i12 - i11;
                    i10 = i12 - i11;
                }
                d dVarJ = d.j(i10, this.f19465h);
                d dVarJ2 = d.j(i11, this.f19465h);
                this.f19463f[0].put("ImageWidth", dVarJ);
                this.f19463f[0].put("ImageLength", dVarJ2);
            }
        }
    }

    private void s0(c cVar) throws IOException {
        cVar.f(this.f19478u.f19493d.length + 22);
        CRC32 crc32 = new CRC32();
        cVar.f(1767135348);
        n0(crc32, 1767135348);
        byte[] bArr = L;
        cVar.write(bArr);
        crc32.update(bArr);
        cVar.write(this.f19478u.f19493d);
        crc32.update(this.f19478u.f19493d);
        cVar.f((int) crc32.getValue());
        this.f19479v = true;
    }

    private void t(b bVar) throws Throwable {
        if (f19453w) {
            Objects.toString(bVar);
        }
        bVar.k(ByteOrder.BIG_ENDIAN);
        int iB = bVar.b();
        bVar.l(K.length);
        boolean z6 = false;
        boolean z7 = false;
        while (true) {
            if (z6 && z7) {
                break;
            }
            try {
                int i6 = bVar.readInt();
                int i7 = bVar.readInt();
                int iB2 = bVar.b() + i6 + 4;
                if (bVar.b() - iB == 16 && i7 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i7 == 1229278788) {
                    break;
                }
                if (i7 == 1700284774 && !z6) {
                    this.f19473p = bVar.b() - iB;
                    byte[] bArr = new byte[i6];
                    bVar.readFully(bArr);
                    int i8 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    n0(crc32, i7);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i8) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i8 + ", calculated CRC value: " + crc32.getValue());
                    }
                    X(bArr, 0);
                    p0();
                    k0(new b(bArr));
                    z6 = true;
                } else if (i7 == 1767135348 && !z7) {
                    byte[] bArr2 = L;
                    if (i6 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int iB3 = bVar.b() - iB;
                            int i9 = i6 - length;
                            byte[] bArr4 = new byte[i9];
                            bVar.readFully(bArr4);
                            this.f19478u = new d(1, i9, iB3, bArr4);
                            z7 = true;
                        }
                    }
                }
                bVar.l(iB2 - bVar.b());
            } catch (EOFException e7) {
                throw new IOException("Encountered corrupt PNG file.", e7);
            }
        }
        this.f19479v = z7;
    }

    private void u(b bVar) throws Throwable {
        if (f19453w) {
            Objects.toString(bVar);
        }
        bVar.l(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i6 = ByteBuffer.wrap(bArr).getInt();
        int i7 = ByteBuffer.wrap(bArr2).getInt();
        int i8 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i7];
        bVar.l(i6 - bVar.b());
        bVar.readFully(bArr4);
        p(new b(bArr4), i6, 5);
        bVar.l(i8 - bVar.b());
        bVar.k(ByteOrder.BIG_ENDIAN);
        int i9 = bVar.readInt();
        for (int i10 = 0; i10 < i9; i10++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f19436f0.f19494a) {
                short s6 = bVar.readShort();
                short s7 = bVar.readShort();
                d dVarJ = d.j(s6, this.f19465h);
                d dVarJ2 = d.j(s7, this.f19465h);
                this.f19463f[0].put("ImageLength", dVarJ);
                this.f19463f[0].put("ImageWidth", dVarJ2);
                return;
            }
            bVar.l(unsignedShort2);
        }
    }

    private void v(g gVar) throws Throwable {
        d dVar;
        U(gVar);
        Y(gVar, 0);
        o0(gVar, 0);
        o0(gVar, 5);
        o0(gVar, 4);
        p0();
        if (this.f19461d != 8 || (dVar = this.f19463f[1].get("MakerNote")) == null) {
            return;
        }
        g gVar2 = new g(dVar.f19493d);
        gVar2.k(this.f19465h);
        gVar2.l(6);
        Y(gVar2, 9);
        d dVar2 = this.f19463f[9].get("ColorSpace");
        if (dVar2 != null) {
            this.f19463f[1].put("ColorSpace", dVar2);
        }
    }

    private void x(g gVar) throws Throwable {
        if (f19453w) {
            Objects.toString(gVar);
        }
        v(gVar);
        d dVar = this.f19463f[0].get("JpgFromRaw");
        if (dVar != null) {
            p(new b(dVar.f19493d), (int) dVar.f19492c, 5);
        }
        d dVar2 = this.f19463f[0].get("ISO");
        d dVar3 = this.f19463f[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f19463f[1].put("PhotographicSensitivity", dVar2);
    }

    private boolean y(g gVar) throws IOException {
        byte[] bArr = f19448r0;
        byte[] bArr2 = new byte[bArr.length];
        gVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            return false;
        }
        byte[] bArrF = gVar.f();
        this.f19473p = bArr.length;
        X(bArrF, 0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    public byte[] A() throws Throwable {
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        InputStream inputStream = null;
        if (!this.f19466i) {
            return null;
        }
        byte[] bArr = this.f19471n;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.f19460c;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        k5.b.b(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception unused) {
                    fileDescriptor = null;
                } catch (Throwable th) {
                    th = th;
                    fileDescriptor = null;
                    inputStream = fileInputStream;
                    k5.b.b(inputStream);
                    if (fileDescriptor != null) {
                        k5.b.a(fileDescriptor);
                    }
                    throw th;
                }
                k5.b.b(fileInputStream);
                if (fileDescriptor != null) {
                    k5.b.a(fileDescriptor);
                }
                return null;
            }
            if (this.f19458a != null) {
                fileInputStream = new FileInputStream(this.f19458a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorDup = Os.dup(this.f19459b);
                try {
                    Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = new FileInputStream(fileDescriptorDup);
                } catch (Exception unused2) {
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileDescriptor = fileDescriptorDup;
                    k5.b.b(inputStream);
                    if (fileDescriptor != null) {
                        k5.b.a(fileDescriptor);
                    }
                    throw th;
                }
            }
            try {
                b bVar = new b(fileInputStream);
                bVar.l(this.f19469l + this.f19473p);
                byte[] bArr2 = new byte[this.f19470m];
                bVar.readFully(bArr2);
                this.f19471n = bArr2;
                k5.b.b(fileInputStream);
                if (fileDescriptor != null) {
                    k5.b.a(fileDescriptor);
                }
                return bArr2;
            } catch (Exception unused3) {
            } catch (Throwable th3) {
                th = th3;
                inputStream = fileInputStream;
                k5.b.b(inputStream);
                if (fileDescriptor != null) {
                    k5.b.a(fileDescriptor);
                }
                throw th;
            }
        } catch (Exception unused4) {
            fileInputStream = null;
            fileDescriptor = null;
        } catch (Throwable th4) {
            th = th4;
            fileDescriptor = null;
        }
    }

    public boolean H() {
        int iM = m("Orientation", 1);
        return iM == 2 || iM == 7 || iM == 4 || iM == 5;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[Catch: all -> 0x00fa, Exception -> 0x00fe, TryCatch #18 {Exception -> 0x00fe, all -> 0x00fa, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x0110, B:76:0x0101), top: B:127:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0101 A[Catch: all -> 0x00fa, Exception -> 0x00fe, TryCatch #18 {Exception -> 0x00fe, all -> 0x00fa, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x0110, B:76:0x0101), top: B:127:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0154  */
    public void c0() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        Exception exc;
        OutputStream fileOutputStream2;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream3;
        if (!Q(this.f19461d)) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (this.f19459b == null && this.f19458a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.f19466i && this.f19467j && !this.f19468k) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        boolean z6 = true;
        this.f19477t = true;
        this.f19471n = z();
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.f19458a != null) {
                fileInputStream = new FileInputStream(this.f19458a);
            } else {
                Os.lseek(this.f19459b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.f19459b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    k5.b.d(fileInputStream, fileOutputStream);
                    k5.b.b(fileInputStream);
                    k5.b.b(fileOutputStream);
                    boolean z7 = false;
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.f19458a != null) {
                                        fileOutputStream2 = new FileOutputStream(this.f19458a);
                                    } else {
                                        Os.lseek(this.f19459b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream2 = new FileOutputStream(this.f19459b);
                                    }
                                    try {
                                        bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                            try {
                                                int i6 = this.f19461d;
                                                if (i6 == 4) {
                                                    d0(bufferedInputStream, bufferedOutputStream);
                                                } else if (i6 == 13) {
                                                    e0(bufferedInputStream, bufferedOutputStream);
                                                } else if (i6 == 14) {
                                                    f0(bufferedInputStream, bufferedOutputStream);
                                                }
                                                k5.b.b(bufferedInputStream);
                                                k5.b.b(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.f19471n = null;
                                            } catch (Exception e7) {
                                                exc = e7;
                                                inputStream = fileInputStream3;
                                                try {
                                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                    try {
                                                        if (this.f19458a != null) {
                                                            fileOutputStream3 = new FileOutputStream(this.f19458a);
                                                        } else {
                                                            Os.lseek(this.f19459b, 0L, OsConstants.SEEK_SET);
                                                            fileOutputStream3 = new FileOutputStream(this.f19459b);
                                                        }
                                                        fileOutputStream2 = fileOutputStream3;
                                                        k5.b.d(fileInputStream2, fileOutputStream2);
                                                        k5.b.b(fileInputStream2);
                                                        k5.b.b(fileOutputStream2);
                                                        throw new IOException("Failed to save new file", exc);
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        inputStream = fileInputStream2;
                                                        try {
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            try {
                                                                k5.b.b(inputStream);
                                                                k5.b.b(fileOutputStream2);
                                                                throw th;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                z7 = z6;
                                                                inputStream = bufferedInputStream;
                                                                k5.b.b(inputStream);
                                                                k5.b.b(bufferedOutputStream);
                                                                if (!z7) {
                                                                    fileCreateTempFile.delete();
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        z6 = false;
                                                        inputStream = fileInputStream2;
                                                        k5.b.b(inputStream);
                                                        k5.b.b(fileOutputStream2);
                                                        throw th;
                                                    }
                                                } catch (Exception e9) {
                                                    e = e9;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    z6 = false;
                                                }
                                            }
                                        } catch (Exception e10) {
                                            bufferedOutputStream = null;
                                            inputStream = fileInputStream3;
                                            exc = e10;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            bufferedOutputStream = null;
                                            inputStream = bufferedInputStream;
                                            k5.b.b(inputStream);
                                            k5.b.b(bufferedOutputStream);
                                            if (!z7) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e11) {
                                        bufferedOutputStream = null;
                                        inputStream = fileInputStream3;
                                        exc = e11;
                                        bufferedInputStream = null;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    bufferedInputStream = null;
                                    bufferedOutputStream = null;
                                    inputStream = fileInputStream3;
                                    exc = e;
                                    fileOutputStream2 = bufferedOutputStream;
                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                    if (this.f19458a != null) {
                                        fileOutputStream3 = new FileOutputStream(this.f19458a);
                                    } else {
                                        Os.lseek(this.f19459b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(this.f19459b);
                                    }
                                    fileOutputStream2 = fileOutputStream3;
                                    k5.b.d(fileInputStream2, fileOutputStream2);
                                    k5.b.b(fileInputStream2);
                                    k5.b.b(fileOutputStream2);
                                    throw new IOException("Failed to save new file", exc);
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                bufferedOutputStream = null;
                                k5.b.b(inputStream);
                                k5.b.b(bufferedOutputStream);
                                if (!z7) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e13) {
                            e = e13;
                            bufferedInputStream = null;
                            bufferedOutputStream = null;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Exception e14) {
                    e = e14;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th8) {
                        th = th8;
                        k5.b.b(inputStream);
                        k5.b.b(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    inputStream = fileInputStream;
                    k5.b.b(inputStream);
                    k5.b.b(fileOutputStream);
                    throw th;
                }
            } catch (Exception e15) {
                e = e15;
                fileOutputStream = null;
            } catch (Throwable th10) {
                th = th10;
                fileOutputStream = null;
            }
        } catch (Exception e16) {
            e = e16;
            fileOutputStream = null;
        } catch (Throwable th11) {
            th = th11;
            fileOutputStream = null;
        }
    }

    public void g0(double d7) {
        String str = d7 >= 0.0d ? "0" : "1";
        h0("GPSAltitude", f.b(Math.abs(d7)).toString());
        h0("GPSAltitudeRef", str);
    }

    public void h0(String str, String str2) {
        e eVar;
        int i6;
        int i7;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        int i8 = 1;
        if (strReplaceAll != null) {
            if (f19445o0.contains(str3) && !strReplaceAll.contains("/")) {
                try {
                    strReplaceAll = f.b(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    return;
                }
            } else if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = f19451u0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) {
                boolean zFind = f19452v0.matcher(strReplaceAll).find();
                boolean zFind2 = f19454w0.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19) {
                    return;
                }
                if (!zFind && !zFind2) {
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
        }
        if ("Xmp".equals(str3)) {
            boolean z6 = this.f19463f[0].containsKey("Xmp") || this.f19463f[5].containsKey("Xmp");
            int iC = C(this.f19461d);
            if ((iC == 2 && (this.f19478u != null || !z6)) || (iC == 3 && !z6)) {
                this.f19478u = strReplaceAll != null ? d.a(strReplaceAll) : null;
                return;
            }
        }
        int i9 = 0;
        while (i9 < f19441k0.length) {
            if ((i9 != 4 || this.f19466i) && (eVar = f19444n0[i9].get(str3)) != null) {
                if (strReplaceAll != null) {
                    Pair<Integer, Integer> pairD = D(strReplaceAll);
                    if (eVar.f19496c == ((Integer) pairD.first).intValue() || eVar.f19496c == ((Integer) pairD.second).intValue()) {
                        i6 = eVar.f19496c;
                    } else {
                        int i10 = eVar.f19497d;
                        if (i10 == -1 || !(i10 == ((Integer) pairD.first).intValue() || eVar.f19497d == ((Integer) pairD.second).intValue())) {
                            int i11 = eVar.f19496c;
                            if (i11 == i8 || i11 == 7 || i11 == 2) {
                                i6 = i11;
                            } else if (f19453w) {
                                String[] strArr = X;
                                String str4 = strArr[eVar.f19496c];
                                if (eVar.f19497d != -1) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(", ");
                                    sb.append(strArr[eVar.f19497d]);
                                }
                                String str5 = strArr[((Integer) pairD.first).intValue()];
                                if (((Integer) pairD.second).intValue() != -1) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(", ");
                                    sb2.append(strArr[((Integer) pairD.second).intValue()]);
                                }
                            }
                        } else {
                            i6 = eVar.f19497d;
                        }
                    }
                    switch (i6) {
                        case 1:
                            i7 = i8;
                            this.f19463f[i9].put(str3, d.a(strReplaceAll));
                            continue;
                        case 2:
                        case 7:
                            i7 = i8;
                            this.f19463f[i9].put(str3, d.e(strReplaceAll));
                            continue;
                        case 3:
                            i7 = i8;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i12 = 0; i12 < strArrSplit.length; i12++) {
                                iArr[i12] = Integer.parseInt(strArrSplit[i12]);
                            }
                            this.f19463f[i9].put(str3, d.k(iArr, this.f19465h));
                            continue;
                        case 4:
                            i7 = i8;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i13 = 0; i13 < strArrSplit2.length; i13++) {
                                jArr[i13] = Long.parseLong(strArrSplit2[i13]);
                            }
                            this.f19463f[i9].put(str3, d.g(jArr, this.f19465h));
                            continue;
                        case 5:
                            i7 = i8;
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            f[] fVarArr = new f[strArrSplit3.length];
                            for (int i14 = 0; i14 < strArrSplit3.length; i14++) {
                                String[] strArrSplit4 = strArrSplit3[i14].split("/", -1);
                                fVarArr[i14] = new f((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[i7]), null);
                            }
                            this.f19463f[i9].put(str3, d.i(fVarArr, this.f19465h));
                            continue;
                        case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                            i7 = i8;
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i15 = 0; i15 < strArrSplit5.length; i15++) {
                                iArr2[i15] = Integer.parseInt(strArrSplit5[i15]);
                            }
                            this.f19463f[i9].put(str3, d.c(iArr2, this.f19465h));
                            continue;
                        case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            f[] fVarArr2 = new f[strArrSplit6.length];
                            int i16 = 0;
                            while (i16 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i16].split("/", -1);
                                fVarArr2[i16] = new f((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i8]), null);
                                i16++;
                                i8 = i8;
                                strArrSplit6 = strArrSplit6;
                            }
                            i7 = i8;
                            this.f19463f[i9].put(str3, d.d(fVarArr2, this.f19465h));
                            continue;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i17 = 0; i17 < strArrSplit8.length; i17++) {
                                dArr[i17] = Double.parseDouble(strArrSplit8[i17]);
                            }
                            this.f19463f[i9].put(str3, d.b(dArr, this.f19465h));
                            break;
                    }
                } else {
                    this.f19463f[i9].remove(str3);
                }
                i7 = i8;
            } else {
                i7 = i8;
            }
            i9++;
            i8 = i7;
        }
    }

    public void i0(Location location) {
        if (location == null) {
            return;
        }
        h0("GPSProcessingMethod", location.getProvider());
        j0(location.getLatitude(), location.getLongitude());
        g0(location.getAltitude());
        h0("GPSSpeedRef", "K");
        h0("GPSSpeed", f.b((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = V.format(new Date(location.getTime())).split("\\s+", -1);
        h0("GPSDateStamp", strArrSplit[0]);
        h0("GPSTimeStamp", strArrSplit[1]);
    }

    public double j(double d7) {
        double dL = l("GPSAltitude", -1.0d);
        int iM = m("GPSAltitudeRef", -1);
        if (dL < 0.0d || iM < 0) {
            return d7;
        }
        return dL * ((double) (iM != 1 ? 1 : -1));
    }

    public void j0(double d7, double d8) {
        if (d7 < -90.0d || d7 > 90.0d || Double.isNaN(d7)) {
            throw new IllegalArgumentException("Latitude value " + d7 + " is not valid.");
        }
        if (d8 < -180.0d || d8 > 180.0d || Double.isNaN(d8)) {
            throw new IllegalArgumentException("Longitude value " + d8 + " is not valid.");
        }
        h0("GPSLatitudeRef", d7 >= 0.0d ? "N" : "S");
        h0("GPSLatitude", f(Math.abs(d7)));
        h0("GPSLongitudeRef", d8 >= 0.0d ? "E" : "W");
        h0("GPSLongitude", f(Math.abs(d8)));
    }

    public String k(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarN = n(str);
        if (dVarN == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            if (!f19445o0.contains(str)) {
                return dVarN.n(this.f19465h);
            }
            try {
                return Double.toString(dVarN.l(this.f19465h));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i6 = dVarN.f19490a;
        if (i6 != 5 && i6 != 10) {
            return null;
        }
        f[] fVarArr = (f[]) dVarN.o(this.f19465h);
        if (fVarArr == null || fVarArr.length != 3) {
            Arrays.toString(fVarArr);
            return null;
        }
        f fVar = fVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (fVar.f19498a / fVar.f19499b));
        f fVar2 = fVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (fVar2.f19498a / fVar2.f19499b));
        f fVar3 = fVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.f19498a / fVar3.f19499b)));
    }

    public double l(String str, double d7) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarN = n(str);
        if (dVarN != null) {
            try {
                return dVarN.l(this.f19465h);
            } catch (NumberFormatException unused) {
            }
        }
        return d7;
    }

    public int m(String str, int i6) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarN = n(str);
        if (dVarN != null) {
            try {
                return dVarN.m(this.f19465h);
            } catch (NumberFormatException unused) {
            }
        }
        return i6;
    }

    public double[] q() {
        String strK = k("GPSLatitude");
        String strK2 = k("GPSLatitudeRef");
        String strK3 = k("GPSLongitude");
        String strK4 = k("GPSLongitudeRef");
        if (strK == null || strK2 == null || strK3 == null || strK4 == null) {
            return null;
        }
        try {
            return new double[]{g(strK, strK2), g(strK3, strK4)};
        } catch (IllegalArgumentException unused) {
            String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strK, strK2, strK3, strK4);
            return null;
        }
    }

    public int w() {
        switch (m("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public byte[] z() {
        int i6 = this.f19472o;
        if (i6 == 6 || i6 == 7) {
            return A();
        }
        return null;
    }

    private static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final DataInputStream f19483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f19484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ByteOrder f19485c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f19486d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f19487e;

        b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f19487e = bArr.length;
        }

        public int a() {
            return this.f19487e;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f19483a.available();
        }

        public int b() {
            return this.f19484b;
        }

        public byte[] f() throws IOException {
            byte[] bArrCopyOf = new byte[1024];
            int i6 = 0;
            while (true) {
                if (i6 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                }
                int i7 = this.f19483a.read(bArrCopyOf, i6, bArrCopyOf.length - i6);
                if (i7 == -1) {
                    return Arrays.copyOf(bArrCopyOf, i6);
                }
                i6 += i7;
                this.f19484b += i7;
            }
        }

        public long i() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        public void k(ByteOrder byteOrder) {
            this.f19485c = byteOrder;
        }

        public void l(int i6) throws IOException {
            int i7 = 0;
            while (i7 < i6) {
                int i8 = i6 - i7;
                int iSkip = (int) this.f19483a.skip(i8);
                if (iSkip <= 0) {
                    if (this.f19486d == null) {
                        this.f19486d = new byte[8192];
                    }
                    iSkip = this.f19483a.read(this.f19486d, 0, Math.min(8192, i8));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i6 + " bytes.");
                    }
                }
                i7 += iSkip;
            }
            this.f19484b += i7;
        }

        @Override // java.io.InputStream
        public void mark(int i6) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f19484b++;
            return this.f19483a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f19484b++;
            return this.f19483a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f19484b++;
            int i6 = this.f19483a.read();
            if (i6 >= 0) {
                return (byte) i6;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f19484b += 2;
            return this.f19483a.readChar();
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
        public void readFully(byte[] bArr, int i6, int i7) throws IOException {
            this.f19484b += i7;
            this.f19483a.readFully(bArr, i6, i7);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f19484b += 4;
            int i6 = this.f19483a.read();
            int i7 = this.f19483a.read();
            int i8 = this.f19483a.read();
            int i9 = this.f19483a.read();
            if ((i6 | i7 | i8 | i9) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f19485c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i9 << 24) + (i8 << 16) + (i7 << 8) + i6;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i6 << 24) + (i7 << 16) + (i8 << 8) + i9;
            }
            throw new IOException("Invalid byte order: " + this.f19485c);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f19484b += 8;
            int i6 = this.f19483a.read();
            int i7 = this.f19483a.read();
            int i8 = this.f19483a.read();
            int i9 = this.f19483a.read();
            int i10 = this.f19483a.read();
            int i11 = this.f19483a.read();
            int i12 = this.f19483a.read();
            int i13 = this.f19483a.read();
            if ((i6 | i7 | i8 | i9 | i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f19485c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i13) << 56) + (((long) i12) << 48) + (((long) i11) << 40) + (((long) i10) << 32) + (((long) i9) << 24) + (((long) i8) << 16) + (((long) i7) << 8) + ((long) i6);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i6) << 56) + (((long) i7) << 48) + (((long) i8) << 40) + (((long) i9) << 32) + (((long) i10) << 24) + (((long) i11) << 16) + (((long) i12) << 8) + ((long) i13);
            }
            throw new IOException("Invalid byte order: " + this.f19485c);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i6;
            this.f19484b += 2;
            int i7 = this.f19483a.read();
            int i8 = this.f19483a.read();
            if ((i7 | i8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f19485c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                i6 = (i8 << 8) + i7;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    throw new IOException("Invalid byte order: " + this.f19485c);
                }
                i6 = (i7 << 8) + i8;
            }
            return (short) i6;
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f19484b += 2;
            return this.f19483a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f19484b++;
            return this.f19483a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f19484b += 2;
            int i6 = this.f19483a.read();
            int i7 = this.f19483a.read();
            if ((i6 | i7) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f19485c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i7 << 8) + i6;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i6 << 8) + i7;
            }
            throw new IOException("Invalid byte order: " + this.f19485c);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i6) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i6, int i7) throws IOException {
            int i8 = this.f19483a.read(bArr, i6, i7);
            this.f19484b += i8;
            return i8;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f19484b += bArr.length;
            this.f19483a.readFully(bArr);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f19483a = dataInputStream;
            dataInputStream.mark(0);
            this.f19484b = 0;
            this.f19485c = byteOrder;
            this.f19487e = inputStream instanceof b ? ((b) inputStream).a() : -1;
        }
    }

    private static class g extends b {
        g(byte[] bArr) throws IOException {
            super(bArr);
            this.f19483a.mark(Integer.MAX_VALUE);
        }

        public void q(long j6) throws IOException {
            int i6 = this.f19484b;
            if (i6 > j6) {
                this.f19484b = 0;
                this.f19483a.reset();
            } else {
                j6 -= (long) i6;
            }
            l((int) j6);
        }

        g(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f19483a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f19495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f19497d;

        e(String str, int i6, int i7) {
            this.f19495b = str;
            this.f19494a = i6;
            this.f19496c = i7;
            this.f19497d = -1;
        }

        boolean a(int i6) {
            int i7;
            int i8 = this.f19496c;
            if (i8 == 7 || i6 == 7 || i8 == i6 || (i7 = this.f19497d) == i6) {
                return true;
            }
            if ((i8 == 4 || i7 == 4) && i6 == 3) {
                return true;
            }
            if ((i8 == 9 || i7 == 9) && i6 == 8) {
                return true;
            }
            return (i8 == 12 || i7 == 12) && i6 == 11;
        }

        e(String str, int i6, int i7, int i8) {
            this.f19495b = str;
            this.f19494a = i6;
            this.f19496c = i7;
            this.f19497d = i8;
        }
    }

    public a(InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public a(InputStream inputStream, int i6) throws Throwable {
        e[][] eVarArr = f19441k0;
        this.f19463f = new HashMap[eVarArr.length];
        this.f19464g = new HashSet(eVarArr.length);
        this.f19465h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f19458a = null;
            boolean z6 = i6 == 1;
            this.f19462e = z6;
            if (z6) {
                this.f19460c = null;
                this.f19459b = null;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f19460c = (AssetManager.AssetInputStream) inputStream;
                this.f19459b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (O(fileInputStream.getFD())) {
                    this.f19460c = null;
                    this.f19459b = fileInputStream.getFD();
                } else {
                    this.f19460c = null;
                    this.f19459b = null;
                }
            } else {
                this.f19460c = null;
                this.f19459b = null;
            }
            T(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }
}
