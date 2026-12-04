package N0;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import com.densowave.qrdecodelib.BuildConfig;
import java.io.Closeable;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f3053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f3054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f3055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f3056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f3057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[] f3058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f3059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f3060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f3061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f3062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static HashMap<String, String> f3063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f3064m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String[] f3065n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f3066o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f3067p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f3068q;

    /* JADX INFO: compiled from: Util.java */
    private static final class a {
        public static Drawable a(Context context, Resources resources, int i5) {
            return resources.getDrawable(i5, context.getTheme());
        }
    }

    static {
        int i5 = Build.VERSION.SDK_INT;
        f3052a = i5;
        String str = Build.DEVICE;
        f3053b = str;
        String str2 = Build.MANUFACTURER;
        f3054c = str2;
        String str3 = Build.MODEL;
        f3055d = str3;
        f3056e = str + ", " + str3 + ", " + str2 + ", " + i5;
        f3057f = new byte[0];
        f3058g = new long[0];
        f3059h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f3060i = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f3061j = Pattern.compile("%([A-Fa-f0-9]{2})");
        f3062k = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f3064m = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f3065n = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f3066o = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f3067p = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f3068q = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static Handler A(Handler.Callback callback) {
        return y((Looper) C0574a.i(Looper.myLooper()), callback);
    }

    public static boolean A0(String str) {
        str.getClass();
        switch (str) {
            case "image/avif":
                return f3052a >= 34;
            case "image/heic":
            case "image/heif":
                return f3052a >= 26;
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return true;
            default:
                return false;
        }
    }

    public static Handler B() {
        return C(null);
    }

    public static boolean B0(int i5) {
        return i5 == 21 || i5 == 1342177280 || i5 == 22 || i5 == 1610612736 || i5 == 4;
    }

    public static Handler C(Handler.Callback callback) {
        return y(R(), callback);
    }

    public static boolean C0(int i5) {
        return i5 == 3 || i5 == 2 || i5 == 268435456 || i5 == 21 || i5 == 1342177280 || i5 == 22 || i5 == 1610612736 || i5 == 4;
    }

    private static HashMap<String, String> D() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + f3064m.length);
        int i5 = 0;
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
            String[] strArr = f3064m;
            if (i5 >= strArr.length) {
                return map;
            }
            map.put(strArr[i5], strArr[i5 + 1]);
            i5 += 2;
        }
    }

    public static boolean D0(Context context) {
        int i5 = f3052a;
        if (i5 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i5 != 30) {
            return false;
        }
        String str = f3055d;
        return u5.b.a(str, "moto g(20)") || u5.b.a(str, "rmx3231");
    }

    public static long E(long j5, int i5) {
        return W0(j5, i5, 1000000L, RoundingMode.CEILING);
    }

    public static boolean E0(int i5) {
        return i5 == 10 || i5 == 13;
    }

    public static String F(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static boolean F0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || "file".equals(scheme);
    }

    public static String G(byte[] bArr) {
        return new String(bArr, u5.d.c);
    }

    public static boolean G0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static String H(byte[] bArr, int i5, int i6) {
        return new String(bArr, i5, i6, u5.d.c);
    }

    public static boolean H0(Context context) {
        return f3052a >= 20 && context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    public static int I(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    public static int I0(int[] iArr, int i5) {
        for (int i6 = 0; i6 < iArr.length; i6++) {
            if (iArr[i6] == i5) {
                return i6;
            }
        }
        return -1;
    }

    public static int J(int i5) {
        if (i5 == 20) {
            return 30;
        }
        if (i5 == 22) {
            return 31;
        }
        if (i5 == 30) {
            return 34;
        }
        switch (i5) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 21;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
                return 28;
            default:
                switch (i5) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        return Integer.MAX_VALUE;
                }
        }
    }

    private static String J0(String str) {
        int i5 = 0;
        while (true) {
            String[] strArr = f3065n;
            if (i5 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i5])) {
                return strArr[i5 + 1] + str.substring(strArr[i5].length());
            }
            i5 += 2;
        }
    }

    public static AudioFormat K(int i5, int i6, int i7) {
        return new AudioFormat.Builder().setSampleRate(i5).setChannelMask(i6).setEncoding(i7).build();
    }

    public static <T> void K0(List<T> list, int i5, int i6, int i7) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i8 = (i6 - i5) - 1; i8 >= 0; i8--) {
            arrayDeque.addFirst(list.remove(i5 + i8));
        }
        list.addAll(Math.min(i7, list.size()), arrayDeque);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[RETURN] */
    @SuppressLint({"InlinedApi"})
    public static int L(int i5) {
        switch (i5) {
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
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 252;
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                return 1276;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                return 6396;
            case 9:
            case 11:
            default:
                return 0;
            case 10:
                if (f3052a >= 32) {
                    return 737532;
                }
                return 6396;
            case 12:
                return 743676;
        }
    }

    public static long L0(long j5) {
        return (j5 == -9223372036854775807L || j5 == Long.MIN_VALUE) ? j5 : j5 * 1000;
    }

    public static K0.A.b M(K0.A a5, K0.A.b bVar) {
        boolean zX = a5.X();
        boolean zH0 = a5.H0();
        boolean zD0 = a5.D0();
        boolean zH1 = a5.h0();
        boolean zT0 = a5.T0();
        boolean zM0 = a5.m0();
        boolean zQ = a5.p0().q();
        boolean z4 = false;
        K0.A.b.a aVarD = new K0.A.b.a().b(bVar).d(4, !zX).d(5, zH0 && !zX).d(6, zD0 && !zX).d(7, !zQ && (zD0 || !zT0 || zH0) && !zX).d(8, zH1 && !zX).d(9, !zQ && (zH1 || (zT0 && zM0)) && !zX).d(10, !zX).d(11, zH0 && !zX);
        if (zH0 && !zX) {
            z4 = true;
        }
        return aVarD.d(12, z4).e();
    }

    public static ExecutorService M0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: N0.F
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return G.a(str, runnable);
            }
        });
    }

    public static int N(ByteBuffer byteBuffer, int i5) {
        int i6 = byteBuffer.getInt(i5);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i6 : Integer.reverseBytes(i6);
    }

    public static String N0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strE = u5.b.e(str);
        String str2 = b1(strE, "-")[0];
        if (f3063l == null) {
            f3063l = D();
        }
        String str3 = f3063l.get(str2);
        if (str3 != null) {
            strE = str3 + strE.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? J0(strE) : strE;
    }

    public static String O(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return u5.b.f(networkCountryIso);
            }
        }
        return u5.b.f(Locale.getDefault().getCountry());
    }

    public static <T> T[] O0(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static Point P(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            display = ((WindowManager) C0574a.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return Q(context, display);
    }

    public static <T> T[] P0(T[] tArr, int i5) {
        C0574a.a(i5 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i5);
    }

    public static Point Q(Context context, Display display) {
        if (display.getDisplayId() == 0 && G0(context)) {
            String strO0 = f3052a < 28 ? o0("sys.display-size") : o0("vendor.display-size");
            if (!TextUtils.isEmpty(strO0)) {
                try {
                    String[] strArrA1 = a1(strO0.trim(), "x");
                    if (strArrA1.length == 2) {
                        int i5 = Integer.parseInt(strArrA1[0]);
                        int i6 = Integer.parseInt(strArrA1[1]);
                        if (i5 > 0 && i6 > 0) {
                            return new Point(i5, i6);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                m.c("Util", "Invalid display size: " + strO0);
            }
            if ("Sony".equals(f3054c) && f3055d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        if (f3052a >= 23) {
            T(display, point);
        } else {
            display.getRealSize(point);
        }
        return point;
    }

    public static <T> T[] Q0(T[] tArr, int i5, int i6) {
        C0574a.a(i5 >= 0);
        C0574a.a(i6 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i5, i6);
    }

    public static Looper R() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    public static boolean R0(Handler handler, Runnable runnable) {
        if (!handler.getLooper().getThread().isAlive()) {
            return false;
        }
        if (handler.getLooper() != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public static Locale S() {
        return f3052a >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
    }

    public static boolean S0(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    private static void T(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    public static long T0(long j5, int i5) {
        return W0(j5, 1000000L, i5, RoundingMode.FLOOR);
    }

    public static Drawable U(Context context, Resources resources, int i5) {
        return f3052a >= 21 ? a.a(context, resources, i5) : resources.getDrawable(i5);
    }

    public static long U0(long j5, long j6, long j7) {
        return W0(j5, j6, j7, RoundingMode.FLOOR);
    }

    public static int V(int i5) {
        if (i5 == 2 || i5 == 4) {
            return 6005;
        }
        if (i5 == 10) {
            return 6004;
        }
        if (i5 == 7) {
            return 6005;
        }
        if (i5 == 8) {
            return 6003;
        }
        switch (i5) {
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
                switch (i5) {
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

    public static void V0(long[] jArr, long j5, long j6) {
        Y0(jArr, j5, j6, RoundingMode.FLOOR);
    }

    public static int W(String str) {
        String[] strArrA1;
        int length;
        int i5 = 0;
        if (str == null || (length = (strArrA1 = a1(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrA1[length - 1];
        boolean z4 = length >= 3 && "neg".equals(strArrA1[length - 2]);
        try {
            i5 = Integer.parseInt((String) C0574a.e(str2));
            if (z4) {
                return -i5;
            }
        } catch (NumberFormatException unused) {
        }
        return i5;
    }

    public static long W0(long j5, long j6, long j7, RoundingMode roundingMode) {
        if (j5 == 0 || j6 == 0) {
            return 0L;
        }
        if (j7 >= j6 && j7 % j6 == 0) {
            return x5.d.b(j5, x5.d.b(j7, j6, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j7 < j6 && j6 % j7 == 0) {
            return x5.d.d(j5, x5.d.b(j6, j7, RoundingMode.UNNECESSARY));
        }
        if (j7 < j5 || j7 % j5 != 0) {
            return (j7 >= j5 || j5 % j7 != 0) ? X0(j5, j6, j7, roundingMode) : x5.d.d(j6, x5.d.b(j5, j7, RoundingMode.UNNECESSARY));
        }
        return x5.d.b(j6, x5.d.b(j7, j5, RoundingMode.UNNECESSARY), roundingMode);
    }

    public static String X(int i5) {
        if (i5 == 0) {
            return "NO";
        }
        if (i5 == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i5 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i5 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i5 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    private static long X0(long j5, long j6, long j7, RoundingMode roundingMode) {
        long jD = x5.d.d(j5, j6);
        if (jD != Long.MAX_VALUE && jD != Long.MIN_VALUE) {
            return x5.d.b(jD, j7, roundingMode);
        }
        long jC = x5.d.c(Math.abs(j6), Math.abs(j7));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jB = x5.d.b(j6, jC, roundingMode2);
        long jB2 = x5.d.b(j7, jC, roundingMode2);
        long jC2 = x5.d.c(Math.abs(j5), Math.abs(jB2));
        long jB3 = x5.d.b(j5, jC2, roundingMode2);
        long jB4 = x5.d.b(jB2, jC2, roundingMode2);
        long jD2 = x5.d.d(jB3, jB);
        if (jD2 != Long.MAX_VALUE && jD2 != Long.MIN_VALUE) {
            return x5.d.b(jD2, jB4, roundingMode);
        }
        double d5 = jB3 * (jB / jB4);
        if (d5 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d5 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return x5.a.c(d5, roundingMode);
    }

    public static String Y(Locale locale) {
        return f3052a >= 21 ? Z(locale) : locale.toString();
    }

    public static void Y0(long[] jArr, long j5, long j6, RoundingMode roundingMode) {
        if (j5 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i5 = 0;
        if (j6 >= j5 && j6 % j5 == 0) {
            long jB = x5.d.b(j6, j5, RoundingMode.UNNECESSARY);
            while (i5 < jArr.length) {
                jArr[i5] = x5.d.b(jArr[i5], jB, roundingMode);
                i5++;
            }
            return;
        }
        if (j6 < j5 && j5 % j6 == 0) {
            long jB2 = x5.d.b(j5, j6, RoundingMode.UNNECESSARY);
            while (i5 < jArr.length) {
                jArr[i5] = x5.d.d(jArr[i5], jB2);
                i5++;
            }
            return;
        }
        for (int i6 = 0; i6 < jArr.length; i6++) {
            long j7 = jArr[i6];
            if (j7 != 0) {
                if (j6 >= j7 && j6 % j7 == 0) {
                    jArr[i6] = x5.d.b(j5, x5.d.b(j6, j7, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j6 >= j7 || j7 % j6 != 0) {
                    jArr[i6] = X0(j7, j5, j6, roundingMode);
                } else {
                    jArr[i6] = x5.d.d(j5, x5.d.b(j7, j6, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    private static String Z(Locale locale) {
        return locale.toLanguageTag();
    }

    @EnsuresNonNullIf(expression = {"#1"}, result = BuildConfig.DEBUG)
    public static boolean Z0(K0.A a5, boolean z4) {
        return a5 == null || !a5.w0() || a5.Q() == 1 || a5.Q() == 4 || (z4 && a5.n0() != 0);
    }

    public static /* synthetic */ Thread a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    public static int a0(Context context) {
        return D0(context) ? 1 : 5;
    }

    public static String[] a1(String str, String str2) {
        return str.split(str2, -1);
    }

    public static long b(long j5, long j6, long j7) {
        long j8 = j5 + j6;
        return ((j5 ^ j8) & (j6 ^ j8)) < 0 ? j7 : j8;
    }

    public static long b0(long j5, float f5) {
        return f5 == 1.0f ? j5 : Math.round(j5 * ((double) f5));
    }

    public static String[] b1(String str, String str2) {
        return str.split(str2, 2);
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static long c0(long j5) {
        return j5 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j5;
    }

    public static String[] c1(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : a1(str.trim(), "(\\s*,\\s*)");
    }

    public static int d(long[] jArr, long j5, boolean z4, boolean z5) {
        int i5;
        int i6;
        int iBinarySearch = Arrays.binarySearch(jArr, j5);
        if (iBinarySearch < 0) {
            i6 = ~iBinarySearch;
        } else {
            while (true) {
                i5 = iBinarySearch + 1;
                if (i5 >= jArr.length || jArr[i5] != j5) {
                    break;
                }
                iBinarySearch = i5;
            }
            i6 = z4 ? iBinarySearch : i5;
        }
        return z5 ? Math.min(jArr.length - 1, i6) : i6;
    }

    public static int d0(int i5) {
        if (i5 == 8) {
            return 3;
        }
        if (i5 == 16) {
            return 2;
        }
        if (i5 != 24) {
            return i5 != 32 ? 0 : 22;
        }
        return 21;
    }

    public static long d1(long j5, long j6, long j7) {
        long j8 = j5 - j6;
        return ((j5 ^ j8) & (j6 ^ j5)) < 0 ? j7 : j8;
    }

    public static int e(n nVar, long j5, boolean z4, boolean z5) {
        int i5;
        int iC = nVar.c() - 1;
        int i6 = 0;
        while (i6 <= iC) {
            int i7 = (i6 + iC) >>> 1;
            if (nVar.b(i7) < j5) {
                i6 = i7 + 1;
            } else {
                iC = i7 - 1;
            }
        }
        if (z4 && (i5 = iC + 1) < nVar.c() && nVar.b(i5) == j5) {
            return i5;
        }
        if (z5 && iC == -1) {
            return 0;
        }
        return iC;
    }

    public static K0.r e0(int i5, int i6, int i7) {
        return new K0.r.b().o0("audio/raw").N(i6).p0(i7).i0(i5).K();
    }

    public static String e1(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i5 = 0; i5 < bArr.length; i5++) {
            sb.append(Character.forDigit((bArr[i5] >> 4) & 15, 16));
            sb.append(Character.forDigit(bArr[i5] & 15, 16));
        }
        return sb.toString();
    }

    public static int f(int[] iArr, int i5, boolean z4, boolean z5) {
        int i6;
        int i7;
        int iBinarySearch = Arrays.binarySearch(iArr, i5);
        if (iBinarySearch < 0) {
            i7 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i6 = iBinarySearch - 1;
                if (i6 < 0 || iArr[i6] != i5) {
                    break;
                }
                iBinarySearch = i6;
            }
            i7 = z4 ? iBinarySearch : i6;
        }
        return z5 ? Math.max(0, i7) : i7;
    }

    public static int f0(int i5, int i6) {
        if (i5 != 2) {
            if (i5 == 3) {
                return i6;
            }
            if (i5 != 4) {
                if (i5 != 21) {
                    if (i5 != 22) {
                        if (i5 != 268435456) {
                            if (i5 != 1342177280) {
                                if (i5 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return i6 * 3;
            }
            return i6 * 4;
        }
        return i6 * 2;
    }

    public static long f1(int i5, int i6) {
        return g1(i6) | (g1(i5) << 32);
    }

    public static int g(long[] jArr, long j5, boolean z4, boolean z5) {
        int i5;
        int i6;
        int iBinarySearch = Arrays.binarySearch(jArr, j5);
        if (iBinarySearch < 0) {
            i6 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i5 = iBinarySearch - 1;
                if (i5 < 0 || jArr[i5] != j5) {
                    break;
                }
                iBinarySearch = i5;
            }
            i6 = z4 ? iBinarySearch : i5;
        }
        return z5 ? Math.max(0, i6) : i6;
    }

    public static long g0(long j5, float f5) {
        return f5 == 1.0f ? j5 : Math.round(j5 / ((double) f5));
    }

    public static long g1(int i5) {
        return ((long) i5) & 4294967295L;
    }

    public static List<String> h0(int i5) {
        ArrayList arrayList = new ArrayList();
        if ((i5 & 1) != 0) {
            arrayList.add("main");
        }
        if ((i5 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i5 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i5 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i5 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i5 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i5 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i5 & 128) != 0) {
            arrayList.add("subtitle");
        }
        if ((i5 & 256) != 0) {
            arrayList.add("sign");
        }
        if ((i5 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i5 & 1024) != 0) {
            arrayList.add("describes-music");
        }
        if ((i5 & 2048) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i5 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i5 & 8192) != 0) {
            arrayList.add("easy-read");
        }
        if ((i5 & 16384) != 0) {
            arrayList.add("trick-play");
        }
        return arrayList;
    }

    public static long h1(long j5) {
        return (j5 == -9223372036854775807L || j5 == Long.MIN_VALUE) ? j5 : j5 / 1000;
    }

    public static List<String> i0(int i5) {
        ArrayList arrayList = new ArrayList();
        if ((i5 & 4) != 0) {
            arrayList.add("auto");
        }
        if ((i5 & 1) != 0) {
            arrayList.add("default");
        }
        if ((i5 & 2) != 0) {
            arrayList.add("forced");
        }
        return arrayList;
    }

    public static void i1(Parcel parcel, boolean z4) {
        parcel.writeInt(z4 ? 1 : 0);
    }

    public static int j(int i5, int i6) {
        return ((i5 + i6) - 1) / i6;
    }

    public static int j0(int i5) {
        if (i5 == 13) {
            return 1;
        }
        switch (i5) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
                return 5;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return 2;
            default:
                return 3;
        }
    }

    public static long k(long j5, long j6) {
        return ((j5 + j6) - 1) / j6;
    }

    public static String k0(StringBuilder sb, Formatter formatter, long j5) {
        if (j5 == -9223372036854775807L) {
            j5 = 0;
        }
        String str = j5 < 0 ? "-" : "";
        long jAbs = (Math.abs(j5) + 500) / 1000;
        long j6 = jAbs % 60;
        long j7 = (jAbs / 60) % 60;
        long j8 = jAbs / 3600;
        sb.setLength(0);
        return j8 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j8), Long.valueOf(j7), Long.valueOf(j6)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j7), Long.valueOf(j6)).toString();
    }

    public static void l(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static String[] l0() {
        String[] strArrM0 = m0();
        for (int i5 = 0; i5 < strArrM0.length; i5++) {
            strArrM0[i5] = N0(strArrM0[i5]);
        }
        return strArrM0;
    }

    public static int m(long j5, long j6) {
        if (j5 < j6) {
            return -1;
        }
        return j5 == j6 ? 0 : 1;
    }

    private static String[] m0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return f3052a >= 24 ? n0(configuration) : new String[]{Y(configuration.locale)};
    }

    public static float n(float f5, float f6, float f7) {
        return Math.max(f6, Math.min(f5, f7));
    }

    private static String[] n0(Configuration configuration) {
        return a1(configuration.getLocales().toLanguageTags(), ",");
    }

    public static int o(int i5, int i6, int i7) {
        return Math.max(i6, Math.min(i5, i7));
    }

    private static String o0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e5) {
            m.d("Util", "Failed to read system property " + str, e5);
            return null;
        }
    }

    public static long p(long j5, long j6, long j7) {
        return Math.max(j6, Math.min(j5, j7));
    }

    public static String p0(int i5) {
        switch (i5) {
            case -2:
                return "none";
            case BuildConfig.VERSION_CODE /* -1 */:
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
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return "camera motion";
            default:
                if (i5 < 10000) {
                    return "?";
                }
                return "custom (" + i5 + ")";
        }
    }

    public static <T> boolean q(SparseArray<T> sparseArray, int i5) {
        return sparseArray.indexOfKey(i5) >= 0;
    }

    public static byte[] q0(String str) {
        return str.getBytes(u5.d.c);
    }

    public static boolean r(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (c(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static boolean r0(K0.A a5) {
        if (a5 == null || !a5.k0(1)) {
            return false;
        }
        a5.m();
        return true;
    }

    public static <T> boolean s(SparseArray<T> sparseArray, SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2 == null;
        }
        if (sparseArray2 == null) {
            return false;
        }
        if (f3052a >= 31) {
            return sparseArray.contentEquals(sparseArray2);
        }
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i5 = 0; i5 < size; i5++) {
            if (!Objects.equals(sparseArray.valueAt(i5), sparseArray2.get(sparseArray.keyAt(i5)))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e A[RETURN] */
    public static boolean s0(K0.A a5) {
        boolean z4 = false;
        if (a5 == null) {
            return false;
        }
        int iQ = a5.Q();
        if (iQ != 1 || !a5.k0(2)) {
            if (iQ == 4 && a5.k0(4)) {
                a5.b0();
            }
            if (a5.k0(1)) {
                return z4;
            }
            a5.y();
            return true;
        }
        a5.t();
        z4 = true;
        if (a5.k0(1)) {
            return z4;
        }
        a5.y();
        return true;
    }

    public static <T> int t(SparseArray<T> sparseArray) {
        if (f3052a >= 31) {
            return sparseArray.contentHashCode();
        }
        int iKeyAt = 17;
        for (int i5 = 0; i5 < sparseArray.size(); i5++) {
            iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i5)) * 31) + Objects.hashCode(sparseArray.valueAt(i5));
        }
        return iKeyAt;
    }

    public static boolean t0(K0.A a5, boolean z4) {
        return Z0(a5, z4) ? s0(a5) : r0(a5);
    }

    public static int u(byte[] bArr, int i5, int i6, int i7) {
        while (i5 < i6) {
            int iB = y5.i.b(bArr[i5]);
            i7 = v(iB & 15, v(iB >> 4, i7));
            i5++;
        }
        return i7;
    }

    public static int u0(Uri uri) {
        int iV0;
        String scheme = uri.getScheme();
        if (scheme != null && u5.b.a("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iV0 = v0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iV0;
        }
        Matcher matcher = f3062k.matcher((CharSequence) C0574a.e(uri.getPath()));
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

    private static int v(int i5, int i6) {
        return (f3067p[(i5 ^ ((i6 >> 12) & 255)) & 255] ^ ((i6 << 4) & 65535)) & 65535;
    }

    public static int v0(String str) {
        String strE = u5.b.e(str);
        strE.getClass();
        switch (strE) {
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

    public static int w(byte[] bArr, int i5, int i6, int i7) {
        while (i5 < i6) {
            i7 = f3066o[((i7 >>> 24) ^ (bArr[i5] & 255)) & 255] ^ (i7 << 8);
            i5++;
        }
        return i7;
    }

    public static int w0(Uri uri, String str) {
        if (str == null) {
            return u0(uri);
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

    public static int x(byte[] bArr, int i5, int i6, int i7) {
        while (i5 < i6) {
            i7 = f3068q[i7 ^ (bArr[i5] & 255)];
            i5++;
        }
        return i7;
    }

    public static boolean x0(v vVar, v vVar2, Inflater inflater) {
        if (vVar.a() <= 0) {
            return false;
        }
        if (vVar2.b() < vVar.a()) {
            vVar2.c(vVar.a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(vVar.e(), vVar.f(), vVar.a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(vVar2.e(), iInflate, vVar2.b() - iInflate);
                if (inflater.finished()) {
                    vVar2.T(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == vVar2.b()) {
                        vVar2.c(vVar2.b() * 2);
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

    public static Handler y(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    public static String y0(int i5) {
        return Integer.toString(i5, 36);
    }

    public static Handler z() {
        return A(null);
    }

    public static boolean z0(Context context) {
        return f3052a >= 23 && context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    @EnsuresNonNull({"#1"})
    public static <T> T h(T t5) {
        return t5;
    }

    @EnsuresNonNull({"#1"})
    public static <T> T[] i(T[] tArr) {
        return tArr;
    }
}
