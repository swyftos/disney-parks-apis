package YU;

import JbE.Iqe.TmH;
import NXF.Ltn.FpA.QfN;
import TUd.PBz.EOR.JGk;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.fingerprint.FingerprintManager;
import android.os.BatteryManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import androidx.biometric.BiometricManager;
import androidx.core.content.ContextCompat;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class Y {
    static String AOJIGg = null;
    static String FGYiKQ = null;
    static String FJajvu = null;
    static String UZHefS = null;
    static String VKIbUq = null;
    static String VktYYG = null;
    public static int WWm = 8214;
    static String XCcnCi;
    static String XHOXxM;
    static String XnjFEA;
    static JGk eKATmn;
    static String emSIjU;

    /* JADX INFO: Incorrect field signature: Llong; */
    static String evcHnM;
    static String hklkZU;
    static String hlWPBZ;
    static String hqfGtY;
    static TmH hvXwVY;
    static String hwADFR;
    static QfN ifhPUp;
    static String ihciqg;
    static String ijkXpA;
    static String qRXNli;
    static String vcsUkg;
    static String wKKKtf;
    static String xMuMSm;

    static {
        Fqg(false);
    }

    Y() {
    }

    public static /* synthetic */ void Fqg(boolean z) {
        if (z) {
            Fqg(false);
        }
        ifhPUp = CircleProgressBar.zw("xf|jAL^DODTzt{PL^XL^AS");
        VKIbUq = CircleProgressBar.zw("xk{}B@HtKE");
        XHOXxM = CircleProgressBar.zw("pci");
        hklkZU = CircleProgressBar.zw("}`ynXEX\u0006CSCw");
        vcsUkg = CircleProgressBar.zw("pj1iA\\X_GS\u000eojQEJDJ\u0016pKSYISEUKfYATsGZbZ@\u007f\u007fp`nJ");
        emSIjU = CircleProgressBar.zw("{dk{H[UFCOAxcV");
        FGYiKQ = CircleProgressBar.zw("xw|gD]IHVTRz");
        VktYYG = CircleProgressBar.zw("xw|gD]IHVTRz<\u0004");
        eKATmn = CircleProgressBar.zw("zdk/\u0002Y^DA\u000eCosMLEE");
        qRXNli = CircleProgressBar.zw("xk{}B@HS\fCIpkAVQCZ\u0016uGRQ^FCYL{TZR}Lz");
        hvXwVY = CircleProgressBar.zw("\u007flqhH[\\YKOT");
        hwADFR = CircleProgressBar.zw("impaH");
        ijkXpA = CircleProgressBar.zw("5p~jCM\u0000");
        AOJIGg = CircleProgressBar.zw("Xn~bL@\fioqs[M\u000b\u0016\r\u001a\u0017\f\u0017\u0006|R_@^YK\r\u0015");
        UZHefS = CircleProgressBar.zw("^`k{DGK\u000bQXSkcI\u0002JD_WEC\\HR]_");
        XnjFEA = CircleProgressBar.zw("J|l{HDeEDNlvuPGMOK");
        hqfGtY = CircleProgressBar.zw("xuoYH[_BMO\u0000");
        evcHnM = CircleProgressBar.zw("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE");
        FJajvu = CircleProgressBar.zw("vwx!LYMHJD\u000e|iVFL\\X\u0016tAOXTDP`CCR]]");
        hlWPBZ = CircleProgressBar.zw("xa}PHGMINDD");
        xMuMSm = CircleProgressBar.zw("xk{}B@H\u0005RDRroWQJEW\u0016b}xcy{~}jbg}p");
        wKKKtf = CircleProgressBar.zw("44");
        XCcnCi = CircleProgressBar.zw("zjr!LBMFCH\u000emcEAW\u0004kvvE\\QZ[S]_{ZPFvL");
        ihciqg = CircleProgressBar.zw("\"%");
    }

    private Pair<Boolean, Integer> UlOkSJ(Application application) {
        BatteryManager batteryManager = (BatteryManager) application.getSystemService(emSIjU);
        return new Pair<>(Boolean.valueOf(batteryManager.isCharging()), Integer.valueOf(batteryManager.getIntProperty(4)));
    }

    private boolean UwxQrv(Context context) {
        return context.getResources().getConfiguration().keyboard != 1;
    }

    private int XLQFOc(Application application) {
        ContentResolver contentResolver = application.getContentResolver();
        QfN qfN = ifhPUp;
        if (WWm > 8213) {
            return Settings.System.getInt(contentResolver, qfN, 0) == 1 ? 1 : 0;
        }
        while (WWm + 26 != 35) {
        }
        while (true) {
            WWm = (WWm ^ 3383) % 15;
        }
    }

    static int adbStatus(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), hlWPBZ, 0);
    }

    private int ejrmmb(Application application) {
        if (application.getResources().getConfiguration().orientation == 1) {
            return 1;
        }
        return application.getResources().getConfiguration().orientation == 2 ? 2 : -1;
    }

    static String getAndroidId(Application application) {
        return Settings.Secure.getString(application.getContentResolver(), VKIbUq);
    }

    static String getUserAgent() {
        return AOJIGg + Build.VERSION.RELEASE + ihciqg + Build.MANUFACTURER + ihciqg + Build.MODEL + ihciqg + Locale.getDefault().getLanguage() + ")";
    }

    public String getAppVersion(Application application) {
        String str = wKKKtf;
        try {
            PackageInfo packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
            str = packageInfo.versionName + " " + packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        O.i(XnjFEA, hqfGtY + str, new Throwable[0]);
        return str;
    }

    public String getCPUArchitecture() {
        String line;
        try {
            Process processExec = Runtime.getRuntime().exec((String) eKATmn);
            processExec.waitFor();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    return line;
                }
            } while (!line.contains(FGYiKQ));
            return line.split(VktYYG)[1];
        } catch (Exception e) {
            UB.logException(e);
            return hklkZU;
        }
    }

    public String getInfo(Application application) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        O.i(XnjFEA, UZHefS, new Throwable[0]);
        String str14 = wKKKtf;
        if (application == null) {
            return str14;
        }
        application.getPackageManager();
        DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        Pair<Boolean, Integer> pairUlOkSJ = UlOkSJ(application);
        int iEjrmmb = ejrmmb(application);
        String language = Locale.getDefault().getLanguage();
        String str15 = Build.VERSION.RELEASE;
        int iXLQFOc = XLQFOc(application);
        String str16 = Build.MODEL;
        String str17 = Build.BOOTLOADER;
        int i3 = Build.VERSION.SDK_INT;
        String str18 = Build.HARDWARE;
        String str19 = wKKKtf;
        String packageName = application.getPackageName();
        String str20 = wKKKtf;
        String androidId = getAndroidId(application);
        boolean zUwxQrv = UwxQrv(application);
        int iAdbStatus = adbStatus(application);
        String str21 = wKKKtf;
        try {
            str = Build.VERSION.CODENAME;
            try {
                str2 = Build.VERSION.INCREMENTAL;
                try {
                    str3 = Build.MANUFACTURER;
                    try {
                        str4 = Build.PRODUCT;
                        try {
                            str5 = Build.TAGS;
                            try {
                                str6 = Build.TYPE;
                                try {
                                    str7 = Build.USER;
                                    try {
                                        str8 = Build.DISPLAY;
                                        try {
                                            str9 = Build.BOARD;
                                            try {
                                                str10 = Build.BRAND;
                                                try {
                                                    str11 = Build.DEVICE;
                                                    try {
                                                        str12 = Build.FINGERPRINT;
                                                        try {
                                                            str13 = Build.HOST;
                                                            try {
                                                                str21 = Build.ID;
                                                            } catch (Exception unused) {
                                                            }
                                                        } catch (Exception unused2) {
                                                            str13 = str21;
                                                        }
                                                    } catch (Exception unused3) {
                                                        str12 = str21;
                                                        str13 = str12;
                                                    }
                                                } catch (Exception unused4) {
                                                    str11 = str21;
                                                    str12 = str11;
                                                    str13 = str12;
                                                    return str14 + ijkXpA + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + i + AnalyticsConstants.ANALYTICS_DELIMITER + i2 + AnalyticsConstants.ANALYTICS_DELIMITER + (((Boolean) pairUlOkSJ.first).booleanValue() ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + pairUlOkSJ.second + AnalyticsConstants.ANALYTICS_DELIMITER + iEjrmmb + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(language) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str15) + AnalyticsConstants.ANALYTICS_DELIMITER + iXLQFOc + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str16) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str17) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str18) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str19) + AnalyticsConstants.ANALYTICS_DELIMITER + packageName + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str20) + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + androidId + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + (zUwxQrv ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + iAdbStatus + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str2) + AnalyticsConstants.ANALYTICS_DELIMITER + i3 + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str3) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str4) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str5) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str6) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str7) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str8) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str9) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str10) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str11) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str12) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str13) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str21);
                                                }
                                            } catch (Exception unused5) {
                                                str10 = str21;
                                                str11 = str10;
                                                str12 = str11;
                                                str13 = str12;
                                                return str14 + ijkXpA + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + i + AnalyticsConstants.ANALYTICS_DELIMITER + i2 + AnalyticsConstants.ANALYTICS_DELIMITER + (((Boolean) pairUlOkSJ.first).booleanValue() ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + pairUlOkSJ.second + AnalyticsConstants.ANALYTICS_DELIMITER + iEjrmmb + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(language) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str15) + AnalyticsConstants.ANALYTICS_DELIMITER + iXLQFOc + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str16) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str17) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str18) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str19) + AnalyticsConstants.ANALYTICS_DELIMITER + packageName + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str20) + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + androidId + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + (zUwxQrv ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + iAdbStatus + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str2) + AnalyticsConstants.ANALYTICS_DELIMITER + i3 + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str3) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str4) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str5) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str6) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str7) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str8) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str9) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str10) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str11) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str12) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str13) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str21);
                                            }
                                        } catch (Exception unused6) {
                                            str9 = str21;
                                            str10 = str9;
                                            str11 = str10;
                                            str12 = str11;
                                            str13 = str12;
                                            return str14 + ijkXpA + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + i + AnalyticsConstants.ANALYTICS_DELIMITER + i2 + AnalyticsConstants.ANALYTICS_DELIMITER + (((Boolean) pairUlOkSJ.first).booleanValue() ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + pairUlOkSJ.second + AnalyticsConstants.ANALYTICS_DELIMITER + iEjrmmb + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(language) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str15) + AnalyticsConstants.ANALYTICS_DELIMITER + iXLQFOc + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str16) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str17) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str18) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str19) + AnalyticsConstants.ANALYTICS_DELIMITER + packageName + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str20) + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + androidId + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + (zUwxQrv ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + iAdbStatus + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str2) + AnalyticsConstants.ANALYTICS_DELIMITER + i3 + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str3) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str4) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str5) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str6) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str7) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str8) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str9) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str10) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str11) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str12) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str13) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str21);
                                        }
                                    } catch (Exception unused7) {
                                        str8 = str21;
                                        str9 = str8;
                                        str10 = str9;
                                        str11 = str10;
                                        str12 = str11;
                                        str13 = str12;
                                        return str14 + ijkXpA + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + i + AnalyticsConstants.ANALYTICS_DELIMITER + i2 + AnalyticsConstants.ANALYTICS_DELIMITER + (((Boolean) pairUlOkSJ.first).booleanValue() ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + pairUlOkSJ.second + AnalyticsConstants.ANALYTICS_DELIMITER + iEjrmmb + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(language) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str15) + AnalyticsConstants.ANALYTICS_DELIMITER + iXLQFOc + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str16) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str17) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str18) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str19) + AnalyticsConstants.ANALYTICS_DELIMITER + packageName + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str20) + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + androidId + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + (zUwxQrv ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + iAdbStatus + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str2) + AnalyticsConstants.ANALYTICS_DELIMITER + i3 + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str3) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str4) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str5) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str6) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str7) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str8) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str9) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str10) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str11) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str12) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str13) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str21);
                                    }
                                } catch (Exception unused8) {
                                    str7 = str21;
                                    str8 = str7;
                                    str9 = str8;
                                    str10 = str9;
                                    str11 = str10;
                                    str12 = str11;
                                    str13 = str12;
                                    return str14 + ijkXpA + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + i + AnalyticsConstants.ANALYTICS_DELIMITER + i2 + AnalyticsConstants.ANALYTICS_DELIMITER + (((Boolean) pairUlOkSJ.first).booleanValue() ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + pairUlOkSJ.second + AnalyticsConstants.ANALYTICS_DELIMITER + iEjrmmb + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(language) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str15) + AnalyticsConstants.ANALYTICS_DELIMITER + iXLQFOc + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str16) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str17) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str18) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str19) + AnalyticsConstants.ANALYTICS_DELIMITER + packageName + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str20) + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + androidId + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + (zUwxQrv ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + iAdbStatus + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str2) + AnalyticsConstants.ANALYTICS_DELIMITER + i3 + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str3) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str4) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str5) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str6) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str7) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str8) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str9) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str10) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str11) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str12) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str13) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str21);
                                }
                            } catch (Exception unused9) {
                                str6 = str21;
                                str7 = str6;
                                str8 = str7;
                                str9 = str8;
                                str10 = str9;
                                str11 = str10;
                                str12 = str11;
                                str13 = str12;
                                return str14 + ijkXpA + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + i + AnalyticsConstants.ANALYTICS_DELIMITER + i2 + AnalyticsConstants.ANALYTICS_DELIMITER + (((Boolean) pairUlOkSJ.first).booleanValue() ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + pairUlOkSJ.second + AnalyticsConstants.ANALYTICS_DELIMITER + iEjrmmb + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(language) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str15) + AnalyticsConstants.ANALYTICS_DELIMITER + iXLQFOc + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str16) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str17) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str18) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str19) + AnalyticsConstants.ANALYTICS_DELIMITER + packageName + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str20) + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + androidId + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + (zUwxQrv ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + iAdbStatus + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str2) + AnalyticsConstants.ANALYTICS_DELIMITER + i3 + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str3) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str4) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str5) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str6) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str7) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str8) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str9) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str10) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str11) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str12) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str13) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str21);
                            }
                        } catch (Exception unused10) {
                            str5 = str21;
                            str6 = str5;
                            str7 = str6;
                            str8 = str7;
                            str9 = str8;
                            str10 = str9;
                            str11 = str10;
                            str12 = str11;
                            str13 = str12;
                            return str14 + ijkXpA + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + i + AnalyticsConstants.ANALYTICS_DELIMITER + i2 + AnalyticsConstants.ANALYTICS_DELIMITER + (((Boolean) pairUlOkSJ.first).booleanValue() ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + pairUlOkSJ.second + AnalyticsConstants.ANALYTICS_DELIMITER + iEjrmmb + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(language) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str15) + AnalyticsConstants.ANALYTICS_DELIMITER + iXLQFOc + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str16) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str17) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str18) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str19) + AnalyticsConstants.ANALYTICS_DELIMITER + packageName + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str20) + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + androidId + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + (zUwxQrv ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + iAdbStatus + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str2) + AnalyticsConstants.ANALYTICS_DELIMITER + i3 + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str3) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str4) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str5) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str6) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str7) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str8) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str9) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str10) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str11) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str12) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str13) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str21);
                        }
                    } catch (Exception unused11) {
                        str4 = str21;
                        str5 = str4;
                        str6 = str5;
                        str7 = str6;
                        str8 = str7;
                        str9 = str8;
                        str10 = str9;
                        str11 = str10;
                        str12 = str11;
                        str13 = str12;
                        return str14 + ijkXpA + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + i + AnalyticsConstants.ANALYTICS_DELIMITER + i2 + AnalyticsConstants.ANALYTICS_DELIMITER + (((Boolean) pairUlOkSJ.first).booleanValue() ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + pairUlOkSJ.second + AnalyticsConstants.ANALYTICS_DELIMITER + iEjrmmb + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(language) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str15) + AnalyticsConstants.ANALYTICS_DELIMITER + iXLQFOc + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str16) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str17) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str18) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str19) + AnalyticsConstants.ANALYTICS_DELIMITER + packageName + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str20) + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + androidId + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + (zUwxQrv ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + iAdbStatus + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str2) + AnalyticsConstants.ANALYTICS_DELIMITER + i3 + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str3) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str4) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str5) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str6) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str7) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str8) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str9) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str10) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str11) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str12) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str13) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str21);
                    }
                } catch (Exception unused12) {
                    str3 = str21;
                    str4 = str3;
                }
            } catch (Exception unused13) {
                str2 = str21;
                str3 = str2;
                str4 = str3;
                str5 = str4;
                str6 = str5;
                str7 = str6;
                str8 = str7;
                str9 = str8;
                str10 = str9;
                str11 = str10;
                str12 = str11;
                str13 = str12;
                i3 = -1;
            }
        } catch (Exception unused14) {
            str = str21;
            str2 = str;
        }
        return str14 + ijkXpA + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + i + AnalyticsConstants.ANALYTICS_DELIMITER + i2 + AnalyticsConstants.ANALYTICS_DELIMITER + (((Boolean) pairUlOkSJ.first).booleanValue() ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + pairUlOkSJ.second + AnalyticsConstants.ANALYTICS_DELIMITER + iEjrmmb + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(language) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str15) + AnalyticsConstants.ANALYTICS_DELIMITER + iXLQFOc + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str16) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str17) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str18) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str19) + AnalyticsConstants.ANALYTICS_DELIMITER + packageName + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str20) + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + androidId + AnalyticsConstants.ANALYTICS_DELIMITER + (-1) + AnalyticsConstants.ANALYTICS_DELIMITER + (zUwxQrv ? 1 : 0) + AnalyticsConstants.ANALYTICS_DELIMITER + iAdbStatus + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str2) + AnalyticsConstants.ANALYTICS_DELIMITER + i3 + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str3) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str4) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str5) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str6) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str7) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str8) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str9) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str10) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str11) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str12) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str13) + AnalyticsConstants.ANALYTICS_DELIMITER + M.encode(str21);
    }

    public String getPlatformType() {
        String str = XCcnCi;
        String str2 = vcsUkg;
        String str3 = FJajvu;
        try {
            try {
                try {
                    Class.forName(str);
                    return "4";
                } catch (Exception unused) {
                    Class.forName(str2);
                    return "3";
                }
            } catch (Exception unused2) {
                return "0";
            }
        } catch (Exception unused3) {
            Class.forName(str3);
            return "2";
        }
    }

    public String getSig(Application application) {
        new Uv();
        return TextUtils.join("+", Uv.getApplicationSignature(application, application.getPackageName()));
    }

    public String getSimOperator(Application application) {
        return ((TelephonyManager) application.getSystemService(hwADFR)).getSimOperatorName();
    }

    public boolean isBiometricEnabledAndEnrolled(Context context) {
        try {
            Class.forName(qRXNli);
            return ContextCompat.checkSelfPermission(context, xMuMSm) == 0 && BiometricManager.from(context).canAuthenticate() == 0;
        } catch (Exception e) {
            UB.logException(e);
        }
        return false;
    }

    public boolean isFingerprintAvailableAndEnrolled(Context context) {
        FingerprintManager fingerprintManager;
        return ContextCompat.checkSelfPermission(context, xMuMSm) == 0 && (fingerprintManager = (FingerprintManager) context.getSystemService((String) hvXwVY)) != null && fingerprintManager.isHardwareDetected() && fingerprintManager.hasEnrolledFingerprints();
    }
}
