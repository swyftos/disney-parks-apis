package gp0;

import kotlin.KotlinVersion;
import kotlin.io.encoding.Base64;
import vp0.i;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a extends b {
    static final byte[] k = {13, 10};
    private static final byte[] l = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] m = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte[] n = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};
    private final byte[] f;
    private final byte[] g;
    private final byte[] h;
    private final int i;
    private final int j;

    public a() {
        this(0);
    }

    @Override // gp0.b
    void c(byte[] bArr, int i, int i2, b.a aVar) {
        byte b;
        if (aVar.f) {
            return;
        }
        if (i2 < 0) {
            aVar.f = true;
        }
        int i3 = 0;
        while (i3 < i2) {
            byte[] bArrI = i(this.i, aVar);
            int i4 = i + 1;
            byte b2 = bArr[i];
            if (b2 == 61) {
                aVar.f = true;
                break;
            }
            if (b2 >= 0) {
                byte[] bArr2 = n;
                if (b2 < bArr2.length && (b = bArr2[b2]) >= 0) {
                    int i5 = (aVar.h + 1) % 4;
                    aVar.h = i5;
                    int i6 = (aVar.a << 6) + b;
                    aVar.a = i6;
                    if (i5 == 0) {
                        int i7 = aVar.d;
                        int i8 = i7 + 1;
                        aVar.d = i8;
                        bArrI[i7] = (byte) ((i6 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
                        int i9 = i7 + 2;
                        aVar.d = i9;
                        bArrI[i8] = (byte) ((i6 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
                        aVar.d = i7 + 3;
                        bArrI[i9] = (byte) (i6 & KotlinVersion.MAX_COMPONENT_VALUE);
                    }
                }
            }
            i3++;
            i = i4;
        }
        if (!aVar.f || aVar.h == 0) {
            return;
        }
        byte[] bArrI2 = i(this.i, aVar);
        int i10 = aVar.h;
        if (i10 != 1) {
            if (i10 == 2) {
                int i11 = aVar.a >> 4;
                aVar.a = i11;
                int i12 = aVar.d;
                aVar.d = i12 + 1;
                bArrI2[i12] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
                return;
            }
            if (i10 != 3) {
                throw new IllegalStateException("Impossible modulus " + aVar.h);
            }
            int i13 = aVar.a;
            int i14 = i13 >> 2;
            aVar.a = i14;
            int i15 = aVar.d;
            int i16 = i15 + 1;
            aVar.d = i16;
            bArrI2[i15] = (byte) ((i13 >> 10) & KotlinVersion.MAX_COMPONENT_VALUE);
            aVar.d = i15 + 2;
            bArrI2[i16] = (byte) (i14 & KotlinVersion.MAX_COMPONENT_VALUE);
        }
    }

    @Override // gp0.b
    void f(byte[] bArr, int i, int i2, b.a aVar) {
        if (aVar.f) {
            return;
        }
        if (i2 >= 0) {
            int i3 = 0;
            while (i3 < i2) {
                byte[] bArrI = i(this.j, aVar);
                int i4 = (aVar.h + 1) % 3;
                aVar.h = i4;
                int i5 = i + 1;
                int i6 = bArr[i];
                if (i6 < 0) {
                    i6 += 256;
                }
                int i7 = (aVar.a << 8) + i6;
                aVar.a = i7;
                if (i4 == 0) {
                    int i8 = aVar.d;
                    int i9 = i8 + 1;
                    aVar.d = i9;
                    byte[] bArr2 = this.f;
                    bArrI[i8] = bArr2[(i7 >> 18) & 63];
                    int i10 = i8 + 2;
                    aVar.d = i10;
                    bArrI[i9] = bArr2[(i7 >> 12) & 63];
                    int i11 = i8 + 3;
                    aVar.d = i11;
                    bArrI[i10] = bArr2[(i7 >> 6) & 63];
                    int i12 = i8 + 4;
                    aVar.d = i12;
                    bArrI[i11] = bArr2[i7 & 63];
                    int i13 = aVar.g + 4;
                    aVar.g = i13;
                    int i14 = this.d;
                    if (i14 > 0 && i14 <= i13) {
                        byte[] bArr3 = this.h;
                        System.arraycopy(bArr3, 0, bArrI, i12, bArr3.length);
                        aVar.d += this.h.length;
                        aVar.g = 0;
                    }
                }
                i3++;
                i = i5;
            }
            return;
        }
        aVar.f = true;
        if (aVar.h == 0 && this.d == 0) {
            return;
        }
        byte[] bArrI2 = i(this.j, aVar);
        int i15 = aVar.d;
        int i16 = aVar.h;
        if (i16 != 0) {
            if (i16 == 1) {
                int i17 = i15 + 1;
                aVar.d = i17;
                byte[] bArr4 = this.f;
                int i18 = aVar.a;
                bArrI2[i15] = bArr4[(i18 >> 2) & 63];
                int i19 = i15 + 2;
                aVar.d = i19;
                bArrI2[i17] = bArr4[(i18 << 4) & 63];
                if (bArr4 == l) {
                    int i20 = i15 + 3;
                    aVar.d = i20;
                    bArrI2[i19] = Base64.padSymbol;
                    aVar.d = i15 + 4;
                    bArrI2[i20] = Base64.padSymbol;
                }
            } else {
                if (i16 != 2) {
                    throw new IllegalStateException("Impossible modulus " + aVar.h);
                }
                int i21 = i15 + 1;
                aVar.d = i21;
                byte[] bArr5 = this.f;
                int i22 = aVar.a;
                bArrI2[i15] = bArr5[(i22 >> 10) & 63];
                int i23 = i15 + 2;
                aVar.d = i23;
                bArrI2[i21] = bArr5[(i22 >> 4) & 63];
                int i24 = i15 + 3;
                aVar.d = i24;
                bArrI2[i23] = bArr5[(i22 << 2) & 63];
                if (bArr5 == l) {
                    aVar.d = i15 + 4;
                    bArrI2[i24] = Base64.padSymbol;
                }
            }
        }
        int i25 = aVar.g;
        int i26 = aVar.d;
        int i27 = i25 + (i26 - i15);
        aVar.g = i27;
        if (this.d <= 0 || i27 <= 0) {
            return;
        }
        byte[] bArr6 = this.h;
        System.arraycopy(bArr6, 0, bArrI2, i26, bArr6.length);
        aVar.d += this.h.length;
    }

    @Override // gp0.b
    protected boolean k(byte b) {
        if (b < 0) {
            return false;
        }
        byte[] bArr = this.g;
        return b < bArr.length && bArr[b] != -1;
    }

    public a(int i) {
        this(i, k);
    }

    public a(int i, byte[] bArr) {
        this(i, bArr, false);
    }

    public a(int i, byte[] bArr, boolean z) {
        super(3, 4, i, bArr == null ? 0 : bArr.length);
        this.g = n;
        if (bArr != null) {
            if (b(bArr)) {
                throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + i.f(bArr) + "]");
            }
            if (i > 0) {
                this.j = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.h = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.j = 4;
                this.h = null;
            }
        } else {
            this.j = 4;
            this.h = null;
        }
        this.i = this.j - 1;
        this.f = z ? m : l;
    }
}
