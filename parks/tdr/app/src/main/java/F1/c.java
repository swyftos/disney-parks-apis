package F1;

import N0.C0574a;
import N0.G;
import N0.m;
import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p123z0.e;
import y5.f;

/* JADX INFO: compiled from: SsaStyle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f899j;

    /* JADX INFO: compiled from: SsaStyle.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f903d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f904e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f905f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f906g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f907h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f908i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f909j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f910k;

        private a(int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f900a = i5;
            this.f901b = i6;
            this.f902c = i7;
            this.f903d = i8;
            this.f904e = i9;
            this.f905f = i10;
            this.f906g = i11;
            this.f907h = i12;
            this.f908i = i13;
            this.f909j = i14;
            this.f910k = i15;
        }

        /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
        public static a a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            for (int i15 = 0; i15 < strArrSplit.length; i15++) {
                String strE = u5.b.e(strArrSplit[i15].trim());
                strE.getClass();
                switch (strE) {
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
                        i7 = i15;
                        break;
                    case "bold":
                        i10 = i15;
                        break;
                    case "name":
                        i5 = i15;
                        break;
                    case "fontsize":
                        i9 = i15;
                        break;
                    case "borderstyle":
                        i14 = i15;
                        break;
                    case "alignment":
                        i6 = i15;
                        break;
                    case "outlinecolour":
                        i8 = i15;
                        break;
                }
            }
            if (i5 != -1) {
                return new a(i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, strArrSplit.length);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: SsaStyle.java */
    static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f911c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f912d = Pattern.compile(G.F("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f913e = Pattern.compile(G.F("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Pattern f914f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final PointF f916b;

        private b(int i5, PointF pointF) {
            this.f915a = i5;
            this.f916b = pointF;
        }

        private static int a(String str) {
            Matcher matcher = f914f.matcher(str);
            if (matcher.find()) {
                return c.e((String) C0574a.e(matcher.group(1)));
            }
            return -1;
        }

        public static b b(String str) {
            Matcher matcher = f911c.matcher(str);
            PointF pointF = null;
            int i5 = -1;
            while (matcher.find()) {
                String str2 = (String) C0574a.e(matcher.group(1));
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
                        i5 = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i5, pointF);
        }

        private static PointF c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f912d.matcher(str);
            Matcher matcher2 = f913e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    m.f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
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
            return new PointF(Float.parseFloat(((String) C0574a.e(strGroup)).trim()), Float.parseFloat(((String) C0574a.e(strGroup2)).trim()));
        }

        public static String d(String str) {
            return f911c.matcher(str).replaceAll("");
        }
    }

    private c(String str, int i5, Integer num, Integer num2, float f5, boolean z4, boolean z5, boolean z6, boolean z7, int i6) {
        this.f890a = str;
        this.f891b = i5;
        this.f892c = num;
        this.f893d = num2;
        this.f894e = f5;
        this.f895f = z4;
        this.f896g = z5;
        this.f897h = z6;
        this.f898i = z7;
        this.f899j = i6;
    }

    public static c b(String str, a aVar) {
        C0574a.a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i5 = aVar.f910k;
        if (length != i5) {
            m.h("SsaStyle", G.F("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i5), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f900a].trim();
            int i6 = aVar.f901b;
            int iE = i6 != -1 ? e(strArrSplit[i6].trim()) : -1;
            int i7 = aVar.f902c;
            Integer numH = i7 != -1 ? h(strArrSplit[i7].trim()) : null;
            int i8 = aVar.f903d;
            Integer numH2 = i8 != -1 ? h(strArrSplit[i8].trim()) : null;
            int i9 = aVar.f904e;
            float fI = i9 != -1 ? i(strArrSplit[i9].trim()) : -3.4028235E38f;
            int i10 = aVar.f905f;
            boolean z4 = false;
            boolean z5 = true;
            if (i10 != -1 && f(strArrSplit[i10].trim())) {
                z4 = true;
            }
            int i11 = aVar.f906g;
            if (i11 == -1 || !f(strArrSplit[i11].trim())) {
                z5 = false;
            }
            int i12 = aVar.f907h;
            if (i12 == -1 || !f(strArrSplit[i12].trim())) {
                z5 = false;
            }
            int i13 = aVar.f908i;
            boolean z6 = i13 != -1 && f(strArrSplit[i13].trim());
            int i14 = aVar.f909j;
            return new c(strTrim, iE, numH, numH2, fI, z4, z5, z5, z6, i14 != -1 ? g(strArrSplit[i14].trim()) : -1);
        } catch (RuntimeException e5) {
            m.i("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e5);
            return null;
        }
    }

    private static boolean c(int i5) {
        switch (i5) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean d(int i5) {
        return i5 == 1 || i5 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(String str) {
        try {
            int i5 = Integer.parseInt(str.trim());
            if (c(i5)) {
                return i5;
            }
        } catch (NumberFormatException unused) {
        }
        m.h("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    private static boolean f(String str) {
        try {
            int i5 = Integer.parseInt(str);
            return i5 == 1 || i5 == -1;
        } catch (NumberFormatException e5) {
            m.i("SsaStyle", "Failed to parse boolean value: '" + str + "'", e5);
            return false;
        }
    }

    private static int g(String str) {
        try {
            int i5 = Integer.parseInt(str.trim());
            if (d(i5)) {
                return i5;
            }
        } catch (NumberFormatException unused) {
        }
        m.h("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    public static Integer h(String str) {
        try {
            long j5 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            C0574a.a(j5 <= 4294967295L);
            return Integer.valueOf(Color.argb(f.d(((j5 >> 24) & 255) ^ 255), f.d(j5 & 255), f.d((j5 >> 8) & 255), f.d((j5 >> 16) & 255)));
        } catch (IllegalArgumentException e5) {
            m.i("SsaStyle", "Failed to parse color expression: '" + str + "'", e5);
            return null;
        }
    }

    private static float i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e5) {
            m.i("SsaStyle", "Failed to parse font size: '" + str + "'", e5);
            return -3.4028235E38f;
        }
    }
}
