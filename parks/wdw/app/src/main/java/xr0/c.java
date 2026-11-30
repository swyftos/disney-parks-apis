package xr0;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.hardware.fingerprint.FingerprintManager;
import android.os.BatteryManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.accessibility.AccessibilityManager;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes10.dex */
class c {
    public static int a = 9418;

    c() {
    }

    private boolean a(Context context) {
        int i;
        int i2 = context.getResources().getConfiguration().keyboard;
        if (a > 9417) {
            return i2 != 1;
        }
        do {
            i = a;
        } while (i + 39 != 54);
        while (true) {
            a = ((a + i) ^ 1641) >> 85;
        }
    }

    private int b(Application application) {
        if (application.getResources().getConfiguration().orientation == 1) {
            return 1;
        }
        return application.getResources().getConfiguration().orientation == 2 ? 2 : -1;
    }

    private int c(Application application) {
        return Settings.System.getInt(application.getContentResolver(), "accelerometer_rotation", 0) == 1 ? 1 : 0;
    }

    static int d(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0);
    }

    static String e(Application application) {
        return Settings.Secure.getString(application.getContentResolver(), "android_id");
    }

    static String m() {
        return "Akamai BAPSDK/4.2.1 (Android; " + Build.VERSION.RELEASE + "; " + Build.MANUFACTURER + "; " + Build.MODEL + "; " + Locale.getDefault().getLanguage() + ")";
    }

    private Pair<Boolean, Integer> p(Application application) {
        BatteryManager batteryManager = (BatteryManager) application.getSystemService("batterymanager");
        return new Pair<>(Boolean.valueOf(batteryManager.isCharging()), Integer.valueOf(batteryManager.getIntProperty(4)));
    }

    public String f(Application application) {
        String str;
        try {
            PackageInfo packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
            str = packageInfo.versionName + EADetailsManagerImpl.NAME_SPACER + packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "-1";
        }
        a.a.g("SystemInfoListener", "appVersion " + str, new Throwable[0]);
        return str;
    }

    public String g() {
        String line;
        try {
            Process processExec = Runtime.getRuntime().exec("cat /proc/cpuinfo");
            processExec.waitFor();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    return line;
                }
            } while (!line.contains("architecture"));
            return line.split("architecture: ")[1];
        } catch (Exception e) {
            f0.b(e);
            return "default-arch";
        }
    }

    @SuppressLint({"MissingPermission"})
    public String h(Application application) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) application.getSystemService("accessibility");
        if (accessibilityManager == null) {
            return "-1";
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        ArrayList arrayList = new ArrayList();
        Iterator<AccessibilityServiceInfo> it = enabledAccessibilityServiceList.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().getResolveInfo().serviceInfo;
            int i = serviceInfo.applicationInfo.flags;
            if ((i & 1) == 0 && (i & 128) == 0) {
                arrayList.add(serviceInfo.packageName + "/" + serviceInfo.name);
            }
        }
        return TextUtils.join(MyPlansAnalytics.COMMA_SEPARATOR, arrayList);
    }

    public String i(Application application) {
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
        String str14;
        a.a.g("SystemInfoListener", "Getting system information", new Throwable[0]);
        if (application == null) {
            return "-1";
        }
        application.getPackageManager();
        DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        Pair<Boolean, Integer> pairP = p(application);
        int iB = b(application);
        String language = Locale.getDefault().getLanguage();
        String str15 = Build.VERSION.RELEASE;
        int iC = c(application);
        String str16 = Build.MODEL;
        String str17 = Build.BOOTLOADER;
        int i3 = Build.VERSION.SDK_INT;
        String str18 = Build.HARDWARE;
        String packageName = application.getPackageName();
        String strE = e(application);
        boolean zA = a(application);
        int iD = d(application);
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
                                                                str14 = Build.ID;
                                                            } catch (Exception unused) {
                                                                str14 = "-1";
                                                            }
                                                        } catch (Exception unused2) {
                                                            str13 = "-1";
                                                        }
                                                    } catch (Exception unused3) {
                                                        str12 = "-1";
                                                        str13 = str12;
                                                        str14 = "-1";
                                                        return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
                                                    }
                                                } catch (Exception unused4) {
                                                    str11 = "-1";
                                                    str12 = str11;
                                                    str13 = str12;
                                                    str14 = "-1";
                                                    return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
                                                }
                                            } catch (Exception unused5) {
                                                str10 = "-1";
                                                str11 = str10;
                                                str12 = str11;
                                                str13 = str12;
                                                str14 = "-1";
                                                return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
                                            }
                                        } catch (Exception unused6) {
                                            str9 = "-1";
                                            str10 = str9;
                                            str11 = str10;
                                            str12 = str11;
                                            str13 = str12;
                                            str14 = "-1";
                                            return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
                                        }
                                    } catch (Exception unused7) {
                                        str8 = "-1";
                                        str9 = str8;
                                        str10 = str9;
                                        str11 = str10;
                                        str12 = str11;
                                        str13 = str12;
                                        str14 = "-1";
                                        return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
                                    }
                                } catch (Exception unused8) {
                                    str7 = "-1";
                                    str8 = str7;
                                    str9 = str8;
                                    str10 = str9;
                                    str11 = str10;
                                    str12 = str11;
                                    str13 = str12;
                                    str14 = "-1";
                                    return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
                                }
                            } catch (Exception unused9) {
                                str6 = "-1";
                                str7 = str6;
                                str8 = str7;
                                str9 = str8;
                                str10 = str9;
                                str11 = str10;
                                str12 = str11;
                                str13 = str12;
                                str14 = "-1";
                                return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
                            }
                        } catch (Exception unused10) {
                            str5 = "-1";
                            str6 = str5;
                            str7 = str6;
                            str8 = str7;
                            str9 = str8;
                            str10 = str9;
                            str11 = str10;
                            str12 = str11;
                            str13 = str12;
                            str14 = "-1";
                            return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
                        }
                    } catch (Exception unused11) {
                        str4 = "-1";
                        str5 = str4;
                        str6 = str5;
                        str7 = str6;
                        str8 = str7;
                        str9 = str8;
                        str10 = str9;
                        str11 = str10;
                        str12 = str11;
                        str13 = str12;
                        str14 = "-1";
                        return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
                    }
                } catch (Exception unused12) {
                    str3 = "-1";
                    str4 = str3;
                }
            } catch (Exception unused13) {
                str2 = "-1";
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
                str14 = "-1";
                return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
            }
        } catch (Exception unused14) {
            str = "-1";
            str2 = str;
        }
        return "-1,uaend,-1" + MyPlansAnalytics.COMMA_SEPARATOR + i + MyPlansAnalytics.COMMA_SEPARATOR + i2 + MyPlansAnalytics.COMMA_SEPARATOR + (((Boolean) pairP.first).booleanValue() ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + pairP.second + MyPlansAnalytics.COMMA_SEPARATOR + iB + MyPlansAnalytics.COMMA_SEPARATOR + h.b(language) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str15) + MyPlansAnalytics.COMMA_SEPARATOR + iC + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str16) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str17) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str18) + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + packageName + MyPlansAnalytics.COMMA_SEPARATOR + h.b("-1") + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + strE + MyPlansAnalytics.COMMA_SEPARATOR + (-1) + MyPlansAnalytics.COMMA_SEPARATOR + (zA ? 1 : 0) + MyPlansAnalytics.COMMA_SEPARATOR + iD + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str2) + MyPlansAnalytics.COMMA_SEPARATOR + i3 + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str3) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str4) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str5) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str6) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str7) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str8) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str9) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str10) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str11) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str12) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str13) + MyPlansAnalytics.COMMA_SEPARATOR + h.b(str14);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Try blocks wrapping queue limit reached! Please report as an issue!
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:96)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:62)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:422)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public java.lang.String j() {
        /*
            r1 = this;
            java.lang.String r1 = "com.akamai.react.RNAkamaibapModule"
            java.lang.String r0 = "org.apache.cordova.CordovaPlugin"
            java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> La
            java.lang.String r1 = "4"
            return r1
        La:
            java.lang.String r1 = "3"
            return r1
        Ld:
            java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> L13
            java.lang.String r1 = "2"
            return r1
        L13:
            java.lang.String r1 = "0"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xr0.c.j():java.lang.String");
    }

    public String k(Application application) {
        new d();
        return TextUtils.join(Marker.ANY_NON_NULL_MARKER, d.c(application, application.getPackageName()));
    }

    public String l(Application application) {
        return ((TelephonyManager) application.getSystemService("phone")).getSimOperatorName();
    }

    public boolean n(Context context) {
        try {
            return androidx.core.content.a.checkSelfPermission(context, "android.permission.USE_BIOMETRIC") == 0 && s.e.h(context).a() == 0;
        } catch (Exception e) {
            f0.b(e);
        }
        return false;
    }

    public boolean o(Context context) {
        FingerprintManager fingerprintManager;
        return androidx.core.content.a.checkSelfPermission(context, "android.permission.USE_BIOMETRIC") == 0 && (fingerprintManager = (FingerprintManager) context.getSystemService("fingerprint")) != null && fingerprintManager.isHardwareDetected() && fingerprintManager.hasEnrolledFingerprints();
    }
}
