package p023e1;

import K0.m;
import K0.r;
import N0.u;
import N0.v;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: e1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac4Util.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1148c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f17061a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX INFO: renamed from: e1.c$b */
    /* JADX INFO: compiled from: Ac4Util.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f17062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f17065d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f17066e;

        private b(int i5, int i6, int i7, int i8, int i9) {
            this.f17062a = i5;
            this.f17064c = i6;
            this.f17063b = i7;
            this.f17065d = i8;
            this.f17066e = i9;
        }
    }

    public static void a(int i5, v vVar) {
        vVar.Q(7);
        byte[] bArrE = vVar.e();
        bArrE[0] = -84;
        bArrE[1] = 64;
        bArrE[2] = -1;
        bArrE[3] = -1;
        bArrE[4] = (byte) ((i5 >> 16) & 255);
        bArrE[5] = (byte) ((i5 >> 8) & 255);
        bArrE[6] = (byte) (i5 & 255);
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
        return d(new u(bArr)).f17066e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    public static b d(u uVar) {
        int i5;
        int i6;
        int i7;
        int iH = uVar.h(16);
        int iH2 = uVar.h(16);
        if (iH2 == 65535) {
            iH2 = uVar.h(24);
            i5 = 7;
        } else {
            i5 = 4;
        }
        int i8 = iH2 + i5;
        if (iH == 44097) {
            i8 += 2;
        }
        int i9 = i8;
        int iH3 = uVar.h(2);
        if (iH3 == 3) {
            iH3 += f(uVar, 2);
        }
        int i10 = iH3;
        int iH4 = uVar.h(10);
        if (uVar.g() && uVar.h(3) > 0) {
            uVar.r(2);
        }
        int i11 = 48000;
        if (!uVar.g()) {
            i11 = 44100;
        }
        int iH5 = uVar.h(4);
        if (i11 != 44100 || iH5 != 13) {
            if (i11 == 48000) {
                int[] iArr = f17061a;
                if (iH5 < iArr.length) {
                    int i12 = iArr[iH5];
                    int i13 = iH4 % 5;
                    if (i13 == 1) {
                        if (iH5 != 3 || iH5 == 8) {
                            i6 = i12 + 1;
                        } else {
                            i7 = i12;
                        }
                    } else if (i13 != 2) {
                        if (i13 == 3) {
                            if (iH5 != 3) {
                            }
                            i6 = i12 + 1;
                        } else if (i13 == 4 && (iH5 == 3 || iH5 == 8 || iH5 == 11)) {
                            i6 = i12 + 1;
                        } else {
                            i7 = i12;
                        }
                    } else if (iH5 == 8 || iH5 == 11) {
                        i6 = i12 + 1;
                    } else {
                        i7 = i12;
                    }
                } else {
                    i6 = 0;
                }
            } else {
                i6 = 0;
            }
            return new b(i10, 2, i11, i9, i7);
        }
        i6 = f17061a[iH5];
        i7 = i6;
        return new b(i10, 2, i11, i9, i7);
    }

    public static int e(byte[] bArr, int i5) {
        int i6 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i7 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i7 == 65535) {
            i7 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i6 = 4;
        }
        if (i5 == 44097) {
            i6 += 2;
        }
        return i7 + i6;
    }

    private static int f(u uVar, int i5) {
        int i6 = 0;
        while (true) {
            int iH = i6 + uVar.h(i5);
            if (!uVar.g()) {
                return iH;
            }
            i6 = (iH + 1) << i5;
        }
    }
}
