package com.baidu.mapapi.common;

import android.content.Context;
import com.baidu.mapsdkplatform.comapi.util.f;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class EnvironmentUtilities {
    static String a;
    static String b;
    static String c;
    static int d;
    static int e;
    static int f;
    static int g;
    private static f h;

    public static String getAppCachePath() {
        return b;
    }

    public static String getAppSDCardPath() {
        String str = a + "/BaiduMapSDKNew";
        if (str.length() != 0) {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return str;
    }

    public static String getAppSecondCachePath() {
        return c;
    }

    public static int getDomTmpStgMax() {
        return e;
    }

    public static int getItsTmpStgMax() {
        return f;
    }

    public static int getMapTmpStgMax() {
        return d;
    }

    public static String getSDCardPath() {
        return a;
    }

    public static int getSsgTmpStgMax() {
        return g;
    }

    public static void initAppDirectory(Context context) {
        if (h == null) {
            f fVarB = f.b();
            h = fVarB;
            fVarB.b(context);
        }
        String str = a;
        if (str != null && str.length() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(a);
            String str2 = File.separator;
            sb.append(str2);
            sb.append("BaiduMapSDKNew");
            sb.append(str2);
            sb.append("cache");
            b = sb.toString();
        } else if (h.a() != null) {
            a = h.a().c();
            b = h.a().b();
        }
        if (h.a() != null) {
            c = h.a().d();
        }
        d = 52428800;
        e = 52428800;
        f = BmLocated.ALIGN_LEFT_TOP;
        g = 52428800;
    }

    public static void setSDCardPath(String str) {
        a = str;
    }
}
