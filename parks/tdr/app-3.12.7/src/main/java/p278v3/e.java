package p278v3;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: StandardGifDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f57330u = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f57331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f57332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0540a f57333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f57334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f57335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[] f57336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f57337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f57338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f57339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f57340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f57341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f57342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f57343m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f57344n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f57345o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57346p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f57347q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f57348r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Boolean f57349s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Bitmap.Config f57350t;

    public e(a.InterfaceC0540a interfaceC0540a, c cVar, ByteBuffer byteBuffer, int i10) {
        this(interfaceC0540a);
        q(cVar, byteBuffer, i10);
    }

    private int i(int i10, int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = i10; i18 < this.f57346p + i10; i18++) {
            byte[] bArr = this.f57339i;
            if (i18 >= bArr.length || i18 >= i11) {
                break;
            }
            int i19 = this.f57331a[bArr[i18] & 255];
            if (i19 != 0) {
                i13 += (i19 >> 24) & 255;
                i14 += (i19 >> 16) & 255;
                i15 += (i19 >> 8) & 255;
                i16 += i19 & 255;
                i17++;
            }
        }
        int i20 = i10 + i12;
        for (int i21 = i20; i21 < this.f57346p + i20; i21++) {
            byte[] bArr2 = this.f57339i;
            if (i21 >= bArr2.length || i21 >= i11) {
                break;
            }
            int i22 = this.f57331a[bArr2[i21] & 255];
            if (i22 != 0) {
                i13 += (i22 >> 24) & 255;
                i14 += (i22 >> 16) & 255;
                i15 += (i22 >> 8) & 255;
                i16 += i22 & 255;
                i17++;
            }
        }
        if (i17 == 0) {
            return 0;
        }
        return ((i13 / i17) << 24) | ((i14 / i17) << 16) | ((i15 / i17) << 8) | (i16 / i17);
    }

    private void j(b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr = this.f57340j;
        int i14 = bVar.f57305d;
        int i15 = this.f57346p;
        int i16 = i14 / i15;
        int i17 = bVar.f57303b / i15;
        int i18 = bVar.f57304c / i15;
        int i19 = bVar.f57302a / i15;
        boolean z10 = this.f57341k == 0;
        int i20 = this.f57348r;
        int i21 = this.f57347q;
        byte[] bArr = this.f57339i;
        int[] iArr2 = this.f57331a;
        Boolean bool = this.f57349s;
        int i22 = 8;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1;
        while (i24 < i16) {
            int[] iArr3 = iArr;
            if (bVar.f57306e) {
                if (i23 >= i16) {
                    int i26 = i25 + 1;
                    i10 = i16;
                    if (i26 == 2) {
                        i25 = i26;
                        i23 = 4;
                    } else if (i26 == 3) {
                        i25 = i26;
                        i22 = 4;
                        i23 = 2;
                    } else if (i26 != 4) {
                        i25 = i26;
                    } else {
                        i25 = i26;
                        i23 = 1;
                        i22 = 2;
                    }
                } else {
                    i10 = i16;
                }
                i11 = i23 + i22;
            } else {
                i10 = i16;
                i11 = i23;
                i23 = i24;
            }
            int i27 = i23 + i17;
            boolean z11 = i15 == 1;
            if (i27 < i21) {
                int i28 = i27 * i20;
                int i29 = i28 + i19;
                int i30 = i29 + i18;
                int i31 = i28 + i20;
                if (i31 < i30) {
                    i30 = i31;
                }
                i12 = i11;
                int i32 = i24 * i15 * bVar.f57304c;
                if (z11) {
                    int i33 = i29;
                    while (i33 < i30) {
                        int i34 = i33;
                        int i35 = iArr2[bArr[i32] & 255];
                        if (i35 != 0) {
                            iArr3[i34] = i35;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i15;
                        i33 = i34 + 1;
                    }
                } else {
                    int i36 = ((i30 - i29) * i15) + i32;
                    i13 = i15;
                    int i37 = i29;
                    while (i37 < i30) {
                        int i38 = i30;
                        int i39 = i(i32, i36, bVar.f57304c);
                        if (i39 != 0) {
                            iArr3[i37] = i39;
                        } else if (z10 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i32 += i13;
                        i37++;
                        i30 = i38;
                    }
                }
                i24++;
                i15 = i13;
                iArr = iArr3;
                i16 = i10;
                i23 = i12;
            } else {
                i12 = i11;
            }
            i13 = i15;
            i24++;
            i15 = i13;
            iArr = iArr3;
            i16 = i10;
            i23 = i12;
        }
        if (this.f57349s == null) {
            this.f57349s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    private void k(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f57340j;
        int i10 = bVar2.f57305d;
        int i11 = bVar2.f57303b;
        int i12 = bVar2.f57304c;
        int i13 = bVar2.f57302a;
        boolean z10 = this.f57341k == 0;
        int i14 = this.f57348r;
        byte[] bArr = this.f57339i;
        int[] iArr2 = this.f57331a;
        int i15 = 0;
        byte b10 = -1;
        while (i15 < i10) {
            int i16 = (i15 + i11) * i14;
            int i17 = i16 + i13;
            int i18 = i17 + i12;
            int i19 = i16 + i14;
            if (i19 < i18) {
                i18 = i19;
            }
            int i20 = bVar2.f57304c * i15;
            int i21 = i17;
            while (i21 < i18) {
                byte b11 = bArr[i20];
                int[] iArr3 = iArr;
                int i22 = b11 & 255;
                if (i22 != b10) {
                    int i23 = iArr2[i22];
                    if (i23 != 0) {
                        iArr3[i21] = i23;
                    } else {
                        b10 = b11;
                    }
                }
                i20++;
                i21++;
                iArr = iArr3;
            }
            i15++;
            bVar2 = bVar;
        }
        Boolean bool = this.f57349s;
        this.f57349s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f57349s == null && z10 && b10 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private void l(b bVar) {
        int i10;
        int i11;
        short s10;
        e eVar = this;
        if (bVar != null) {
            eVar.f57334d.position(bVar.f57311j);
        }
        if (bVar == null) {
            c cVar = eVar.f57342l;
            i10 = cVar.f57318f;
            i11 = cVar.f57319g;
        } else {
            i10 = bVar.f57304c;
            i11 = bVar.f57305d;
        }
        int i12 = i10 * i11;
        byte[] bArr = eVar.f57339i;
        if (bArr == null || bArr.length < i12) {
            eVar.f57339i = eVar.f57333c.b(i12);
        }
        byte[] bArr2 = eVar.f57339i;
        if (eVar.f57336f == null) {
            eVar.f57336f = new short[4096];
        }
        short[] sArr = eVar.f57336f;
        if (eVar.f57337g == null) {
            eVar.f57337g = new byte[4096];
        }
        byte[] bArr3 = eVar.f57337g;
        if (eVar.f57338h == null) {
            eVar.f57338h = new byte[4097];
        }
        byte[] bArr4 = eVar.f57338h;
        int iP = eVar.p();
        int i13 = 1 << iP;
        int i14 = i13 + 1;
        int i15 = i13 + 2;
        int i16 = iP + 1;
        int i17 = (1 << i16) - 1;
        byte b10 = 0;
        for (int i18 = 0; i18 < i13; i18++) {
            sArr[i18] = 0;
            bArr3[i18] = (byte) i18;
        }
        byte[] bArr5 = eVar.f57335e;
        int i19 = i16;
        int i20 = i15;
        int i21 = i17;
        int i22 = 0;
        int iO = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = -1;
        while (i22 < i12) {
            if (iO == 0) {
                iO = eVar.o();
                if (iO <= 0) {
                    eVar.f57345o = 3;
                    break;
                }
                i23 = b10;
            }
            i25 += (bArr5[i23] & 255) << i24;
            i23++;
            iO--;
            int i30 = i24 + 8;
            i20 = i20;
            int i31 = i19;
            int i32 = i29;
            short[] sArr2 = sArr;
            int i33 = i27;
            while (true) {
                bArr3 = bArr3;
                if (i30 < i31) {
                    i27 = i33;
                    break;
                }
                int i34 = i25 & i21;
                i25 >>= i31;
                i30 -= i31;
                if (i34 == i13) {
                    i31 = i16;
                    i20 = i15;
                    i21 = i17;
                    i32 = -1;
                } else {
                    if (i34 == i14) {
                        i27 = i33;
                        break;
                    }
                    byte[] bArr6 = bArr4;
                    if (i32 == -1) {
                        bArr2[i26] = bArr3[i34];
                        i26++;
                        i22++;
                        i32 = i34;
                        i33 = i32;
                        bArr4 = bArr6;
                    } else {
                        if (i34 >= i20) {
                            bArr6[i28] = (byte) i33;
                            i28++;
                            s10 = i32;
                        } else {
                            s10 = i34;
                        }
                        while (s10 >= i13) {
                            bArr6[i28] = bArr3[s10];
                            i28++;
                            s10 = sArr2[s10];
                        }
                        int i35 = bArr3[s10] & 255;
                        byte b11 = (byte) i35;
                        bArr2[i26] = b11;
                        while (true) {
                            i26++;
                            i22++;
                            if (i28 <= 0) {
                                break;
                            }
                            i28--;
                            bArr2[i26] = bArr6[i28];
                        }
                        if (i20 < 4096) {
                            sArr2[i20] = (short) i32;
                            bArr3[i20] = b11;
                            i20++;
                            if ((i20 & i21) == 0 && i20 < 4096) {
                                i31++;
                                i21 += i20;
                            }
                        }
                        i32 = i34;
                        bArr4 = bArr6;
                        i33 = i35;
                    }
                }
            }
            i24 = i30;
            sArr = sArr2;
            bArr3 = bArr3;
            b10 = 0;
            i29 = i32;
            i19 = i31;
            eVar = this;
        }
        Arrays.fill(bArr2, i26, i12, b10);
    }

    private Bitmap n() {
        Boolean bool = this.f57349s;
        Bitmap bitmapC = this.f57333c.c(this.f57348r, this.f57347q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f57350t);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    private int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.f57334d;
        byteBuffer.get(this.f57335e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    private int p() {
        return this.f57334d.get() & 255;
    }

    private Bitmap r(b bVar, b bVar2) {
        int i10;
        int i11;
        Bitmap bitmap;
        int[] iArr = this.f57340j;
        int i12 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f57343m;
            if (bitmap2 != null) {
                this.f57333c.a(bitmap2);
            }
            this.f57343m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f57308g == 3 && this.f57343m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i11 = bVar2.f57308g) > 0) {
            if (i11 == 2) {
                if (!bVar.f57307f) {
                    c cVar = this.f57342l;
                    int i13 = cVar.f57324l;
                    if (bVar.f57312k == null || cVar.f57322j != bVar.f57309h) {
                        i12 = i13;
                    }
                }
                int i14 = bVar2.f57305d;
                int i15 = this.f57346p;
                int i16 = i14 / i15;
                int i17 = bVar2.f57303b / i15;
                int i18 = bVar2.f57304c / i15;
                int i19 = bVar2.f57302a / i15;
                int i20 = this.f57348r;
                int i21 = (i17 * i20) + i19;
                int i22 = (i16 * i20) + i21;
                while (i21 < i22) {
                    int i23 = i21 + i18;
                    for (int i24 = i21; i24 < i23; i24++) {
                        iArr[i24] = i12;
                    }
                    i21 += this.f57348r;
                }
            } else if (i11 == 3 && (bitmap = this.f57343m) != null) {
                int i25 = this.f57348r;
                bitmap.getPixels(iArr, 0, i25, 0, 0, i25, this.f57347q);
            }
        }
        l(bVar);
        if (bVar.f57306e || this.f57346p != 1) {
            j(bVar);
        } else {
            k(bVar);
        }
        if (this.f57344n && ((i10 = bVar.f57308g) == 0 || i10 == 1)) {
            if (this.f57343m == null) {
                this.f57343m = n();
            }
            Bitmap bitmap3 = this.f57343m;
            int i26 = this.f57348r;
            bitmap3.setPixels(iArr, 0, i26, 0, 0, i26, this.f57347q);
        }
        Bitmap bitmapN = n();
        int i27 = this.f57348r;
        bitmapN.setPixels(iArr, 0, i27, 0, 0, i27, this.f57347q);
        return bitmapN;
    }

    @Override // p278v3.a
    public synchronized Bitmap a() {
        try {
            if (this.f57342l.f57315c <= 0 || this.f57341k < 0) {
                String str = f57330u;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f57342l.f57315c + ", framePointer=" + this.f57341k);
                }
                this.f57345o = 1;
            }
            int i10 = this.f57345o;
            if (i10 != 1 && i10 != 2) {
                this.f57345o = 0;
                if (this.f57335e == null) {
                    this.f57335e = this.f57333c.b(255);
                }
                b bVar = this.f57342l.f57317e.get(this.f57341k);
                int i11 = this.f57341k - 1;
                b bVar2 = i11 >= 0 ? this.f57342l.f57317e.get(i11) : null;
                int[] iArr = bVar.f57312k;
                if (iArr == null) {
                    iArr = this.f57342l.f57313a;
                }
                this.f57331a = iArr;
                if (iArr == null) {
                    String str2 = f57330u;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f57341k);
                    }
                    this.f57345o = 1;
                    return null;
                }
                if (bVar.f57307f) {
                    System.arraycopy(iArr, 0, this.f57332b, 0, iArr.length);
                    int[] iArr2 = this.f57332b;
                    this.f57331a = iArr2;
                    iArr2[bVar.f57309h] = 0;
                    if (bVar.f57308g == 2 && this.f57341k == 0) {
                        this.f57349s = Boolean.TRUE;
                    }
                }
                return r(bVar, bVar2);
            }
            String str3 = f57330u;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f57345o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p278v3.a
    public void b() {
        this.f57341k = (this.f57341k + 1) % this.f57342l.f57315c;
    }

    @Override // p278v3.a
    public int c() {
        return this.f57342l.f57315c;
    }

    @Override // p278v3.a
    public void clear() {
        this.f57342l = null;
        byte[] bArr = this.f57339i;
        if (bArr != null) {
            this.f57333c.e(bArr);
        }
        int[] iArr = this.f57340j;
        if (iArr != null) {
            this.f57333c.f(iArr);
        }
        Bitmap bitmap = this.f57343m;
        if (bitmap != null) {
            this.f57333c.a(bitmap);
        }
        this.f57343m = null;
        this.f57334d = null;
        this.f57349s = null;
        byte[] bArr2 = this.f57335e;
        if (bArr2 != null) {
            this.f57333c.e(bArr2);
        }
    }

    @Override // p278v3.a
    public void d(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f57350t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // p278v3.a
    public int e() {
        int i10;
        if (this.f57342l.f57315c <= 0 || (i10 = this.f57341k) < 0) {
            return 0;
        }
        return m(i10);
    }

    @Override // p278v3.a
    public void f() {
        this.f57341k = -1;
    }

    @Override // p278v3.a
    public int g() {
        return this.f57341k;
    }

    @Override // p278v3.a
    public ByteBuffer getData() {
        return this.f57334d;
    }

    @Override // p278v3.a
    public int h() {
        return this.f57334d.limit() + this.f57339i.length + (this.f57340j.length * 4);
    }

    public int m(int i10) {
        if (i10 < 0) {
            return -1;
        }
        c cVar = this.f57342l;
        if (i10 < cVar.f57315c) {
            return cVar.f57317e.get(i10).f57310i;
        }
        return -1;
    }

    public synchronized void q(c cVar, ByteBuffer byteBuffer, int i10) {
        try {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
            }
            int iHighestOneBit = Integer.highestOneBit(i10);
            this.f57345o = 0;
            this.f57342l = cVar;
            this.f57341k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f57334d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f57334d.order(ByteOrder.LITTLE_ENDIAN);
            this.f57344n = false;
            Iterator<b> it = cVar.f57317e.iterator();
            while (it.hasNext()) {
                if (it.next().f57308g == 3) {
                    this.f57344n = true;
                    break;
                }
            }
            this.f57346p = iHighestOneBit;
            int i11 = cVar.f57318f;
            this.f57348r = i11 / iHighestOneBit;
            int i12 = cVar.f57319g;
            this.f57347q = i12 / iHighestOneBit;
            this.f57339i = this.f57333c.b(i11 * i12);
            this.f57340j = this.f57333c.d(this.f57348r * this.f57347q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e(a.InterfaceC0540a interfaceC0540a) {
        this.f57332b = new int[256];
        this.f57350t = Bitmap.Config.ARGB_8888;
        this.f57333c = interfaceC0540a;
        this.f57342l = new c();
    }
}
