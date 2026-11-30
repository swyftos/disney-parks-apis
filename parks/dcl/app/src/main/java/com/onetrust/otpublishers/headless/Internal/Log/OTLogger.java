package com.onetrust.otpublishers.headless.Internal.Log;

import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.onetrust.otpublishers.headless.Internal.b;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class OTLogger {
    public static int a = 4;
    public static String b;
    public static File c;
    public static BufferedWriter d;
    public static int e;
    public static int f;
    public static boolean g;
    public static boolean h;

    public static int a(String str, String str2) {
        if (!b.c(str2)) {
            a(4, "OTLogger", "device : " + str + " - " + str2);
        }
        a(4, str, str2, null);
        return LogInstrumentation.v(str, str2);
    }

    public static void a(int i, String str, String str2, Throwable th) {
        String str3;
        if (i >= e && d != null) {
            try {
                if (a()) {
                    d = new BufferedWriter(new FileWriter(c, true));
                }
                if (i == 2) {
                    str3 = "V";
                } else if (i == 3) {
                    str3 = "D";
                } else if (i == 4) {
                    str3 = "I";
                } else if (i == 5) {
                    str3 = "W";
                } else if (i == 6) {
                    str3 = "E";
                } else {
                    str3 = i == 7 ? "A" : "";
                }
                d.write(a(str3, str, str2));
                d.newLine();
                d.flush();
            } catch (IOException e2) {
                LogInstrumentation.e("OTLogger", "Error : " + e2.getMessage());
            }
        }
        if (d == null) {
            LogInstrumentation.e("OTLogger", "You have to call OTLogger.open(...) before starting to log");
        }
    }

    public static boolean a() {
        try {
            if (c.length() <= f) {
                return false;
            }
            File file = new File(b + ".old");
            if (file.exists()) {
                LogInstrumentation.v("OTLogger", "file deleted : " + file.delete());
            }
            LogInstrumentation.v("OTLogger", "file renamed : " + c.renameTo(file));
            File file2 = new File(b);
            c = file2;
            LogInstrumentation.v("OTLogger", "file created  : " + file2.createNewFile());
            return true;
        } catch (IOException e2) {
            LogInstrumentation.e("OTLogger", "Error : " + e2.getMessage());
            return false;
        }
    }

    public static int b(String str, String str2) {
        return a(6, str, str2);
    }

    public static int c(String str, String str2) {
        return a(4, str, str2);
    }

    @Keep
    public static void open(String str, int i, int i2) {
        b = str;
        e = i;
        f = i2;
        File file = new File(b);
        c = file;
        if (!file.exists()) {
            try {
                LogInstrumentation.v("OTLogger", "file deleted in open method : " + c.createNewFile());
                d = new BufferedWriter(new FileWriter(c, true));
                a("***********************************", "DEVICE LOGS -***********************************");
                a("MODEL", Build.MODEL);
                a("Manufacture", Build.MANUFACTURER);
                a("SDK", Build.VERSION.SDK);
                a("BRAND", Build.BRAND);
                a("Version Code", Build.VERSION.RELEASE);
                a("***********************************", "SDK LOGS -***********************************");
            } catch (IOException e2) {
                LogInstrumentation.e("OTLogger", "Error : " + e2.getMessage());
            }
        }
        a();
        try {
            d = new BufferedWriter(new FileWriter(c, true));
        } catch (IOException e3) {
            LogInstrumentation.e("OTLogger", Log.getStackTraceString(e3));
        }
    }

    public static String a(String str, String str2, String str3) {
        String str4;
        try {
            str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
        } catch (Exception e2) {
            LogInstrumentation.e("OTLogger", "Error : " + e2.getMessage());
            str4 = null;
        }
        return String.format("%s: /%s %s - %s", str4, str, str2, str3);
    }

    public static int a(int i, String str, String str2) {
        int i2 = a;
        int iV = -1;
        if (i2 != -1 && i2 <= i) {
            switch (i) {
                case 2:
                    iV = LogInstrumentation.v(str, str2);
                    break;
                case 3:
                    iV = LogInstrumentation.d(str, str2);
                    break;
                case 4:
                    iV = LogInstrumentation.i(str, str2);
                    break;
                case 5:
                    iV = LogInstrumentation.w(str, str2);
                    break;
                case 6:
                    iV = LogInstrumentation.e(str, str2);
                    break;
                case 7:
                    iV = Log.wtf(str, str2);
                    break;
            }
        }
        if ((h && g) || (g && i > 3)) {
            a(i, str, str2, null);
        }
        return iV;
    }
}
