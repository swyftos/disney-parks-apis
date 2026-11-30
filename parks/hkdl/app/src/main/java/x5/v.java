package x5;

import android.text.TextUtils;
import com.baidu.location.LocationConst;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ArrayList<a> f23399a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f23400b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f23402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23403c;
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23405b;

        public b(int i6, int i7) {
            this.f23404a = i6;
            this.f23405b = i7;
        }

        public int a() {
            int i6 = this.f23405b;
            if (i6 == 2) {
                return 10;
            }
            if (i6 == 5) {
                return 11;
            }
            if (i6 == 29) {
                return 12;
            }
            if (i6 == 42) {
                return 16;
            }
            if (i6 != 22) {
                return i6 != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }

    public static boolean a(String str, String str2) {
        b bVarI;
        int iA;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/ac3":
            case "audio/raw":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            case "audio/mp4a-latm":
                return (str2 == null || (bVarI = i(str2)) == null || (iA = bVarI.a()) == 0 || iA == 16) ? false : true;
            default:
                return false;
        }
    }

    public static boolean b(String str, String str2) {
        return d(str, str2) != null;
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : t0.x1(str)) {
            String strG = g(str2);
            if (strG != null && o(strG)) {
                return strG;
            }
        }
        return null;
    }

    public static String d(String str, String str2) {
        if (str != null && str2 != null) {
            String[] strArrX1 = t0.x1(str);
            StringBuilder sb = new StringBuilder();
            for (String str3 : strArrX1) {
                if (str2.equals(g(str3))) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    private static String e(String str) {
        int size = f23399a.size();
        for (int i6 = 0; i6 < size; i6++) {
            a aVar = f23399a.get(i6);
            if (str.startsWith(aVar.f23402b)) {
                return aVar.f23401a;
            }
        }
        return null;
    }

    public static int f(String str, String str2) {
        b bVarI;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (bVarI = i(str2)) == null) {
                    return 0;
                }
                return bVarI.a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static String g(String str) {
        b bVarI;
        String strH = null;
        if (str == null) {
            return null;
        }
        String strF = com.google.common.base.c.f(str.trim());
        if (strF.startsWith("avc1") || strF.startsWith("avc3")) {
            return "video/avc";
        }
        if (strF.startsWith("hev1") || strF.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strF.startsWith("dvav") || strF.startsWith("dva1") || strF.startsWith("dvhe") || strF.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strF.startsWith("av01")) {
            return "video/av01";
        }
        if (strF.startsWith("vp9") || strF.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strF.startsWith("vp8") || strF.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (strF.startsWith("mp4a")) {
            if (strF.startsWith("mp4a.") && (bVarI = i(strF)) != null) {
                strH = h(bVarI.f23404a);
            }
            return strH == null ? "audio/mp4a-latm" : strH;
        }
        if (strF.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (strF.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (strF.startsWith("ac-3") || strF.startsWith("dac3")) {
            return "audio/ac3";
        }
        if (strF.startsWith("ec-3") || strF.startsWith("dec3")) {
            return "audio/eac3";
        }
        if (strF.startsWith("ec+3")) {
            return "audio/eac3-joc";
        }
        if (strF.startsWith("ac-4") || strF.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (strF.startsWith("dtsc")) {
            return "audio/vnd.dts";
        }
        if (strF.startsWith("dtse")) {
            return "audio/vnd.dts.hd;profile=lbr";
        }
        if (strF.startsWith("dtsh") || strF.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
        }
        if (strF.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (strF.startsWith("opus")) {
            return "audio/opus";
        }
        if (strF.startsWith("vorbis")) {
            return "audio/vorbis";
        }
        if (strF.startsWith("flac")) {
            return "audio/flac";
        }
        if (strF.startsWith("stpp")) {
            return "application/ttml+xml";
        }
        if (strF.startsWith("wvtt")) {
            return "text/vtt";
        }
        if (strF.contains("cea708")) {
            return "application/cea-708";
        }
        return (strF.contains("eia608") || strF.contains("cea608")) ? "application/cea-608" : e(strF);
    }

    public static String h(int i6) {
        if (i6 == 32) {
            return "video/mp4v-es";
        }
        if (i6 == 33) {
            return "video/avc";
        }
        if (i6 == 35) {
            return "video/hevc";
        }
        if (i6 == 64) {
            return "audio/mp4a-latm";
        }
        if (i6 == 163) {
            return "video/wvc1";
        }
        if (i6 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i6 == 221) {
            return "audio/vorbis";
        }
        if (i6 == 165) {
            return "audio/ac3";
        }
        if (i6 == 166) {
            return "audio/eac3";
        }
        switch (i6) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH /* 101 */:
                return "video/mpeg2";
            case LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_NO_DATA /* 102 */:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i6) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    static b i(String str) {
        Matcher matcher = f23400b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) com.google.common.base.p.s(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new b(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static String j(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    public static int k(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (o(str)) {
            return 1;
        }
        if (t(str)) {
            return 2;
        }
        if (s(str)) {
            return 3;
        }
        if (q(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        return l(str);
    }

    private static int l(String str) {
        int size = f23399a.size();
        for (int i6 = 0; i6 < size; i6++) {
            a aVar = f23399a.get(i6);
            if (str.equals(aVar.f23401a)) {
                return aVar.f23403c;
            }
        }
        return -1;
    }

    public static int m(String str) {
        return k(g(str));
    }

    public static String n(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : t0.x1(str)) {
            String strG = g(str2);
            if (strG != null && t(strG)) {
                return strG;
            }
        }
        return null;
    }

    public static boolean o(String str) {
        return "audio".equals(j(str));
    }

    public static boolean p(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1")) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        return (str2.startsWith("dvhe") && str.startsWith("hev1")) || (str2.startsWith("dvh1") && str.startsWith("hvc1")) || ((str2.startsWith("dvav") && str.startsWith("avc3")) || ((str2.startsWith("dva1") && str.startsWith("avc1")) || (str2.startsWith("dav1") && str.startsWith("av01"))));
    }

    public static boolean q(String str) {
        return "image".equals(j(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean r(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska");
    }

    public static boolean s(String str) {
        return "text".equals(j(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean t(String str) {
        return "video".equals(j(str));
    }

    public static String u(String str) {
        if (str == null) {
            return null;
        }
        String strF = com.google.common.base.c.f(str);
        strF.getClass();
        switch (strF) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return strF;
        }
    }
}
