package com.onetrust.otpublishers.headless.Internal.Log;

import android.util.Log;
import androidx.annotation.Keep;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.onetrust.otpublishers.headless.Internal.d;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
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

    public static int a(String str, int i, String str2) {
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
            e(str, i, str2);
        }
        return iV;
    }

    public static String b(String str, String str2, String str3) {
        String str4;
        try {
            str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
        } catch (Exception e2) {
            LogInstrumentation.e("OTLogger", "Error : " + e2.getMessage());
            str4 = null;
        }
        return str4 + ": /" + str + EADetailsManagerImpl.NAME_SPACER + str2 + EADetailsManagerImpl.TIME_APPENDER + str3;
    }

    public static void c(String str, String str2) {
        a(str, 3, str2);
    }

    public static boolean d() {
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

    public static void e(String str, int i, String str2) {
        String str3;
        if (i >= e && d != null) {
            try {
                if (d()) {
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
                d.write(b(str3, str, str2));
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

    public static void f(String str, String str2) {
        if (!d.v(str2)) {
            a("OTLogger", 4, "device : " + str + EADetailsManagerImpl.TIME_APPENDER + str2);
        }
        e(str, 4, str2);
        LogInstrumentation.v(str, str2);
    }

    public static void g(String str, String str2) {
        a(str, 6, str2);
    }

    public static void h(String str, String str2) {
        a(str, 4, str2);
    }

    public static void i(String str, String str2) {
        a(str, 2, str2);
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
                a.a();
            } catch (IOException e2) {
                LogInstrumentation.e("OTLogger", "Error : " + e2.getMessage());
            }
        }
        d();
        try {
            d = new BufferedWriter(new FileWriter(c, true));
        } catch (IOException e3) {
            LogInstrumentation.e("OTLogger", Log.getStackTraceString(e3));
        }
    }
}
