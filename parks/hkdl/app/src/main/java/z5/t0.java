package z5;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationConst;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final int f24891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final String f24892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final String f24893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final String f24894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f24895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f24896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[] f24897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f24898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f24899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f24900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f24901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static HashMap<String, String> f24902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f24903m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String[] f24904n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f24905o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f24906p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f24907q;

    static {
        int i6 = Build.VERSION.SDK_INT;
        f24891a = i6;
        String str = Build.DEVICE;
        f24892b = str;
        String str2 = Build.MANUFACTURER;
        f24893c = str2;
        String str3 = Build.MODEL;
        f24894d = str3;
        f24895e = str + ", " + str3 + ", " + str2 + ", " + i6;
        f24896f = new byte[0];
        f24897g = new long[0];
        f24898h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?");
        f24899i = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f24900j = Pattern.compile("%([A-Fa-f0-9]{2})");
        f24901k = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f24903m = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f24904n = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f24905o = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f24906p = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f24907q = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA, 119, 126, 121, 108, 107, 98, LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, BDLocation.TypeNetWorkLocation, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, BDLocation.TypeServerDecryptError, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_NO_DATA, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, BDLocation.TypeCoarseLocation, BDLocation.TypeServerError, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static Handler A(Handler.Callback callback) {
        return y((Looper) com.google.common.base.p.s(Looper.myLooper()), callback);
    }

    public static boolean A0(x5.z zVar, boolean z6) {
        return s1(zVar, z6) ? z0(zVar) : y0(zVar);
    }

    public static String A1(int i6) {
        return new String(com.google.common.primitives.g.q(i6), StandardCharsets.US_ASCII);
    }

    public static Handler B() {
        return C(null);
    }

    public static int B0(Uri uri) {
        int iC0;
        String scheme = uri.getScheme();
        if (scheme != null && (com.google.common.base.c.a("rtsp", scheme) || com.google.common.base.c.a("rtspt", scheme))) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iC0 = C0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iC0;
        }
        Matcher matcher = f24901k.matcher((CharSequence) com.google.common.base.p.s(uri.getPath()));
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    public static String B1(byte[] bArr) {
        return kb0.b.a().j().e(bArr);
    }

    public static Handler C(Handler.Callback callback) {
        return y(Y(), callback);
    }

    public static int C0(String str) {
        String strF = com.google.common.base.c.f(str);
        strF.getClass();
        switch (strF) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    public static long C1(int i6, int i7) {
        return D1(i7) | (D1(i6) << 32);
    }

    private static HashMap<String, String> D() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + f24903m.length);
        int i6 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = f24903m;
            if (i6 >= strArr.length) {
                return map;
            }
            map.put(strArr[i6], strArr[i6 + 1]);
            i6 += 2;
        }
    }

    public static int D0(Uri uri, String str) {
        if (str == null) {
            return B0(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    public static long D1(int i6) {
        return ((long) i6) & 4294967295L;
    }

    public static long E(long j6, int i6) {
        return n1(j6, i6, 1000000L, RoundingMode.UP);
    }

    public static boolean E0(e0 e0Var, e0 e0Var2, Inflater inflater) {
        if (e0Var.a() == 0) {
            return false;
        }
        if (e0Var2.b() < e0Var.a()) {
            e0Var2.d(e0Var.a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(e0Var.f(), e0Var.g(), e0Var.a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(e0Var2.f(), iInflate, e0Var2.b() - iInflate);
                if (inflater.finished()) {
                    e0Var2.e0(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == e0Var2.b()) {
                        e0Var2.d(e0Var2.b() * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th) {
                inflater.reset();
                throw th;
            }
        }
    }

    public static String E1(String str) {
        int length = str.length();
        int iEnd = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            if (str.charAt(i7) == '%') {
                i6++;
            }
        }
        if (i6 == 0) {
            return str;
        }
        int i8 = length - (i6 * 2);
        StringBuilder sb = new StringBuilder(i8);
        Matcher matcher = f24900j.matcher(str);
        while (i6 > 0 && matcher.find()) {
            char c7 = (char) Integer.parseInt((String) com.google.common.base.p.s(matcher.group(1)), 16);
            sb.append((CharSequence) str, iEnd, matcher.start());
            sb.append(c7);
            iEnd = matcher.end();
            i6--;
        }
        if (iEnd < length) {
            sb.append((CharSequence) str, iEnd, length);
        }
        if (sb.length() != i8) {
            return null;
        }
        return sb.toString();
    }

    public static Uri F(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return uri;
        }
        Matcher matcher = f24901k.matcher(path);
        return (matcher.matches() && matcher.group(1) == null) ? Uri.withAppendedPath(uri, "Manifest") : uri;
    }

    public static String F0(int i6) {
        return Integer.toString(i6, 36);
    }

    public static long F1(long j6) {
        return (j6 == -9223372036854775807L || j6 == Long.MIN_VALUE) ? j6 : j6 / 1000;
    }

    public static String G(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static boolean G0(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    public static String H(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    public static boolean H0(String str) {
        str.getClass();
        switch (str) {
            case "image/avif":
                return Build.VERSION.SDK_INT >= 34;
            case "image/heic":
            case "image/heif":
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return true;
            default:
                return false;
        }
    }

    public static String I(byte[] bArr, int i6, int i7) {
        return new String(bArr, i6, i7, StandardCharsets.UTF_8);
    }

    public static boolean I0(int i6) {
        return i6 == 21 || i6 == 1342177280 || i6 == 22 || i6 == 1610612736 || i6 == 4;
    }

    public static int J(Context context) {
        int iGenerateAudioSessionId = androidx.media3.common.audio.j.c(context).generateAudioSessionId();
        if (iGenerateAudioSessionId != -1) {
            return iGenerateAudioSessionId;
        }
        return 0;
    }

    public static boolean J0(int i6) {
        return i6 == 3 || i6 == 2 || i6 == 268435456 || i6 == 21 || i6 == 1342177280 || i6 == 22 || i6 == 1610612736 || i6 == 4;
    }

    public static int K(int i6) {
        if (i6 == 30) {
            return 34;
        }
        switch (i6) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_BETTER_OPEN_FINE_PERMISSION /* 10 */:
            case LocationClient.LOC_DIAGNOSTIC_TYPE_COARSE_FAIL /* 11 */:
            case 12:
                return 28;
            default:
                switch (i6) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        switch (i6) {
                            case 20:
                                return 30;
                            case 21:
                            case 22:
                                return 31;
                            default:
                                return Integer.MAX_VALUE;
                        }
                }
        }
    }

    public static boolean K0(Context context) {
        int i6 = Build.VERSION.SDK_INT;
        if (context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i6 == 30) {
            String str = Build.MODEL;
            if (com.google.common.base.c.a(str, "moto g(20)") || com.google.common.base.c.a(str, "rmx3231")) {
                return true;
            }
        }
        return i6 == 34 && com.google.common.base.c.a(Build.MODEL, "sm-x200");
    }

    public static AudioFormat L(int i6, int i7, int i8) {
        return new AudioFormat.Builder().setSampleRate(i6).setChannelMask(i7).setEncoding(i8).build();
    }

    public static boolean L0(int i6) {
        return i6 == 10 || i6 == 13;
    }

    @SuppressLint({"InlinedApi"})
    public static int M(int i6) {
        if (i6 == 10) {
            return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
        }
        if (i6 == 16) {
            return Build.VERSION.SDK_INT >= 32 ? 205215996 : 0;
        }
        if (i6 == 24) {
            return Build.VERSION.SDK_INT >= 32 ? 67108860 : 0;
        }
        switch (i6) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                switch (i6) {
                    case 12:
                        return 743676;
                    case 13:
                        return Build.VERSION.SDK_INT >= 32 ? 30136348 : 0;
                    case 14:
                        return Build.VERSION.SDK_INT >= 32 ? 202070268 : 0;
                    default:
                        return 0;
                }
        }
    }

    public static boolean M0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || Objects.equals(scheme, "file");
    }

    public static String N(int i6) {
        if (i6 == 0) {
            return "undefined";
        }
        if (i6 == 1) {
            return "original";
        }
        if (i6 == 2) {
            return "depth-linear";
        }
        if (i6 == 3) {
            return "depth-inverse";
        }
        if (i6 == 4) {
            return "depth metadata";
        }
        throw new IllegalStateException("Unsupported auxiliary track type");
    }

    public static boolean N0() {
        String strF = com.google.common.base.c.f(Build.DEVICE);
        return strF.contains("emulator") || strF.contains("emu64a") || strF.contains("emu64x") || strF.contains("generic");
    }

    public static x5.z.b O(x5.z zVar, x5.z.b bVar) {
        boolean zH = zVar.h();
        boolean zB = zVar.B();
        boolean zC0 = zVar.c0();
        boolean zN = zVar.n();
        boolean zG = zVar.G();
        boolean zR = zVar.R();
        boolean zQ = zVar.T().q();
        boolean z6 = false;
        x5.z.b.a aVarD = new x5.z.b.a().b(bVar).d(4, !zH).d(5, zB && !zH).d(6, zC0 && !zH).d(7, !zQ && (zC0 || !zG || zB) && !zH).d(8, zN && !zH).d(9, !zQ && (zN || (zG && zR)) && !zH).d(10, !zH).d(11, zB && !zH);
        if (zB && !zH) {
            z6 = true;
        }
        return aVarD.d(12, z6).e();
    }

    public static boolean O0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static int P(ByteBuffer byteBuffer, int i6) {
        int i7 = byteBuffer.getInt(i6);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i7 : Integer.reverseBytes(i7);
    }

    public static boolean P0(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    public static int Q(int i6) {
        if (i6 != 2) {
            if (i6 == 3) {
                return 1;
            }
            if (i6 != 4) {
                if (i6 != 21) {
                    if (i6 != 22) {
                        if (i6 != 268435456) {
                            if (i6 != 1342177280) {
                                if (i6 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    public static int Q0(int[] iArr, int i6) {
        for (int i7 = 0; i7 < iArr.length; i7++) {
            if (iArr[i7] == i6) {
                return i7;
            }
        }
        return -1;
    }

    public static byte[] R(String str) {
        return kb0.b.a().i().b(str);
    }

    public static boolean R0(e0 e0Var, e0 e0Var2, Inflater inflater) {
        return e0Var.a() > 0 && e0Var.q() == 120 && E0(e0Var, e0Var2, inflater);
    }

    public static int S(String str, int i6) {
        int i7 = 0;
        for (String str2 : x1(str)) {
            if (i6 == x5.v.m(str2)) {
                i7++;
            }
        }
        return i7;
    }

    private static String S0(String str) {
        int i6 = 0;
        while (true) {
            String[] strArr = f24904n;
            if (i6 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i6])) {
                return strArr[i6 + 1] + str.substring(strArr[i6].length());
            }
            i6 += 2;
        }
    }

    public static String T(String str, int i6) {
        String[] strArrX1 = x1(str);
        if (strArrX1.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrX1) {
            if (i6 == x5.v.m(str2)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    public static <T> void T0(List<T> list, int i6, int i7, int i8) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i9 = (i7 - i6) - 1; i9 >= 0; i9--) {
            arrayDeque.addFirst(list.remove(i6 + i9));
        }
        list.addAll(Math.min(i8, list.size()), arrayDeque);
    }

    public static String U(String str, int i6) {
        String[] strArrX1 = x1(str);
        if (strArrX1.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrX1) {
            if (i6 != x5.v.m(str2)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    public static long U0(long j6) {
        return (j6 == -9223372036854775807L || j6 == Long.MIN_VALUE) ? j6 : j6 * 1000;
    }

    public static String V(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return com.google.common.base.c.g(networkCountryIso);
            }
        }
        return com.google.common.base.c.g(Locale.getDefault().getCountry());
    }

    public static ExecutorService V0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: z5.r0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return t0.b(str, runnable);
            }
        });
    }

    public static Point W(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            display = ((WindowManager) com.google.common.base.p.s((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return X(context, display);
    }

    public static ScheduledExecutorService W0(final String str) {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: z5.s0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return t0.a(str, runnable);
            }
        });
    }

    public static Point X(Context context, Display display) {
        if (display.getDisplayId() == 0 && O0(context)) {
            String strV0 = v0("vendor.display-size");
            if (!TextUtils.isEmpty(strV0)) {
                try {
                    String[] strArrV1 = v1(strV0.trim(), "x");
                    if (strArrV1.length == 2) {
                        int i6 = Integer.parseInt(strArrV1[0]);
                        int i7 = Integer.parseInt(strArrV1[1]);
                        if (i6 > 0 && i7 > 0) {
                            return new Point(i6, i7);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                v.c("Util", "Invalid display size: " + strV0);
            }
            if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        a0(display, point);
        return point;
    }

    public static String X0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strF = com.google.common.base.c.f(str);
        String str2 = w1(strF, "-")[0];
        if (f24902l == null) {
            f24902l = D();
        }
        String str3 = f24902l.get(str2);
        if (str3 != null) {
            strF = str3 + strF.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? S0(strF) : strF;
    }

    public static Looper Y() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    public static <T> T[] Y0(T[] tArr, T t6) {
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length + 1);
        objArrCopyOf[tArr.length] = t6;
        return (T[]) j(objArrCopyOf);
    }

    public static Locale Z() {
        return Locale.getDefault(Locale.Category.DISPLAY);
    }

    public static <T> T[] Z0(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static /* synthetic */ Thread a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    private static void a0(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    public static <T> T[] a1(T[] tArr, int i6) {
        com.google.common.base.p.d(i6 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i6);
    }

    public static /* synthetic */ Thread b(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    public static Drawable b0(Context context, Resources resources, int i6) {
        return resources.getDrawable(i6, context.getTheme());
    }

    public static <T> T[] b1(T[] tArr, int i6, int i7) {
        com.google.common.base.p.d(i6 >= 0);
        com.google.common.base.p.d(i7 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i6, i7);
    }

    public static long c(long j6, long j7, long j8) {
        long jD = lb0.e.d(j6, j7);
        return ((jD != Long.MIN_VALUE || j6 + j7 == Long.MIN_VALUE) && (jD != Long.MAX_VALUE || j6 + j7 == Long.MAX_VALUE)) ? jD : j8;
    }

    public static int c0(int i6) {
        if (i6 == 2 || i6 == 4) {
            return 6005;
        }
        if (i6 == 10) {
            return 6004;
        }
        if (i6 == 7) {
            return 6005;
        }
        if (i6 == 8) {
            return 6003;
        }
        switch (i6) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i6) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static long c1(String str) throws x5.w {
        Matcher matcher = f24898h.matcher(str);
        if (!matcher.matches()) {
            throw x5.w.a("Invalid date/time format: " + str, null);
        }
        int i6 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            int i7 = Integer.parseInt(matcher.group(12)) * 60;
            String strGroup = matcher.group(13);
            if (strGroup != null) {
                i7 += Integer.parseInt(strGroup);
            }
            i6 = i7;
            if ("-".equals(matcher.group(11))) {
                i6 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i6 != 0 ? timeInMillis - (((long) i6) * 60000) : timeInMillis;
    }

    public static int d(long[] jArr, long j6, boolean z6, boolean z7) {
        int i6;
        int i7;
        int iBinarySearch = Arrays.binarySearch(jArr, j6);
        if (iBinarySearch < 0) {
            i7 = ~iBinarySearch;
        } else {
            while (true) {
                i6 = iBinarySearch + 1;
                if (i6 >= jArr.length || jArr[i6] != j6) {
                    break;
                }
                iBinarySearch = i6;
            }
            i7 = z6 ? iBinarySearch : i6;
        }
        return z7 ? Math.min(jArr.length - 1, i7) : i7;
    }

    public static int d0(String str) {
        String[] strArrV1;
        int length;
        int i6 = 0;
        if (str == null || (length = (strArrV1 = v1(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrV1[length - 1];
        boolean z6 = length >= 3 && "neg".equals(strArrV1[length - 2]);
        try {
            i6 = Integer.parseInt((String) com.google.common.base.p.s(str2));
            if (z6) {
                return -i6;
            }
        } catch (NumberFormatException unused) {
        }
        return i6;
    }

    public static long d1(String str) {
        Matcher matcher = f24899i.matcher(str);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d7 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d8 = d7 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d9 = d8 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d10 = d9 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d11 = d10 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j6 = (long) ((d11 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j6 : j6;
    }

    public static <T extends Comparable<? super T>> int e(List<? extends Comparable<? super T>> list, T t6, boolean z6, boolean z7) {
        int i6;
        int i7;
        int iBinarySearch = Collections.binarySearch(list, t6);
        if (iBinarySearch < 0) {
            i7 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i6 = iBinarySearch - 1;
                if (i6 < 0 || list.get(i6).compareTo(t6) != 0) {
                    break;
                }
                iBinarySearch = i6;
            }
            i7 = z6 ? iBinarySearch : i6;
        }
        return z7 ? Math.max(0, i7) : i7;
    }

    public static String e0(int i6) {
        if (i6 == 0) {
            return "NO";
        }
        if (i6 == 1) {
            return "NO_UNSUPPORTED_SUBTYPE";
        }
        if (i6 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i6 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i6 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    public static float e1(long j6, long j7) {
        if (j7 == 0 || j6 != j7) {
            return (j6 / j7) * 100.0f;
        }
        return 100.0f;
    }

    public static int f(w wVar, long j6, boolean z6, boolean z7) {
        int i6;
        int iD = wVar.d() - 1;
        int i7 = 0;
        while (i7 <= iD) {
            int i8 = (i7 + iD) >>> 1;
            if (wVar.c(i8) < j6) {
                i7 = i8 + 1;
            } else {
                iD = i8 - 1;
            }
        }
        if (z6 && (i6 = iD + 1) < wVar.d() && wVar.c(i6) == j6) {
            return i6;
        }
        if (z7 && iD == -1) {
            return 0;
        }
        return iD;
    }

    public static int f0(ByteBuffer byteBuffer, int i6) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byte b7 = byteBuffer.get(byteOrderOrder == byteOrder ? i6 : i6 + 2);
        byte b8 = byteBuffer.get(i6 + 1);
        if (byteBuffer.order() == byteOrder) {
            i6 += 2;
        }
        return (((byteBuffer.get(i6) << 8) & 65280) | (((b7 << 24) & (-16777216)) | ((b8 << 16) & 16711680))) >> 8;
    }

    public static int f1(long j6, long j7) {
        long jE = lb0.e.e(j6, 100L);
        return com.google.common.primitives.g.o((jE == Long.MAX_VALUE || jE == Long.MIN_VALUE) ? j6 / (j7 / 100) : jE / j7);
    }

    public static int g(int[] iArr, int i6, boolean z6, boolean z7) {
        int i7;
        int i8;
        int iBinarySearch = Arrays.binarySearch(iArr, i6);
        if (iBinarySearch < 0) {
            i8 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i7 = iBinarySearch - 1;
                if (i7 < 0 || iArr[i7] != i6) {
                    break;
                }
                iBinarySearch = i7;
            }
            i8 = z6 ? iBinarySearch : i7;
        }
        return z7 ? Math.max(0, i8) : i8;
    }

    public static String g0(Locale locale) {
        return locale.toLanguageTag();
    }

    public static boolean g1(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (!looper.getThread().isAlive()) {
            return false;
        }
        if (looper != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public static int h(long[] jArr, long j6, boolean z6, boolean z7) {
        int i6;
        int i7;
        int iBinarySearch = Arrays.binarySearch(jArr, j6);
        if (iBinarySearch < 0) {
            i7 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i6 = iBinarySearch - 1;
                if (i6 < 0 || jArr[i6] != j6) {
                    break;
                }
                iBinarySearch = i6;
            }
            i7 = z6 ? iBinarySearch : i6;
        }
        return z7 ? Math.max(0, i7) : i7;
    }

    public static int h0(Context context) {
        return K0(context) ? 1 : 5;
    }

    public static void h1(ByteBuffer byteBuffer, int i6) {
        com.google.common.base.p.l(((-16777216) & i6) == 0 || (i6 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i6));
        com.google.common.base.p.d(byteBuffer.remaining() >= 3);
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byteBuffer.put((byte) (byteOrderOrder == byteOrder ? (i6 & 16711680) >> 16 : i6 & 255)).put((byte) ((65280 & i6) >> 8)).put((byte) (byteBuffer.order() == byteOrder ? i6 & 255 : (i6 & 16711680) >> 16));
    }

    public static <T> T i(T t6) {
        return t6;
    }

    public static long i0(long j6, float f6) {
        return f6 == 1.0f ? j6 : Math.round(j6 * ((double) f6));
    }

    public static <T> void i1(List<T> list, int i6, int i7) {
        if (i6 < 0 || i7 > list.size() || i6 > i7) {
            throw new IllegalArgumentException();
        }
        if (i6 != i7) {
            list.subList(i6, i7).clear();
        }
    }

    public static <T> T[] j(T[] tArr) {
        return tArr;
    }

    public static long j0(long j6) {
        return j6 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j6;
    }

    public static long j1(long j6, int i6) {
        return n1(j6, 1000000L, i6, RoundingMode.DOWN);
    }

    public static int k(int i6, int i7) {
        return ((i6 + i7) - 1) / i7;
    }

    public static int k0(int i6) {
        return l0(i6, ByteOrder.LITTLE_ENDIAN);
    }

    public static long k1(long j6, long j7, long j8) {
        return n1(j6, j7, j8, RoundingMode.DOWN);
    }

    public static long l(long j6, long j7) {
        return ((j6 + j7) - 1) / j7;
    }

    public static int l0(int i6, ByteOrder byteOrder) {
        if (i6 == 8) {
            return 3;
        }
        if (i6 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i6 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i6 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    public static long[] l1(List<Long> list, long j6, long j7) {
        return p1(list, j6, j7, RoundingMode.DOWN);
    }

    public static void m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static androidx.media3.common.a m0(int i6, int i7, int i8) {
        return new androidx.media3.common.a.b().y0("audio/raw").T(i7).z0(i8).s0(i6).P();
    }

    public static void m1(long[] jArr, long j6, long j7) {
        q1(jArr, j6, j7, RoundingMode.DOWN);
    }

    public static float n(float f6, float f7, float f8) {
        return Math.max(f7, Math.min(f6, f8));
    }

    public static int n0(int i6, int i7) {
        return Q(i6) * i7;
    }

    public static long n1(long j6, long j7, long j8, RoundingMode roundingMode) {
        if (j6 == 0 || j7 == 0) {
            return 0L;
        }
        if (j8 >= j7 && j8 % j7 == 0) {
            return lb0.e.b(j6, lb0.e.b(j8, j7, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j8 < j7 && j7 % j8 == 0) {
            return lb0.e.e(j6, lb0.e.b(j7, j8, RoundingMode.UNNECESSARY));
        }
        if (j8 < j6 || j8 % j6 != 0) {
            return (j8 >= j6 || j6 % j8 != 0) ? o1(j6, j7, j8, roundingMode) : lb0.e.e(j7, lb0.e.b(j6, j8, RoundingMode.UNNECESSARY));
        }
        return lb0.e.b(j7, lb0.e.b(j8, j6, RoundingMode.UNNECESSARY), roundingMode);
    }

    public static int o(int i6, int i7, int i8) {
        return Math.max(i7, Math.min(i6, i8));
    }

    public static long o0(long j6, float f6) {
        return f6 == 1.0f ? j6 : Math.round(j6 / ((double) f6));
    }

    private static long o1(long j6, long j7, long j8, RoundingMode roundingMode) {
        long jE = lb0.e.e(j6, j7);
        if (jE != Long.MAX_VALUE && jE != Long.MIN_VALUE) {
            return lb0.e.b(jE, j8, roundingMode);
        }
        long jC = lb0.e.c(Math.abs(j7), Math.abs(j8));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jB = lb0.e.b(j7, jC, roundingMode2);
        long jB2 = lb0.e.b(j8, jC, roundingMode2);
        long jC2 = lb0.e.c(Math.abs(j6), Math.abs(jB2));
        long jB3 = lb0.e.b(j6, jC2, roundingMode2);
        long jB4 = lb0.e.b(jB2, jC2, roundingMode2);
        long jE2 = lb0.e.e(jB3, jB);
        if (jE2 != Long.MAX_VALUE && jE2 != Long.MIN_VALUE) {
            return lb0.e.b(jE2, jB4, roundingMode);
        }
        double d7 = jB3 * (jB / jB4);
        if (d7 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d7 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return lb0.b.f(d7, roundingMode);
    }

    public static long p(long j6, long j7, long j8) {
        return Math.max(j7, Math.min(j6, j8));
    }

    public static List<String> p0(int i6) {
        ArrayList arrayList = new ArrayList();
        if ((i6 & 1) != 0) {
            arrayList.add("main");
        }
        if ((i6 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i6 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i6 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i6 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i6 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i6 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i6 & 128) != 0) {
            arrayList.add("subtitle");
        }
        if ((i6 & 256) != 0) {
            arrayList.add("sign");
        }
        if ((i6 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i6 & 1024) != 0) {
            arrayList.add("describes-music");
        }
        if ((i6 & 2048) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i6 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i6 & 8192) != 0) {
            arrayList.add("easy-read");
        }
        if ((i6 & 16384) != 0) {
            arrayList.add("trick-play");
        }
        if ((i6 & 32768) != 0) {
            arrayList.add("auxiliary");
        }
        return arrayList;
    }

    public static long[] p1(List<Long> list, long j6, long j7, RoundingMode roundingMode) {
        long j8 = j6;
        long j9 = j7;
        RoundingMode roundingMode2 = roundingMode;
        int size = list.size();
        long[] jArr = new long[size];
        if (j8 != 0) {
            int i6 = 0;
            if (j9 >= j8 && j9 % j8 == 0) {
                long jB = lb0.e.b(j9, j8, RoundingMode.UNNECESSARY);
                while (i6 < size) {
                    jArr[i6] = lb0.e.b(list.get(i6).longValue(), jB, roundingMode2);
                    i6++;
                }
            } else if (j9 >= j8 || j8 % j9 != 0) {
                int i7 = 0;
                while (i7 < size) {
                    long jLongValue = list.get(i7).longValue();
                    if (jLongValue != 0) {
                        if (j9 >= jLongValue && j9 % jLongValue == 0) {
                            jArr[i7] = lb0.e.b(j8, lb0.e.b(j9, jLongValue, RoundingMode.UNNECESSARY), roundingMode2);
                        } else if (j9 >= jLongValue || jLongValue % j9 != 0) {
                            jArr[i7] = o1(jLongValue, j8, j9, roundingMode2);
                        } else {
                            jArr[i7] = lb0.e.e(j8, lb0.e.b(jLongValue, j9, RoundingMode.UNNECESSARY));
                        }
                    }
                    i7++;
                    j8 = j6;
                    j9 = j7;
                    roundingMode2 = roundingMode;
                }
            } else {
                long jB2 = lb0.e.b(j8, j9, RoundingMode.UNNECESSARY);
                while (i6 < size) {
                    jArr[i6] = lb0.e.e(list.get(i6).longValue(), jB2);
                    i6++;
                }
            }
        }
        return jArr;
    }

    public static <T> boolean q(SparseArray<T> sparseArray, int i6) {
        return sparseArray.indexOfKey(i6) >= 0;
    }

    public static List<String> q0(int i6) {
        ArrayList arrayList = new ArrayList();
        if ((i6 & 4) != 0) {
            arrayList.add("auto");
        }
        if ((i6 & 1) != 0) {
            arrayList.add("default");
        }
        if ((i6 & 2) != 0) {
            arrayList.add("forced");
        }
        return arrayList;
    }

    public static void q1(long[] jArr, long j6, long j7, RoundingMode roundingMode) {
        if (j6 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i6 = 0;
        if (j7 >= j6 && j7 % j6 == 0) {
            long jB = lb0.e.b(j7, j6, RoundingMode.UNNECESSARY);
            while (i6 < jArr.length) {
                jArr[i6] = lb0.e.b(jArr[i6], jB, roundingMode);
                i6++;
            }
            return;
        }
        if (j7 < j6 && j6 % j7 == 0) {
            long jB2 = lb0.e.b(j6, j7, RoundingMode.UNNECESSARY);
            while (i6 < jArr.length) {
                jArr[i6] = lb0.e.e(jArr[i6], jB2);
                i6++;
            }
            return;
        }
        for (int i7 = 0; i7 < jArr.length; i7++) {
            long j8 = jArr[i7];
            if (j8 != 0) {
                if (j7 >= j8 && j7 % j8 == 0) {
                    jArr[i7] = lb0.e.b(j6, lb0.e.b(j7, j8, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j7 >= j8 || j8 % j7 != 0) {
                    jArr[i7] = o1(j8, j6, j7, roundingMode);
                } else {
                    jArr[i7] = lb0.e.e(j6, lb0.e.b(j8, j7, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    public static boolean r(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (Objects.equals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static String r0(StringBuilder sb, Formatter formatter, long j6) {
        if (j6 == -9223372036854775807L) {
            j6 = 0;
        }
        String str = j6 < 0 ? "-" : "";
        long jAbs = (Math.abs(j6) + 500) / 1000;
        long j7 = jAbs % 60;
        long j8 = (jAbs / 60) % 60;
        long j9 = jAbs / 3600;
        sb.setLength(0);
        return j9 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j9), Long.valueOf(j8), Long.valueOf(j7)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j8), Long.valueOf(j7)).toString();
    }

    public static boolean r1(x5.z zVar) {
        if (zVar == null || !zVar.p(1)) {
            return false;
        }
        return (zVar.p(17) && zVar.T().q()) ? false : true;
    }

    public static <T> boolean s(SparseArray<T> sparseArray, SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2 == null;
        }
        if (sparseArray2 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentEquals(sparseArray2);
        }
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i6 = 0; i6 < size; i6++) {
            if (!Objects.equals(sparseArray.valueAt(i6), sparseArray2.get(sparseArray.keyAt(i6)))) {
                return false;
            }
        }
        return true;
    }

    public static String[] s0() {
        String[] strArrT0 = t0();
        for (int i6 = 0; i6 < strArrT0.length; i6++) {
            strArrT0[i6] = X0(strArrT0[i6]);
        }
        return strArrT0;
    }

    public static boolean s1(x5.z zVar, boolean z6) {
        return zVar == null || !zVar.r() || zVar.i0() == 1 || zVar.i0() == 4 || !(!z6 || zVar.S() == 0 || zVar.S() == 4);
    }

    public static <T> int t(SparseArray<T> sparseArray) {
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentHashCode();
        }
        int iKeyAt = 17;
        for (int i6 = 0; i6 < sparseArray.size(); i6++) {
            iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i6)) * 31) + Objects.hashCode(sparseArray.valueAt(i6));
        }
        return iKeyAt;
    }

    private static String[] t0() {
        return u0(Resources.getSystem().getConfiguration());
    }

    public static void t1(Throwable th) throws Throwable {
        u1(th);
    }

    public static int u(byte[] bArr, int i6, int i7, int i8) {
        while (i6 < i7) {
            int iB = com.google.common.primitives.k.b(bArr[i6]);
            i8 = v(iB & 15, v(iB >> 4, i8));
            i6++;
        }
        return i8;
    }

    private static String[] u0(Configuration configuration) {
        return v1(configuration.getLocales().toLanguageTags(), ",");
    }

    private static <T extends Throwable> void u1(Throwable th) throws Throwable {
        throw th;
    }

    private static int v(int i6, int i7) {
        return (f24906p[(i6 ^ ((i7 >> 12) & 255)) & 255] ^ ((i7 << 4) & 65535)) & 65535;
    }

    private static String v0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e7) {
            v.d("Util", "Failed to read system property " + str, e7);
            return null;
        }
    }

    public static String[] v1(String str, String str2) {
        return str.split(str2, -1);
    }

    public static int w(byte[] bArr, int i6, int i7, int i8) {
        while (i6 < i7) {
            i8 = f24905o[((i8 >>> 24) ^ (bArr[i6] & 255)) & 255] ^ (i8 << 8);
            i6++;
        }
        return i8;
    }

    public static String w0(int i6) {
        switch (i6) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                if (i6 < 10000) {
                    return "?";
                }
                return "custom (" + i6 + ")";
        }
    }

    public static String[] w1(String str, String str2) {
        return str.split(str2, 2);
    }

    public static int x(byte[] bArr, int i6, int i7, int i8) {
        while (i6 < i7) {
            i8 = f24907q[i8 ^ (bArr[i6] & 255)];
            i6++;
        }
        return i8;
    }

    public static byte[] x0(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    public static String[] x1(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : v1(str.trim(), "(\\s*,\\s*)");
    }

    public static Handler y(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    public static boolean y0(x5.z zVar) {
        if (zVar == null || !zVar.p(1)) {
            return false;
        }
        zVar.pause();
        return true;
    }

    public static long y1(long j6, long j7, long j8) {
        long jF = lb0.e.f(j6, j7);
        return ((jF != Long.MIN_VALUE || j6 - j7 == Long.MIN_VALUE) && (jF != Long.MAX_VALUE || j6 - j7 == Long.MAX_VALUE)) ? jF : j8;
    }

    public static Handler z() {
        return A(null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e A[RETURN] */
    public static boolean z0(x5.z zVar) {
        boolean z6 = false;
        if (zVar == null) {
            return false;
        }
        int iI0 = zVar.i0();
        if (iI0 != 1 || !zVar.p(2)) {
            if (iI0 == 4 && zVar.p(4)) {
                zVar.I();
            }
            if (zVar.p(1)) {
                return z6;
            }
            zVar.play();
            return true;
        }
        zVar.f();
        z6 = true;
        if (zVar.p(1)) {
            return z6;
        }
        zVar.play();
        return true;
    }

    public static boolean z1(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }
}
