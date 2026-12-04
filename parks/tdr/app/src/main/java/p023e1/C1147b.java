package p023e1;

import K0.m;
import K0.r;
import N0.G;
import N0.u;
import N0.v;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: e1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac3Util.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1147b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f17048a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f17049b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f17050c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f17051d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f17052e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f17053f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: e1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Ac3Util.java */
    public static final class C0170b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f17054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17056c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f17057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f17058e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f17059f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f17060g;

        private C0170b(String str, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f17054a = str;
            this.f17055b = i5;
            this.f17057d = i6;
            this.f17056c = i7;
            this.f17058e = i8;
            this.f17059f = i9;
            this.f17060g = i10;
        }
    }

    private static int a(int i5, int i6, int i7) {
        return (i5 * i6) / (i7 * 32);
    }

    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i5 = iPosition; i5 <= iLimit; i5++) {
            if ((G.N(byteBuffer, i5 + 4) & (-2)) == -126718022) {
                return i5 - iPosition;
            }
        }
        return -1;
    }

    private static int c(int i5, int i6) {
        int i7 = i6 / 2;
        if (i5 < 0) {
            return -1;
        }
        int[] iArr = f17049b;
        if (i5 >= iArr.length || i6 < 0) {
            return -1;
        }
        int[] iArr2 = f17053f;
        if (i7 >= iArr2.length) {
            return -1;
        }
        int i8 = iArr[i5];
        if (i8 == 44100) {
            return (iArr2[i7] + (i6 % 2)) * 2;
        }
        int i9 = f17052e[i7];
        return i8 == 32000 ? i9 * 6 : i9 * 4;
    }

    public static r d(v vVar, String str, String str2, m mVar) {
        u uVar = new u();
        uVar.m(vVar);
        int i5 = f17049b[uVar.h(2)];
        uVar.r(8);
        int i6 = f17051d[uVar.h(3)];
        if (uVar.h(1) != 0) {
            i6++;
        }
        int i7 = f17052e[uVar.h(5)] * 1000;
        uVar.c();
        vVar.U(uVar.d());
        return new r.b().a0(str).o0("audio/ac3").N(i6).p0(i5).U(mVar).e0(str2).M(i7).j0(i7).K();
    }

    public static int e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f17048a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static C0170b f(u uVar) {
        int iC;
        int i5;
        int i6;
        int i7;
        String str;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iE = uVar.e();
        uVar.r(40);
        boolean z4 = uVar.h(5) > 10;
        uVar.p(iE);
        int i14 = -1;
        if (z4) {
            uVar.r(16);
            int iH = uVar.h(2);
            if (iH == 0) {
                i14 = 0;
            } else if (iH == 1) {
                i14 = 1;
            } else if (iH == 2) {
                i14 = 2;
            }
            uVar.r(3);
            iC = (uVar.h(11) + 1) * 2;
            int iH2 = uVar.h(2);
            if (iH2 == 3) {
                i5 = f17050c[uVar.h(2)];
                i9 = 3;
                i10 = 6;
            } else {
                int iH3 = uVar.h(2);
                int i15 = f17048a[iH3];
                i9 = iH3;
                i5 = f17049b[iH2];
                i10 = i15;
            }
            i7 = i10 * 256;
            int iA = a(iC, i5, i10);
            int iH4 = uVar.h(3);
            boolean zG = uVar.g();
            i6 = f17051d[iH4] + (zG ? 1 : 0);
            uVar.r(10);
            if (uVar.g()) {
                uVar.r(8);
            }
            if (iH4 == 0) {
                uVar.r(5);
                if (uVar.g()) {
                    uVar.r(8);
                }
            }
            if (i14 == 1 && uVar.g()) {
                uVar.r(16);
            }
            if (uVar.g()) {
                if (iH4 > 2) {
                    uVar.r(2);
                }
                if ((iH4 & 1) == 0 || iH4 <= 2) {
                    i12 = 6;
                } else {
                    i12 = 6;
                    uVar.r(6);
                }
                if ((iH4 & 4) != 0) {
                    uVar.r(i12);
                }
                if (zG && uVar.g()) {
                    uVar.r(5);
                }
                if (i14 == 0) {
                    if (uVar.g()) {
                        i13 = 6;
                        uVar.r(6);
                    } else {
                        i13 = 6;
                    }
                    if (iH4 == 0 && uVar.g()) {
                        uVar.r(i13);
                    }
                    if (uVar.g()) {
                        uVar.r(i13);
                    }
                    int iH5 = uVar.h(2);
                    if (iH5 == 1) {
                        uVar.r(5);
                    } else if (iH5 == 2) {
                        uVar.r(12);
                    } else if (iH5 == 3) {
                        int iH6 = uVar.h(5);
                        if (uVar.g()) {
                            uVar.r(5);
                            if (uVar.g()) {
                                uVar.r(4);
                            }
                            if (uVar.g()) {
                                uVar.r(4);
                            }
                            if (uVar.g()) {
                                uVar.r(4);
                            }
                            if (uVar.g()) {
                                uVar.r(4);
                            }
                            if (uVar.g()) {
                                uVar.r(4);
                            }
                            if (uVar.g()) {
                                uVar.r(4);
                            }
                            if (uVar.g()) {
                                uVar.r(4);
                            }
                            if (uVar.g()) {
                                if (uVar.g()) {
                                    uVar.r(4);
                                }
                                if (uVar.g()) {
                                    uVar.r(4);
                                }
                            }
                        }
                        if (uVar.g()) {
                            uVar.r(5);
                            if (uVar.g()) {
                                uVar.r(7);
                                if (uVar.g()) {
                                    uVar.r(8);
                                }
                            }
                        }
                        uVar.r((iH6 + 2) * 8);
                        uVar.c();
                    }
                    if (iH4 < 2) {
                        if (uVar.g()) {
                            uVar.r(14);
                        }
                        if (iH4 == 0 && uVar.g()) {
                            uVar.r(14);
                        }
                    }
                    if (uVar.g()) {
                        if (i9 == 0) {
                            uVar.r(5);
                        } else {
                            for (int i16 = 0; i16 < i10; i16++) {
                                if (uVar.g()) {
                                    uVar.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (uVar.g()) {
                uVar.r(5);
                if (iH4 == 2) {
                    uVar.r(4);
                }
                if (iH4 >= 6) {
                    uVar.r(2);
                }
                if (uVar.g()) {
                    uVar.r(8);
                }
                if (iH4 == 0 && uVar.g()) {
                    uVar.r(8);
                }
                if (iH2 < 3) {
                    uVar.q();
                }
            }
            if (i14 == 0 && i9 != 3) {
                uVar.q();
            }
            if (i14 == 2 && (i9 == 3 || uVar.g())) {
                i11 = 6;
                uVar.r(6);
            } else {
                i11 = 6;
            }
            str = (uVar.g() && uVar.h(i11) == 1 && uVar.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i8 = iA;
        } else {
            uVar.r(32);
            int iH7 = uVar.h(2);
            String str2 = iH7 == 3 ? null : "audio/ac3";
            int iH8 = uVar.h(6);
            int i17 = f17052e[iH8 / 2] * 1000;
            iC = c(iH7, iH8);
            uVar.r(8);
            int iH9 = uVar.h(3);
            if ((iH9 & 1) != 0 && iH9 != 1) {
                uVar.r(2);
            }
            if ((iH9 & 4) != 0) {
                uVar.r(2);
            }
            if (iH9 == 2) {
                uVar.r(2);
            }
            int[] iArr = f17049b;
            i5 = iH7 < iArr.length ? iArr[iH7] : -1;
            i6 = f17051d[iH9] + (uVar.g() ? 1 : 0);
            i7 = 1536;
            str = str2;
            i8 = i17;
        }
        return new C0170b(str, i14, i6, i5, iC, i7, i8);
    }

    public static int g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b5 = bArr[4];
        return c((b5 & 192) >> 6, b5 & 63);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static r h(v vVar, String str, String str2, m mVar) {
        String str3;
        u uVar = new u();
        uVar.m(vVar);
        int iH = uVar.h(13) * 1000;
        uVar.r(3);
        int i5 = f17049b[uVar.h(2)];
        uVar.r(10);
        int i6 = f17051d[uVar.h(3)];
        if (uVar.h(1) != 0) {
            i6++;
        }
        uVar.r(3);
        int iH2 = uVar.h(4);
        uVar.r(1);
        if (iH2 > 0) {
            uVar.r(6);
            if (uVar.h(1) != 0) {
                i6 += 2;
            }
            uVar.r(1);
        }
        if (uVar.b() > 7) {
            uVar.r(7);
            if (uVar.h(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        uVar.c();
        vVar.U(uVar.d());
        return new r.b().a0(str).o0(str3).N(i6).p0(i5).U(mVar).e0(str2).j0(iH).K();
    }

    public static int i(ByteBuffer byteBuffer, int i5) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i5) + ((byteBuffer.get((byteBuffer.position() + i5) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b5 = bArr[7];
            if ((b5 & 254) == 186) {
                return 40 << ((bArr[(b5 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
