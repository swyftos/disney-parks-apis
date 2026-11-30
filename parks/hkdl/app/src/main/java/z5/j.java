package z5;

import android.annotation.SuppressLint;
import android.util.Pair;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@SuppressLint({"InlinedApi"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f24792a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f24793b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f24794c = Pattern.compile("^\\D?(\\d+)$");

    private static Pair<Integer, Integer> A(String str, String[] strArr) {
        if (strArr.length < 3) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i6 = Integer.parseInt(strArr[1]);
            int i7 = Integer.parseInt(strArr[2]);
            int I = I(i6);
            if (I == -1) {
                v.h("CodecSpecificDataUtil", "Unknown VP9 profile: " + i6);
                return null;
            }
            int iH = H(i7);
            if (iH != -1) {
                return new Pair<>(Integer.valueOf(I), Integer.valueOf(iH));
            }
            v.h("CodecSpecificDataUtil", "Unknown VP9 level: " + i7);
            return null;
        } catch (NumberFormatException unused) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    private static Integer B(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                return 32;
            case "H90":
                return 128;
            case "H93":
                return 512;
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                return 64;
            case "L93":
                return 256;
            case "H120":
                return 2048;
            case "H123":
                return 8192;
            case "H150":
                return 32768;
            case "H153":
                return 131072;
            case "H156":
                return 524288;
            case "H180":
                return 2097152;
            case "H183":
                return 8388608;
            case "H186":
                return 33554432;
            case "L120":
                return 1024;
            case "L123":
                return 4096;
            case "L150":
                return 16384;
            case "L153":
                return 65536;
            case "L156":
                return 262144;
            case "L180":
                return 1048576;
            case "L183":
                return 4194304;
            case "L186":
                return 16777216;
            default:
                return null;
        }
    }

    private static boolean C(byte[] bArr, int i6) {
        if (bArr.length - i6 <= f24792a.length) {
            return false;
        }
        int i7 = 0;
        while (true) {
            byte[] bArr2 = f24792a;
            if (i7 >= bArr2.length) {
                return true;
            }
            if (bArr[i6 + i7] != bArr2[i7]) {
                return false;
            }
            i7++;
        }
    }

    private static int D(int i6) {
        int i7 = 17;
        if (i6 != 17) {
            i7 = 20;
            if (i6 != 20) {
                i7 = 23;
                if (i6 != 23) {
                    i7 = 29;
                    if (i6 != 29) {
                        i7 = 39;
                        if (i6 != 39) {
                            i7 = 42;
                            if (i6 != 42) {
                                switch (i6) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i7;
    }

    public static int[] E(byte[] bArr) {
        e0 e0Var = new e0(bArr);
        e0Var.f0(5);
        int iQ = e0Var.Q();
        e0Var.f0(9);
        int iQ2 = e0Var.Q();
        e0Var.f0(20);
        return new int[]{e0Var.U(), iQ2, iQ};
    }

    public static boolean F(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }

    public static byte[][] G(byte[] bArr) {
        if (!C(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iO = 0;
        do {
            arrayList.add(Integer.valueOf(iO));
            iO = o(bArr, iO + f24792a.length);
        } while (iO != -1);
        byte[][] bArr2 = new byte[arrayList.size()][];
        int i6 = 0;
        while (i6 < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i6)).intValue();
            int iIntValue2 = (i6 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i6 + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr3 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr3, 0, iIntValue2);
            bArr2[i6] = bArr3;
            i6++;
        }
        return bArr2;
    }

    private static int H(int i6) {
        if (i6 == 10) {
            return 1;
        }
        if (i6 == 11) {
            return 2;
        }
        if (i6 == 20) {
            return 4;
        }
        if (i6 == 21) {
            return 8;
        }
        if (i6 == 30) {
            return 16;
        }
        if (i6 == 31) {
            return 32;
        }
        if (i6 == 40) {
            return 64;
        }
        if (i6 == 41) {
            return 128;
        }
        if (i6 == 50) {
            return 256;
        }
        if (i6 == 51) {
            return 512;
        }
        switch (i6) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case BDLocation.TypeCriteriaException /* 62 */:
                return 8192;
            default:
                return -1;
        }
    }

    private static int I(int i6) {
        if (i6 == 0) {
            return 1;
        }
        if (i6 == 1) {
            return 2;
        }
        if (i6 != 2) {
            return i6 != 3 ? -1 : 8;
        }
        return 4;
    }

    private static int a(int i6, int i7) {
        if (i6 == 0) {
            return i7 == 0 ? 257 : -1;
        }
        if (i6 == 1) {
            if (i7 == 0) {
                return 513;
            }
            return i7 == 1 ? 514 : -1;
        }
        if (i6 != 2) {
            return -1;
        }
        if (i7 == 1) {
            return 1026;
        }
        return i7 == 2 ? 1028 : -1;
    }

    private static int b(int i6) {
        if (i6 == 0) {
            return 1;
        }
        if (i6 == 1) {
            return 2;
        }
        if (i6 == 2) {
            return 4;
        }
        if (i6 != 3) {
            return i6 != 4 ? -1 : 16;
        }
        return 8;
    }

    private static int c(int i6) {
        switch (i6) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                return 512;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                return 1024;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int d(int i6) {
        switch (i6) {
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                return 1;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i6) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i6) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i6) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i6) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    private static int e(int i6) {
        if (i6 == 66) {
            return 1;
        }
        if (i6 == 77) {
            return 2;
        }
        if (i6 == 88) {
            return 4;
        }
        if (i6 == 100) {
            return 8;
        }
        if (i6 == 110) {
            return 16;
        }
        if (i6 != 122) {
            return i6 != 244 ? -1 : 64;
        }
        return 32;
    }

    public static String f(byte[] bArr) {
        com.google.common.base.p.g(bArr.length >= 17, "Invalid APV CSD length: %s", bArr.length);
        byte b7 = bArr[0];
        com.google.common.base.p.g(b7 == 1, "Invalid APV CSD version: %s", b7);
        return t0.G("apv1.apvf%d.apvl%d.apvb%d", Integer.valueOf(bArr[5]), Integer.valueOf(bArr[6]), Integer.valueOf(bArr[7]));
    }

    public static String g(int i6, int i7, int i8) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8));
    }

    public static List<byte[]> h(boolean z6) {
        return Collections.singletonList(z6 ? new byte[]{1} : new byte[]{0});
    }

    public static String i(int i6, boolean z6, int i7, int i8, int[] iArr, int i9) {
        StringBuilder sb = new StringBuilder(t0.G("hvc1.%s%d.%X.%c%d", f24793b[i6], Integer.valueOf(i7), Integer.valueOf(i8), Character.valueOf(z6 ? 'H' : 'L'), Integer.valueOf(i9)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i10 = 0; i10 < length; i10++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i10])));
        }
        return sb.toString();
    }

    public static String j(byte[] bArr) {
        e0 e0Var = new e0(bArr);
        String strG = null;
        String strN = null;
        while (e0Var.a() > 0 && (strG == null || strN == null)) {
            int iQ = e0Var.Q();
            int i6 = iQ >> 3;
            boolean z6 = (iQ & 2) != 0;
            boolean z7 = (iQ & 1) != 0;
            int iV = e0Var.V();
            if (i6 > 4 && i6 < 24 && z6) {
                e0Var.h0();
                e0Var.h0();
            }
            if (z7) {
                e0Var.g0(e0Var.V());
            }
            int iG = e0Var.g() + iV;
            if (i6 == 31) {
                e0Var.g0(4);
                strG = t0.G("iamf.%03X.%03X", Integer.valueOf(e0Var.Q()), Integer.valueOf(e0Var.Q()));
            } else if (i6 == 0) {
                e0Var.h0();
                strN = e0Var.N(4);
                if (strN.equals("mp4a")) {
                    e0Var.h0();
                    e0Var.g0(2);
                    d0 d0Var = new d0();
                    d0Var.m(e0Var);
                    int iH = d0Var.h(5);
                    if (iH == 31) {
                        iH = d0Var.h(6) + 32;
                    }
                    strN = strN + ".40." + iH;
                }
            }
            e0Var.f0(iG);
        }
        if (strG == null || strN == null) {
            return null;
        }
        return strG + "." + strN;
    }

    public static byte[] k(byte[] bArr, int i6, int i7) {
        byte[] bArr2 = f24792a;
        byte[] bArr3 = new byte[bArr2.length + i7];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i6, bArr3, bArr2.length, i7);
        return bArr3;
    }

    public static com.google.common.collect.j0<byte[]> l(byte b7, byte b8, byte b9, byte b10) {
        return com.google.common.collect.j0.x(new byte[]{1, 1, b7, 2, 1, b8, 3, 1, b9, 4, 1, b10});
    }

    private static Integer m(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                return 16;
            case "06":
                return 32;
            case "07":
                return 64;
            case "08":
                return 128;
            case "09":
                return 256;
            case "10":
                return 512;
            case "11":
                return 1024;
            case "12":
                return 2048;
            case "13":
                return 4096;
            default:
                return null;
        }
    }

    private static Integer n(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                return 16;
            case "05":
                return 32;
            case "06":
                return 64;
            case "07":
                return 128;
            case "08":
                return 256;
            case "09":
                return 512;
            case "10":
                return 1024;
            default:
                return null;
        }
    }

    private static int o(byte[] bArr, int i6) {
        int length = bArr.length - f24792a.length;
        while (i6 <= length) {
            if (C(bArr, i6)) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    private static Pair<Integer, Integer> p(String str, String[] strArr) {
        int iD;
        if (strArr.length != 3) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(x5.v.h(Integer.parseInt(strArr[1], 16))) && (iD = D(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iD), 0);
            }
        } catch (NumberFormatException unused) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    private static Pair<Integer, Integer> q(String str, String[] strArr) {
        if (strArr.length != 4) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
        try {
            int i6 = Integer.parseInt(strArr[1]);
            int i7 = Integer.parseInt(strArr[2]);
            int i8 = Integer.parseInt(strArr[3]);
            int iA = a(i6, i7);
            if (iA == -1) {
                v.h("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i6 + "." + i7);
                return null;
            }
            int iB = b(i8);
            if (iB != -1) {
                return new Pair<>(Integer.valueOf(iA), Integer.valueOf(iB));
            }
            v.h("CodecSpecificDataUtil", "Unknown AC-4 level: " + i8);
            return null;
        } catch (NumberFormatException unused) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
    }

    private static Pair<Integer, Integer> r(String str, String[] strArr) {
        int i6;
        if (strArr.length < 4) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str);
            return null;
        }
        try {
            int i7 = Integer.parseInt(strArr[1].substring(4));
            int i8 = Integer.parseInt(strArr[2].substring(4));
            int i9 = Integer.parseInt(strArr[3].substring(4));
            if (i7 == 33) {
                i6 = 1;
            } else {
                if (i7 != 44) {
                    v.h("CodecSpecificDataUtil", "Ignoring invalid APV profile: " + i7);
                    return null;
                }
                i6 = 8192;
            }
            int i10 = (i8 / 30) * 2;
            if (i8 % 30 == 0) {
                i10--;
            }
            return new Pair<>(Integer.valueOf(i6), Integer.valueOf((1 << i9) | (256 << (i10 - 1))));
        } catch (NumberFormatException e7) {
            v.i("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str, e7);
            return null;
        }
    }

    private static Pair<Integer, Integer> s(String str, String[] strArr, x5.g gVar) {
        int i6;
        if (strArr.length < 4) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i7 = 1;
        try {
            int i8 = Integer.parseInt(strArr[1]);
            int i9 = Integer.parseInt(strArr[2].substring(0, 2));
            int i10 = Integer.parseInt(strArr[3]);
            if (i8 != 0) {
                v.h("CodecSpecificDataUtil", "Unknown AV1 profile: " + i8);
                return null;
            }
            if (i10 != 8 && i10 != 10) {
                v.h("CodecSpecificDataUtil", "Unknown AV1 bit depth: " + i10);
                return null;
            }
            if (i10 != 8) {
                i7 = (gVar == null || !(gVar.f23040d != null || (i6 = gVar.f23039c) == 7 || i6 == 6)) ? 2 : 4096;
            }
            int iC = c(i9);
            if (iC != -1) {
                return new Pair<>(Integer.valueOf(i7), Integer.valueOf(iC));
            }
            v.h("CodecSpecificDataUtil", "Unknown AV1 level: " + i9);
            return null;
        } catch (NumberFormatException unused) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    private static Pair<Integer, Integer> t(String str, String[] strArr) {
        int i6;
        int i7;
        if (strArr.length < 2) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i7 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i6 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    v.h("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i8 = Integer.parseInt(strArr[1]);
                i6 = Integer.parseInt(strArr[2]);
                i7 = i8;
            }
            int iE = e(i7);
            if (iE == -1) {
                v.h("CodecSpecificDataUtil", "Unknown AVC profile: " + i7);
                return null;
            }
            int iD = d(i6);
            if (iD != -1) {
                return new Pair<>(Integer.valueOf(iE), Integer.valueOf(iD));
            }
            v.h("CodecSpecificDataUtil", "Unknown AVC level: " + i6);
            return null;
        } catch (NumberFormatException unused) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    public static Pair<Integer, Integer> u(androidx.media3.common.a aVar) {
        String str = aVar.f8723k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(aVar.f8727o)) {
            return v(aVar.f8723k, strArrSplit);
        }
        byte b7 = 0;
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 2986313:
                if (!str2.equals("ac-4")) {
                    b7 = -1;
                }
                break;
            case 3001066:
                b7 = !str2.equals("apv1") ? (byte) -1 : (byte) 1;
                break;
            case 3004662:
                b7 = !str2.equals("av01") ? (byte) -1 : (byte) 2;
                break;
            case 3006243:
                b7 = !str2.equals("avc1") ? (byte) -1 : (byte) 3;
                break;
            case 3006244:
                b7 = !str2.equals("avc2") ? (byte) -1 : (byte) 4;
                break;
            case 3199032:
                b7 = !str2.equals("hev1") ? (byte) -1 : (byte) 5;
                break;
            case 3214780:
                b7 = !str2.equals("hvc1") ? (byte) -1 : (byte) 6;
                break;
            case 3224753:
                b7 = !str2.equals("iamf") ? (byte) -1 : (byte) 7;
                break;
            case 3356560:
                b7 = !str2.equals("mp4a") ? (byte) -1 : (byte) 8;
                break;
            case 3475740:
                b7 = !str2.equals("s263") ? (byte) -1 : (byte) 9;
                break;
            case 3624515:
                b7 = !str2.equals("vp09") ? (byte) -1 : (byte) 10;
                break;
            default:
                b7 = -1;
                break;
        }
        switch (b7) {
            case 0:
                return q(aVar.f8723k, strArrSplit);
            case 1:
                return r(aVar.f8723k, strArrSplit);
            case 2:
                return s(aVar.f8723k, strArrSplit, aVar.E);
            case 3:
            case 4:
                return t(aVar.f8723k, strArrSplit);
            case 5:
            case 6:
                return x(aVar.f8723k, strArrSplit, aVar.E);
            case 7:
                return y(aVar.f8723k, strArrSplit);
            case 8:
                return p(aVar.f8723k, strArrSplit);
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                return w(aVar.f8723k, strArrSplit);
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
                return A(aVar.f8723k, strArrSplit);
            default:
                return null;
        }
    }

    private static Pair<Integer, Integer> v(String str, String[] strArr) {
        if (strArr.length < 3) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f24794c.matcher(strArr[1]);
        if (!matcher.matches()) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numN = n(strGroup);
        if (numN == null) {
            v.h("CodecSpecificDataUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numM = m(str2);
        if (numM != null) {
            return new Pair<>(numN, numM);
        }
        v.h("CodecSpecificDataUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    private static Pair<Integer, Integer> w(String str, String[] strArr) {
        Pair<Integer, Integer> pair = new Pair<>(1, 1);
        if (strArr.length < 3) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: " + str);
            return pair;
        }
        try {
            return new Pair<>(Integer.valueOf(Integer.parseInt(strArr[1])), Integer.valueOf(Integer.parseInt(strArr[2])));
        } catch (NumberFormatException unused) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: " + str);
            return pair;
        }
    }

    public static Pair<Integer, Integer> x(String str, String[] strArr, x5.g gVar) {
        if (strArr.length < 4) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i6 = 1;
        Matcher matcher = f24794c.matcher(strArr[1]);
        if (!matcher.matches()) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            i6 = 6;
            if ("2".equals(strGroup)) {
                i6 = (gVar == null || gVar.f23039c != 6) ? 2 : 4096;
            } else if (!"6".equals(strGroup)) {
                v.h("CodecSpecificDataUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
        }
        String str2 = strArr[3];
        Integer numB = B(str2);
        if (numB != null) {
            return new Pair<>(Integer.valueOf(i6), numB);
        }
        v.h("CodecSpecificDataUtil", "Unknown HEVC level string: " + str2);
        return null;
    }

    private static Pair<Integer, Integer> y(String str, String[] strArr) {
        int i6 = 4;
        if (strArr.length < 4) {
            v.h("CodecSpecificDataUtil", "Ignoring malformed IAMF codec string: " + str);
            return null;
        }
        try {
            int i7 = 1 << (Integer.parseInt(strArr[1]) + 16);
            String str2 = strArr[3];
            str2.getClass();
            switch (str2) {
                case "Opus":
                    i6 = 1;
                    break;
                case "fLaC":
                    break;
                case "ipcm":
                    i6 = 8;
                    break;
                case "mp4a":
                    i6 = 2;
                    break;
                default:
                    v.h("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArr[3]);
                    return null;
            }
            return new Pair<>(Integer.valueOf(16777216 | i7 | i6), 0);
        } catch (NumberFormatException e7) {
            v.i("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + strArr[1], e7);
            return null;
        }
    }

    public static Pair<Integer, Integer> z(byte[] bArr) {
        boolean z6;
        e0 e0Var = new e0(bArr);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = i7 + 3;
            if (i8 >= bArr.length) {
                z6 = false;
                break;
            }
            if (e0Var.T() == 1 && (bArr[i8] & 240) == 32) {
                z6 = true;
                break;
            }
            e0Var.f0(e0Var.g() - 2);
            i7++;
        }
        com.google.common.base.p.e(z6, "Invalid input: VOL not found.");
        d0 d0Var = new d0(bArr);
        d0Var.r((i7 + 4) * 8);
        d0Var.r(1);
        d0Var.r(8);
        if (d0Var.g()) {
            d0Var.r(4);
            d0Var.r(3);
        }
        if (d0Var.h(4) == 15) {
            d0Var.r(8);
            d0Var.r(8);
        }
        if (d0Var.g()) {
            d0Var.r(2);
            d0Var.r(1);
            if (d0Var.g()) {
                d0Var.r(79);
            }
        }
        com.google.common.base.p.e(d0Var.h(2) == 0, "Only supports rectangular video object layer shape.");
        com.google.common.base.p.d(d0Var.g());
        int iH = d0Var.h(16);
        com.google.common.base.p.d(d0Var.g());
        if (d0Var.g()) {
            com.google.common.base.p.d(iH > 0);
            for (int i9 = iH - 1; i9 > 0; i9 >>= 1) {
                i6++;
            }
            d0Var.r(i6);
        }
        com.google.common.base.p.d(d0Var.g());
        int iH2 = d0Var.h(13);
        com.google.common.base.p.d(d0Var.g());
        int iH3 = d0Var.h(13);
        com.google.common.base.p.d(d0Var.g());
        d0Var.r(1);
        return Pair.create(Integer.valueOf(iH2), Integer.valueOf(iH3));
    }
}
