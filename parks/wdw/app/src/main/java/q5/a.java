package q5;

import android.content.res.AssetManager;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.camera.core.impl.utils.Exif;
import androidx.core.app.NotificationCompat;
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

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final SimpleDateFormat V;
    private static final SimpleDateFormat W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final e[] f20515a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final e[] f20516b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final e[] f20517c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final e[] f20518d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final e[] f20519e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final e f20520f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final e[] f20521g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final e[] f20522h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final e[] f20523i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final e[] f20524j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    static final e[][] f20525k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final e[] f20526l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final HashMap<Integer, e>[] f20527m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final HashMap<String, e>[] f20528n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final Set<String> f20529o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final HashMap<Integer, Integer> f20530p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final Charset f20531q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    static final byte[] f20532r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final byte[] f20533s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final Pattern f20534t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Pattern f20535u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final Pattern f20536v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final Pattern f20538w0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f20542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDescriptor f20543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f20544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, d>[] f20547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set<Integer> f20548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteOrder f20549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f20553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f20554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f20555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f20556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f20557p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f20558q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f20559r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f20560s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f20561t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f20562u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f20563v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final boolean f20537w = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<Integer> f20539x = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List<Integer> f20540y = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f20541z = {8, 8, 8};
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

    /* JADX INFO: renamed from: q5.a$a, reason: collision with other inner class name */
    class C0258a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f20564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f20565b;

        C0258a(g gVar) {
            this.f20565b = gVar;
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
                long j7 = this.f20564a;
                if (j7 != j6) {
                    if (j7 >= 0 && j6 >= j7 + ((long) this.f20565b.available())) {
                        return -1;
                    }
                    this.f20565b.K(j6);
                    this.f20564a = j6;
                }
                if (i7 > this.f20565b.available()) {
                    i7 = this.f20565b.available();
                }
                int i8 = this.f20565b.read(bArr, i6, i7);
                if (i8 >= 0) {
                    this.f20564a += (long) i8;
                    return i8;
                }
            } catch (IOException unused) {
            }
            this.f20564a = -1L;
            return -1;
        }
    }

    private static class c extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DataOutputStream f20572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteOrder f20573b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f20572a = new DataOutputStream(outputStream);
            this.f20573b = byteOrder;
        }

        public void a(ByteOrder byteOrder) {
            this.f20573b = byteOrder;
        }

        public void b(int i6) throws IOException {
            this.f20572a.write(i6);
        }

        public void c(int i6) throws IOException {
            ByteOrder byteOrder = this.f20573b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f20572a.write(i6 & 255);
                this.f20572a.write((i6 >>> 8) & 255);
                this.f20572a.write((i6 >>> 16) & 255);
                this.f20572a.write((i6 >>> 24) & 255);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f20572a.write((i6 >>> 24) & 255);
                this.f20572a.write((i6 >>> 16) & 255);
                this.f20572a.write((i6 >>> 8) & 255);
                this.f20572a.write(i6 & 255);
            }
        }

        public void l(short s5) throws IOException {
            ByteOrder byteOrder = this.f20573b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.f20572a.write(s5 & 255);
                this.f20572a.write((s5 >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.f20572a.write((s5 >>> 8) & 255);
                this.f20572a.write(s5 & 255);
            }
        }

        public void m(long j6) throws IOException {
            if (j6 > 4294967295L) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
            }
            c((int) j6);
        }

        public void n(int i6) throws IOException {
            if (i6 > 65535) {
                throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
            }
            l((short) i6);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f20572a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i6, int i7) throws IOException {
            this.f20572a.write(bArr, i6, i7);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f20575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f20576c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f20577d;

        d(int i6, int i7, byte[] bArr) {
            this(i6, i7, -1L, bArr);
        }

        public static d a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.f20531q0);
            return new d(1, bytes.length, bytes);
        }

        public static d b(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.Y[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d6 : dArr) {
                byteBufferWrap.putDouble(d6);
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
                byteBufferWrap.putInt((int) fVar.f20582a);
                byteBufferWrap.putInt((int) fVar.f20583b);
            }
            return new d(10, fVarArr.length, byteBufferWrap.array());
        }

        public static d e(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f20531q0);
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
                byteBufferWrap.putInt((int) fVar.f20582a);
                byteBufferWrap.putInt((int) fVar.f20583b);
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
                sb.append(fVarArr[i6].f20582a);
                sb.append('/');
                sb.append(fVarArr[i6].f20583b);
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
            byte b6;
            byte b7;
            b bVar2 = null;
            try {
                bVar = new b(this.f20577d);
                try {
                    bVar.F(byteOrder);
                    int length = 0;
                    switch (this.f20574a) {
                        case 1:
                        case 6:
                            byte[] bArr = this.f20577d;
                            if (bArr.length != 1 || (b6 = bArr[0]) < 0 || b6 > 1) {
                                String str = new String(bArr, a.f20531q0);
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException unused) {
                                }
                                return str;
                            }
                            String str2 = new String(new char[]{(char) (b6 + 48)});
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused2) {
                            }
                            return str2;
                        case 2:
                        case 7:
                            if (this.f20575b >= a.Z.length) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= a.Z.length) {
                                        length = a.Z.length;
                                    } else if (this.f20577d[i6] == a.Z[i6]) {
                                        i6++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < this.f20575b && (b7 = this.f20577d[length]) != 0) {
                                if (b7 >= 32) {
                                    sb.append((char) b7);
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
                            int[] iArr = new int[this.f20575b];
                            while (length < this.f20575b) {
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
                            long[] jArr = new long[this.f20575b];
                            while (length < this.f20575b) {
                                jArr[length] = bVar.E();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused5) {
                            }
                            return jArr;
                        case 5:
                            f[] fVarArr = new f[this.f20575b];
                            while (length < this.f20575b) {
                                fVarArr[length] = new f(bVar.E(), bVar.E(), null);
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused6) {
                            }
                            return fVarArr;
                        case 8:
                            int[] iArr2 = new int[this.f20575b];
                            while (length < this.f20575b) {
                                iArr2[length] = bVar.readShort();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused7) {
                            }
                            return iArr2;
                        case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                            int[] iArr3 = new int[this.f20575b];
                            while (length < this.f20575b) {
                                iArr3[length] = bVar.readInt();
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused8) {
                            }
                            return iArr3;
                        case 10:
                            f[] fVarArr2 = new f[this.f20575b];
                            while (length < this.f20575b) {
                                fVarArr2[length] = new f(bVar.readInt(), bVar.readInt(), null);
                                length++;
                            }
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused9) {
                            }
                            return fVarArr2;
                        case 11:
                            double[] dArr = new double[this.f20575b];
                            while (length < this.f20575b) {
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
                            double[] dArr2 = new double[this.f20575b];
                            while (length < this.f20575b) {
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
            return a.Y[this.f20574a] * this.f20575b;
        }

        public String toString() {
            return "(" + a.X[this.f20574a] + ", data length:" + this.f20577d.length + ")";
        }

        d(int i6, int i7, long j6, byte[] bArr) {
            this.f20574a = i6;
            this.f20575b = i7;
            this.f20576c = j6;
            this.f20577d = bArr;
        }
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f20583b;

        /* synthetic */ f(long j6, long j7, C0258a c0258a) {
            this(j6, j7);
        }

        public static f b(double d6) {
            long j6;
            long j7;
            long j8 = 1;
            if (d6 >= 9.223372036854776E18d || d6 <= -9.223372036854776E18d) {
                return new f(d6 > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
            }
            double dAbs = Math.abs(d6);
            long j9 = 0;
            long j10 = 1;
            double d7 = dAbs;
            long j11 = 0;
            while (true) {
                double d8 = d7 % 1.0d;
                long j12 = (long) (d7 - d8);
                j6 = j11 + (j12 * j8);
                j7 = (j12 * j9) + j10;
                d7 = 1.0d / d8;
                long j13 = j8;
                if (Math.abs(dAbs - (j6 / j7)) <= 1.0E-8d * dAbs) {
                    break;
                }
                j10 = j9;
                j8 = j6;
                j11 = j13;
                j9 = j7;
            }
            if (d6 < 0.0d) {
                j6 = -j6;
            }
            return new f(j6, j7);
        }

        public double a() {
            return this.f20582a / this.f20583b;
        }

        public String toString() {
            return this.f20582a + "/" + this.f20583b;
        }

        private f(long j6, long j7) {
            if (j7 == 0) {
                this.f20582a = 0L;
                this.f20583b = 1L;
            } else {
                this.f20582a = j6;
                this.f20583b = j7;
            }
        }
    }

    static {
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", 700, 1)};
        f20515a0 = eVarArr;
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", 37121, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f20516b0 = eVarArr2;
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        f20517c0 = eVarArr3;
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        f20518d0 = eVarArr4;
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", 270, 2), new e("Make", 271, 2), new e("Model", 272, 2), new e("StripOffsets", 273, 3, 4), new e(Exif.TAG_THUMBNAIL_ORIENTATION, 274, 3), new e("SamplesPerPixel", 277, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", 279, 3, 4), new e("XResolution", 282, 5), new e("YResolution", 283, 5), new e("PlanarConfiguration", 284, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", 306, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", 529, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f20519e0 = eVarArr5;
        f20520f0 = new e("StripOffsets", 273, 3);
        e[] eVarArr6 = {new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)};
        f20521g0 = eVarArr6;
        e[] eVarArr7 = {new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)};
        f20522h0 = eVarArr7;
        e[] eVarArr8 = {new e("AspectFrame", 4371, 3)};
        f20523i0 = eVarArr8;
        e[] eVarArr9 = {new e("ColorSpace", 55, 3)};
        f20524j0 = eVarArr9;
        e[][] eVarArr10 = {eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, eVarArr6, eVarArr7, eVarArr8, eVarArr9};
        f20525k0 = eVarArr10;
        f20526l0 = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f20527m0 = new HashMap[eVarArr10.length];
        f20528n0 = new HashMap[eVarArr10.length];
        f20529o0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f20530p0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        f20531q0 = charsetForName;
        f20532r0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f20533s0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        V = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        W = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i6 = 0;
        while (true) {
            e[][] eVarArr11 = f20525k0;
            if (i6 >= eVarArr11.length) {
                HashMap<Integer, Integer> map = f20530p0;
                e[] eVarArr12 = f20526l0;
                map.put(Integer.valueOf(eVarArr12[0].f20578a), 5);
                map.put(Integer.valueOf(eVarArr12[1].f20578a), 1);
                map.put(Integer.valueOf(eVarArr12[2].f20578a), 2);
                map.put(Integer.valueOf(eVarArr12[3].f20578a), 3);
                map.put(Integer.valueOf(eVarArr12[4].f20578a), 7);
                map.put(Integer.valueOf(eVarArr12[5].f20578a), 8);
                f20534t0 = Pattern.compile(".*[1-9].*");
                f20535u0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f20536v0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f20538w0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f20527m0[i6] = new HashMap<>();
            f20528n0[i6] = new HashMap<>();
            for (e eVar : eVarArr11[i6]) {
                f20527m0[i6].put(Integer.valueOf(eVar.f20578a), eVar);
                f20528n0[i6].put(eVar.f20579b, eVar);
            }
            i6++;
        }
    }

    public a(String str) throws Throwable {
        e[][] eVarArr = f20525k0;
        this.f20547f = new HashMap[eVarArr.length];
        this.f20548g = new HashSet(eVarArr.length);
        this.f20549h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        G(str);
    }

    private void B(b bVar) throws Throwable {
        if (f20537w) {
            Objects.toString(bVar);
        }
        bVar.F(ByteOrder.LITTLE_ENDIAN);
        bVar.H(M.length);
        int i6 = bVar.readInt() + 8;
        byte[] bArr = N;
        bVar.H(bArr.length);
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
                    byte[] bArr3 = f20532r0;
                    if (q5.b.f(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i7);
                    }
                    this.f20557p = i8;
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
                bVar.H(i7);
            } catch (EOFException e6) {
                throw new IOException("Encountered corrupt WebP file.", e6);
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
        int iM = dVar.m(this.f20549h);
        int iM2 = dVar2.m(this.f20549h);
        if (this.f20545d == 7) {
            iM += this.f20558q;
        }
        if (iM <= 0 || iM2 <= 0) {
            return;
        }
        this.f20550i = true;
        if (this.f20542a == null && this.f20544c == null && this.f20543b == null) {
            byte[] bArr = new byte[iM2];
            bVar.H(iM);
            bVar.readFully(bArr);
            this.f20555n = bArr;
        }
        this.f20553l = iM;
        this.f20554m = iM2;
    }

    private void F(b bVar, HashMap<String, d> map) throws IOException {
        d dVar = map.get("StripOffsets");
        d dVar2 = map.get("StripByteCounts");
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrC = q5.b.c(dVar.o(this.f20549h));
        long[] jArrC2 = q5.b.c(dVar2.o(this.f20549h));
        if (jArrC == null || jArrC.length == 0 || jArrC2 == null || jArrC2.length == 0 || jArrC.length != jArrC2.length) {
            return;
        }
        long j6 = 0;
        for (long j7 : jArrC2) {
            j6 += j7;
        }
        int i6 = (int) j6;
        byte[] bArr = new byte[i6];
        this.f20552k = true;
        this.f20551j = true;
        this.f20550i = true;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < jArrC.length; i9++) {
            int i10 = (int) jArrC[i9];
            int i11 = (int) jArrC2[i9];
            if (i9 < jArrC.length - 1 && i10 + i11 != jArrC[i9 + 1]) {
                this.f20552k = false;
            }
            int i12 = i10 - i7;
            if (i12 < 0) {
                return;
            }
            try {
                bVar.H(i12);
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
        this.f20555n = bArr;
        if (this.f20552k) {
            this.f20553l = (int) jArrC[0];
            this.f20554m = i6;
        }
    }

    private void G(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.f20544c = null;
        this.f20542a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (O(fileInputStream2.getFD())) {
                    this.f20543b = fileInputStream2.getFD();
                } else {
                    this.f20543b = null;
                }
                T(fileInputStream2);
                q5.b.b(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                q5.b.b(fileInputStream);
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
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                for (long j8 = 0; j8 < j7 / 4; j8++) {
                    try {
                        bVar2.readFully(bArr3);
                        if (j8 != 1) {
                            if (Arrays.equals(bArr3, E)) {
                                z5 = true;
                            } else if (Arrays.equals(bArr3, F)) {
                                z6 = true;
                            } else if (Arrays.equals(bArr3, G) || Arrays.equals(bArr3, H)) {
                                z7 = true;
                            }
                            if (!z5) {
                                continue;
                            } else {
                                if (z6) {
                                    bVar2.close();
                                    return 12;
                                }
                                if (z7) {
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
                this.f20549h = byteOrderW;
                bVar2.F(byteOrderW);
                short s5 = bVar2.readShort();
                boolean z5 = s5 == 20306 || s5 == 21330;
                bVar2.close();
                return z5;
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
                this.f20549h = byteOrderW;
                bVar2.F(byteOrderW);
                boolean z5 = bVar2.readShort() == 85;
                bVar2.close();
                return z5;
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
        int[] iArr = (int[]) dVar2.o(this.f20549h);
        int[] iArr2 = f20541z;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.f20545d != 3 || (dVar = map.get("PhotometricInterpretation")) == null) {
            return false;
        }
        int iM = dVar.m(this.f20549h);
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
        return dVar.m(this.f20549h) <= 512 && dVar2.m(this.f20549h) <= 512;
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
        for (int i6 = 0; i6 < f20525k0.length; i6++) {
            try {
                try {
                    this.f20547f[i6] = new HashMap<>();
                } catch (IOException | UnsupportedOperationException unused) {
                    boolean z5 = f20537w;
                    e();
                    if (z5) {
                        V();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                e();
                if (f20537w) {
                    V();
                }
                throw th;
            }
        }
        if (!this.f20546e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f20545d = r(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (l0(this.f20545d)) {
            g gVar = new g(inputStream);
            if (!this.f20546e) {
                int i7 = this.f20545d;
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
                if (f20537w) {
                    V();
                    return;
                }
                return;
            }
            gVar.K(this.f20557p);
            k0(gVar);
        } else {
            b bVar = new b(inputStream);
            int i8 = this.f20545d;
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
        if (f20537w) {
            V();
        }
    }

    private void U(b bVar) throws IOException {
        ByteOrder byteOrderW = W(bVar);
        this.f20549h = byteOrderW;
        bVar.F(byteOrderW);
        int unsignedShort = bVar.readUnsignedShort();
        int i6 = this.f20545d;
        if (i6 != 7 && i6 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i7 = bVar.readInt();
        if (i7 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i7);
        }
        int i8 = i7 - 8;
        if (i8 > 0) {
            bVar.H(i8);
        }
    }

    private void V() throws Throwable {
        for (int i6 = 0; i6 < this.f20547f.length; i6++) {
            this.f20547f[i6].size();
            for (Map.Entry<String, d> entry : this.f20547f[i6].entrySet()) {
                d value = entry.getValue();
                entry.getKey();
                value.toString();
                value.n(this.f20549h);
            }
        }
    }

    private ByteOrder W(b bVar) throws IOException {
        short s5 = bVar.readShort();
        if (s5 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s5 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s5));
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
        boolean z5;
        int unsignedShort;
        long jE;
        this.f20548g.add(Integer.valueOf(gVar.n()));
        short s5 = gVar.readShort();
        if (s5 <= 0) {
            return;
        }
        short s6 = 0;
        while (s6 < s5) {
            int unsignedShort2 = gVar.readUnsignedShort();
            int unsignedShort3 = gVar.readUnsignedShort();
            int i8 = gVar.readInt();
            long jN = ((long) gVar.n()) + 4;
            e eVar = f20527m0[i6].get(Integer.valueOf(unsignedShort2));
            boolean z6 = f20537w;
            if (z6) {
                i7 = 4;
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i6), Integer.valueOf(unsignedShort2), eVar != null ? eVar.f20579b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i8));
            } else {
                i7 = 4;
            }
            if (eVar != null && unsignedShort3 > 0) {
                int[] iArr = Y;
                if (unsignedShort3 >= iArr.length) {
                    j6 = 0;
                } else if (eVar.a(unsignedShort3)) {
                    if (unsignedShort3 == 7) {
                        unsignedShort3 = eVar.f20580c;
                    }
                    j6 = ((long) i8) * ((long) iArr[unsignedShort3]);
                    z5 = j6 >= 0 && j6 <= 2147483647L;
                } else {
                    if (z6) {
                        String str = X[unsignedShort3];
                    }
                    j6 = 0;
                }
            } else {
                j6 = 0;
            }
            if (z5) {
                if (j6 > 4) {
                    int i9 = gVar.readInt();
                    if (this.f20545d == 7) {
                        if ("MakerNote".equals(eVar.f20579b)) {
                            this.f20558q = i9;
                        } else if (i6 == 6 && "ThumbnailImage".equals(eVar.f20579b)) {
                            this.f20559r = i9;
                            this.f20560s = i8;
                            d dVarJ = d.j(6, this.f20549h);
                            d dVarF = d.f(this.f20559r, this.f20549h);
                            d dVarF2 = d.f(this.f20560s, this.f20549h);
                            this.f20547f[i7].put("Compression", dVarJ);
                            this.f20547f[i7].put("JPEGInterchangeFormat", dVarF);
                            this.f20547f[i7].put("JPEGInterchangeFormatLength", dVarF2);
                        }
                    }
                    gVar.K(i9);
                } else {
                    z6 = z6;
                    unsignedShort2 = unsignedShort2;
                }
                Integer num = f20530p0.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i7) {
                            jE = gVar.E();
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = gVar.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = gVar.readInt();
                        } else {
                            jE = -1;
                        }
                        if (z6) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(jE), eVar.f20579b);
                        }
                        if (jE > 0 || (gVar.b() != -1 && jE >= gVar.b())) {
                            if (z6) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Skip jump into the IFD since its offset is invalid: ");
                                sb.append(jE);
                                if (gVar.b() != -1) {
                                    gVar.b();
                                }
                            }
                        } else if (!this.f20548g.contains(Integer.valueOf((int) jE))) {
                            gVar.K(jE);
                            Y(gVar, num.intValue());
                        }
                        gVar.K(jN);
                    } else {
                        unsignedShort = gVar.readUnsignedShort();
                    }
                    jE = unsignedShort;
                    if (z6) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(jE), eVar.f20579b);
                    }
                    if (jE > 0) {
                        if (z6) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Skip jump into the IFD since its offset is invalid: ");
                            sb2.append(jE);
                            if (gVar.b() != -1) {
                                gVar.b();
                            }
                        }
                    } else if (z6) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Skip jump into the IFD since its offset is invalid: ");
                        sb3.append(jE);
                        if (gVar.b() != -1) {
                            gVar.b();
                        }
                    }
                    gVar.K(jN);
                } else {
                    int iN = gVar.n() + this.f20557p;
                    byte[] bArr = new byte[(int) j6];
                    gVar.readFully(bArr);
                    d dVar = new d(unsignedShort3, i8, iN, bArr);
                    this.f20547f[i6].put(eVar.f20579b, dVar);
                    if ("DNGVersion".equals(eVar.f20579b)) {
                        this.f20545d = 3;
                    }
                    if ((("Make".equals(eVar.f20579b) || "Model".equals(eVar.f20579b)) && dVar.n(this.f20549h).contains("PENTAX")) || ("Compression".equals(eVar.f20579b) && dVar.m(this.f20549h) == 65535)) {
                        this.f20545d = 8;
                    }
                    if (gVar.n() != jN) {
                        gVar.K(jN);
                    }
                }
            } else {
                gVar.K(jN);
                s6 = s6;
            }
            s6 = (short) (s6 + 1);
            s5 = s5;
        }
        int i10 = gVar.readInt();
        if (f20537w) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i10));
        }
        long j7 = i10;
        if (j7 <= 0 || this.f20548g.contains(Integer.valueOf(i10))) {
            return;
        }
        gVar.K(j7);
        if (this.f20547f[4].isEmpty()) {
            Y(gVar, 4);
        } else if (this.f20547f[5].isEmpty()) {
            Y(gVar, 5);
        }
    }

    private void Z(String str) {
        for (int i6 = 0; i6 < f20525k0.length; i6++) {
            this.f20547f[i6].remove(str);
        }
    }

    private void a0(int i6, String str, String str2) {
        if (this.f20547f[i6].isEmpty() || this.f20547f[i6].get(str) == null) {
            return;
        }
        HashMap<String, d> map = this.f20547f[i6];
        map.put(str2, map.get(str));
        this.f20547f[i6].remove(str);
    }

    private void b0(g gVar, int i6) throws Throwable {
        d dVar = this.f20547f[i6].get("ImageLength");
        d dVar2 = this.f20547f[i6].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f20547f[i6].get("JPEGInterchangeFormat");
            d dVar4 = this.f20547f[i6].get("JPEGInterchangeFormatLength");
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int iM = dVar3.m(this.f20549h);
            int iM2 = dVar3.m(this.f20549h);
            gVar.K(iM);
            byte[] bArr = new byte[iM2];
            gVar.readFully(bArr);
            p(new b(bArr), iM, i6);
        }
    }

    private void d0(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr;
        if (f20537w) {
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
        this.f20557p = q0(cVar);
        if (this.f20562u != null) {
            cVar.write(-1);
            cVar.b(-31);
            byte[] bArr2 = f20533s0;
            cVar.n(bArr2.length + 2 + this.f20562u.f20577d.length);
            cVar.write(bArr2);
            cVar.write(this.f20562u.f20577d);
            this.f20563v = true;
        }
        byte[] bArr3 = new byte[NotificationCompat.FLAG_BUBBLE];
        while (bVar.readByte() == -1) {
            byte b6 = bVar.readByte();
            if (b6 == -39 || b6 == -38) {
                cVar.b(-1);
                cVar.b(b6);
                q5.b.d(bVar, cVar);
                return;
            }
            if (b6 != -31) {
                cVar.b(-1);
                cVar.b(b6);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.n(unsignedShort);
                int i6 = unsignedShort - 2;
                if (i6 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i6 > 0) {
                    int i7 = bVar.read(bArr3, 0, Math.min(i6, NotificationCompat.FLAG_BUBBLE));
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
                byte[] bArr4 = f20533s0;
                if (length >= bArr4.length) {
                    bArr = new byte[bArr4.length];
                } else {
                    byte[] bArr5 = f20532r0;
                    bArr = length >= bArr5.length ? new byte[bArr5.length] : null;
                }
                if (bArr != null) {
                    bVar.readFully(bArr);
                    if (q5.b.f(bArr, f20532r0) || q5.b.f(bArr, bArr4)) {
                        bVar.H(length - bArr.length);
                    }
                }
                cVar.b(-1);
                cVar.b(b6);
                cVar.n(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    cVar.write(bArr);
                }
                while (length > 0) {
                    int i8 = bVar.read(bArr3, 0, Math.min(length, NotificationCompat.FLAG_BUBBLE));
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
            this.f20547f[0].put("DateTime", d.e(strK));
        }
        if (k("ImageWidth") == null) {
            this.f20547f[0].put("ImageWidth", d.f(0L, this.f20549h));
        }
        if (k("ImageLength") == null) {
            this.f20547f[0].put("ImageLength", d.f(0L, this.f20549h));
        }
        if (k("Orientation") == null) {
            this.f20547f[0].put("Orientation", d.f(0L, this.f20549h));
        }
        if (k("LightSource") == null) {
            this.f20547f[1].put("LightSource", d.f(0L, this.f20549h));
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
            boolean r0 = q5.a.f20537w
            if (r0 == 0) goto La
            java.util.Objects.toString(r9)
            java.util.Objects.toString(r10)
        La:
            q5.a$b r0 = new q5.a$b
            r0.<init>(r9)
            q5.a$c r9 = new q5.a$c
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = q5.a.K
            int r10 = r10.length
            q5.b.e(r0, r9, r10)
            q5.a$d r10 = r8.f20562u
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L26
            boolean r10 = r8.f20563v
            if (r10 == 0) goto L5b
        L26:
            r10 = r1
        L27:
            if (r1 != 0) goto L30
            if (r10 == 0) goto L2c
            goto L30
        L2c:
            q5.b.d(r0, r9)
            return
        L30:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L5d
            r9.c(r3)
            r9.c(r4)
            int r3 = r3 + 4
            q5.b.e(r0, r9, r3)
            int r3 = r8.f20557p
            if (r3 != 0) goto L50
            r8.r0(r9)
            r1 = r2
        L50:
            q5.a$d r3 = r8.f20562u
            if (r3 == 0) goto L27
            boolean r3 = r8.f20563v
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
            r0.H(r3)
            r1 = r2
            goto L27
        L6e:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto La0
            byte[] r5 = q5.a.L
            int r6 = r5.length
            if (r3 < r6) goto La0
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto L93
            q5.a$d r10 = r8.f20562u
            if (r10 == 0) goto L8f
            r8.s0(r9)
        L8f:
            r0.H(r6)
            goto L5b
        L93:
            r9.c(r3)
            r9.c(r4)
            r9.write(r7)
            q5.b.e(r0, r9, r6)
            goto L27
        La0:
            r9.c(r3)
            r9.c(r4)
            int r3 = r3 + 4
            q5.b.e(r0, r9, r3)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.a.e0(java.io.InputStream, java.io.OutputStream):void");
    }

    private String f(double d6) {
        long j6 = (long) d6;
        double d7 = d6 - j6;
        long j7 = (long) (d7 * 60.0d);
        return j6 + "/1," + j7 + "/1," + Math.round((d7 - (j7 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01f6 A[Catch: all -> 0x0061, Exception -> 0x0065, TryCatch #5 {Exception -> 0x0065, all -> 0x0061, blocks: (B:7:0x0032, B:9:0x003e, B:11:0x0052, B:12:0x0054, B:80:0x01da, B:82:0x01f6, B:83:0x01ff, B:19:0x0069, B:21:0x0078, B:23:0x0080, B:25:0x0084, B:28:0x0094, B:30:0x009f, B:31:0x00a4, B:32:0x00a6, B:36:0x00b4, B:37:0x00b9, B:38:0x00bd, B:39:0x00c9, B:41:0x00d1, B:45:0x00df, B:47:0x00e7, B:50:0x00ee, B:52:0x00fd, B:54:0x010d, B:69:0x0169, B:71:0x0175, B:72:0x017c, B:74:0x01b6, B:79:0x01d3, B:76:0x01c4, B:78:0x01cc, B:55:0x0121, B:56:0x0128, B:57:0x0129, B:59:0x0133, B:61:0x0139, B:65:0x0152, B:66:0x015a, B:67:0x0161), top: B:98:0x0032 }] */
    private void f0(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int iQ0;
        boolean z5;
        if (f20537w) {
            Objects.toString(inputStream);
            Objects.toString(outputStream);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = M;
        q5.b.e(bVar, cVar, bArr.length);
        int i11 = bVar.readInt();
        byte[] bArr2 = N;
        bVar.H(bArr2.length);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                    int i12 = this.f20557p;
                    if (i12 == 0) {
                        byte[] bArr3 = new byte[4];
                        bVar.readFully(bArr3);
                        byte[] bArr4 = Q;
                        boolean z6 = true;
                        if (Arrays.equals(bArr3, bArr4)) {
                            int i13 = bVar.readInt();
                            byte[] bArr5 = new byte[i13 % 2 == 1 ? i13 + 1 : i13];
                            bVar.readFully(bArr5);
                            byte b6 = (byte) (bArr5[0] | 8);
                            bArr5[0] = b6;
                            boolean z7 = ((b6 >> 1) & 1) == 1;
                            cVar2.write(bArr4);
                            cVar2.c(i13);
                            cVar2.write(bArr5);
                            if (z7) {
                                h(bVar, cVar2, T, null);
                                while (true) {
                                    byte[] bArr6 = new byte[4];
                                    try {
                                        bVar.readFully(bArr6);
                                        z5 = !Arrays.equals(bArr6, U);
                                    } catch (EOFException unused) {
                                        z5 = true;
                                    }
                                    if (z5) {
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
                                    z6 = false;
                                } else {
                                    i6 = -1;
                                    if (!Arrays.equals(bArr3, R)) {
                                        i7 = i15;
                                        i8 = 0;
                                        i9 = 0;
                                        z6 = false;
                                        i10 = 0;
                                    } else {
                                        if (bVar.readByte() != 47) {
                                            throw new IOException("Error checking VP8L signature");
                                        }
                                        i9 = bVar.readInt();
                                        int i16 = (i9 & 16383) + 1;
                                        int i17 = ((i9 & 268419072) >>> 14) + 1;
                                        if ((i9 & 268435456) == 0) {
                                            z6 = false;
                                        }
                                        i7 = i15 - 5;
                                        i10 = i16;
                                        i8 = i17;
                                    }
                                }
                                cVar2.write(bArr4);
                                cVar2.c(10);
                                byte[] bArr10 = new byte[10];
                                if (z6) {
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
                                cVar2.c(i14);
                                if (Arrays.equals(bArr3, bArr7)) {
                                    cVar2.write(bArr8);
                                    cVar2.write(P);
                                    cVar2.c(i9);
                                } else if (Arrays.equals(bArr3, R)) {
                                    cVar2.write(47);
                                    cVar2.c(i9);
                                }
                                q5.b.e(bVar, cVar2, i7);
                                iQ0 = q0(cVar2);
                            } else {
                                iQ0 = -1;
                                i6 = -1;
                            }
                        }
                        q5.b.e(bVar, cVar2, (i11 + 8) - bVar.n());
                        int size = byteArrayOutputStream2.size();
                        byte[] bArr11 = N;
                        cVar.c(size + bArr11.length);
                        cVar.write(bArr11);
                        if (iQ0 != i6) {
                            this.f20557p = cVar.f20572a.size() + iQ0;
                        }
                        byteArrayOutputStream2.writeTo(cVar);
                        q5.b.d(bVar, cVar);
                        q5.b.b(byteArrayOutputStream2);
                    }
                    q5.b.e(bVar, cVar2, (i12 - ((bArr.length + 4) + bArr2.length)) - 8);
                    bVar.H(4);
                    int i20 = bVar.readInt();
                    if (i20 % 2 != 0) {
                        i20++;
                    }
                    bVar.H(i20);
                    iQ0 = q0(cVar2);
                    i6 = -1;
                    q5.b.e(bVar, cVar2, (i11 + 8) - bVar.n());
                    int size2 = byteArrayOutputStream2.size();
                    byte[] bArr12 = N;
                    cVar.c(size2 + bArr12.length);
                    cVar.write(bArr12);
                    if (iQ0 != i6) {
                        this.f20557p = cVar.f20572a.size() + iQ0;
                    }
                    byteArrayOutputStream2.writeTo(cVar);
                    q5.b.d(bVar, cVar);
                    q5.b.b(byteArrayOutputStream2);
                } catch (Exception e6) {
                    e = e6;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    q5.b.b(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static double g(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d6 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d7 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d8 = d6 + (d7 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d8;
            }
            return -d8;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e6) {
            throw new IllegalArgumentException(e6);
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
        cVar.c(i6);
        if (i6 % 2 == 1) {
            i6++;
        }
        q5.b.e(bVar, cVar, i6);
    }

    private void k0(b bVar) throws Throwable {
        HashMap<String, d> map = this.f20547f[4];
        d dVar = map.get("Compression");
        if (dVar == null) {
            this.f20556o = 6;
            E(bVar, map);
            return;
        }
        int iM = dVar.m(this.f20549h);
        this.f20556o = iM;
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
        if (this.f20547f[i6].isEmpty() || this.f20547f[i7].isEmpty()) {
            return;
        }
        d dVar = this.f20547f[i6].get("ImageLength");
        d dVar2 = this.f20547f[i6].get("ImageWidth");
        d dVar3 = this.f20547f[i7].get("ImageLength");
        d dVar4 = this.f20547f[i7].get("ImageWidth");
        if (dVar == null || dVar2 == null || dVar3 == null || dVar4 == null) {
            return;
        }
        int iM = dVar.m(this.f20549h);
        int iM2 = dVar2.m(this.f20549h);
        int iM3 = dVar3.m(this.f20549h);
        int iM4 = dVar4.m(this.f20549h);
        if (iM >= iM3 || iM2 >= iM4) {
            return;
        }
        HashMap<String, d>[] mapArr = this.f20547f;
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
        if ("Xmp".equals(str) && C(this.f20545d) == 2 && (dVar2 = this.f20562u) != null) {
            return dVar2;
        }
        for (int i6 = 0; i6 < f20525k0.length; i6++) {
            d dVar3 = this.f20547f[i6].get(str);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        if (!"Xmp".equals(str) || (dVar = this.f20562u) == null) {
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
                q5.b.a.a(mediaMetadataRetriever, new C0258a(gVar));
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
                    this.f20547f[0].put("ImageWidth", d.j(Integer.parseInt(strExtractMetadata), this.f20549h));
                }
                if (strExtractMetadata3 != null) {
                    this.f20547f[0].put("ImageLength", d.j(Integer.parseInt(strExtractMetadata3), this.f20549h));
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
                    this.f20547f[0].put("Orientation", d.j(i7, this.f20549h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i10 = Integer.parseInt(strExtractMetadata4);
                    int i11 = Integer.parseInt(strExtractMetadata5);
                    if (i11 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.K(i10);
                    byte[] bArr = new byte[6];
                    gVar.readFully(bArr);
                    int i12 = i10 + 6;
                    int i13 = i11 - 6;
                    if (!Arrays.equals(bArr, f20532r0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i13];
                    gVar.readFully(bArr2);
                    this.f20557p = i12;
                    X(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i14 = Integer.parseInt(strExtractMetadata8);
                    int i15 = Integer.parseInt(strExtractMetadata9);
                    long j6 = i14;
                    gVar.K(j6);
                    byte[] bArr3 = new byte[i15];
                    gVar.readFully(bArr3);
                    this.f20562u = new d(1, i15, j6, bArr3);
                    this.f20563v = true;
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e6) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e6);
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
        d dVar = this.f20547f[i6].get("DefaultCropSize");
        d dVar2 = this.f20547f[i6].get("SensorTopBorder");
        d dVar3 = this.f20547f[i6].get("SensorLeftBorder");
        d dVar4 = this.f20547f[i6].get("SensorBottomBorder");
        d dVar5 = this.f20547f[i6].get("SensorRightBorder");
        if (dVar != null) {
            if (dVar.f20574a == 5) {
                f[] fVarArr = (f[]) dVar.o(this.f20549h);
                if (fVarArr == null || fVarArr.length != 2) {
                    Arrays.toString(fVarArr);
                    return;
                } else {
                    dVarJ = d.h(fVarArr[0], this.f20549h);
                    dVarJ2 = d.h(fVarArr[1], this.f20549h);
                }
            } else {
                int[] iArr = (int[]) dVar.o(this.f20549h);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    dVarJ = d.j(iArr[0], this.f20549h);
                    dVarJ2 = d.j(iArr[1], this.f20549h);
                }
            }
            this.f20547f[i6].put("ImageWidth", dVarJ);
            this.f20547f[i6].put("ImageLength", dVarJ2);
            return;
        }
        if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
            b0(gVar, i6);
            return;
        }
        int iM = dVar2.m(this.f20549h);
        int iM2 = dVar4.m(this.f20549h);
        int iM3 = dVar5.m(this.f20549h);
        int iM4 = dVar3.m(this.f20549h);
        if (iM2 <= iM || iM3 <= iM4) {
            return;
        }
        d dVarJ3 = d.j(iM2 - iM, this.f20549h);
        d dVarJ4 = d.j(iM3 - iM4, this.f20549h);
        this.f20547f[i6].put("ImageLength", dVarJ3);
        this.f20547f[i6].put("ImageWidth", dVarJ4);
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
    private void p(q5.a.b r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.a.p(q5.a$b, int, int):void");
    }

    private void p0() throws Throwable {
        m0(0, 5);
        m0(0, 4);
        m0(5, 4);
        d dVar = this.f20547f[1].get("PixelXDimension");
        d dVar2 = this.f20547f[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            this.f20547f[0].put("ImageWidth", dVar);
            this.f20547f[0].put("ImageLength", dVar2);
        }
        if (this.f20547f[4].isEmpty() && R(this.f20547f[5])) {
            HashMap<String, d>[] mapArr = this.f20547f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        R(this.f20547f[4]);
        a0(0, Exif.TAG_THUMBNAIL_ORIENTATION, "Orientation");
        a0(0, "ThumbnailImageLength", "ImageLength");
        a0(0, "ThumbnailImageWidth", "ImageWidth");
        a0(5, Exif.TAG_THUMBNAIL_ORIENTATION, "Orientation");
        a0(5, "ThumbnailImageLength", "ImageLength");
        a0(5, "ThumbnailImageWidth", "ImageWidth");
        a0(4, "Orientation", Exif.TAG_THUMBNAIL_ORIENTATION);
        a0(4, "ImageLength", "ThumbnailImageLength");
        a0(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private int q0(c cVar) throws IOException {
        long j6;
        e[][] eVarArr = f20525k0;
        int[] iArr = new int[eVarArr.length];
        int[] iArr2 = new int[eVarArr.length];
        for (e eVar : f20526l0) {
            Z(eVar.f20579b);
        }
        if (this.f20550i) {
            if (this.f20551j) {
                Z("StripOffsets");
                Z("StripByteCounts");
            } else {
                Z("JPEGInterchangeFormat");
                Z("JPEGInterchangeFormatLength");
            }
        }
        for (int i6 = 0; i6 < f20525k0.length; i6++) {
            Iterator<Map.Entry<String, d>> it = this.f20547f[i6].entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue() == null) {
                    it.remove();
                }
            }
        }
        long j7 = 0;
        if (!this.f20547f[1].isEmpty()) {
            this.f20547f[0].put(f20526l0[1].f20579b, d.f(0L, this.f20549h));
        }
        if (!this.f20547f[2].isEmpty()) {
            this.f20547f[0].put(f20526l0[2].f20579b, d.f(0L, this.f20549h));
        }
        if (!this.f20547f[3].isEmpty()) {
            this.f20547f[1].put(f20526l0[3].f20579b, d.f(0L, this.f20549h));
        }
        if (this.f20550i) {
            if (this.f20551j) {
                this.f20547f[4].put("StripOffsets", d.j(0, this.f20549h));
                this.f20547f[4].put("StripByteCounts", d.j(this.f20554m, this.f20549h));
            } else {
                this.f20547f[4].put("JPEGInterchangeFormat", d.f(0L, this.f20549h));
                this.f20547f[4].put("JPEGInterchangeFormatLength", d.f(this.f20554m, this.f20549h));
            }
        }
        for (int i7 = 0; i7 < f20525k0.length; i7++) {
            Iterator<Map.Entry<String, d>> it2 = this.f20547f[i7].entrySet().iterator();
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
        for (int i9 = 0; i9 < f20525k0.length; i9++) {
            if (!this.f20547f[i9].isEmpty()) {
                iArr[i9] = size;
                size += (this.f20547f[i9].size() * 12) + 6 + iArr2[i9];
            }
        }
        if (this.f20550i) {
            if (this.f20551j) {
                this.f20547f[4].put("StripOffsets", d.j(size, this.f20549h));
            } else {
                this.f20547f[4].put("JPEGInterchangeFormat", d.f(size, this.f20549h));
            }
            this.f20553l = size;
            size += this.f20554m;
        }
        if (this.f20545d == 4) {
            size += 8;
        }
        if (f20537w) {
            for (int i10 = 0; i10 < f20525k0.length; i10++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i10), Integer.valueOf(iArr[i10]), Integer.valueOf(this.f20547f[i10].size()), Integer.valueOf(iArr2[i10]), Integer.valueOf(size));
            }
        }
        if (!this.f20547f[1].isEmpty()) {
            this.f20547f[0].put(f20526l0[1].f20579b, d.f(iArr[1], this.f20549h));
        }
        if (!this.f20547f[r13].isEmpty()) {
            this.f20547f[0].put(f20526l0[r13].f20579b, d.f(iArr[2], this.f20549h));
        }
        if (!this.f20547f[r14].isEmpty()) {
            this.f20547f[1].put(f20526l0[r14].f20579b, d.f(iArr[3], this.f20549h));
        }
        int i11 = this.f20545d;
        if (i11 == 4) {
            if (size > 65535) {
                throw new IllegalStateException("Size of exif data (" + size + " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)");
            }
            cVar.n(size);
            cVar.write(f20532r0);
        } else if (i11 == 13) {
            cVar.c(size);
            cVar.c(1700284774);
        } else if (i11 == 14) {
            cVar.write(O);
            cVar.c(size);
        }
        int size2 = cVar.f20572a.size();
        cVar.l(this.f20549h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.a(this.f20549h);
        cVar.n(42);
        cVar.m(8L);
        int i12 = 0;
        while (i12 < f20525k0.length) {
            if (this.f20547f[i12].isEmpty()) {
                j6 = j7;
            } else {
                cVar.n(this.f20547f[i12].size());
                int size3 = iArr[i12] + 2 + (this.f20547f[i12].size() * 12) + 4;
                for (Map.Entry<String, d> entry : this.f20547f[i12].entrySet()) {
                    int i13 = f20528n0[i12].get(entry.getKey()).f20578a;
                    d value = entry.getValue();
                    int iP2 = value.p();
                    cVar.n(i13);
                    cVar.n(value.f20574a);
                    cVar.c(value.f20575b);
                    if (iP2 > 4) {
                        cVar.m(size3);
                        size3 += iP2;
                    } else {
                        cVar.write(value.f20577d);
                        if (iP2 < 4) {
                            while (iP2 < 4) {
                                cVar.b(0);
                                iP2++;
                            }
                        }
                    }
                }
                if (i12 != 0 || this.f20547f[4].isEmpty()) {
                    j6 = 0;
                    cVar.m(0L);
                } else {
                    cVar.m(iArr[4]);
                    j6 = 0;
                }
                Iterator<Map.Entry<String, d>> it3 = this.f20547f[i12].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = it3.next().getValue().f20577d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
            i12++;
            j7 = j6;
        }
        if (this.f20550i) {
            cVar.write(A());
        }
        if (this.f20545d == 14 && size % 2 == 1) {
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
        this.f20557p = cVar.f20572a.size() + q0(new c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        cVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        cVar.c((int) crc32.getValue());
    }

    private void s(g gVar) throws Throwable {
        int i6;
        int i7;
        v(gVar);
        d dVar = this.f20547f[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f20577d);
            gVar2.F(this.f20549h);
            byte[] bArr = I;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.K(0L);
            byte[] bArr3 = J;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.K(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.K(12L);
            }
            Y(gVar2, 6);
            d dVar2 = this.f20547f[7].get("PreviewImageStart");
            d dVar3 = this.f20547f[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                this.f20547f[5].put("JPEGInterchangeFormat", dVar2);
                this.f20547f[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = this.f20547f[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.o(this.f20549h);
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
                d dVarJ = d.j(i10, this.f20549h);
                d dVarJ2 = d.j(i11, this.f20549h);
                this.f20547f[0].put("ImageWidth", dVarJ);
                this.f20547f[0].put("ImageLength", dVarJ2);
            }
        }
    }

    private void s0(c cVar) throws IOException {
        cVar.c(this.f20562u.f20577d.length + 22);
        CRC32 crc32 = new CRC32();
        cVar.c(1767135348);
        n0(crc32, 1767135348);
        byte[] bArr = L;
        cVar.write(bArr);
        crc32.update(bArr);
        cVar.write(this.f20562u.f20577d);
        crc32.update(this.f20562u.f20577d);
        cVar.c((int) crc32.getValue());
        this.f20563v = true;
    }

    private void t(b bVar) throws Throwable {
        if (f20537w) {
            Objects.toString(bVar);
        }
        bVar.F(ByteOrder.BIG_ENDIAN);
        int iN = bVar.n();
        bVar.H(K.length);
        boolean z5 = false;
        boolean z6 = false;
        while (true) {
            if (z5 && z6) {
                break;
            }
            try {
                int i6 = bVar.readInt();
                int i7 = bVar.readInt();
                int iN2 = bVar.n() + i6 + 4;
                if (bVar.n() - iN == 16 && i7 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i7 == 1229278788) {
                    break;
                }
                if (i7 == 1700284774 && !z5) {
                    this.f20557p = bVar.n() - iN;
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
                    z5 = true;
                } else if (i7 == 1767135348 && !z6) {
                    byte[] bArr2 = L;
                    if (i6 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int iN3 = bVar.n() - iN;
                            int i9 = i6 - length;
                            byte[] bArr4 = new byte[i9];
                            bVar.readFully(bArr4);
                            this.f20562u = new d(1, i9, iN3, bArr4);
                            z6 = true;
                        }
                    }
                }
                bVar.H(iN2 - bVar.n());
            } catch (EOFException e6) {
                throw new IOException("Encountered corrupt PNG file.", e6);
            }
        }
        this.f20563v = z6;
    }

    private void u(b bVar) throws Throwable {
        if (f20537w) {
            Objects.toString(bVar);
        }
        bVar.H(84);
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
        bVar.H(i6 - bVar.n());
        bVar.readFully(bArr4);
        p(new b(bArr4), i6, 5);
        bVar.H(i8 - bVar.n());
        bVar.F(ByteOrder.BIG_ENDIAN);
        int i9 = bVar.readInt();
        for (int i10 = 0; i10 < i9; i10++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f20520f0.f20578a) {
                short s5 = bVar.readShort();
                short s6 = bVar.readShort();
                d dVarJ = d.j(s5, this.f20549h);
                d dVarJ2 = d.j(s6, this.f20549h);
                this.f20547f[0].put("ImageLength", dVarJ);
                this.f20547f[0].put("ImageWidth", dVarJ2);
                return;
            }
            bVar.H(unsignedShort2);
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
        if (this.f20545d != 8 || (dVar = this.f20547f[1].get("MakerNote")) == null) {
            return;
        }
        g gVar2 = new g(dVar.f20577d);
        gVar2.F(this.f20549h);
        gVar2.H(6);
        Y(gVar2, 9);
        d dVar2 = this.f20547f[9].get("ColorSpace");
        if (dVar2 != null) {
            this.f20547f[1].put("ColorSpace", dVar2);
        }
    }

    private void x(g gVar) throws Throwable {
        if (f20537w) {
            Objects.toString(gVar);
        }
        v(gVar);
        d dVar = this.f20547f[0].get("JpgFromRaw");
        if (dVar != null) {
            p(new b(dVar.f20577d), (int) dVar.f20576c, 5);
        }
        d dVar2 = this.f20547f[0].get("ISO");
        d dVar3 = this.f20547f[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f20547f[1].put("PhotographicSensitivity", dVar2);
    }

    private boolean y(g gVar) throws IOException {
        byte[] bArr = f20532r0;
        byte[] bArr2 = new byte[bArr.length];
        gVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            return false;
        }
        byte[] bArrQ = gVar.q();
        this.f20557p = bArr.length;
        X(bArrQ, 0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    public byte[] A() throws Throwable {
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        InputStream inputStream = null;
        if (!this.f20550i) {
            return null;
        }
        byte[] bArr = this.f20555n;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.f20544c;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        q5.b.b(fileInputStream);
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
                    q5.b.b(inputStream);
                    if (fileDescriptor != null) {
                        q5.b.a(fileDescriptor);
                    }
                    throw th;
                }
                q5.b.b(fileInputStream);
                if (fileDescriptor != null) {
                    q5.b.a(fileDescriptor);
                }
                return null;
            }
            if (this.f20542a != null) {
                fileInputStream = new FileInputStream(this.f20542a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorDup = Os.dup(this.f20543b);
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
                    q5.b.b(inputStream);
                    if (fileDescriptor != null) {
                        q5.b.a(fileDescriptor);
                    }
                    throw th;
                }
            }
            try {
                b bVar = new b(fileInputStream);
                bVar.H(this.f20553l + this.f20557p);
                byte[] bArr2 = new byte[this.f20554m];
                bVar.readFully(bArr2);
                this.f20555n = bArr2;
                q5.b.b(fileInputStream);
                if (fileDescriptor != null) {
                    q5.b.a(fileDescriptor);
                }
                return bArr2;
            } catch (Exception unused3) {
            } catch (Throwable th3) {
                th = th3;
                inputStream = fileInputStream;
                q5.b.b(inputStream);
                if (fileDescriptor != null) {
                    q5.b.a(fileDescriptor);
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

    /* JADX WARN: Code duplicated, block: B:70:0x00f3 A[Catch: all -> 0x00fc, Exception -> 0x0100, TryCatch #18 {Exception -> 0x0100, all -> 0x00fc, blocks: (B:68:0x00ef, B:70:0x00f3, B:77:0x0112, B:76:0x0103), top: B:127:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0103 A[Catch: all -> 0x00fc, Exception -> 0x0100, TryCatch #18 {Exception -> 0x0100, all -> 0x00fc, blocks: (B:68:0x00ef, B:70:0x00f3, B:77:0x0112, B:76:0x0103), top: B:127:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0156  */
    public void c0() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        Exception exc;
        OutputStream fileOutputStream2;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream3;
        if (!Q(this.f20545d)) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (this.f20543b == null && this.f20542a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.f20550i && this.f20551j && !this.f20552k) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        boolean z5 = true;
        this.f20561t = true;
        this.f20555n = z();
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.f20542a != null) {
                fileInputStream = new FileInputStream(this.f20542a);
            } else {
                Os.lseek(this.f20543b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.f20543b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    q5.b.d(fileInputStream, fileOutputStream);
                    q5.b.b(fileInputStream);
                    q5.b.b(fileOutputStream);
                    boolean z6 = false;
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.f20542a != null) {
                                        fileOutputStream2 = new FileOutputStream(this.f20542a);
                                    } else {
                                        Os.lseek(this.f20543b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream2 = new FileOutputStream(this.f20543b);
                                    }
                                    try {
                                        bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                            try {
                                                int i6 = this.f20545d;
                                                if (i6 == 4) {
                                                    d0(bufferedInputStream, bufferedOutputStream);
                                                } else if (i6 == 13) {
                                                    e0(bufferedInputStream, bufferedOutputStream);
                                                } else if (i6 == 14) {
                                                    f0(bufferedInputStream, bufferedOutputStream);
                                                }
                                                q5.b.b(bufferedInputStream);
                                                q5.b.b(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.f20555n = null;
                                            } catch (Exception e6) {
                                                exc = e6;
                                                inputStream = fileInputStream3;
                                                try {
                                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                    try {
                                                        if (this.f20542a != null) {
                                                            fileOutputStream3 = new FileOutputStream(this.f20542a);
                                                        } else {
                                                            Os.lseek(this.f20543b, 0L, OsConstants.SEEK_SET);
                                                            fileOutputStream3 = new FileOutputStream(this.f20543b);
                                                        }
                                                        fileOutputStream2 = fileOutputStream3;
                                                        q5.b.d(fileInputStream2, fileOutputStream2);
                                                        q5.b.b(fileInputStream2);
                                                        q5.b.b(fileOutputStream2);
                                                        throw new IOException("Failed to save new file", exc);
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        inputStream = fileInputStream2;
                                                        try {
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            try {
                                                                q5.b.b(inputStream);
                                                                q5.b.b(fileOutputStream2);
                                                                throw th;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                z6 = z5;
                                                                inputStream = bufferedInputStream;
                                                                q5.b.b(inputStream);
                                                                q5.b.b(bufferedOutputStream);
                                                                if (!z6) {
                                                                    fileCreateTempFile.delete();
                                                                }
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        z5 = false;
                                                        inputStream = fileInputStream2;
                                                        q5.b.b(inputStream);
                                                        q5.b.b(fileOutputStream2);
                                                        throw th;
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    z5 = false;
                                                }
                                            }
                                        } catch (Exception e9) {
                                            bufferedOutputStream = null;
                                            inputStream = fileInputStream3;
                                            exc = e9;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            bufferedOutputStream = null;
                                            inputStream = bufferedInputStream;
                                            q5.b.b(inputStream);
                                            q5.b.b(bufferedOutputStream);
                                            if (!z6) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e10) {
                                        bufferedOutputStream = null;
                                        inputStream = fileInputStream3;
                                        exc = e10;
                                        bufferedInputStream = null;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    bufferedInputStream = null;
                                    bufferedOutputStream = null;
                                    inputStream = fileInputStream3;
                                    exc = e;
                                    fileOutputStream2 = bufferedOutputStream;
                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                    if (this.f20542a != null) {
                                        fileOutputStream3 = new FileOutputStream(this.f20542a);
                                    } else {
                                        Os.lseek(this.f20543b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(this.f20543b);
                                    }
                                    fileOutputStream2 = fileOutputStream3;
                                    q5.b.d(fileInputStream2, fileOutputStream2);
                                    q5.b.b(fileInputStream2);
                                    q5.b.b(fileOutputStream2);
                                    throw new IOException("Failed to save new file", exc);
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                bufferedOutputStream = null;
                                q5.b.b(inputStream);
                                q5.b.b(bufferedOutputStream);
                                if (!z6) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            bufferedInputStream = null;
                            bufferedOutputStream = null;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Exception e13) {
                    e = e13;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th8) {
                        th = th8;
                        q5.b.b(inputStream);
                        q5.b.b(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    inputStream = fileInputStream;
                    q5.b.b(inputStream);
                    q5.b.b(fileOutputStream);
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
                fileOutputStream = null;
            } catch (Throwable th10) {
                th = th10;
                fileOutputStream = null;
            }
        } catch (Exception e15) {
            e = e15;
            fileOutputStream = null;
        } catch (Throwable th11) {
            th = th11;
            fileOutputStream = null;
        }
    }

    public void g0(double d6) {
        String str = d6 >= 0.0d ? "0" : "1";
        h0("GPSAltitude", f.b(Math.abs(d6)).toString());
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
            if (f20529o0.contains(str3) && !strReplaceAll.contains("/")) {
                try {
                    strReplaceAll = f.b(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    return;
                }
            } else if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = f20535u0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) {
                boolean zFind = f20536v0.matcher(strReplaceAll).find();
                boolean zFind2 = f20538w0.matcher(strReplaceAll).find();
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
            boolean z5 = this.f20547f[0].containsKey("Xmp") || this.f20547f[5].containsKey("Xmp");
            int iC = C(this.f20545d);
            if ((iC == 2 && (this.f20562u != null || !z5)) || (iC == 3 && !z5)) {
                this.f20562u = strReplaceAll != null ? d.a(strReplaceAll) : null;
                return;
            }
        }
        int i9 = 0;
        while (i9 < f20525k0.length) {
            if ((i9 != 4 || this.f20550i) && (eVar = f20528n0[i9].get(str3)) != null) {
                if (strReplaceAll != null) {
                    Pair<Integer, Integer> pairD = D(strReplaceAll);
                    if (eVar.f20580c == ((Integer) pairD.first).intValue() || eVar.f20580c == ((Integer) pairD.second).intValue()) {
                        i6 = eVar.f20580c;
                    } else {
                        int i10 = eVar.f20581d;
                        if (i10 == -1 || !(i10 == ((Integer) pairD.first).intValue() || eVar.f20581d == ((Integer) pairD.second).intValue())) {
                            int i11 = eVar.f20580c;
                            if (i11 == i8 || i11 == 7 || i11 == 2) {
                                i6 = i11;
                            } else if (f20537w) {
                                String[] strArr = X;
                                String str4 = strArr[eVar.f20580c];
                                if (eVar.f20581d != -1) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(", ");
                                    sb.append(strArr[eVar.f20581d]);
                                }
                                String str5 = strArr[((Integer) pairD.first).intValue()];
                                if (((Integer) pairD.second).intValue() != -1) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(", ");
                                    sb2.append(strArr[((Integer) pairD.second).intValue()]);
                                }
                            }
                        } else {
                            i6 = eVar.f20581d;
                        }
                    }
                    switch (i6) {
                        case 1:
                            i7 = i8;
                            this.f20547f[i9].put(str3, d.a(strReplaceAll));
                            continue;
                        case 2:
                        case 7:
                            i7 = i8;
                            this.f20547f[i9].put(str3, d.e(strReplaceAll));
                            continue;
                        case 3:
                            i7 = i8;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i12 = 0; i12 < strArrSplit.length; i12++) {
                                iArr[i12] = Integer.parseInt(strArrSplit[i12]);
                            }
                            this.f20547f[i9].put(str3, d.k(iArr, this.f20549h));
                            continue;
                        case 4:
                            i7 = i8;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i13 = 0; i13 < strArrSplit2.length; i13++) {
                                jArr[i13] = Long.parseLong(strArrSplit2[i13]);
                            }
                            this.f20547f[i9].put(str3, d.g(jArr, this.f20549h));
                            continue;
                        case 5:
                            i7 = i8;
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            f[] fVarArr = new f[strArrSplit3.length];
                            for (int i14 = 0; i14 < strArrSplit3.length; i14++) {
                                String[] strArrSplit4 = strArrSplit3[i14].split("/", -1);
                                fVarArr[i14] = new f((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[i7]), null);
                            }
                            this.f20547f[i9].put(str3, d.i(fVarArr, this.f20549h));
                            continue;
                        case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                            i7 = i8;
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i15 = 0; i15 < strArrSplit5.length; i15++) {
                                iArr2[i15] = Integer.parseInt(strArrSplit5[i15]);
                            }
                            this.f20547f[i9].put(str3, d.c(iArr2, this.f20549h));
                            continue;
                        case 10:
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
                            this.f20547f[i9].put(str3, d.d(fVarArr2, this.f20549h));
                            continue;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i17 = 0; i17 < strArrSplit8.length; i17++) {
                                dArr[i17] = Double.parseDouble(strArrSplit8[i17]);
                            }
                            this.f20547f[i9].put(str3, d.b(dArr, this.f20549h));
                            break;
                    }
                } else {
                    this.f20547f[i9].remove(str3);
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

    public double j(double d6) {
        double dL = l("GPSAltitude", -1.0d);
        int iM = m("GPSAltitudeRef", -1);
        if (dL < 0.0d || iM < 0) {
            return d6;
        }
        return dL * ((double) (iM != 1 ? 1 : -1));
    }

    public void j0(double d6, double d7) {
        if (d6 < -90.0d || d6 > 90.0d || Double.isNaN(d6)) {
            throw new IllegalArgumentException("Latitude value " + d6 + " is not valid.");
        }
        if (d7 < -180.0d || d7 > 180.0d || Double.isNaN(d7)) {
            throw new IllegalArgumentException("Longitude value " + d7 + " is not valid.");
        }
        h0("GPSLatitudeRef", d6 >= 0.0d ? "N" : "S");
        h0("GPSLatitude", f(Math.abs(d6)));
        h0("GPSLongitudeRef", d7 >= 0.0d ? "E" : "W");
        h0("GPSLongitude", f(Math.abs(d7)));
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
            if (!f20529o0.contains(str)) {
                return dVarN.n(this.f20549h);
            }
            try {
                return Double.toString(dVarN.l(this.f20549h));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i6 = dVarN.f20574a;
        if (i6 != 5 && i6 != 10) {
            return null;
        }
        f[] fVarArr = (f[]) dVarN.o(this.f20549h);
        if (fVarArr == null || fVarArr.length != 3) {
            Arrays.toString(fVarArr);
            return null;
        }
        f fVar = fVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (fVar.f20582a / fVar.f20583b));
        f fVar2 = fVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (fVar2.f20582a / fVar2.f20583b));
        f fVar3 = fVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.f20582a / fVar3.f20583b)));
    }

    public double l(String str, double d6) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarN = n(str);
        if (dVarN != null) {
            try {
                return dVarN.l(this.f20549h);
            } catch (NumberFormatException unused) {
            }
        }
        return d6;
    }

    public int m(String str, int i6) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarN = n(str);
        if (dVarN != null) {
            try {
                return dVarN.m(this.f20549h);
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
        int i6 = this.f20556o;
        if (i6 == 6 || i6 == 7) {
            return A();
        }
        return null;
    }

    private static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final DataInputStream f20567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f20568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ByteOrder f20569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f20570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f20571e;

        b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f20571e = bArr.length;
        }

        public long E() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        public void F(ByteOrder byteOrder) {
            this.f20569c = byteOrder;
        }

        public void H(int i6) throws IOException {
            int i7 = 0;
            while (i7 < i6) {
                int i8 = i6 - i7;
                int iSkip = (int) this.f20567a.skip(i8);
                if (iSkip <= 0) {
                    if (this.f20570d == null) {
                        this.f20570d = new byte[8192];
                    }
                    iSkip = this.f20567a.read(this.f20570d, 0, Math.min(8192, i8));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i6 + " bytes.");
                    }
                }
                i7 += iSkip;
            }
            this.f20568b += i7;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.f20567a.available();
        }

        public int b() {
            return this.f20571e;
        }

        @Override // java.io.InputStream
        public void mark(int i6) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        public int n() {
            return this.f20568b;
        }

        public byte[] q() throws IOException {
            byte[] bArrCopyOf = new byte[1024];
            int i6 = 0;
            while (true) {
                if (i6 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                }
                int i7 = this.f20567a.read(bArrCopyOf, i6, bArrCopyOf.length - i6);
                if (i7 == -1) {
                    return Arrays.copyOf(bArrCopyOf, i6);
                }
                i6 += i7;
                this.f20568b += i7;
            }
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f20568b++;
            return this.f20567a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f20568b++;
            return this.f20567a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f20568b++;
            int i6 = this.f20567a.read();
            if (i6 >= 0) {
                return (byte) i6;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f20568b += 2;
            return this.f20567a.readChar();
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
            this.f20568b += i7;
            this.f20567a.readFully(bArr, i6, i7);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f20568b += 4;
            int i6 = this.f20567a.read();
            int i7 = this.f20567a.read();
            int i8 = this.f20567a.read();
            int i9 = this.f20567a.read();
            if ((i6 | i7 | i8 | i9) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f20569c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i9 << 24) + (i8 << 16) + (i7 << 8) + i6;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i6 << 24) + (i7 << 16) + (i8 << 8) + i9;
            }
            throw new IOException("Invalid byte order: " + this.f20569c);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f20568b += 8;
            int i6 = this.f20567a.read();
            int i7 = this.f20567a.read();
            int i8 = this.f20567a.read();
            int i9 = this.f20567a.read();
            int i10 = this.f20567a.read();
            int i11 = this.f20567a.read();
            int i12 = this.f20567a.read();
            int i13 = this.f20567a.read();
            if ((i6 | i7 | i8 | i9 | i10 | i11 | i12 | i13) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f20569c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i13) << 56) + (((long) i12) << 48) + (((long) i11) << 40) + (((long) i10) << 32) + (((long) i9) << 24) + (((long) i8) << 16) + (((long) i7) << 8) + ((long) i6);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i6) << 56) + (((long) i7) << 48) + (((long) i8) << 40) + (((long) i9) << 32) + (((long) i10) << 24) + (((long) i11) << 16) + (((long) i12) << 8) + ((long) i13);
            }
            throw new IOException("Invalid byte order: " + this.f20569c);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i6;
            this.f20568b += 2;
            int i7 = this.f20567a.read();
            int i8 = this.f20567a.read();
            if ((i7 | i8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f20569c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                i6 = (i8 << 8) + i7;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    throw new IOException("Invalid byte order: " + this.f20569c);
                }
                i6 = (i7 << 8) + i8;
            }
            return (short) i6;
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f20568b += 2;
            return this.f20567a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f20568b++;
            return this.f20567a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f20568b += 2;
            int i6 = this.f20567a.read();
            int i7 = this.f20567a.read();
            if ((i6 | i7) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f20569c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i7 << 8) + i6;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i6 << 8) + i7;
            }
            throw new IOException("Invalid byte order: " + this.f20569c);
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
            int i8 = this.f20567a.read(bArr, i6, i7);
            this.f20568b += i8;
            return i8;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f20568b += bArr.length;
            this.f20567a.readFully(bArr);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f20567a = dataInputStream;
            dataInputStream.mark(0);
            this.f20568b = 0;
            this.f20569c = byteOrder;
            this.f20571e = inputStream instanceof b ? ((b) inputStream).b() : -1;
        }
    }

    private static class g extends b {
        g(byte[] bArr) throws IOException {
            super(bArr);
            this.f20567a.mark(Integer.MAX_VALUE);
        }

        public void K(long j6) throws IOException {
            int i6 = this.f20568b;
            if (i6 > j6) {
                this.f20568b = 0;
                this.f20567a.reset();
            } else {
                j6 -= (long) i6;
            }
            H((int) j6);
        }

        g(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f20567a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f20578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f20580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f20581d;

        e(String str, int i6, int i7) {
            this.f20579b = str;
            this.f20578a = i6;
            this.f20580c = i7;
            this.f20581d = -1;
        }

        boolean a(int i6) {
            int i7;
            int i8 = this.f20580c;
            if (i8 == 7 || i6 == 7 || i8 == i6 || (i7 = this.f20581d) == i6) {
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
            this.f20579b = str;
            this.f20578a = i6;
            this.f20580c = i7;
            this.f20581d = i8;
        }
    }

    public a(InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public a(InputStream inputStream, int i6) throws Throwable {
        e[][] eVarArr = f20525k0;
        this.f20547f = new HashMap[eVarArr.length];
        this.f20548g = new HashSet(eVarArr.length);
        this.f20549h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f20542a = null;
            boolean z5 = i6 == 1;
            this.f20546e = z5;
            if (z5) {
                this.f20544c = null;
                this.f20543b = null;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f20544c = (AssetManager.AssetInputStream) inputStream;
                this.f20543b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (O(fileInputStream.getFD())) {
                    this.f20544c = null;
                    this.f20543b = fileInputStream.getFD();
                } else {
                    this.f20544c = null;
                    this.f20543b = null;
                }
            } else {
                this.f20544c = null;
                this.f20543b = null;
            }
            T(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }
}
