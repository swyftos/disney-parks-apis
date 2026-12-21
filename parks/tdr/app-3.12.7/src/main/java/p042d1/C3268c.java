package p042d1;

import J0.m;
import J0.r;
import M0.u;
import M0.v;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: d1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac4Util.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C3268c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f32568a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX INFO: renamed from: d1.c$b */
    /* JADX INFO: compiled from: Ac4Util.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32572d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32573e;

        private b(int i10, int i11, int i12, int i13, int i14) {
            this.f32569a = i10;
            this.f32571c = i11;
            this.f32570b = i12;
            this.f32572d = i13;
            this.f32573e = i14;
        }
    }

    public static void a(int i10, v vVar) {
        vVar.Q(7);
        byte[] bArrE = vVar.e();
        bArrE[0] = -84;
        bArrE[1] = 64;
        bArrE[2] = -1;
        bArrE[3] = -1;
        bArrE[4] = (byte) ((i10 >> 16) & 255);
        bArrE[5] = (byte) ((i10 >> 8) & 255);
        bArrE[6] = (byte) (i10 & 255);
    }

    public static r b(v vVar, String str, String str2, m mVar) {
        vVar.V(1);
        return new r.b().a0(str).o0("audio/ac4").N(2).p0(((vVar.H() & 32) >> 5) == 1 ? 48000 : 44100).U(mVar).e0(str2).K();
    }

    public static int c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return d(new u(bArr)).f32573e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    public static b d(u uVar) {
        int i10;
        int i11;
        int i12;
        int iH = uVar.h(16);
        int iH2 = uVar.h(16);
        if (iH2 == 65535) {
            iH2 = uVar.h(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i13 = iH2 + i10;
        if (iH == 44097) {
            i13 += 2;
        }
        int i14 = i13;
        int iH3 = uVar.h(2);
        if (iH3 == 3) {
            iH3 += f(uVar, 2);
        }
        int i15 = iH3;
        int iH4 = uVar.h(10);
        if (uVar.g() && uVar.h(3) > 0) {
            uVar.r(2);
        }
        int i16 = 48000;
        if (!uVar.g()) {
            i16 = 44100;
        }
        int iH5 = uVar.h(4);
        if (i16 != 44100 || iH5 != 13) {
            if (i16 == 48000) {
                int[] iArr = f32568a;
                if (iH5 < iArr.length) {
                    int i17 = iArr[iH5];
                    int i18 = iH4 % 5;
                    if (i18 == 1) {
                        if (iH5 != 3 || iH5 == 8) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (i18 != 2) {
                        if (i18 == 3) {
                            if (iH5 != 3) {
                            }
                            i11 = i17 + 1;
                        } else if (i18 == 4 && (iH5 == 3 || iH5 == 8 || iH5 == 11)) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (iH5 == 8 || iH5 == 11) {
                        i11 = i17 + 1;
                    } else {
                        i12 = i17;
                    }
                } else {
                    i11 = 0;
                }
            } else {
                i11 = 0;
            }
            return new b(i15, 2, i16, i14, i12);
        }
        i11 = f32568a[iH5];
        i12 = i11;
        return new b(i15, 2, i16, i14, i12);
    }

    public static int e(byte[] bArr, int i10) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i12 == 65535) {
            i12 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    private static int f(u uVar, int i10) {
        int i11 = 0;
        while (true) {
            int iH = i11 + uVar.h(i10);
            if (!uVar.g()) {
                return iH;
            }
            i11 = (iH + 1) << i10;
        }
    }
}
