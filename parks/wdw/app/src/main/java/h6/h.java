package h6;

import android.annotation.SuppressLint;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$NetworkRequestMetric;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"InlinedApi"})
public final class h {
    private static final byte[] a = {0, 0, 0, 1};
    private static final String[] b = {ResidentOffersDataFactory.EMPTY_STRING, "A", "B", "C"};
    private static final Pattern c = Pattern.compile("^\\D?(\\d+)$");

    private static Pair<Integer, Integer> A(String str, String[] strArr) {
        if (strArr.length < 3) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i = Integer.parseInt(strArr[1]);
            int i2 = Integer.parseInt(strArr[2]);
            int I = I(i);
            if (I == -1) {
                t.h("CodecSpecificDataUtil", "Unknown VP9 profile: " + i);
                return null;
            }
            int iH = H(i2);
            if (iH != -1) {
                return new Pair<>(Integer.valueOf(I), Integer.valueOf(iH));
            }
            t.h("CodecSpecificDataUtil", "Unknown VP9 level: " + i2);
            return null;
        } catch (NumberFormatException unused) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static Integer B(String str) {
        if (str == null) {
            return null;
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case 70821:
                if (str.equals("H30")) {
                    b2 = 0;
                }
                break;
            case 70914:
                if (str.equals("H60")) {
                    b2 = 1;
                }
                break;
            case 70917:
                if (str.equals("H63")) {
                    b2 = 2;
                }
                break;
            case 71007:
                if (str.equals("H90")) {
                    b2 = 3;
                }
                break;
            case 71010:
                if (str.equals("H93")) {
                    b2 = 4;
                }
                break;
            case 74665:
                if (str.equals("L30")) {
                    b2 = 5;
                }
                break;
            case 74758:
                if (str.equals("L60")) {
                    b2 = 6;
                }
                break;
            case 74761:
                if (str.equals("L63")) {
                    b2 = 7;
                }
                break;
            case 74851:
                if (str.equals("L90")) {
                    b2 = 8;
                }
                break;
            case 74854:
                if (str.equals("L93")) {
                    b2 = 9;
                }
                break;
            case 2193639:
                if (str.equals("H120")) {
                    b2 = 10;
                }
                break;
            case 2193642:
                if (str.equals("H123")) {
                    b2 = 11;
                }
                break;
            case 2193732:
                if (str.equals("H150")) {
                    b2 = 12;
                }
                break;
            case 2193735:
                if (str.equals("H153")) {
                    b2 = 13;
                }
                break;
            case 2193738:
                if (str.equals("H156")) {
                    b2 = 14;
                }
                break;
            case 2193825:
                if (str.equals("H180")) {
                    b2 = 15;
                }
                break;
            case 2193828:
                if (str.equals("H183")) {
                    b2 = 16;
                }
                break;
            case 2193831:
                if (str.equals("H186")) {
                    b2 = 17;
                }
                break;
            case 2312803:
                if (str.equals("L120")) {
                    b2 = 18;
                }
                break;
            case 2312806:
                if (str.equals("L123")) {
                    b2 = 19;
                }
                break;
            case 2312896:
                if (str.equals("L150")) {
                    b2 = 20;
                }
                break;
            case 2312899:
                if (str.equals("L153")) {
                    b2 = SeosApduFactory.INS_CORE_ADMINISTRATION;
                }
                break;
            case 2312902:
                if (str.equals("L156")) {
                    b2 = 22;
                }
                break;
            case 2312989:
                if (str.equals("L180")) {
                    b2 = 23;
                }
                break;
            case 2312992:
                if (str.equals("L183")) {
                    b2 = 24;
                }
                break;
            case 2312995:
                if (str.equals("L186")) {
                    b2 = 25;
                }
                break;
        }
        switch (b2) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                return 32;
            case 3:
                return 128;
            case 4:
                return 512;
            case 5:
                return 1;
            case 6:
                return 4;
            case 7:
                return 16;
            case 8:
                return 64;
            case 9:
                return Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
            case 10:
                return Integer.valueOf(RecyclerView.n.FLAG_MOVED);
            case 11:
                return 8192;
            case 12:
                return 32768;
            case 13:
                return 131072;
            case 14:
                return 524288;
            case 15:
                return 2097152;
            case 16:
                return 8388608;
            case 17:
                return 33554432;
            case 18:
                return 1024;
            case 19:
                return Integer.valueOf(RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT);
            case 20:
                return 16384;
            case 21:
                return 65536;
            case 22:
                return 262144;
            case SessionRecordingV1$NetworkRequestMetric.RESPONSE_BODY_ATTRIBUTES_FIELD_NUMBER /* 23 */:
                return 1048576;
            case 24:
                return 4194304;
            case 25:
                return 16777216;
            default:
                return null;
        }
    }

    private static boolean C(byte[] bArr, int i) {
        if (bArr.length - i <= a.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = a;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    private static int D(int i) {
        int i2 = 17;
        if (i != 17) {
            i2 = 20;
            if (i != 20) {
                i2 = 23;
                if (i != 23) {
                    i2 = 29;
                    if (i != 29) {
                        i2 = 39;
                        if (i != 39) {
                            i2 = 42;
                            if (i != 42) {
                                switch (i) {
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
        return i2;
    }

    public static int[] E(byte[] bArr) {
        c0 c0Var = new c0(bArr);
        c0Var.f0(5);
        int iQ = c0Var.Q();
        c0Var.f0(9);
        int iQ2 = c0Var.Q();
        c0Var.f0(20);
        return new int[]{c0Var.U(), iQ2, iQ};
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
            iO = o(bArr, iO + a.length);
        } while (iO != -1);
        byte[][] bArr2 = new byte[arrayList.size()][];
        int i = 0;
        while (i < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i)).intValue();
            int iIntValue2 = (i < arrayList.size() + (-1) ? ((Integer) arrayList.get(i + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr3 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr3, 0, iIntValue2);
            bArr2[i] = bArr3;
            i++;
        }
        return bArr2;
    }

    private static int H(int i) {
        if (i == 10) {
            return 1;
        }
        if (i == 11) {
            return 2;
        }
        if (i == 20) {
            return 4;
        }
        if (i == 21) {
            return 8;
        }
        if (i == 30) {
            return 16;
        }
        if (i == 31) {
            return 32;
        }
        if (i == 40) {
            return 64;
        }
        if (i == 41) {
            return 128;
        }
        if (i == 50) {
            return MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        }
        if (i == 51) {
            return 512;
        }
        switch (i) {
            case 60:
                return RecyclerView.n.FLAG_MOVED;
            case 61:
                return RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    private static int I(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? -1 : 8;
        }
        return 4;
    }

    private static int a(int i, int i2) {
        if (i == 0) {
            return i2 == 0 ? 257 : -1;
        }
        if (i == 1) {
            if (i2 == 0) {
                return 513;
            }
            return i2 == 1 ? 514 : -1;
        }
        if (i != 2) {
            return -1;
        }
        if (i2 == 1) {
            return 1026;
        }
        return i2 == 2 ? 1028 : -1;
    }

    private static int b(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 4;
        }
        if (i != 3) {
            return i != 4 ? -1 : 16;
        }
        return 8;
    }

    private static int c(int i) {
        switch (i) {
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
                return MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return RecyclerView.n.FLAG_MOVED;
            case 12:
                return RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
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
            case SessionRecordingV1$NetworkRequestMetric.RESPONSE_BODY_ATTRIBUTES_FIELD_NUMBER /* 23 */:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int d(int i) {
        switch (i) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i) {
                            case 30:
                                return MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i) {
                                    case 40:
                                        return RecyclerView.n.FLAG_MOVED;
                                    case 41:
                                        return RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i) {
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

    private static int e(int i) {
        if (i == 66) {
            return 1;
        }
        if (i == 77) {
            return 2;
        }
        if (i == 88) {
            return 4;
        }
        if (i == 100) {
            return 8;
        }
        if (i == 110) {
            return 16;
        }
        if (i != 122) {
            return i != 244 ? -1 : 64;
        }
        return 32;
    }

    public static String f(byte[] bArr) {
        com.google.common.base.s.g(bArr.length >= 17, "Invalid APV CSD length: %s", bArr.length);
        byte b2 = bArr[0];
        com.google.common.base.s.g(b2 == 1, "Invalid APV CSD version: %s", b2);
        return q0.G("apv1.apvf%d.apvl%d.apvb%d", Integer.valueOf(bArr[5]), Integer.valueOf(bArr[6]), Integer.valueOf(bArr[7]));
    }

    public static String g(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static List<byte[]> h(boolean z) {
        return Collections.singletonList(z ? new byte[]{1} : new byte[]{0});
    }

    public static String i(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        StringBuilder sb = new StringBuilder(q0.G("hvc1.%s%d.%X.%c%d", b[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i4)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i5 = 0; i5 < length; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    public static String j(byte[] bArr) {
        c0 c0Var = new c0(bArr);
        String strG = null;
        String strN = null;
        while (c0Var.a() > 0 && (strG == null || strN == null)) {
            int iQ = c0Var.Q();
            int i = iQ >> 3;
            boolean z = (iQ & 2) != 0;
            boolean z2 = (iQ & 1) != 0;
            int iV = c0Var.V();
            if (i > 4 && i < 24 && z) {
                c0Var.h0();
                c0Var.h0();
            }
            if (z2) {
                c0Var.g0(c0Var.V());
            }
            int iG = c0Var.g() + iV;
            if (i == 31) {
                c0Var.g0(4);
                strG = q0.G("iamf.%03X.%03X", Integer.valueOf(c0Var.Q()), Integer.valueOf(c0Var.Q()));
            } else if (i == 0) {
                c0Var.h0();
                strN = c0Var.N(4);
                if (strN.equals("mp4a")) {
                    c0Var.h0();
                    c0Var.g0(2);
                    b0 b0Var = new b0();
                    b0Var.m(c0Var);
                    int iH = b0Var.h(5);
                    if (iH == 31) {
                        iH = b0Var.h(6) + 32;
                    }
                    strN = strN + ".40." + iH;
                }
            }
            c0Var.f0(iG);
        }
        if (strG == null || strN == null) {
            return null;
        }
        return strG + "." + strN;
    }

    public static byte[] k(byte[] bArr, int i, int i2) {
        byte[] bArr2 = a;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, bArr2.length, i2);
        return bArr3;
    }

    public static com.google.common.collect.y0<byte[]> l(byte b2, byte b3, byte b4, byte b5) {
        return com.google.common.collect.y0.y(new byte[]{1, 1, b2, 2, 1, b3, 3, 1, b4, 4, 1, b5});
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
                return Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
            case "10":
                return 512;
            case "11":
                return 1024;
            case "12":
                return Integer.valueOf(RecyclerView.n.FLAG_MOVED);
            case "13":
                return Integer.valueOf(RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT);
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
                return Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
            case "09":
                return 512;
            case "10":
                return 1024;
            default:
                return null;
        }
    }

    private static int o(byte[] bArr, int i) {
        int length = bArr.length - a.length;
        while (i <= length) {
            if (C(bArr, i)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private static Pair<Integer, Integer> p(String str, String[] strArr) {
        int iD;
        if (strArr.length != 3) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(e6.v.h(Integer.parseInt(strArr[1], 16))) && (iD = D(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iD), 0);
            }
        } catch (NumberFormatException unused) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    private static Pair<Integer, Integer> q(String str, String[] strArr) {
        if (strArr.length != 4) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
        try {
            int i = Integer.parseInt(strArr[1]);
            int i2 = Integer.parseInt(strArr[2]);
            int i3 = Integer.parseInt(strArr[3]);
            int iA = a(i, i2);
            if (iA == -1) {
                t.h("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i + "." + i2);
                return null;
            }
            int iB = b(i3);
            if (iB != -1) {
                return new Pair<>(Integer.valueOf(iA), Integer.valueOf(iB));
            }
            t.h("CodecSpecificDataUtil", "Unknown AC-4 level: " + i3);
            return null;
        } catch (NumberFormatException unused) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
    }

    private static Pair<Integer, Integer> r(String str, String[] strArr) {
        int i;
        if (strArr.length < 4) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str);
            return null;
        }
        try {
            int i2 = Integer.parseInt(strArr[1].substring(4));
            int i3 = Integer.parseInt(strArr[2].substring(4));
            int i4 = Integer.parseInt(strArr[3].substring(4));
            if (i2 == 33) {
                i = 1;
            } else {
                if (i2 != 44) {
                    t.h("CodecSpecificDataUtil", "Ignoring invalid APV profile: " + i2);
                    return null;
                }
                i = 8192;
            }
            int i5 = (i3 / 30) * 2;
            if (i3 % 30 == 0) {
                i5--;
            }
            return new Pair<>(Integer.valueOf(i), Integer.valueOf((1 << i4) | (MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE << (i5 - 1))));
        } catch (NumberFormatException e) {
            t.i("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str, e);
            return null;
        }
    }

    private static Pair<Integer, Integer> s(String str, String[] strArr, e6.g gVar) {
        int i;
        if (strArr.length < 4) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i2 = 1;
        try {
            int i3 = Integer.parseInt(strArr[1]);
            int i4 = Integer.parseInt(strArr[2].substring(0, 2));
            int i5 = Integer.parseInt(strArr[3]);
            if (i3 != 0) {
                t.h("CodecSpecificDataUtil", "Unknown AV1 profile: " + i3);
                return null;
            }
            if (i5 != 8 && i5 != 10) {
                t.h("CodecSpecificDataUtil", "Unknown AV1 bit depth: " + i5);
                return null;
            }
            if (i5 != 8) {
                i2 = (gVar == null || !(gVar.d != null || (i = gVar.c) == 7 || i == 6)) ? 2 : RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
            }
            int iC = c(i4);
            if (iC != -1) {
                return new Pair<>(Integer.valueOf(i2), Integer.valueOf(iC));
            }
            t.h("CodecSpecificDataUtil", "Unknown AV1 level: " + i4);
            return null;
        } catch (NumberFormatException unused) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    private static Pair<Integer, Integer> t(String str, String[] strArr) {
        int i;
        int i2;
        if (strArr.length < 2) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i2 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    t.h("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i3 = Integer.parseInt(strArr[1]);
                i = Integer.parseInt(strArr[2]);
                i2 = i3;
            }
            int iE = e(i2);
            if (iE == -1) {
                t.h("CodecSpecificDataUtil", "Unknown AVC profile: " + i2);
                return null;
            }
            int iD = d(i);
            if (iD != -1) {
                return new Pair<>(Integer.valueOf(iE), Integer.valueOf(iD));
            }
            t.h("CodecSpecificDataUtil", "Unknown AVC level: " + i);
            return null;
        } catch (NumberFormatException unused) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    public static Pair<Integer, Integer> u(androidx.media3.common.a aVar) {
        String str = aVar.k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(aVar.o)) {
            return v(aVar.k, strArrSplit);
        }
        byte b2 = 0;
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 2986313:
                if (!str2.equals("ac-4")) {
                    b2 = -1;
                }
                break;
            case 3001066:
                b2 = !str2.equals("apv1") ? (byte) -1 : (byte) 1;
                break;
            case 3004662:
                b2 = !str2.equals("av01") ? (byte) -1 : (byte) 2;
                break;
            case 3006243:
                b2 = !str2.equals("avc1") ? (byte) -1 : (byte) 3;
                break;
            case 3006244:
                b2 = !str2.equals("avc2") ? (byte) -1 : (byte) 4;
                break;
            case 3199032:
                b2 = !str2.equals("hev1") ? (byte) -1 : (byte) 5;
                break;
            case 3214780:
                b2 = !str2.equals("hvc1") ? (byte) -1 : (byte) 6;
                break;
            case 3224753:
                b2 = !str2.equals("iamf") ? (byte) -1 : (byte) 7;
                break;
            case 3356560:
                b2 = !str2.equals("mp4a") ? (byte) -1 : (byte) 8;
                break;
            case 3475740:
                b2 = !str2.equals("s263") ? (byte) -1 : (byte) 9;
                break;
            case 3624515:
                b2 = !str2.equals("vp09") ? (byte) -1 : (byte) 10;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                return q(aVar.k, strArrSplit);
            case 1:
                return r(aVar.k, strArrSplit);
            case 2:
                return s(aVar.k, strArrSplit, aVar.E);
            case 3:
            case 4:
                return t(aVar.k, strArrSplit);
            case 5:
            case 6:
                return x(aVar.k, strArrSplit, aVar.E);
            case 7:
                return y(aVar.k, strArrSplit);
            case 8:
                return p(aVar.k, strArrSplit);
            case 9:
                return w(aVar.k, strArrSplit);
            case 10:
                return A(aVar.k, strArrSplit);
            default:
                return null;
        }
    }

    private static Pair<Integer, Integer> v(String str, String[] strArr) {
        if (strArr.length < 3) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = c.matcher(strArr[1]);
        if (!matcher.matches()) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numN = n(strGroup);
        if (numN == null) {
            t.h("CodecSpecificDataUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numM = m(str2);
        if (numM != null) {
            return new Pair<>(numN, numM);
        }
        t.h("CodecSpecificDataUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    private static Pair<Integer, Integer> w(String str, String[] strArr) {
        Pair<Integer, Integer> pair = new Pair<>(1, 1);
        if (strArr.length < 3) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: " + str);
            return pair;
        }
        try {
            return new Pair<>(Integer.valueOf(Integer.parseInt(strArr[1])), Integer.valueOf(Integer.parseInt(strArr[2])));
        } catch (NumberFormatException unused) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: " + str);
            return pair;
        }
    }

    public static Pair<Integer, Integer> x(String str, String[] strArr, e6.g gVar) {
        if (strArr.length < 4) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i = 1;
        Matcher matcher = c.matcher(strArr[1]);
        if (!matcher.matches()) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            i = 6;
            if ("2".equals(strGroup)) {
                i = (gVar == null || gVar.c != 6) ? 2 : RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
            } else if (!"6".equals(strGroup)) {
                t.h("CodecSpecificDataUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
        }
        String str2 = strArr[3];
        Integer numB = B(str2);
        if (numB != null) {
            return new Pair<>(Integer.valueOf(i), numB);
        }
        t.h("CodecSpecificDataUtil", "Unknown HEVC level string: " + str2);
        return null;
    }

    private static Pair<Integer, Integer> y(String str, String[] strArr) {
        int i = 4;
        if (strArr.length < 4) {
            t.h("CodecSpecificDataUtil", "Ignoring malformed IAMF codec string: " + str);
            return null;
        }
        try {
            int i2 = 1 << (Integer.parseInt(strArr[1]) + 16);
            String str2 = strArr[3];
            str2.getClass();
            switch (str2) {
                case "Opus":
                    i = 1;
                    break;
                case "fLaC":
                    break;
                case "ipcm":
                    i = 8;
                    break;
                case "mp4a":
                    i = 2;
                    break;
                default:
                    t.h("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArr[3]);
                    return null;
            }
            return new Pair<>(Integer.valueOf(16777216 | i2 | i), 0);
        } catch (NumberFormatException e) {
            t.i("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + strArr[1], e);
            return null;
        }
    }

    public static Pair<Integer, Integer> z(byte[] bArr) {
        boolean z;
        c0 c0Var = new c0(bArr);
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i2 + 3;
            if (i3 >= bArr.length) {
                z = false;
                break;
            }
            if (c0Var.T() == 1 && (bArr[i3] & 240) == 32) {
                z = true;
                break;
            }
            c0Var.f0(c0Var.g() - 2);
            i2++;
        }
        com.google.common.base.s.e(z, "Invalid input: VOL not found.");
        b0 b0Var = new b0(bArr);
        b0Var.r((i2 + 4) * 8);
        b0Var.r(1);
        b0Var.r(8);
        if (b0Var.g()) {
            b0Var.r(4);
            b0Var.r(3);
        }
        if (b0Var.h(4) == 15) {
            b0Var.r(8);
            b0Var.r(8);
        }
        if (b0Var.g()) {
            b0Var.r(2);
            b0Var.r(1);
            if (b0Var.g()) {
                b0Var.r(79);
            }
        }
        com.google.common.base.s.e(b0Var.h(2) == 0, "Only supports rectangular video object layer shape.");
        com.google.common.base.s.d(b0Var.g());
        int iH = b0Var.h(16);
        com.google.common.base.s.d(b0Var.g());
        if (b0Var.g()) {
            com.google.common.base.s.d(iH > 0);
            for (int i4 = iH - 1; i4 > 0; i4 >>= 1) {
                i++;
            }
            b0Var.r(i);
        }
        com.google.common.base.s.d(b0Var.g());
        int iH2 = b0Var.h(13);
        com.google.common.base.s.d(b0Var.g());
        int iH3 = b0Var.h(13);
        com.google.common.base.s.d(b0Var.g());
        b0Var.r(1);
        return Pair.create(Integer.valueOf(iH2), Integer.valueOf(iH3));
    }
}
