package h6;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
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
import androidx.preference.Preference;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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

/* JADX INFO: loaded from: classes13.dex */
public final class q0 {

    @Deprecated
    public static final int a;

    @Deprecated
    public static final String b;

    @Deprecated
    public static final String c;

    @Deprecated
    public static final String d;
    public static final String e;
    public static final byte[] f;
    public static final long[] g;
    private static final Pattern h;
    private static final Pattern i;
    private static final Pattern j;
    private static final Pattern k;
    private static HashMap<String, String> l;
    private static final String[] m;
    private static final String[] n;
    private static final int[] o;
    private static final int[] p;
    private static final int[] q;

    static {
        int i2 = Build.VERSION.SDK_INT;
        a = i2;
        String str = Build.DEVICE;
        b = str;
        String str2 = Build.MANUFACTURER;
        c = str2;
        String str3 = Build.MODEL;
        d = str3;
        e = str + ", " + str3 + ", " + str2 + ", " + i2;
        f = new byte[0];
        g = new long[0];
        h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?");
        i = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        j = Pattern.compile("%([A-Fa-f0-9]{2})");
        k = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        m = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        n = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        o = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        p = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        q = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, ApduCommand.APDU_DATA_MAX_LENGTH, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, androidx.recyclerview.widget.l.e.DEFAULT_DRAG_ANIMATION_DURATION, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, SignalFilter.MAX_RSSI, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, androidx.recyclerview.widget.l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 253, 244, 243};
    }

    public static Handler A(Handler.Callback callback) {
        return y((Looper) com.google.common.base.s.s(Looper.myLooper()), callback);
    }

    public static boolean A0(e6.z zVar, boolean z) {
        return r1(zVar, z) ? z0(zVar) : y0(zVar);
    }

    public static long A1(long j2) {
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? j2 : j2 / 1000;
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
        Matcher matcher = k.matcher((CharSequence) com.google.common.base.s.s(uri.getPath()));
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

    private static HashMap<String, String> D() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + m.length);
        int i2 = 0;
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
            String[] strArr = m;
            if (i2 >= strArr.length) {
                return map;
            }
            map.put(strArr[i2], strArr[i2 + 1]);
            i2 += 2;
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

    public static long E(long j2, int i2) {
        return m1(j2, i2, 1000000L, RoundingMode.UP);
    }

    public static boolean E0(c0 c0Var, c0 c0Var2, Inflater inflater) {
        if (c0Var.a() == 0) {
            return false;
        }
        if (c0Var2.b() < c0Var.a()) {
            c0Var2.d(c0Var.a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c0Var.f(), c0Var.g(), c0Var.a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(c0Var2.f(), iInflate, c0Var2.b() - iInflate);
                if (inflater.finished()) {
                    c0Var2.e0(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == c0Var2.b()) {
                        c0Var2.d(c0Var2.b() * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th2) {
                inflater.reset();
                throw th2;
            }
        }
    }

    public static Uri F(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return uri;
        }
        Matcher matcher = k.matcher(path);
        return (matcher.matches() && matcher.group(1) == null) ? Uri.withAppendedPath(uri, "Manifest") : uri;
    }

    public static String F0(int i2) {
        return Integer.toString(i2, 36);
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

    public static String I(byte[] bArr, int i2, int i3) {
        return new String(bArr, i2, i3, StandardCharsets.UTF_8);
    }

    public static boolean I0(int i2) {
        return i2 == 21 || i2 == 1342177280 || i2 == 22 || i2 == 1610612736 || i2 == 4;
    }

    public static int J(Context context) {
        int iGenerateAudioSessionId = f6.j.c(context).generateAudioSessionId();
        if (iGenerateAudioSessionId != -1) {
            return iGenerateAudioSessionId;
        }
        return 0;
    }

    public static boolean J0(int i2) {
        return i2 == 3 || i2 == 2 || i2 == 268435456 || i2 == 21 || i2 == 1342177280 || i2 == 22 || i2 == 1610612736 || i2 == 4;
    }

    public static int K(int i2) {
        if (i2 == 30) {
            return 34;
        }
        switch (i2) {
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
            case 9:
            case 10:
            case 11:
            case 12:
                return 28;
            default:
                switch (i2) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        switch (i2) {
                            case 20:
                                return 30;
                            case 21:
                            case 22:
                                return 31;
                            default:
                                return Preference.DEFAULT_ORDER;
                        }
                }
        }
    }

    public static boolean K0(Context context) {
        int i2 = Build.VERSION.SDK_INT;
        if (context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i2 == 30) {
            String str = Build.MODEL;
            if (com.google.common.base.c.a(str, "moto g(20)") || com.google.common.base.c.a(str, "rmx3231")) {
                return true;
            }
        }
        return i2 == 34 && com.google.common.base.c.a(Build.MODEL, "sm-x200");
    }

    public static AudioFormat L(int i2, int i3, int i4) {
        return new AudioFormat.Builder().setSampleRate(i2).setChannelMask(i3).setEncoding(i4).build();
    }

    public static boolean L0(int i2) {
        return i2 == 10 || i2 == 13;
    }

    @SuppressLint({"InlinedApi"})
    public static int M(int i2) {
        if (i2 == 10) {
            return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
        }
        if (i2 == 16) {
            return Build.VERSION.SDK_INT >= 32 ? 205215996 : 0;
        }
        if (i2 == 24) {
            return Build.VERSION.SDK_INT >= 32 ? 67108860 : 0;
        }
        switch (i2) {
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
                switch (i2) {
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

    public static String N(int i2) {
        if (i2 == 0) {
            return "undefined";
        }
        if (i2 == 1) {
            return "original";
        }
        if (i2 == 2) {
            return "depth-linear";
        }
        if (i2 == 3) {
            return "depth-inverse";
        }
        if (i2 == 4) {
            return "depth metadata";
        }
        throw new IllegalStateException("Unsupported auxiliary track type");
    }

    public static boolean N0() {
        String strF = com.google.common.base.c.f(Build.DEVICE);
        return strF.contains("emulator") || strF.contains("emu64a") || strF.contains("emu64x") || strF.contains("generic");
    }

    public static e6.z.b O(e6.z zVar, e6.z.b bVar) {
        boolean zIsPlayingAd = zVar.isPlayingAd();
        boolean zIsCurrentMediaItemSeekable = zVar.isCurrentMediaItemSeekable();
        boolean zHasPreviousMediaItem = zVar.hasPreviousMediaItem();
        boolean zHasNextMediaItem = zVar.hasNextMediaItem();
        boolean zIsCurrentMediaItemLive = zVar.isCurrentMediaItemLive();
        boolean zIsCurrentMediaItemDynamic = zVar.isCurrentMediaItemDynamic();
        boolean zQ = zVar.getCurrentTimeline().q();
        boolean z = false;
        e6.z.b.a aVarD = new e6.z.b.a().b(bVar).d(4, !zIsPlayingAd).d(5, zIsCurrentMediaItemSeekable && !zIsPlayingAd).d(6, zHasPreviousMediaItem && !zIsPlayingAd).d(7, !zQ && (zHasPreviousMediaItem || !zIsCurrentMediaItemLive || zIsCurrentMediaItemSeekable) && !zIsPlayingAd).d(8, zHasNextMediaItem && !zIsPlayingAd).d(9, !zQ && (zHasNextMediaItem || (zIsCurrentMediaItemLive && zIsCurrentMediaItemDynamic)) && !zIsPlayingAd).d(10, !zIsPlayingAd).d(11, zIsCurrentMediaItemSeekable && !zIsPlayingAd);
        if (zIsCurrentMediaItemSeekable && !zIsPlayingAd) {
            z = true;
        }
        return aVarD.d(12, z).e();
    }

    public static boolean O0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static int P(ByteBuffer byteBuffer, int i2) {
        int i3 = byteBuffer.getInt(i2);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i3 : Integer.reverseBytes(i3);
    }

    public static boolean P0(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    public static int Q(int i2) {
        if (i2 != 2) {
            if (i2 == 3) {
                return 1;
            }
            if (i2 != 4) {
                if (i2 != 21) {
                    if (i2 != 22) {
                        if (i2 != 268435456) {
                            if (i2 != 1342177280) {
                                if (i2 != 1610612736) {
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

    public static int Q0(int[] iArr, int i2) {
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (iArr[i3] == i2) {
                return i3;
            }
        }
        return -1;
    }

    public static byte[] R(String str) {
        return rb0.b.a().j().c(str);
    }

    public static boolean R0(c0 c0Var, c0 c0Var2, Inflater inflater) {
        return c0Var.a() > 0 && c0Var.q() == 120 && E0(c0Var, c0Var2, inflater);
    }

    public static int S(String str, int i2) {
        int i3 = 0;
        for (String str2 : u1(str)) {
            if (i2 == e6.v.m(str2)) {
                i3++;
            }
        }
        return i3;
    }

    private static String S0(String str) {
        int i2 = 0;
        while (true) {
            String[] strArr = n;
            if (i2 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i2])) {
                return strArr[i2 + 1] + str.substring(strArr[i2].length());
            }
            i2 += 2;
        }
    }

    public static String T(String str, int i2) {
        String[] strArrU1 = u1(str);
        if (strArrU1.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrU1) {
            if (i2 == e6.v.m(str2)) {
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

    public static <T> void T0(List<T> list, int i2, int i3, int i4) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i5 = (i3 - i2) - 1; i5 >= 0; i5--) {
            arrayDeque.addFirst(list.remove(i2 + i5));
        }
        list.addAll(Math.min(i4, list.size()), arrayDeque);
    }

    public static String U(String str, int i2) {
        String[] strArrU1 = u1(str);
        if (strArrU1.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrU1) {
            if (i2 != e6.v.m(str2)) {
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

    public static long U0(long j2) {
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? j2 : j2 * 1000;
    }

    public static String V(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return com.google.common.base.c.h(networkCountryIso);
            }
        }
        return com.google.common.base.c.h(Locale.getDefault().getCountry());
    }

    public static ExecutorService V0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: h6.o0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return q0.b(str, runnable);
            }
        });
    }

    public static Point W(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            display = ((WindowManager) com.google.common.base.s.s((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return X(context, display);
    }

    public static ScheduledExecutorService W0(final String str) {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: h6.p0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return q0.a(str, runnable);
            }
        });
    }

    public static Point X(Context context, Display display) {
        if (display.getDisplayId() == 0 && O0(context)) {
            String strV0 = v0("vendor.display-size");
            if (!TextUtils.isEmpty(strV0)) {
                try {
                    String[] strArrS1 = s1(strV0.trim(), "x");
                    if (strArrS1.length == 2) {
                        int i2 = Integer.parseInt(strArrS1[0]);
                        int i3 = Integer.parseInt(strArrS1[1]);
                        if (i2 > 0 && i3 > 0) {
                            return new Point(i2, i3);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                t.c("Util", "Invalid display size: " + strV0);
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
        String str2 = t1(strF, "-")[0];
        if (l == null) {
            l = D();
        }
        String str3 = l.get(str2);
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

    public static <T> T[] Y0(T[] tArr, T t) {
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length + 1);
        objArrCopyOf[tArr.length] = t;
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

    public static <T> T[] a1(T[] tArr, int i2) {
        com.google.common.base.s.d(i2 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i2);
    }

    public static /* synthetic */ Thread b(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    public static Drawable b0(Context context, Resources resources, int i2) {
        return resources.getDrawable(i2, context.getTheme());
    }

    public static <T> T[] b1(T[] tArr, int i2, int i3) {
        com.google.common.base.s.d(i2 >= 0);
        com.google.common.base.s.d(i3 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i2, i3);
    }

    public static long c(long j2, long j3, long j4) {
        long jD = sb0.e.d(j2, j3);
        return ((jD != Long.MIN_VALUE || j2 + j3 == Long.MIN_VALUE) && (jD != Long.MAX_VALUE || j2 + j3 == Long.MAX_VALUE)) ? jD : j4;
    }

    public static int c0(int i2) {
        if (i2 == 2 || i2 == 4) {
            return 6005;
        }
        if (i2 == 10) {
            return 6004;
        }
        if (i2 == 7) {
            return 6005;
        }
        if (i2 == 8) {
            return 6003;
        }
        switch (i2) {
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
                switch (i2) {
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

    public static long c1(String str) throws e6.w {
        Matcher matcher = h.matcher(str);
        if (!matcher.matches()) {
            throw e6.w.a("Invalid date/time format: " + str, null);
        }
        int i2 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            int i3 = Integer.parseInt(matcher.group(12)) * 60;
            String strGroup = matcher.group(13);
            if (strGroup != null) {
                i3 += Integer.parseInt(strGroup);
            }
            i2 = i3;
            if ("-".equals(matcher.group(11))) {
                i2 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i2 != 0 ? timeInMillis - (((long) i2) * 60000) : timeInMillis;
    }

    public static int d(long[] jArr, long j2, boolean z, boolean z2) {
        int i2;
        int i3;
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            i3 = ~iBinarySearch;
        } else {
            while (true) {
                i2 = iBinarySearch + 1;
                if (i2 >= jArr.length || jArr[i2] != j2) {
                    break;
                }
                iBinarySearch = i2;
            }
            i3 = z ? iBinarySearch : i2;
        }
        return z2 ? Math.min(jArr.length - 1, i3) : i3;
    }

    public static int d0(String str) {
        String[] strArrS1;
        int length;
        int i2 = 0;
        if (str == null || (length = (strArrS1 = s1(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrS1[length - 1];
        boolean z = length >= 3 && "neg".equals(strArrS1[length - 2]);
        try {
            i2 = Integer.parseInt((String) com.google.common.base.s.s(str2));
            if (z) {
                return -i2;
            }
        } catch (NumberFormatException unused) {
        }
        return i2;
    }

    public static long d1(String str) {
        Matcher matcher = i.matcher(str);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d2 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d3 = d2 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d4 = d3 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d5 = d4 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d10 = d5 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j2 = (long) ((d10 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j2 : j2;
    }

    public static int e(u uVar, long j2, boolean z, boolean z2) {
        int i2;
        int iD = uVar.d() - 1;
        int i3 = 0;
        while (i3 <= iD) {
            int i4 = (i3 + iD) >>> 1;
            if (uVar.c(i4) < j2) {
                i3 = i4 + 1;
            } else {
                iD = i4 - 1;
            }
        }
        if (z && (i2 = iD + 1) < uVar.d() && uVar.c(i2) == j2) {
            return i2;
        }
        if (z2 && iD == -1) {
            return 0;
        }
        return iD;
    }

    public static String e0(int i2) {
        if (i2 == 0) {
            return "NO";
        }
        if (i2 == 1) {
            return "NO_UNSUPPORTED_SUBTYPE";
        }
        if (i2 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i2 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i2 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    public static int e1(long j2, long j3) {
        long jE = sb0.e.e(j2, 100L);
        return com.google.common.primitives.g.o((jE == Long.MAX_VALUE || jE == Long.MIN_VALUE) ? j2 / (j3 / 100) : jE / j3);
    }

    public static <T extends Comparable<? super T>> int f(List<? extends Comparable<? super T>> list, T t, boolean z, boolean z2) {
        int i2;
        int i3;
        int iBinarySearch = Collections.binarySearch(list, t);
        if (iBinarySearch < 0) {
            i3 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i2 = iBinarySearch - 1;
                if (i2 < 0 || list.get(i2).compareTo(t) != 0) {
                    break;
                }
                iBinarySearch = i2;
            }
            i3 = z ? iBinarySearch : i2;
        }
        return z2 ? Math.max(0, i3) : i3;
    }

    public static int f0(ByteBuffer byteBuffer, int i2) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byte b2 = byteBuffer.get(byteOrderOrder == byteOrder ? i2 : i2 + 2);
        byte b3 = byteBuffer.get(i2 + 1);
        if (byteBuffer.order() == byteOrder) {
            i2 += 2;
        }
        return (((byteBuffer.get(i2) << 8) & 65280) | (((b2 << 24) & (-16777216)) | ((b3 << 16) & 16711680))) >> 8;
    }

    public static boolean f1(Handler handler, Runnable runnable) {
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

    public static int g(int[] iArr, int i2, boolean z, boolean z2) {
        int i3;
        int i4;
        int iBinarySearch = Arrays.binarySearch(iArr, i2);
        if (iBinarySearch < 0) {
            i4 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i3 = iBinarySearch - 1;
                if (i3 < 0 || iArr[i3] != i2) {
                    break;
                }
                iBinarySearch = i3;
            }
            i4 = z ? iBinarySearch : i3;
        }
        return z2 ? Math.max(0, i4) : i4;
    }

    public static String g0(Locale locale) {
        return locale.toLanguageTag();
    }

    public static void g1(ByteBuffer byteBuffer, int i2) {
        com.google.common.base.s.l(((-16777216) & i2) == 0 || (i2 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i2));
        com.google.common.base.s.d(byteBuffer.remaining() >= 3);
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byteBuffer.put((byte) (byteOrderOrder == byteOrder ? (i2 & 16711680) >> 16 : i2 & ApduCommand.APDU_DATA_MAX_LENGTH)).put((byte) ((65280 & i2) >> 8)).put((byte) (byteBuffer.order() == byteOrder ? i2 & ApduCommand.APDU_DATA_MAX_LENGTH : (i2 & 16711680) >> 16));
    }

    public static int h(long[] jArr, long j2, boolean z, boolean z2) {
        int i2;
        int i3;
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            i3 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i2 = iBinarySearch - 1;
                if (i2 < 0 || jArr[i2] != j2) {
                    break;
                }
                iBinarySearch = i2;
            }
            i3 = z ? iBinarySearch : i2;
        }
        return z2 ? Math.max(0, i3) : i3;
    }

    public static int h0(Context context) {
        return K0(context) ? 1 : 5;
    }

    public static <T> void h1(List<T> list, int i2, int i3) {
        if (i2 < 0 || i3 > list.size() || i2 > i3) {
            throw new IllegalArgumentException();
        }
        if (i2 != i3) {
            list.subList(i2, i3).clear();
        }
    }

    public static <T> T i(T t) {
        return t;
    }

    public static long i0(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 * ((double) f2));
    }

    public static long i1(long j2, int i2) {
        return m1(j2, 1000000L, i2, RoundingMode.DOWN);
    }

    public static <T> T[] j(T[] tArr) {
        return tArr;
    }

    public static long j0(long j2) {
        return j2 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j2;
    }

    public static long j1(long j2, long j3, long j4) {
        return m1(j2, j3, j4, RoundingMode.DOWN);
    }

    public static int k(int i2, int i3) {
        return ((i2 + i3) - 1) / i3;
    }

    public static int k0(int i2) {
        return l0(i2, ByteOrder.LITTLE_ENDIAN);
    }

    public static long[] k1(List<Long> list, long j2, long j3) {
        return o1(list, j2, j3, RoundingMode.DOWN);
    }

    public static long l(long j2, long j3) {
        return ((j2 + j3) - 1) / j3;
    }

    public static int l0(int i2, ByteOrder byteOrder) {
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i2 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i2 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    public static void l1(long[] jArr, long j2, long j3) {
        p1(jArr, j2, j3, RoundingMode.DOWN);
    }

    public static void m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static androidx.media3.common.a m0(int i2, int i3, int i4) {
        return new androidx.media3.common.a.b().y0("audio/raw").T(i3).z0(i4).s0(i2).P();
    }

    public static long m1(long j2, long j3, long j4, RoundingMode roundingMode) {
        if (j2 == 0 || j3 == 0) {
            return 0L;
        }
        if (j4 >= j3 && j4 % j3 == 0) {
            return sb0.e.b(j2, sb0.e.b(j4, j3, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j4 < j3 && j3 % j4 == 0) {
            return sb0.e.e(j2, sb0.e.b(j3, j4, RoundingMode.UNNECESSARY));
        }
        if (j4 < j2 || j4 % j2 != 0) {
            return (j4 >= j2 || j2 % j4 != 0) ? n1(j2, j3, j4, roundingMode) : sb0.e.e(j3, sb0.e.b(j2, j4, RoundingMode.UNNECESSARY));
        }
        return sb0.e.b(j3, sb0.e.b(j4, j2, RoundingMode.UNNECESSARY), roundingMode);
    }

    public static float n(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f2, f4));
    }

    public static int n0(int i2, int i3) {
        return Q(i2) * i3;
    }

    private static long n1(long j2, long j3, long j4, RoundingMode roundingMode) {
        long jE = sb0.e.e(j2, j3);
        if (jE != Long.MAX_VALUE && jE != Long.MIN_VALUE) {
            return sb0.e.b(jE, j4, roundingMode);
        }
        long jC = sb0.e.c(Math.abs(j3), Math.abs(j4));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jB = sb0.e.b(j3, jC, roundingMode2);
        long jB2 = sb0.e.b(j4, jC, roundingMode2);
        long jC2 = sb0.e.c(Math.abs(j2), Math.abs(jB2));
        long jB3 = sb0.e.b(j2, jC2, roundingMode2);
        long jB4 = sb0.e.b(jB2, jC2, roundingMode2);
        long jE2 = sb0.e.e(jB3, jB);
        if (jE2 != Long.MAX_VALUE && jE2 != Long.MIN_VALUE) {
            return sb0.e.b(jE2, jB4, roundingMode);
        }
        double d2 = jB3 * (jB / jB4);
        if (d2 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d2 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return sb0.b.f(d2, roundingMode);
    }

    public static int o(int i2, int i3, int i4) {
        return Math.max(i3, Math.min(i2, i4));
    }

    public static long o0(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 / ((double) f2));
    }

    public static long[] o1(List<Long> list, long j2, long j3, RoundingMode roundingMode) {
        long j4 = j2;
        long j5 = j3;
        RoundingMode roundingMode2 = roundingMode;
        int size = list.size();
        long[] jArr = new long[size];
        if (j4 != 0) {
            int i2 = 0;
            if (j5 >= j4 && j5 % j4 == 0) {
                long jB = sb0.e.b(j5, j4, RoundingMode.UNNECESSARY);
                while (i2 < size) {
                    jArr[i2] = sb0.e.b(list.get(i2).longValue(), jB, roundingMode2);
                    i2++;
                }
            } else if (j5 >= j4 || j4 % j5 != 0) {
                int i3 = 0;
                while (i3 < size) {
                    long jLongValue = list.get(i3).longValue();
                    if (jLongValue != 0) {
                        if (j5 >= jLongValue && j5 % jLongValue == 0) {
                            jArr[i3] = sb0.e.b(j4, sb0.e.b(j5, jLongValue, RoundingMode.UNNECESSARY), roundingMode2);
                        } else if (j5 >= jLongValue || jLongValue % j5 != 0) {
                            jArr[i3] = n1(jLongValue, j4, j5, roundingMode2);
                        } else {
                            jArr[i3] = sb0.e.e(j4, sb0.e.b(jLongValue, j5, RoundingMode.UNNECESSARY));
                        }
                    }
                    i3++;
                    j4 = j2;
                    j5 = j3;
                    roundingMode2 = roundingMode;
                }
            } else {
                long jB2 = sb0.e.b(j4, j5, RoundingMode.UNNECESSARY);
                while (i2 < size) {
                    jArr[i2] = sb0.e.e(list.get(i2).longValue(), jB2);
                    i2++;
                }
            }
        }
        return jArr;
    }

    public static long p(long j2, long j3, long j4) {
        return Math.max(j3, Math.min(j2, j4));
    }

    public static List<String> p0(int i2) {
        ArrayList arrayList = new ArrayList();
        if ((i2 & 1) != 0) {
            arrayList.add("main");
        }
        if ((i2 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i2 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i2 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i2 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i2 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i2 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i2 & 128) != 0) {
            arrayList.add("subtitle");
        }
        if ((i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
            arrayList.add("sign");
        }
        if ((i2 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i2 & 1024) != 0) {
            arrayList.add("describes-music");
        }
        if ((i2 & RecyclerView.n.FLAG_MOVED) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i2 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i2 & 8192) != 0) {
            arrayList.add("easy-read");
        }
        if ((i2 & 16384) != 0) {
            arrayList.add("trick-play");
        }
        if ((i2 & 32768) != 0) {
            arrayList.add("auxiliary");
        }
        return arrayList;
    }

    public static void p1(long[] jArr, long j2, long j3, RoundingMode roundingMode) {
        if (j2 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i2 = 0;
        if (j3 >= j2 && j3 % j2 == 0) {
            long jB = sb0.e.b(j3, j2, RoundingMode.UNNECESSARY);
            while (i2 < jArr.length) {
                jArr[i2] = sb0.e.b(jArr[i2], jB, roundingMode);
                i2++;
            }
            return;
        }
        if (j3 < j2 && j2 % j3 == 0) {
            long jB2 = sb0.e.b(j2, j3, RoundingMode.UNNECESSARY);
            while (i2 < jArr.length) {
                jArr[i2] = sb0.e.e(jArr[i2], jB2);
                i2++;
            }
            return;
        }
        for (int i3 = 0; i3 < jArr.length; i3++) {
            long j4 = jArr[i3];
            if (j4 != 0) {
                if (j3 >= j4 && j3 % j4 == 0) {
                    jArr[i3] = sb0.e.b(j2, sb0.e.b(j3, j4, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j3 >= j4 || j4 % j3 != 0) {
                    jArr[i3] = n1(j4, j2, j3, roundingMode);
                } else {
                    jArr[i3] = sb0.e.e(j2, sb0.e.b(j4, j3, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    public static <T> boolean q(SparseArray<T> sparseArray, int i2) {
        return sparseArray.indexOfKey(i2) >= 0;
    }

    public static List<String> q0(int i2) {
        ArrayList arrayList = new ArrayList();
        if ((i2 & 4) != 0) {
            arrayList.add("auto");
        }
        if ((i2 & 1) != 0) {
            arrayList.add("default");
        }
        if ((i2 & 2) != 0) {
            arrayList.add("forced");
        }
        return arrayList;
    }

    public static boolean q1(e6.z zVar) {
        if (zVar == null || !zVar.isCommandAvailable(1)) {
            return false;
        }
        return (zVar.isCommandAvailable(17) && zVar.getCurrentTimeline().q()) ? false : true;
    }

    public static boolean r(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (Objects.equals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static String r0(StringBuilder sb, Formatter formatter, long j2) {
        if (j2 == -9223372036854775807L) {
            j2 = 0;
        }
        String str = j2 < 0 ? "-" : ResidentOffersDataFactory.EMPTY_STRING;
        long jAbs = (Math.abs(j2) + 500) / 1000;
        long j3 = jAbs % 60;
        long j4 = (jAbs / 60) % 60;
        long j5 = jAbs / 3600;
        sb.setLength(0);
        return j5 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j4), Long.valueOf(j3)).toString();
    }

    public static boolean r1(e6.z zVar, boolean z) {
        return zVar == null || !zVar.getPlayWhenReady() || zVar.getPlaybackState() == 1 || zVar.getPlaybackState() == 4 || !(!z || zVar.getPlaybackSuppressionReason() == 0 || zVar.getPlaybackSuppressionReason() == 4);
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
        for (int i2 = 0; i2 < size; i2++) {
            if (!Objects.equals(sparseArray.valueAt(i2), sparseArray2.get(sparseArray.keyAt(i2)))) {
                return false;
            }
        }
        return true;
    }

    public static String[] s0() {
        String[] strArrT0 = t0();
        for (int i2 = 0; i2 < strArrT0.length; i2++) {
            strArrT0[i2] = X0(strArrT0[i2]);
        }
        return strArrT0;
    }

    public static String[] s1(String str, String str2) {
        return str.split(str2, -1);
    }

    public static <T> int t(SparseArray<T> sparseArray) {
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentHashCode();
        }
        int iKeyAt = 17;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i2)) * 31) + Objects.hashCode(sparseArray.valueAt(i2));
        }
        return iKeyAt;
    }

    private static String[] t0() {
        return u0(Resources.getSystem().getConfiguration());
    }

    public static String[] t1(String str, String str2) {
        return str.split(str2, 2);
    }

    public static int u(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            int iB = com.google.common.primitives.k.b(bArr[i2]);
            i4 = v(iB & 15, v(iB >> 4, i4));
            i2++;
        }
        return i4;
    }

    private static String[] u0(Configuration configuration) {
        return s1(configuration.getLocales().toLanguageTags(), ",");
    }

    public static String[] u1(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : s1(str.trim(), "(\\s*,\\s*)");
    }

    private static int v(int i2, int i3) {
        return (p[(i2 ^ ((i3 >> 12) & ApduCommand.APDU_DATA_MAX_LENGTH)) & ApduCommand.APDU_DATA_MAX_LENGTH] ^ ((i3 << 4) & 65535)) & 65535;
    }

    private static String v0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e2) {
            t.d("Util", "Failed to read system property " + str, e2);
            return null;
        }
    }

    public static long v1(long j2, long j3, long j4) {
        long jF = sb0.e.f(j2, j3);
        return ((jF != Long.MIN_VALUE || j2 - j3 == Long.MIN_VALUE) && (jF != Long.MAX_VALUE || j2 - j3 == Long.MAX_VALUE)) ? jF : j4;
    }

    public static int w(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            i4 = o[((i4 >>> 24) ^ (bArr[i2] & ApduCommand.APDU_DATA_MAX_LENGTH)) & ApduCommand.APDU_DATA_MAX_LENGTH] ^ (i4 << 8);
            i2++;
        }
        return i4;
    }

    public static String w0(int i2) {
        switch (i2) {
            case androidx.viewpager.widget.a.POSITION_NONE /* -2 */:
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
                if (i2 < 10000) {
                    return "?";
                }
                return "custom (" + i2 + ")";
        }
    }

    public static String w1(int i2) {
        return new String(com.google.common.primitives.g.q(i2), StandardCharsets.US_ASCII);
    }

    public static int x(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            i4 = q[i4 ^ (bArr[i2] & ApduCommand.APDU_DATA_MAX_LENGTH)];
            i2++;
        }
        return i4;
    }

    public static byte[] x0(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    public static String x1(byte[] bArr) {
        return rb0.b.a().k().f(bArr);
    }

    public static Handler y(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    public static boolean y0(e6.z zVar) {
        if (zVar == null || !zVar.isCommandAvailable(1)) {
            return false;
        }
        zVar.pause();
        return true;
    }

    public static long y1(int i2, int i3) {
        return z1(i3) | (z1(i2) << 32);
    }

    public static Handler z() {
        return A(null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e A[RETURN] */
    public static boolean z0(e6.z zVar) {
        boolean z = false;
        if (zVar == null) {
            return false;
        }
        int playbackState = zVar.getPlaybackState();
        if (playbackState != 1 || !zVar.isCommandAvailable(2)) {
            if (playbackState == 4 && zVar.isCommandAvailable(4)) {
                zVar.seekToDefaultPosition();
            }
            if (zVar.isCommandAvailable(1)) {
                return z;
            }
            zVar.play();
            return true;
        }
        zVar.prepare();
        z = true;
        if (zVar.isCommandAvailable(1)) {
            return z;
        }
        zVar.play();
        return true;
    }

    public static long z1(int i2) {
        return ((long) i2) & 4294967295L;
    }
}
