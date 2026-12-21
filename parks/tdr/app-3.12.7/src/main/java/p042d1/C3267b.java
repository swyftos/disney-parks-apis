package p042d1;

import J0.m;
import J0.r;
import M0.G;
import M0.u;
import M0.v;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: d1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ac3Util.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C3267b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f32555a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f32556b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f32557c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f32558d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f32559e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f32560f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: d1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Ac3Util.java */
    public static final class C0316b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f32561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32564d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32565e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f32566f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f32567g;

        private C0316b(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f32561a = str;
            this.f32562b = i10;
            this.f32564d = i11;
            this.f32563c = i12;
            this.f32565e = i13;
            this.f32566f = i14;
            this.f32567g = i15;
        }
    }

    private static int a(int i10, int i11, int i12) {
        return (i10 * i11) / (i12 * 32);
    }

    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i10 = iPosition; i10 <= iLimit; i10++) {
            if ((G.N(byteBuffer, i10 + 4) & (-2)) == -126718022) {
                return i10 - iPosition;
            }
        }
        return -1;
    }

    private static int c(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = f32556b;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = f32560f;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return (iArr2[i12] + (i11 % 2)) * 2;
        }
        int i14 = f32559e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    public static r d(v vVar, String str, String str2, m mVar) {
        u uVar = new u();
        uVar.m(vVar);
        int i10 = f32556b[uVar.h(2)];
        uVar.r(8);
        int i11 = f32558d[uVar.h(3)];
        if (uVar.h(1) != 0) {
            i11++;
        }
        int i12 = f32559e[uVar.h(5)] * 1000;
        uVar.c();
        vVar.U(uVar.d());
        return new r.b().a0(str).o0("audio/ac3").N(i11).p0(i10).U(mVar).e0(str2).M(i12).j0(i12).K();
    }

    public static int e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f32555a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static C0316b f(u uVar) {
        int iC;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iE = uVar.e();
        uVar.r(40);
        boolean z10 = uVar.h(5) > 10;
        uVar.p(iE);
        int i19 = -1;
        if (z10) {
            uVar.r(16);
            int iH = uVar.h(2);
            if (iH == 0) {
                i19 = 0;
            } else if (iH == 1) {
                i19 = 1;
            } else if (iH == 2) {
                i19 = 2;
            }
            uVar.r(3);
            iC = (uVar.h(11) + 1) * 2;
            int iH2 = uVar.h(2);
            if (iH2 == 3) {
                i10 = f32557c[uVar.h(2)];
                i14 = 3;
                i15 = 6;
            } else {
                int iH3 = uVar.h(2);
                int i20 = f32555a[iH3];
                i14 = iH3;
                i10 = f32556b[iH2];
                i15 = i20;
            }
            i12 = i15 * 256;
            int iA = a(iC, i10, i15);
            int iH4 = uVar.h(3);
            boolean zG = uVar.g();
            i11 = f32558d[iH4] + (zG ? 1 : 0);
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
            if (i19 == 1 && uVar.g()) {
                uVar.r(16);
            }
            if (uVar.g()) {
                if (iH4 > 2) {
                    uVar.r(2);
                }
                if ((iH4 & 1) == 0 || iH4 <= 2) {
                    i17 = 6;
                } else {
                    i17 = 6;
                    uVar.r(6);
                }
                if ((iH4 & 4) != 0) {
                    uVar.r(i17);
                }
                if (zG && uVar.g()) {
                    uVar.r(5);
                }
                if (i19 == 0) {
                    if (uVar.g()) {
                        i18 = 6;
                        uVar.r(6);
                    } else {
                        i18 = 6;
                    }
                    if (iH4 == 0 && uVar.g()) {
                        uVar.r(i18);
                    }
                    if (uVar.g()) {
                        uVar.r(i18);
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
                        if (i14 == 0) {
                            uVar.r(5);
                        } else {
                            for (int i21 = 0; i21 < i15; i21++) {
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
            if (i19 == 0 && i14 != 3) {
                uVar.q();
            }
            if (i19 == 2 && (i14 == 3 || uVar.g())) {
                i16 = 6;
                uVar.r(6);
            } else {
                i16 = 6;
            }
            str = (uVar.g() && uVar.h(i16) == 1 && uVar.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i13 = iA;
        } else {
            uVar.r(32);
            int iH7 = uVar.h(2);
            String str2 = iH7 == 3 ? null : "audio/ac3";
            int iH8 = uVar.h(6);
            int i22 = f32559e[iH8 / 2] * 1000;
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
            int[] iArr = f32556b;
            i10 = iH7 < iArr.length ? iArr[iH7] : -1;
            i11 = f32558d[iH9] + (uVar.g() ? 1 : 0);
            i12 = 1536;
            str = str2;
            i13 = i22;
        }
        return new C0316b(str, i19, i11, i10, iC, i12, i13);
    }

    public static int g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b10 = bArr[4];
        return c((b10 & 192) >> 6, b10 & 63);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static r h(v vVar, String str, String str2, m mVar) {
        String str3;
        u uVar = new u();
        uVar.m(vVar);
        int iH = uVar.h(13) * 1000;
        uVar.r(3);
        int i10 = f32556b[uVar.h(2)];
        uVar.r(10);
        int i11 = f32558d[uVar.h(3)];
        if (uVar.h(1) != 0) {
            i11++;
        }
        uVar.r(3);
        int iH2 = uVar.h(4);
        uVar.r(1);
        if (iH2 > 0) {
            uVar.r(6);
            if (uVar.h(1) != 0) {
                i11 += 2;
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
        return new r.b().a0(str).o0(str3).N(i11).p0(i10).U(mVar).e0(str2).j0(iH).K();
    }

    public static int i(ByteBuffer byteBuffer, int i10) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                return 40 << ((bArr[(b10 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
