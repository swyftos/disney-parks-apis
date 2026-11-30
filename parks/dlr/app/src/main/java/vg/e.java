package vg;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class e implements a {
    private static final String u = "e";
    private int[] a;
    private final int[] b;
    private final a.InterfaceC0324a c;
    private ByteBuffer d;
    private byte[] e;
    private short[] f;
    private byte[] g;
    private byte[] h;
    private byte[] i;
    private int[] j;
    private int k;
    private c l;
    private Bitmap m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private int r;
    private Boolean s;
    private Bitmap.Config t;

    public e(a.InterfaceC0324a interfaceC0324a, c cVar, ByteBuffer byteBuffer, int i) {
        this(interfaceC0324a);
        r(cVar, byteBuffer, i);
    }

    private int j(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = i; i13 < this.p + i; i13++) {
            byte[] bArr = this.i;
            if (i13 >= bArr.length || i13 >= i2) {
                break;
            }
            int i14 = this.a[bArr[i13] & 255];
            if (i14 != 0) {
                i4 += (i14 >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH;
                i5 += (i14 >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH;
                i10 += (i14 >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH;
                i11 += i14 & ApduCommand.APDU_DATA_MAX_LENGTH;
                i12++;
            }
        }
        int i15 = i + i3;
        for (int i16 = i15; i16 < this.p + i15; i16++) {
            byte[] bArr2 = this.i;
            if (i16 >= bArr2.length || i16 >= i2) {
                break;
            }
            int i17 = this.a[bArr2[i16] & 255];
            if (i17 != 0) {
                i4 += (i17 >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH;
                i5 += (i17 >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH;
                i10 += (i17 >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH;
                i11 += i17 & ApduCommand.APDU_DATA_MAX_LENGTH;
                i12++;
            }
        }
        if (i12 == 0) {
            return 0;
        }
        return ((i4 / i12) << 24) | ((i5 / i12) << 16) | ((i10 / i12) << 8) | (i11 / i12);
    }

    private void k(b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr = this.j;
        int i5 = bVar.d;
        int i10 = this.p;
        int i11 = i5 / i10;
        int i12 = bVar.b / i10;
        int i13 = bVar.c / i10;
        int i14 = bVar.a / i10;
        boolean z = this.k == 0;
        int i15 = this.r;
        int i16 = this.q;
        byte[] bArr = this.i;
        int[] iArr2 = this.a;
        Boolean bool = this.s;
        int i17 = 8;
        int i18 = 0;
        int i19 = 0;
        int i20 = 1;
        while (i19 < i11) {
            int[] iArr3 = iArr;
            if (bVar.e) {
                if (i18 >= i11) {
                    int i21 = i20 + 1;
                    i = i11;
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
                    i = i11;
                }
                i2 = i18 + i17;
            } else {
                i = i11;
                i2 = i18;
                i18 = i19;
            }
            int i22 = i18 + i12;
            boolean z2 = i10 == 1;
            if (i22 < i16) {
                int i23 = i22 * i15;
                int i24 = i23 + i14;
                int i25 = i24 + i13;
                int i26 = i23 + i15;
                if (i26 < i25) {
                    i25 = i26;
                }
                i3 = i2;
                int i27 = i19 * i10 * bVar.c;
                if (z2) {
                    int i28 = i24;
                    while (i28 < i25) {
                        int i29 = i28;
                        int i30 = iArr2[bArr[i27] & 255];
                        if (i30 != 0) {
                            iArr3[i29] = i30;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i27 += i10;
                        i28 = i29 + 1;
                    }
                } else {
                    int i31 = ((i25 - i24) * i10) + i27;
                    i4 = i10;
                    int i32 = i24;
                    while (i32 < i25) {
                        int i33 = i25;
                        int iJ = j(i27, i31, bVar.c);
                        if (iJ != 0) {
                            iArr3[i32] = iJ;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i27 += i4;
                        i32++;
                        i25 = i33;
                    }
                }
                i19++;
                i10 = i4;
                iArr = iArr3;
                i11 = i;
                i18 = i3;
            } else {
                i3 = i2;
            }
            i4 = i10;
            i19++;
            i10 = i4;
            iArr = iArr3;
            i11 = i;
            i18 = i3;
        }
        if (this.s == null) {
            this.s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    private void l(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.j;
        int i = bVar2.d;
        int i2 = bVar2.b;
        int i3 = bVar2.c;
        int i4 = bVar2.a;
        boolean z = this.k == 0;
        int i5 = this.r;
        byte[] bArr = this.i;
        int[] iArr2 = this.a;
        int i10 = 0;
        byte b = -1;
        while (i10 < i) {
            int i11 = (i10 + i2) * i5;
            int i12 = i11 + i4;
            int i13 = i12 + i3;
            int i14 = i11 + i5;
            if (i14 < i13) {
                i13 = i14;
            }
            int i15 = bVar2.c * i10;
            int i16 = i12;
            while (i16 < i13) {
                byte b2 = bArr[i15];
                int[] iArr3 = iArr;
                int i17 = b2 & 255;
                if (i17 != b) {
                    int i18 = iArr2[i17];
                    if (i18 != 0) {
                        iArr3[i16] = i18;
                    } else {
                        b = b2;
                    }
                }
                i15++;
                i16++;
                iArr = iArr3;
            }
            i10++;
            bVar2 = bVar;
        }
        Boolean bool = this.s;
        this.s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.s == null && z && b != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private void m(b bVar) {
        int i;
        int i2;
        short s;
        e eVar = this;
        if (bVar != null) {
            eVar.d.position(bVar.j);
        }
        if (bVar == null) {
            c cVar = eVar.l;
            i = cVar.f;
            i2 = cVar.g;
        } else {
            i = bVar.c;
            i2 = bVar.d;
        }
        int i3 = i * i2;
        byte[] bArr = eVar.i;
        if (bArr == null || bArr.length < i3) {
            eVar.i = eVar.c.a(i3);
        }
        byte[] bArr2 = eVar.i;
        if (eVar.f == null) {
            eVar.f = new short[RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT];
        }
        short[] sArr = eVar.f;
        if (eVar.g == null) {
            eVar.g = new byte[RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT];
        }
        byte[] bArr3 = eVar.g;
        if (eVar.h == null) {
            eVar.h = new byte[4097];
        }
        byte[] bArr4 = eVar.h;
        int iQ = eVar.q();
        int i4 = 1 << iQ;
        int i5 = i4 + 1;
        int i10 = i4 + 2;
        int i11 = iQ + 1;
        int i12 = (1 << i11) - 1;
        byte b = 0;
        for (int i13 = 0; i13 < i4; i13++) {
            sArr[i13] = 0;
            bArr3[i13] = (byte) i13;
        }
        byte[] bArr5 = eVar.e;
        int i14 = i11;
        int i15 = i10;
        int i16 = i12;
        int i17 = 0;
        int iP = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = -1;
        while (i17 < i3) {
            if (iP == 0) {
                iP = eVar.p();
                if (iP <= 0) {
                    eVar.o = 3;
                    break;
                }
                i18 = b;
            }
            i20 += (bArr5[i18] & 255) << i19;
            i18++;
            iP--;
            int i25 = i19 + 8;
            i15 = i15;
            int i26 = i24;
            int i27 = i14;
            short[] sArr2 = sArr;
            int i28 = i23;
            while (true) {
                bArr3 = bArr3;
                if (i25 < i27) {
                    i23 = i28;
                    break;
                }
                int i29 = i20 & i16;
                i20 >>= i27;
                i25 -= i27;
                if (i29 == i4) {
                    i27 = i11;
                    i15 = i10;
                    i16 = i12;
                    i26 = -1;
                } else {
                    if (i29 == i5) {
                        i23 = i28;
                        break;
                    }
                    byte[] bArr6 = bArr4;
                    if (i26 == -1) {
                        bArr2[i21] = bArr3[i29];
                        i21++;
                        i17++;
                        i26 = i29;
                        i28 = i26;
                        bArr4 = bArr6;
                    } else {
                        if (i29 >= i15) {
                            bArr6[i22] = (byte) i28;
                            i22++;
                            s = i26;
                        } else {
                            s = i29;
                        }
                        while (s >= i4) {
                            bArr6[i22] = bArr3[s];
                            i22++;
                            s = sArr2[s];
                        }
                        int i30 = bArr3[s] & 255;
                        byte b2 = (byte) i30;
                        bArr2[i21] = b2;
                        while (true) {
                            i21++;
                            i17++;
                            if (i22 <= 0) {
                                break;
                            }
                            i22--;
                            bArr2[i21] = bArr6[i22];
                        }
                        if (i15 < 4096) {
                            sArr2[i15] = (short) i26;
                            bArr3[i15] = b2;
                            i15++;
                            if ((i15 & i16) == 0 && i15 < 4096) {
                                i27++;
                                i16 += i15;
                            }
                        }
                        i26 = i29;
                        bArr4 = bArr6;
                        i28 = i30;
                    }
                }
            }
            i19 = i25;
            sArr = sArr2;
            bArr3 = bArr3;
            b = 0;
            i24 = i26;
            i14 = i27;
            eVar = this;
        }
        Arrays.fill(bArr2, i21, i3, b);
    }

    private Bitmap o() {
        Boolean bool = this.s;
        Bitmap bitmapB = this.c.b(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        bitmapB.setHasAlpha(true);
        return bitmapB;
    }

    private int p() {
        int iQ = q();
        if (iQ <= 0) {
            return iQ;
        }
        ByteBuffer byteBuffer = this.d;
        byteBuffer.get(this.e, 0, Math.min(iQ, byteBuffer.remaining()));
        return iQ;
    }

    private int q() {
        return this.d.get() & 255;
    }

    private Bitmap s(b bVar, b bVar2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.j;
        int i3 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                this.c.c(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.g == 3 && this.m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i2 = bVar2.g) > 0) {
            if (i2 == 2) {
                if (!bVar.f) {
                    c cVar = this.l;
                    int i4 = cVar.l;
                    if (bVar.k == null || cVar.j != bVar.h) {
                        i3 = i4;
                    }
                }
                int i5 = bVar2.d;
                int i10 = this.p;
                int i11 = i5 / i10;
                int i12 = bVar2.b / i10;
                int i13 = bVar2.c / i10;
                int i14 = bVar2.a / i10;
                int i15 = this.r;
                int i16 = (i12 * i15) + i14;
                int i17 = (i11 * i15) + i16;
                while (i16 < i17) {
                    int i18 = i16 + i13;
                    for (int i19 = i16; i19 < i18; i19++) {
                        iArr[i19] = i3;
                    }
                    i16 += this.r;
                }
            } else if (i2 == 3 && (bitmap = this.m) != null) {
                int i20 = this.r;
                bitmap.getPixels(iArr, 0, i20, 0, 0, i20, this.q);
            }
        }
        m(bVar);
        if (bVar.e || this.p != 1) {
            k(bVar);
        } else {
            l(bVar);
        }
        if (this.n && ((i = bVar.g) == 0 || i == 1)) {
            if (this.m == null) {
                this.m = o();
            }
            Bitmap bitmap3 = this.m;
            int i21 = this.r;
            bitmap3.setPixels(iArr, 0, i21, 0, 0, i21, this.q);
        }
        Bitmap bitmapO = o();
        int i22 = this.r;
        bitmapO.setPixels(iArr, 0, i22, 0, 0, i22, this.q);
        return bitmapO;
    }

    @Override // vg.a
    public void a() {
        this.k = (this.k + 1) % this.l.c;
    }

    @Override // vg.a
    public void b(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // vg.a
    public void c() {
        this.k = -1;
    }

    @Override // vg.a
    public void clear() {
        this.l = null;
        byte[] bArr = this.i;
        if (bArr != null) {
            this.c.e(bArr);
        }
        int[] iArr = this.j;
        if (iArr != null) {
            this.c.f(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.c.c(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] bArr2 = this.e;
        if (bArr2 != null) {
            this.c.e(bArr2);
        }
    }

    @Override // vg.a
    public int d() {
        return this.k;
    }

    @Override // vg.a
    public int e() {
        return this.d.limit() + this.i.length + (this.j.length * 4);
    }

    @Override // vg.a
    public synchronized Bitmap f() {
        try {
            if (this.l.c <= 0 || this.k < 0) {
                String str = u;
                if (Log.isLoggable(str, 3)) {
                    LogInstrumentation.d(str, "Unable to decode frame, frameCount=" + this.l.c + ", framePointer=" + this.k);
                }
                this.o = 1;
            }
            int i = this.o;
            if (i != 1 && i != 2) {
                this.o = 0;
                if (this.e == null) {
                    this.e = this.c.a(ApduCommand.APDU_DATA_MAX_LENGTH);
                }
                b bVar = this.l.e.get(this.k);
                int i2 = this.k - 1;
                b bVar2 = i2 >= 0 ? this.l.e.get(i2) : null;
                int[] iArr = bVar.k;
                if (iArr == null) {
                    iArr = this.l.a;
                }
                this.a = iArr;
                if (iArr == null) {
                    String str2 = u;
                    if (Log.isLoggable(str2, 3)) {
                        LogInstrumentation.d(str2, "No valid color table found for frame #" + this.k);
                    }
                    this.o = 1;
                    return null;
                }
                if (bVar.f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.a = iArr2;
                    iArr2[bVar.h] = 0;
                    if (bVar.g == 2 && this.k == 0) {
                        this.s = Boolean.TRUE;
                    }
                }
                return s(bVar, bVar2);
            }
            String str3 = u;
            if (Log.isLoggable(str3, 3)) {
                LogInstrumentation.d(str3, "Unable to decode frame, status=" + this.o);
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // vg.a
    public int g() {
        return this.l.c;
    }

    @Override // vg.a
    public ByteBuffer getData() {
        return this.d;
    }

    @Override // vg.a
    public int h() {
        int i = this.l.m;
        if (i == -1) {
            return 1;
        }
        if (i == 0) {
            return 0;
        }
        return i + 1;
    }

    @Override // vg.a
    public int i() {
        int i;
        if (this.l.c <= 0 || (i = this.k) < 0) {
            return 0;
        }
        return n(i);
    }

    public int n(int i) {
        if (i < 0) {
            return -1;
        }
        c cVar = this.l;
        if (i < cVar.c) {
            return cVar.e.get(i).i;
        }
        return -1;
    }

    public synchronized void r(c cVar, ByteBuffer byteBuffer, int i) {
        try {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int iHighestOneBit = Integer.highestOneBit(i);
            this.o = 0;
            this.l = cVar;
            this.k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.d.order(ByteOrder.LITTLE_ENDIAN);
            this.n = false;
            Iterator<b> it = cVar.e.iterator();
            while (it.hasNext()) {
                if (it.next().g == 3) {
                    this.n = true;
                    break;
                }
            }
            this.p = iHighestOneBit;
            int i2 = cVar.f;
            this.r = i2 / iHighestOneBit;
            int i3 = cVar.g;
            this.q = i3 / iHighestOneBit;
            this.i = this.c.a(i2 * i3);
            this.j = this.c.d(this.r * this.q);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public e(a.InterfaceC0324a interfaceC0324a) {
        this.b = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        this.t = Bitmap.Config.ARGB_8888;
        this.c = interfaceC0324a;
        this.l = new c();
    }
}
