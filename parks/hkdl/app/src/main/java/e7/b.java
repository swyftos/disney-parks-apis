package e7;

import androidx.media3.common.DrmInitData;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.baidu.platform.comapi.map.NodeType;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    private static final int[] a = {1, 2, 3, 6};
    private static final int[] b = {48000, 44100, 32000};
    private static final int[] c = {24000, 22050, 16000};
    private static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, BmTrackAnimation.TRACK_MOVE_FORWARD, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    private static final int[] f = {69, 87, NodeType.POI_ICON_ITEM, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: e7.b$b, reason: collision with other inner class name */
    public static final class C0157b {
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;

        private C0157b(String str, int i, int i2, int i3, int i4, int i5, int i10) {
            this.a = str;
            this.b = i;
            this.d = i2;
            this.c = i3;
            this.e = i4;
            this.f = i5;
            this.g = i10;
        }
    }

    private static int a(int i, int i2, int i3) {
        return (i * i2) / (i3 * 32);
    }

    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i = iPosition; i <= iLimit; i++) {
            if ((z5.t0.P(byteBuffer, i + 4) & (-2)) == -126718022) {
                return i - iPosition;
            }
        }
        return -1;
    }

    private static int c(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = b;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = e[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    public static androidx.media3.common.a d(z5.e0 e0Var, String str, String str2, DrmInitData drmInitData) {
        z5.d0 d0Var = new z5.d0();
        d0Var.m(e0Var);
        int i = b[d0Var.h(2)];
        d0Var.r(8);
        int i2 = d[d0Var.h(3)];
        if (d0Var.h(1) != 0) {
            i2++;
        }
        int i3 = e[d0Var.h(5)] * 1000;
        d0Var.c();
        e0Var.f0(d0Var.d());
        return new androidx.media3.common.a.b().j0(str).y0("audio/ac3").T(i2).z0(i).c0(drmInitData).n0(str2).S(i3).t0(i3).P();
    }

    public static int e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static C0157b f(z5.d0 d0Var) {
        int iC;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i10;
        int i11;
        int i12;
        int i13;
        int iE = d0Var.e();
        d0Var.r(40);
        boolean z = d0Var.h(5) > 10;
        d0Var.p(iE);
        int i14 = -1;
        if (z) {
            d0Var.r(16);
            int iH = d0Var.h(2);
            if (iH == 0) {
                i14 = 0;
            } else if (iH == 1) {
                i14 = 1;
            } else if (iH == 2) {
                i14 = 2;
            }
            d0Var.r(3);
            iC = (d0Var.h(11) + 1) * 2;
            int iH2 = d0Var.h(2);
            if (iH2 == 3) {
                i = c[d0Var.h(2)];
                i5 = 3;
                i10 = 6;
            } else {
                int iH3 = d0Var.h(2);
                int i15 = a[iH3];
                i5 = iH3;
                i = b[iH2];
                i10 = i15;
            }
            i3 = i10 * 256;
            int iA = a(iC, i, i10);
            int iH4 = d0Var.h(3);
            boolean zG = d0Var.g();
            i2 = d[iH4] + (zG ? 1 : 0);
            d0Var.r(10);
            if (d0Var.g()) {
                d0Var.r(8);
            }
            if (iH4 == 0) {
                d0Var.r(5);
                if (d0Var.g()) {
                    d0Var.r(8);
                }
            }
            if (i14 == 1 && d0Var.g()) {
                d0Var.r(16);
            }
            if (d0Var.g()) {
                if (iH4 > 2) {
                    d0Var.r(2);
                }
                if ((iH4 & 1) == 0 || iH4 <= 2) {
                    i12 = 6;
                } else {
                    i12 = 6;
                    d0Var.r(6);
                }
                if ((iH4 & 4) != 0) {
                    d0Var.r(i12);
                }
                if (zG && d0Var.g()) {
                    d0Var.r(5);
                }
                if (i14 == 0) {
                    if (d0Var.g()) {
                        i13 = 6;
                        d0Var.r(6);
                    } else {
                        i13 = 6;
                    }
                    if (iH4 == 0 && d0Var.g()) {
                        d0Var.r(i13);
                    }
                    if (d0Var.g()) {
                        d0Var.r(i13);
                    }
                    int iH5 = d0Var.h(2);
                    if (iH5 == 1) {
                        d0Var.r(5);
                    } else if (iH5 == 2) {
                        d0Var.r(12);
                    } else if (iH5 == 3) {
                        int iH6 = d0Var.h(5);
                        if (d0Var.g()) {
                            d0Var.r(5);
                            if (d0Var.g()) {
                                d0Var.r(4);
                            }
                            if (d0Var.g()) {
                                d0Var.r(4);
                            }
                            if (d0Var.g()) {
                                d0Var.r(4);
                            }
                            if (d0Var.g()) {
                                d0Var.r(4);
                            }
                            if (d0Var.g()) {
                                d0Var.r(4);
                            }
                            if (d0Var.g()) {
                                d0Var.r(4);
                            }
                            if (d0Var.g()) {
                                d0Var.r(4);
                            }
                            if (d0Var.g()) {
                                if (d0Var.g()) {
                                    d0Var.r(4);
                                }
                                if (d0Var.g()) {
                                    d0Var.r(4);
                                }
                            }
                        }
                        if (d0Var.g()) {
                            d0Var.r(5);
                            if (d0Var.g()) {
                                d0Var.r(7);
                                if (d0Var.g()) {
                                    d0Var.r(8);
                                }
                            }
                        }
                        d0Var.r((iH6 + 2) * 8);
                        d0Var.c();
                    }
                    if (iH4 < 2) {
                        if (d0Var.g()) {
                            d0Var.r(14);
                        }
                        if (iH4 == 0 && d0Var.g()) {
                            d0Var.r(14);
                        }
                    }
                    if (d0Var.g()) {
                        if (i5 == 0) {
                            d0Var.r(5);
                        } else {
                            for (int i16 = 0; i16 < i10; i16++) {
                                if (d0Var.g()) {
                                    d0Var.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (d0Var.g()) {
                d0Var.r(5);
                if (iH4 == 2) {
                    d0Var.r(4);
                }
                if (iH4 >= 6) {
                    d0Var.r(2);
                }
                if (d0Var.g()) {
                    d0Var.r(8);
                }
                if (iH4 == 0 && d0Var.g()) {
                    d0Var.r(8);
                }
                if (iH2 < 3) {
                    d0Var.q();
                }
            }
            if (i14 == 0 && i5 != 3) {
                d0Var.q();
            }
            if (i14 == 2 && (i5 == 3 || d0Var.g())) {
                i11 = 6;
                d0Var.r(6);
            } else {
                i11 = 6;
            }
            str = (d0Var.g() && d0Var.h(i11) == 1 && d0Var.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i4 = iA;
        } else {
            d0Var.r(32);
            int iH7 = d0Var.h(2);
            String str2 = iH7 == 3 ? null : "audio/ac3";
            int iH8 = d0Var.h(6);
            int i17 = e[iH8 / 2] * 1000;
            iC = c(iH7, iH8);
            d0Var.r(8);
            int iH9 = d0Var.h(3);
            if ((iH9 & 1) != 0 && iH9 != 1) {
                d0Var.r(2);
            }
            if ((iH9 & 4) != 0) {
                d0Var.r(2);
            }
            if (iH9 == 2) {
                d0Var.r(2);
            }
            int[] iArr = b;
            i = iH7 < iArr.length ? iArr[iH7] : -1;
            i2 = d[iH9] + (d0Var.g() ? 1 : 0);
            i3 = 1536;
            str = str2;
            i4 = i17;
        }
        return new C0157b(str, i14, i2, i, iC, i3, i4);
    }

    public static int g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b2 = bArr[4];
        return c((b2 & 192) >> 6, b2 & 63);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static androidx.media3.common.a h(z5.e0 e0Var, String str, String str2, DrmInitData drmInitData) {
        String str3;
        z5.d0 d0Var = new z5.d0();
        d0Var.m(e0Var);
        int iH = d0Var.h(13) * 1000;
        d0Var.r(3);
        int i = b[d0Var.h(2)];
        d0Var.r(10);
        int i2 = d[d0Var.h(3)];
        if (d0Var.h(1) != 0) {
            i2++;
        }
        d0Var.r(3);
        int iH2 = d0Var.h(4);
        d0Var.r(1);
        if (iH2 > 0) {
            d0Var.r(6);
            if (d0Var.h(1) != 0) {
                i2 += 2;
            }
            d0Var.r(1);
        }
        if (d0Var.b() > 7) {
            d0Var.r(7);
            if (d0Var.h(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        d0Var.c();
        e0Var.f0(d0Var.d());
        return new androidx.media3.common.a.b().j0(str).y0(str3).T(i2).z0(i).c0(drmInitData).n0(str2).t0(iH).P();
    }

    public static int i(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & 254) == 186) {
                return 40 << ((bArr[(b2 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
