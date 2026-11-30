package j7;

import androidx.media3.common.DrmInitData;
import androidx.recyclerview.widget.RecyclerView;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.assaabloy.seos.access.apdu.ApduCommand;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c {
    private static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, 960, 800, 800, 480, 400, 400, RecyclerView.n.FLAG_MOVED};

    private static final class b {
        public boolean a;
        public int b;
        public int c;
        public boolean d;
        public int e;
        public int f;
        public int g;

        private b() {
            this.a = true;
            this.b = -1;
            this.c = -1;
            this.d = true;
            this.e = 2;
            this.f = 1;
            this.g = 0;
        }
    }

    /* JADX INFO: renamed from: j7.c$c, reason: collision with other inner class name */
    public static final class C0238c {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        private C0238c(int i, int i2, int i3, int i4, int i5) {
            this.a = i;
            this.c = i2;
            this.b = i3;
            this.d = i4;
            this.e = i5;
        }
    }

    private static String a(int i, int i2, int i3) {
        return h6.q0.G("ac-4.%02d.%02d.%02d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static void b(int i, h6.c0 c0Var) {
        c0Var.b0(7);
        byte[] bArrF = c0Var.f();
        bArrF[0] = -84;
        bArrF[1] = 64;
        bArrF[2] = -1;
        bArrF[3] = -1;
        bArrF[4] = (byte) ((i >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH);
        bArrF[5] = (byte) ((i >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH);
        bArrF[6] = (byte) (i & ApduCommand.APDU_DATA_MAX_LENGTH);
    }

    private static int c(int i, boolean z, int i2) {
        int iD = d(i);
        if (i != 11 && i != 12 && i != 13 && i != 14) {
            return iD;
        }
        if (!z) {
            iD -= 2;
        }
        if (i2 != 0) {
            return i2 != 1 ? iD : iD - 2;
        }
        return iD - 4;
    }

    private static int d(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 5;
            case 4:
                return 6;
            case 5:
            case 7:
            case 9:
                return 7;
            case 6:
            case 8:
            case 10:
                return 8;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 24;
            default:
                return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x011e  */
    /* JADX WARN: Code duplicated, block: B:73:0x013f  */
    public static androidx.media3.common.a e(h6.c0 c0Var, String str, String str2, DrmInitData drmInitData) throws e6.w {
        int i;
        int i2;
        int iC;
        boolean zG;
        int iH;
        int iH2;
        int iH3;
        int i3;
        boolean z;
        boolean zG2;
        int i4;
        int iH4;
        h6.b0 b0Var = new h6.b0();
        b0Var.m(c0Var);
        int iB = b0Var.b();
        int iH5 = b0Var.h(3);
        if (iH5 > 1) {
            throw e6.w.e("Unsupported AC-4 DSI version: " + iH5);
        }
        int iH6 = b0Var.h(7);
        int i5 = b0Var.g() ? 48000 : 44100;
        b0Var.r(4);
        int iH7 = b0Var.h(9);
        if (iH6 > 1) {
            if (iH5 == 0) {
                throw e6.w.e("Invalid AC-4 DSI version: " + iH5);
            }
            if (b0Var.g()) {
                b0Var.r(16);
                if (b0Var.g()) {
                    b0Var.r(128);
                }
            }
        }
        if (iH5 == 1) {
            if (!l(b0Var)) {
                throw e6.w.e("Invalid AC-4 DSI bitrate.");
            }
            b0Var.c();
        }
        b bVar = new b();
        int i10 = 0;
        while (true) {
            if (i10 < iH7) {
                if (iH5 == 0) {
                    zG = b0Var.g();
                    iH = b0Var.h(5);
                    iH2 = b0Var.h(5);
                    iH3 = 0;
                    i3 = 0;
                    z = false;
                } else {
                    int iH8 = b0Var.h(8);
                    iH3 = b0Var.h(8);
                    if (iH3 == 255) {
                        iH3 += b0Var.h(16);
                    }
                    if (iH8 > 2) {
                        b0Var.r(iH3 * 8);
                        i10++;
                    } else {
                        int iB2 = (iB - b0Var.b()) / 8;
                        int iH9 = b0Var.h(5);
                        iH2 = iH8;
                        iH = iH9;
                        z = iH9 == 31;
                        i3 = iB2;
                        zG = false;
                    }
                }
                bVar.f = iH2;
                if (zG || z || iH != 6) {
                    bVar.g = b0Var.h(3);
                    if (b0Var.g()) {
                        b0Var.r(5);
                    }
                    b0Var.r(2);
                    int i11 = 1;
                    if (iH5 == 1 && (iH2 == 1 || iH2 == 2)) {
                        b0Var.r(2);
                    }
                    b0Var.r(5);
                    b0Var.r(10);
                    if (iH5 == 1) {
                        if (iH2 > 0) {
                            bVar.a = b0Var.g();
                        }
                        if (bVar.a) {
                            if (iH2 != 1) {
                                i4 = 2;
                                if (iH2 == 2) {
                                    iH4 = b0Var.h(5);
                                    if (iH4 >= 0 && iH4 <= 15) {
                                        bVar.b = iH4;
                                    }
                                    if (iH4 >= 11 || iH4 > 14) {
                                        i4 = 2;
                                    } else {
                                        bVar.d = b0Var.g();
                                        i4 = 2;
                                        bVar.e = b0Var.h(2);
                                    }
                                }
                            } else {
                                iH4 = b0Var.h(5);
                                if (iH4 >= 0) {
                                    bVar.b = iH4;
                                }
                                if (iH4 >= 11) {
                                    i4 = 2;
                                } else {
                                    i4 = 2;
                                }
                            }
                            b0Var.r(24);
                            i11 = 1;
                        } else {
                            i4 = 2;
                        }
                        if (iH2 == i11 || iH2 == i4) {
                            if (b0Var.g() && b0Var.g()) {
                                b0Var.r(i4);
                            }
                            if (b0Var.g()) {
                                b0Var.q();
                                int i12 = 8;
                                int iH10 = b0Var.h(8);
                                int i13 = 0;
                                while (i13 < iH10) {
                                    b0Var.r(i12);
                                    i13++;
                                    i12 = 8;
                                }
                            }
                        }
                    }
                    if (!zG && !z) {
                        b0Var.q();
                        if (iH == 0 || iH == 1 || iH == 2) {
                            if (iH2 == 0) {
                                for (int i14 = 0; i14 < 2; i14++) {
                                    i(b0Var, bVar);
                                }
                            } else {
                                for (int i15 = 0; i15 < 2; i15++) {
                                    j(b0Var, bVar);
                                }
                            }
                        } else if (iH == 3 || iH == 4) {
                            if (iH2 == 0) {
                                for (int i16 = 0; i16 < 3; i16++) {
                                    i(b0Var, bVar);
                                }
                            } else {
                                for (int i17 = 0; i17 < 3; i17++) {
                                    j(b0Var, bVar);
                                }
                            }
                        } else if (iH != 5) {
                            int iH11 = b0Var.h(7);
                            for (int i18 = 0; i18 < iH11; i18++) {
                                b0Var.r(8);
                            }
                        } else if (iH2 == 0) {
                            i(b0Var, bVar);
                        } else {
                            int iH12 = b0Var.h(3);
                            for (int i19 = 0; i19 < iH12 + 2; i19++) {
                                j(b0Var, bVar);
                            }
                        }
                    } else if (iH2 == 0) {
                        i(b0Var, bVar);
                    } else {
                        j(b0Var, bVar);
                    }
                    b0Var.q();
                    zG2 = b0Var.g();
                } else {
                    zG2 = true;
                }
                if (zG2) {
                    int iH13 = b0Var.h(7);
                    for (int i20 = 0; i20 < iH13; i20++) {
                        b0Var.r(15);
                    }
                }
                if (iH2 > 0) {
                    if (b0Var.g() && !l(b0Var)) {
                        throw e6.w.e("Can't parse bitrate DSI.");
                    }
                    if (b0Var.g()) {
                        b0Var.c();
                        b0Var.s(b0Var.h(16));
                        int iH14 = b0Var.h(5);
                        for (int i21 = 0; i21 < iH14; i21++) {
                            b0Var.r(3);
                            b0Var.r(8);
                        }
                    }
                }
                i = 8;
                b0Var.c();
                if (iH5 == 1) {
                    int iB3 = ((iB - b0Var.b()) / 8) - i3;
                    if (iH3 < iB3) {
                        throw e6.w.e("pres_bytes is smaller than presentation bytes read.");
                    }
                    b0Var.s(iH3 - iB3);
                }
                if (bVar.a && bVar.b == -1) {
                    throw e6.w.e("Can't determine channel mode of presentation " + i10);
                }
            } else {
                i = 8;
            }
            if (bVar.a) {
                iC = c(bVar.b, bVar.d, bVar.e);
            } else {
                int i22 = bVar.c;
                if (i22 > 0) {
                    int i23 = i22 + 1;
                    if (bVar.g == 4 && i23 == 17) {
                        i23 = 21;
                    }
                    iC = i23;
                } else {
                    int i24 = bVar.g;
                    if (i24 == 0) {
                        i2 = 2;
                    } else if (i24 != 1) {
                        i2 = 2;
                        if (i24 == 2) {
                            iC = i;
                        } else if (i24 == 3) {
                            iC = 10;
                        } else if (i24 != 4) {
                            h6.t.h("Ac4Util", "AC-4 level " + bVar.g + " has not been defined.");
                        } else {
                            iC = 12;
                        }
                    } else {
                        iC = 6;
                    }
                    iC = i2;
                }
            }
            if (iC > 0) {
                return new androidx.media3.common.a.b().j0(str).y0("audio/ac4").T(iC).z0(i5).c0(drmInitData).n0(str2).U(a(iH6, bVar.f, bVar.g)).P();
            }
            throw e6.w.e("Cannot determine channel count of presentation.");
        }
    }

    public static int f(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return g(new h6.b0(bArr)).e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    public static C0238c g(h6.b0 b0Var) {
        int i;
        int i2;
        int i3;
        int iH = b0Var.h(16);
        int iH2 = b0Var.h(16);
        if (iH2 == 65535) {
            iH2 = b0Var.h(24);
            i = 7;
        } else {
            i = 4;
        }
        int i4 = iH2 + i;
        if (iH == 44097) {
            i4 += 2;
        }
        int i5 = i4;
        int iH3 = b0Var.h(2);
        if (iH3 == 3) {
            iH3 += k(b0Var, 2);
        }
        int i10 = iH3;
        int iH4 = b0Var.h(10);
        if (b0Var.g() && b0Var.h(3) > 0) {
            b0Var.r(2);
        }
        int i11 = 48000;
        if (!b0Var.g()) {
            i11 = 44100;
        }
        int iH5 = b0Var.h(4);
        if (i11 != 44100 || iH5 != 13) {
            if (i11 == 48000) {
                int[] iArr = a;
                if (iH5 < iArr.length) {
                    int i12 = iArr[iH5];
                    int i13 = iH4 % 5;
                    if (i13 == 1) {
                        if (iH5 != 3 || iH5 == 8) {
                            i2 = i12 + 1;
                        } else {
                            i3 = i12;
                        }
                    } else if (i13 != 2) {
                        if (i13 == 3) {
                            if (iH5 != 3) {
                            }
                            i2 = i12 + 1;
                        } else if (i13 == 4 && (iH5 == 3 || iH5 == 8 || iH5 == 11)) {
                            i2 = i12 + 1;
                        } else {
                            i3 = i12;
                        }
                    } else if (iH5 == 8 || iH5 == 11) {
                        i2 = i12 + 1;
                    } else {
                        i3 = i12;
                    }
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            return new C0238c(i10, 2, i11, i5, i3);
        }
        i2 = a[iH5];
        i3 = i2;
        return new C0238c(i10, 2, i11, i5, i3);
    }

    public static int h(byte[] bArr, int i) {
        int i2 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i3 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i3 == 65535) {
            i3 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i2 = 4;
        }
        if (i == 44097) {
            i2 += 2;
        }
        return i3 + i2;
    }

    private static void i(h6.b0 b0Var, b bVar) throws e6.w {
        int iH = b0Var.h(5);
        b0Var.r(2);
        if (b0Var.g()) {
            b0Var.r(5);
        }
        if (iH >= 7 && iH <= 10) {
            b0Var.q();
        }
        if (b0Var.g()) {
            int iH2 = b0Var.h(3);
            if (bVar.b == -1 && iH >= 0 && iH <= 15 && (iH2 == 0 || iH2 == 1)) {
                bVar.b = iH;
            }
            if (b0Var.g()) {
                m(b0Var);
            }
        }
    }

    private static void j(h6.b0 b0Var, b bVar) throws e6.w {
        b0Var.r(2);
        boolean zG = b0Var.g();
        int iH = b0Var.h(8);
        for (int i = 0; i < iH; i++) {
            b0Var.r(2);
            if (b0Var.g()) {
                b0Var.r(5);
            }
            if (zG) {
                b0Var.r(24);
            } else {
                if (b0Var.g()) {
                    if (!b0Var.g()) {
                        b0Var.r(4);
                    }
                    bVar.c = b0Var.h(6) + 1;
                }
                b0Var.r(4);
            }
        }
        if (b0Var.g()) {
            b0Var.r(3);
            if (b0Var.g()) {
                m(b0Var);
            }
        }
    }

    private static int k(h6.b0 b0Var, int i) {
        int i2 = 0;
        while (true) {
            int iH = i2 + b0Var.h(i);
            if (!b0Var.g()) {
                return iH;
            }
            i2 = (iH + 1) << i;
        }
    }

    private static boolean l(h6.b0 b0Var) {
        if (b0Var.b() < 66) {
            return false;
        }
        b0Var.r(66);
        return true;
    }

    private static void m(h6.b0 b0Var) throws e6.w {
        int iH = b0Var.h(6);
        if (iH < 2 || iH > 42) {
            throw e6.w.e(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iH)));
        }
        b0Var.r(iH * 8);
    }
}
