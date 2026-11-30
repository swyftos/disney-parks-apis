package com.baidu.location.e;

import android.content.Context;
import android.os.Build;
import com.baidu.platform.comapi.license.LicenseCode;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c {
    public static String a;
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public String f;
    public String g;
    public String h;
    public String i;
    private boolean j;

    private static class b {
        public static final c a = new c();
    }

    /* JADX INFO: renamed from: com.baidu.location.e.c$c, reason: collision with other inner class name */
    public class C0082c {
        public static final String a;
        public static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(com.baidu.location.e.i.g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("gps_checker");
            sb.append(str);
            sb.append("GPS_Checker_Model.m");
            a = sb.toString();
            b = com.baidu.location.e.i.g() + str + "locModel" + str + "gps_checker" + str;
        }
    }

    public class d {
        private static final String a;
        public static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append("indoor");
            String str = File.separator;
            sb.append(str);
            sb.append("poiData");
            String string = sb.toString();
            a = string;
            b = com.baidu.location.e.i.g() + str + "locModel" + str + string + str;
        }
    }

    public class e {
        public static final String a;
        public static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(com.baidu.location.e.i.g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("vdrModel");
            sb.append(str);
            sb.append("mobilenet_opt.nb");
            a = sb.toString();
            b = com.baidu.location.e.i.g() + str + "locModel" + str + "vdrModel" + str;
        }
    }

    public class f {
        private static final String a;
        public static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append("outdoor");
            String str = File.separator;
            sb.append(str);
            sb.append("poiData");
            String string = sb.toString();
            a = string;
            b = com.baidu.location.e.i.g() + str + "locModel" + str + string + str;
        }
    }

    public class g {
        public static final String a;
        public static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(com.baidu.location.e.i.g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("subway");
            sb.append(str);
            sb.append("State_Recognition_Model_Static.m");
            a = sb.toString();
            b = com.baidu.location.e.i.g() + str + "locModel" + str + "subway" + str;
        }
    }

    public class h {
        public static final String a;
        public static final String b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(com.baidu.location.e.i.g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("traffic");
            sb.append(str);
            sb.append("Traffic_Recognition_Model.m");
            a = sb.toString();
            b = com.baidu.location.e.i.g() + str + "locModel" + str + "traffic" + str;
        }
    }

    public class i {
        private static int a = -1;
        private static int b = -1;
        private static int c = -1;
        private static int d = -1;
        private static int e = -1;
        private static int f = -1;

        class a {
        }

        static /* synthetic */ class b {
            static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[d.values().length];
                a = iArr;
                try {
                    iArr[d.SUBWAY_STATIC.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    a[d.TRAFFIC_STATUS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    a[d.VDR_INDOOR_SPEED_STATUS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    a[d.INDOOR_POI_DATA_STATUS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    a[d.OUTDOOR_POI_DATA_STATUS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    a[d.GPS_CHECKER_STATUS.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.location.e.c$i$c, reason: collision with other inner class name */
        private static class C0083c {
            private static final i a = new i(null);
        }

        public enum d {
            SUBWAY_STATIC,
            TRAFFIC_STATUS,
            VDR_INDOOR_SPEED_STATUS,
            INDOOR_POI_DATA_STATUS,
            OUTDOOR_POI_DATA_STATUS,
            GPS_CHECKER_STATUS
        }

        private i() {
        }

        public static i a() {
            return C0083c.a;
        }

        /* synthetic */ i(a aVar) {
            this();
        }

        public String a(d dVar) {
            switch (b.a[dVar.ordinal()]) {
                case 1:
                    if (a == 0) {
                        return g.b;
                    }
                    return null;
                case 2:
                    if (b == 0) {
                        return h.b;
                    }
                    return null;
                case 3:
                    if (c == 0) {
                        return e.b;
                    }
                    return null;
                case 4:
                    if (d == 0) {
                        return d.b;
                    }
                    return null;
                case 5:
                    if (e == 0) {
                        return f.b;
                    }
                    return null;
                case 6:
                    if (f == 0) {
                        return C0082c.a;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }

    private c() {
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = false;
        if (com.baidu.location.f.getServiceContext() != null) {
            a(com.baidu.location.f.getServiceContext());
        }
    }

    public static c a() {
        return b.a;
    }

    private boolean d() {
        return false;
    }

    public String b() {
        return this.h;
    }

    public String c() {
        String str;
        StringBuffer stringBuffer = new StringBuffer(LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION);
        if (this.h != null) {
            stringBuffer.append("&cu=");
            str = this.h;
        } else {
            stringBuffer.append("&im=");
            str = this.f;
        }
        stringBuffer.append(str);
        try {
            stringBuffer.append("&mb=");
            stringBuffer.append(Build.MODEL);
        } catch (Exception unused) {
        }
        stringBuffer.append("&pack=");
        try {
            stringBuffer.append(a);
        } catch (Exception unused2) {
        }
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.663f);
        return stringBuffer.toString();
    }

    public String a(boolean z) {
        return a(z, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    public String a(boolean z, String str) {
        String strSubstring;
        String str2;
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.663f);
        if (z) {
            if (com.baidu.location.e.i.d.equals("all")) {
                stringBuffer.append("&addr=allj2");
            }
            if (com.baidu.location.e.i.g) {
                stringBuffer.append("&adtp=n2");
            }
            if (com.baidu.location.e.i.f || com.baidu.location.e.i.i || com.baidu.location.e.i.j || com.baidu.location.e.i.h || d()) {
                stringBuffer.append("&sema=");
                if (com.baidu.location.e.i.f) {
                    stringBuffer.append("aptag|");
                }
                if (com.baidu.location.e.i.h || d()) {
                    stringBuffer.append("aptagd2|");
                }
                if (com.baidu.location.e.i.i) {
                    stringBuffer.append("poiregion|");
                }
                if (com.baidu.location.e.i.j) {
                    stringBuffer.append("regular");
                }
            }
        }
        if (z) {
            if (str == null) {
                str = "&coor=gcj02";
            } else {
                stringBuffer.append("&coor=");
            }
            stringBuffer.append(str);
            String strL = com.baidu.location.c.f.l();
            if (strL != null) {
                stringBuffer.append(strL);
            }
        }
        if (this.h != null) {
            stringBuffer.append("&cu=");
            stringBuffer.append(this.h);
            String str3 = this.f;
            str2 = (str3 == null || str3.equals("NULL") || this.h.contains(new StringBuffer(this.f).reverse().toString())) ? "&im=" : "&Aim=";
            if (this.g != null) {
                stringBuffer.append("&snd=");
                stringBuffer.append(this.g);
            }
            if (this.i != null) {
                stringBuffer.append("&Aid=");
                stringBuffer.append(this.i);
            }
            stringBuffer.append("&fw=");
            stringBuffer.append(com.baidu.location.f.getFrameVersion());
            stringBuffer.append("&lt=1");
            stringBuffer.append("&mb=");
            stringBuffer.append(Build.MODEL);
            stringBuffer.append("&resid=");
            stringBuffer.append("12");
            stringBuffer.append("&os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            if (z) {
                stringBuffer.append("&sv=");
                strSubstring = Build.VERSION.RELEASE;
                if (strSubstring != null && strSubstring.length() > 6) {
                    strSubstring = strSubstring.substring(0, 6);
                }
                stringBuffer.append(strSubstring);
            }
            return stringBuffer.toString();
        }
        stringBuffer.append(str2);
        stringBuffer.append(this.f);
        if (this.g != null) {
            stringBuffer.append("&snd=");
            stringBuffer.append(this.g);
        }
        if (this.i != null) {
            stringBuffer.append("&Aid=");
            stringBuffer.append(this.i);
        }
        stringBuffer.append("&fw=");
        stringBuffer.append(com.baidu.location.f.getFrameVersion());
        stringBuffer.append("&lt=1");
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=");
        stringBuffer.append("12");
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK_INT);
        if (z) {
            stringBuffer.append("&sv=");
            strSubstring = Build.VERSION.RELEASE;
            if (strSubstring != null) {
                strSubstring = strSubstring.substring(0, 6);
            }
            stringBuffer.append(strSubstring);
        }
        return stringBuffer.toString();
    }

    public void a(Context context) {
        if (context == null || this.j) {
            return;
        }
        try {
            a = context.getPackageName();
        } catch (Exception unused) {
            a = null;
        }
        try {
            e = com.baidu.location.e.i.f(context);
        } catch (Exception unused2) {
            e = null;
        }
        com.baidu.location.e.i.l = "" + this.h;
        this.j = true;
    }

    public void a(String str) {
        this.h = str;
        com.baidu.location.e.i.l = "" + this.h;
    }

    public void a(String str, String str2) {
        b = str;
        a = str2;
    }
}
