package k8;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.base.s;
import com.google.common.primitives.g;
import h6.q0;
import h6.t;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
final class c {
    public final String a;
    public final int b;
    public final Integer c;
    public final Integer d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;

    static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;

        private a(int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i10;
            this.g = i11;
            this.h = i12;
            this.i = i13;
            this.j = i14;
            this.k = i15;
        }

        public static a a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            for (int i15 = 0; i15 < strArrSplit.length; i15++) {
                String strF = com.google.common.base.c.f(strArrSplit[i15].trim());
                strF.getClass();
                switch (strF) {
                    case "italic":
                        i11 = i15;
                        break;
                    case "underline":
                        i12 = i15;
                        break;
                    case "strikeout":
                        i13 = i15;
                        break;
                    case "primarycolour":
                        i3 = i15;
                        break;
                    case "bold":
                        i10 = i15;
                        break;
                    case "name":
                        i = i15;
                        break;
                    case "fontsize":
                        i5 = i15;
                        break;
                    case "borderstyle":
                        i14 = i15;
                        break;
                    case "alignment":
                        i2 = i15;
                        break;
                    case "outlinecolour":
                        i4 = i15;
                        break;
                }
            }
            if (i != -1) {
                return new a(i, i2, i3, i4, i5, i10, i11, i12, i13, i14, strArrSplit.length);
            }
            return null;
        }
    }

    static final class b {
        private static final Pattern c = Pattern.compile("\\{([^}]*)\\}");
        private static final Pattern d = Pattern.compile(q0.G("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        private static final Pattern e = Pattern.compile(q0.G("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        private static final Pattern f = Pattern.compile("\\\\an(\\d+)");
        public final int a;
        public final PointF b;

        private b(int i, PointF pointF) {
            this.a = i;
            this.b = pointF;
        }

        private static int a(String str) {
            Matcher matcher = f.matcher(str);
            if (matcher.find()) {
                return c.e((String) s.s(matcher.group(1)));
            }
            return -1;
        }

        public static b b(String str) {
            Matcher matcher = c.matcher(str);
            PointF pointF = null;
            int i = -1;
            while (matcher.find()) {
                String str2 = (String) s.s(matcher.group(1));
                try {
                    PointF pointFC = c(str2);
                    if (pointFC != null) {
                        pointF = pointFC;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iA = a(str2);
                    if (iA != -1) {
                        i = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i, pointF);
        }

        private static PointF c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = d.matcher(str);
            Matcher matcher2 = e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    t.f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) s.s(strGroup)).trim()), Float.parseFloat(((String) s.s(strGroup2)).trim()));
        }

        public static String d(String str) {
            return c.matcher(str).replaceAll(ResidentOffersDataFactory.EMPTY_STRING);
        }
    }

    private c(String str, int i, Integer num, Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.a = str;
        this.b = i;
        this.c = num;
        this.d = num2;
        this.e = f;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = i2;
    }

    public static c b(String str, a aVar) {
        s.d(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i = aVar.k;
        if (length != i) {
            t.h("SsaStyle", q0.G("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.a].trim();
            int i2 = aVar.b;
            int iE = i2 != -1 ? e(strArrSplit[i2].trim()) : -1;
            int i3 = aVar.c;
            Integer numH = i3 != -1 ? h(strArrSplit[i3].trim()) : null;
            int i4 = aVar.d;
            Integer numH2 = i4 != -1 ? h(strArrSplit[i4].trim()) : null;
            int i5 = aVar.e;
            float fI = i5 != -1 ? i(strArrSplit[i5].trim()) : -3.4028235E38f;
            int i10 = aVar.f;
            boolean z = false;
            boolean z2 = true;
            if (i10 != -1 && f(strArrSplit[i10].trim())) {
                z = true;
            }
            int i11 = aVar.g;
            if (i11 == -1 || !f(strArrSplit[i11].trim())) {
                z2 = false;
            }
            int i12 = aVar.h;
            if (i12 == -1 || !f(strArrSplit[i12].trim())) {
                z2 = false;
            }
            int i13 = aVar.i;
            boolean z3 = i13 != -1 && f(strArrSplit[i13].trim());
            int i14 = aVar.j;
            return new c(strTrim, iE, numH, numH2, fI, z, z2, z2, z3, i14 != -1 ? g(strArrSplit[i14].trim()) : -1);
        } catch (RuntimeException e) {
            t.i("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e);
            return null;
        }
    }

    private static boolean c(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean d(int i) {
        return i == 1 || i == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (c(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        t.h("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    private static boolean f(String str) {
        try {
            int i = Integer.parseInt(str);
            return i == 1 || i == -1;
        } catch (NumberFormatException e) {
            t.i("SsaStyle", "Failed to parse boolean value: '" + str + "'", e);
            return false;
        }
    }

    private static int g(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (d(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        t.h("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    public static Integer h(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            s.d(j <= 4294967295L);
            return Integer.valueOf(Color.argb(g.e(((j >> 24) & 255) ^ 255), g.e(j & 255), g.e((j >> 8) & 255), g.e((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            t.i("SsaStyle", "Failed to parse color expression: '" + str + "'", e);
            return null;
        }
    }

    private static float i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            t.i("SsaStyle", "Failed to parse font size: '" + str + "'", e);
            return -3.4028235E38f;
        }
    }
}
