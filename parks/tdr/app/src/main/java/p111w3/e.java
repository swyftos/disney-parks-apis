package p111w3;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: StandardGifDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f21100u = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f21101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f21102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0228a f21103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f21104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f21105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[] f21106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f21107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f21108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f21109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f21110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f21112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f21113m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f21114n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f21115o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f21116p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21117q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f21118r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Boolean f21119s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Bitmap.Config f21120t;

    public e(a.InterfaceC0228a interfaceC0228a, c cVar, ByteBuffer byteBuffer, int i5) {
        this(interfaceC0228a);
        q(cVar, byteBuffer, i5);
    }

    private int i(int i5, int i6, int i7) {
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = i5; i13 < this.f21116p + i5; i13++) {
            byte[] bArr = this.f21109i;
            if (i13 >= bArr.length || i13 >= i6) {
                break;
            }
            int i14 = this.f21101a[bArr[i13] & 255];
            if (i14 != 0) {
                i8 += (i14 >> 24) & 255;
                i9 += (i14 >> 16) & 255;
                i10 += (i14 >> 8) & 255;
                i11 += i14 & 255;
                i12++;
            }
        }
        int i15 = i5 + i7;
        for (int i16 = i15; i16 < this.f21116p + i15; i16++) {
            byte[] bArr2 = this.f21109i;
            if (i16 >= bArr2.length || i16 >= i6) {
                break;
            }
            int i17 = this.f21101a[bArr2[i16] & 255];
            if (i17 != 0) {
                i8 += (i17 >> 24) & 255;
                i9 += (i17 >> 16) & 255;
                i10 += (i17 >> 8) & 255;
                i11 += i17 & 255;
                i12++;
            }
        }
        if (i12 == 0) {
            return 0;
        }
        return ((i8 / i12) << 24) | ((i9 / i12) << 16) | ((i10 / i12) << 8) | (i11 / i12);
    }

    private void j(b bVar) {
        int i5;
        int i6;
        int i7;
        int i8;
        int[] iArr = this.f21110j;
        int i9 = bVar.f21075d;
        int i10 = this.f21116p;
        int i11 = i9 / i10;
        int i12 = bVar.f21073b / i10;
        int i13 = bVar.f21074c / i10;
        int i14 = bVar.f21072a / i10;
        boolean z4 = this.f21111k == 0;
        int i15 = this.f21118r;
        int i16 = this.f21117q;
        byte[] bArr = this.f21109i;
        int[] iArr2 = this.f21101a;
        Boolean bool = this.f21119s;
        int i17 = 8;
        int i18 = 0;
        int i19 = 0;
        int i20 = 1;
        while (i19 < i11) {
            int[] iArr3 = iArr;
            if (bVar.f21076e) {
                if (i18 >= i11) {
                    int i21 = i20 + 1;
                    i5 = i11;
                    if (i21 == 2) {
                        i20 = i21;
                        i18 = 4;
                    } else if (i21 == 3) {
                        i20 = i21;
                        i17 = 4;
                        i18 = 2;
                    } else if (i21 != 4) {
                        i20 = i21;
                    } else {
                        i20 = i21;
                        i18 = 1;
                        i17 = 2;
                    }
                } else {
                    i5 = i11;
                }
                i6 = i18 + i17;
            } else {
                i5 = i11;
                i6 = i18;
                i18 = i19;
            }
            int i22 = i18 + i12;
            boolean z5 = i10 == 1;
            if (i22 < i16) {
                int i23 = i22 * i15;
                int i24 = i23 + i14;
                int i25 = i24 + i13;
                int i26 = i23 + i15;
                if (i26 < i25) {
                    i25 = i26;
                }
                i7 = i6;
                int i27 = i19 * i10 * bVar.f21074c;
                if (z5) {
                    int i28 = i24;
                    while (i28 < i25) {
                        int i29 = i28;
                        int i30 = iArr2[bArr[i27] & 255];
                        if (i30 != 0) {
                            iArr3[i29] = i30;
                        } else if (z4 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i27 += i10;
                        i28 = i29 + 1;
                    }
                } else {
                    int i31 = ((i25 - i24) * i10) + i27;
                    i8 = i10;
                    int i32 = i24;
                    while (i32 < i25) {
                        int i33 = i25;
                        int i34 = i(i27, i31, bVar.f21074c);
                        if (i34 != 0) {
                            iArr3[i32] = i34;
                        } else if (z4 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i27 += i8;
                        i32++;
                        i25 = i33;
                    }
                }
                i19++;
                i10 = i8;
                iArr = iArr3;
                i11 = i5;
                i18 = i7;
            } else {
                i7 = i6;
            }
            i8 = i10;
            i19++;
            i10 = i8;
            iArr = iArr3;
            i11 = i5;
            i18 = i7;
        }
        if (this.f21119s == null) {
            this.f21119s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    private void k(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f21110j;
        int i5 = bVar2.f21075d;
        int i6 = bVar2.f21073b;
        int i7 = bVar2.f21074c;
        int i8 = bVar2.f21072a;
        boolean z4 = this.f21111k == 0;
        int i9 = this.f21118r;
        byte[] bArr = this.f21109i;
        int[] iArr2 = this.f21101a;
        int i10 = 0;
        byte b5 = -1;
        while (i10 < i5) {
            int i11 = (i10 + i6) * i9;
            int i12 = i11 + i8;
            int i13 = i12 + i7;
            int i14 = i11 + i9;
            if (i14 < i13) {
                i13 = i14;
            }
            int i15 = bVar2.f21074c * i10;
            int i16 = i12;
            while (i16 < i13) {
                byte b6 = bArr[i15];
                int[] iArr3 = iArr;
                int i17 = b6 & 255;
                if (i17 != b5) {
                    int i18 = iArr2[i17];
                    if (i18 != 0) {
                        iArr3[i16] = i18;
                    } else {
                        b5 = b6;
                    }
                }
                i15++;
                i16++;
                iArr = iArr3;
            }
            i10++;
            bVar2 = bVar;
        }
        Boolean bool = this.f21119s;
        this.f21119s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f21119s == null && z4 && b5 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private void l(b bVar) {
        int i5;
        int i6;
        short s5;
        e eVar = this;
        if (bVar != null) {
            eVar.f21104d.position(bVar.f21081j);
        }
        if (bVar == null) {
            c cVar = eVar.f21112l;
            i5 = cVar.f21088f;
            i6 = cVar.f21089g;
        } else {
            i5 = bVar.f21074c;
            i6 = bVar.f21075d;
        }
        int i7 = i5 * i6;
        byte[] bArr = eVar.f21109i;
        if (bArr == null || bArr.length < i7) {
            eVar.f21109i = eVar.f21103c.b(i7);
        }
        byte[] bArr2 = eVar.f21109i;
        if (eVar.f21106f == null) {
            eVar.f21106f = new short[4096];
        }
        short[] sArr = eVar.f21106f;
        if (eVar.f21107g == null) {
            eVar.f21107g = new byte[4096];
        }
        byte[] bArr3 = eVar.f21107g;
        if (eVar.f21108h == null) {
            eVar.f21108h = new byte[4097];
        }
        byte[] bArr4 = eVar.f21108h;
        int iP = eVar.p();
        int i8 = 1 << iP;
        int i9 = i8 + 1;
        int i10 = i8 + 2;
        int i11 = iP + 1;
        int i12 = (1 << i11) - 1;
        byte b5 = 0;
        for (int i13 = 0; i13 < i8; i13++) {
            sArr[i13] = 0;
            bArr3[i13] = (byte) i13;
        }
        byte[] bArr5 = eVar.f21105e;
        int i14 = i11;
        int i15 = i10;
        int i16 = i12;
        int i17 = 0;
        int iO = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = -1;
        while (i17 < i7) {
            if (iO == 0) {
                iO = eVar.o();
                if (iO <= 0) {
                    eVar.f21115o = 3;
                    break;
                }
                i18 = b5;
            }
            i20 += (bArr5[i18] & 255) << i19;
            i18++;
            iO--;
            int i25 = i19 + 8;
            i15 = i15;
            int i26 = i14;
            int i27 = i24;
            short[] sArr2 = sArr;
            int i28 = i22;
            while (true) {
                bArr3 = bArr3;
                if (i25 < i26) {
                    i22 = i28;
                    break;
                }
                int i29 = i20 & i16;
                i20 >>= i26;
                i25 -= i26;
                if (i29 == i8) {
                    i26 = i11;
                    i15 = i10;
                    i16 = i12;
                    i27 = -1;
                } else {
                    if (i29 == i9) {
                        i22 = i28;
                        break;
                    }
                    byte[] bArr6 = bArr4;
                    if (i27 == -1) {
                        bArr2[i21] = bArr3[i29];
                        i21++;
                        i17++;
                        i27 = i29;
                        i28 = i27;
                        bArr4 = bArr6;
                    } else {
                        if (i29 >= i15) {
                            bArr6[i23] = (byte) i28;
                            i23++;
                            s5 = i27;
                        } else {
                            s5 = i29;
                        }
                        while (s5 >= i8) {
                            bArr6[i23] = bArr3[s5];
                            i23++;
                            s5 = sArr2[s5];
                        }
                        int i30 = bArr3[s5] & 255;
                        byte b6 = (byte) i30;
                        bArr2[i21] = b6;
                        while (true) {
                            i21++;
                            i17++;
                            if (i23 <= 0) {
                                break;
                            }
                            i23--;
                            bArr2[i21] = bArr6[i23];
                        }
                        if (i15 < 4096) {
                            sArr2[i15] = (short) i27;
                            bArr3[i15] = b6;
                            i15++;
                            if ((i15 & i16) == 0 && i15 < 4096) {
                                i26++;
                                i16 += i15;
                            }
                        }
                        i27 = i29;
                        bArr4 = bArr6;
                        i28 = i30;
                    }
                }
            }
            i19 = i25;
            sArr = sArr2;
            bArr3 = bArr3;
            b5 = 0;
            i24 = i27;
            i14 = i26;
            eVar = this;
        }
        Arrays.fill(bArr2, i21, i7, b5);
    }

    private Bitmap n() {
        Boolean bool = this.f21119s;
        Bitmap bitmapC = this.f21103c.c(this.f21118r, this.f21117q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f21120t);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    private int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.f21104d;
        byteBuffer.get(this.f21105e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    private int p() {
        return this.f21104d.get() & 255;
    }

    private Bitmap r(b bVar, b bVar2) {
        int i5;
        int i6;
        Bitmap bitmap;
        int[] iArr = this.f21110j;
        int i7 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f21113m;
            if (bitmap2 != null) {
                this.f21103c.a(bitmap2);
            }
            this.f21113m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f21078g == 3 && this.f21113m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i6 = bVar2.f21078g) > 0) {
            if (i6 == 2) {
                if (!bVar.f21077f) {
                    c cVar = this.f21112l;
                    int i8 = cVar.f21094l;
                    if (bVar.f21082k == null || cVar.f21092j != bVar.f21079h) {
                        i7 = i8;
                    }
                }
                int i9 = bVar2.f21075d;
                int i10 = this.f21116p;
                int i11 = i9 / i10;
                int i12 = bVar2.f21073b / i10;
                int i13 = bVar2.f21074c / i10;
                int i14 = bVar2.f21072a / i10;
                int i15 = this.f21118r;
                int i16 = (i12 * i15) + i14;
                int i17 = (i11 * i15) + i16;
                while (i16 < i17) {
                    int i18 = i16 + i13;
                    for (int i19 = i16; i19 < i18; i19++) {
                        iArr[i19] = i7;
                    }
                    i16 += this.f21118r;
                }
            } else if (i6 == 3 && (bitmap = this.f21113m) != null) {
                int i20 = this.f21118r;
                bitmap.getPixels(iArr, 0, i20, 0, 0, i20, this.f21117q);
            }
        }
        l(bVar);
        if (bVar.f21076e || this.f21116p != 1) {
            j(bVar);
        } else {
            k(bVar);
        }
        if (this.f21114n && ((i5 = bVar.f21078g) == 0 || i5 == 1)) {
            if (this.f21113m == null) {
                this.f21113m = n();
            }
            Bitmap bitmap3 = this.f21113m;
            int i21 = this.f21118r;
            bitmap3.setPixels(iArr, 0, i21, 0, 0, i21, this.f21117q);
        }
        Bitmap bitmapN = n();
        int i22 = this.f21118r;
        bitmapN.setPixels(iArr, 0, i22, 0, 0, i22, this.f21117q);
        return bitmapN;
    }

    @Override // p111w3.a
    public synchronized Bitmap a() {
        try {
            if (this.f21112l.f21085c <= 0 || this.f21111k < 0) {
                String str = f21100u;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f21112l.f21085c + ", framePointer=" + this.f21111k);
                }
                this.f21115o = 1;
            }
            int i5 = this.f21115o;
            if (i5 != 1 && i5 != 2) {
                this.f21115o = 0;
                if (this.f21105e == null) {
                    this.f21105e = this.f21103c.b(255);
                }
                b bVar = this.f21112l.f21087e.get(this.f21111k);
                int i6 = this.f21111k - 1;
                b bVar2 = i6 >= 0 ? this.f21112l.f21087e.get(i6) : null;
                int[] iArr = bVar.f21082k;
                if (iArr == null) {
                    iArr = this.f21112l.f21083a;
                }
                this.f21101a = iArr;
                if (iArr == null) {
                    String str2 = f21100u;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f21111k);
                    }
                    this.f21115o = 1;
                    return null;
                }
                if (bVar.f21077f) {
                    System.arraycopy(iArr, 0, this.f21102b, 0, iArr.length);
                    int[] iArr2 = this.f21102b;
                    this.f21101a = iArr2;
                    iArr2[bVar.f21079h] = 0;
                    if (bVar.f21078g == 2 && this.f21111k == 0) {
                        this.f21119s = Boolean.TRUE;
                    }
                }
                return r(bVar, bVar2);
            }
            String str3 = f21100u;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f21115o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p111w3.a
    public void b() {
        this.f21111k = (this.f21111k + 1) % this.f21112l.f21085c;
    }

    @Override // p111w3.a
    public int c() {
        return this.f21112l.f21085c;
    }

    @Override // p111w3.a
    public void clear() {
        this.f21112l = null;
        byte[] bArr = this.f21109i;
        if (bArr != null) {
            this.f21103c.e(bArr);
        }
        int[] iArr = this.f21110j;
        if (iArr != null) {
            this.f21103c.f(iArr);
        }
        Bitmap bitmap = this.f21113m;
        if (bitmap != null) {
            this.f21103c.a(bitmap);
        }
        this.f21113m = null;
        this.f21104d = null;
        this.f21119s = null;
        byte[] bArr2 = this.f21105e;
        if (bArr2 != null) {
            this.f21103c.e(bArr2);
        }
    }

    @Override // p111w3.a
    public void d(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f21120t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // p111w3.a
    public int e() {
        int i5;
        if (this.f21112l.f21085c <= 0 || (i5 = this.f21111k) < 0) {
            return 0;
        }
        return m(i5);
    }

    @Override // p111w3.a
    public void f() {
        this.f21111k = -1;
    }

    @Override // p111w3.a
    public int g() {
        return this.f21111k;
    }

    @Override // p111w3.a
    public ByteBuffer getData() {
        return this.f21104d;
    }

    @Override // p111w3.a
    public int h() {
        return this.f21104d.limit() + this.f21109i.length + (this.f21110j.length * 4);
    }

    public int m(int i5) {
        if (i5 < 0) {
            return -1;
        }
        c cVar = this.f21112l;
        if (i5 < cVar.f21085c) {
            return cVar.f21087e.get(i5).f21080i;
        }
        return -1;
    }

    public synchronized void q(c cVar, ByteBuffer byteBuffer, int i5) {
        try {
            if (i5 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i5);
            }
            int iHighestOneBit = Integer.highestOneBit(i5);
            this.f21115o = 0;
            this.f21112l = cVar;
            this.f21111k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f21104d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f21104d.order(ByteOrder.LITTLE_ENDIAN);
            this.f21114n = false;
            Iterator<b> it = cVar.f21087e.iterator();
            while (it.hasNext()) {
                if (it.next().f21078g == 3) {
                    this.f21114n = true;
                    break;
                }
            }
            this.f21116p = iHighestOneBit;
            int i6 = cVar.f21088f;
            this.f21118r = i6 / iHighestOneBit;
            int i7 = cVar.f21089g;
            this.f21117q = i7 / iHighestOneBit;
            this.f21109i = this.f21103c.b(i6 * i7);
            this.f21110j = this.f21103c.d(this.f21118r * this.f21117q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e(a.InterfaceC0228a interfaceC0228a) {
        this.f21102b = new int[256];
        this.f21120t = Bitmap.Config.ARGB_8888;
        this.f21103c = interfaceC0228a;
        this.f21112l = new c();
    }
}
