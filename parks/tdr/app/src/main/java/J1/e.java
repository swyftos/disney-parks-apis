package J1;

import N0.C0574a;
import N0.G;
import N0.m;
import N0.v;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttCueParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f1391a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f1392b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, Integer> f1393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, Integer> f1394d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebvttCueParser.java */
    static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator<b> f1395c = new Comparator() { // from class: J1.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((e.b) obj).f1396a.f1399b, ((e.b) obj2).f1396a.f1399b);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f1396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1397b;

        private b(c cVar, int i5) {
            this.f1396a = cVar;
            this.f1397b = i5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebvttCueParser.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f1400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set<String> f1401d;

        private c(String str, int i5, String str2, Set<String> set) {
            this.f1399b = i5;
            this.f1398a = str;
            this.f1400c = str2;
            this.f1401d = set;
        }

        public static c a(String str, int i5) {
            String str2;
            String strTrim = str.trim();
            C0574a.a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrA1 = G.a1(strTrim, "\\.");
            String str3 = strArrA1[0];
            HashSet hashSet = new HashSet();
            for (int i6 = 1; i6 < strArrA1.length; i6++) {
                hashSet.add(strArrA1[i6]);
            }
            return new c(str3, i5, str2, hashSet);
        }

        public static c b() {
            return new c("", 0, "", Collections.EMPTY_SET);
        }
    }

    /* JADX INFO: compiled from: WebvttCueParser.java */
    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final J1.c f1403b;

        public d(int i5, J1.c cVar) {
            this.f1402a = i5;
            this.f1403b = cVar;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Integer.compare(this.f1402a, dVar.f1402a);
        }
    }

    /* JADX INFO: renamed from: J1.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WebvttCueParser.java */
    private static final class C0025e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f1406c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1404a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f1405b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1407d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1408e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1409f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1410g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f1411h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1412i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f1413j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1414k = Integer.MIN_VALUE;

        private static float b(float f5, int i5) {
            if (f5 != -3.4028235E38f && i5 == 0 && (f5 < 0.0f || f5 > 1.0f)) {
                return 1.0f;
            }
            if (f5 != -3.4028235E38f) {
                return f5;
            }
            return i5 == 0 ? 1.0f : -3.4028235E38f;
        }

        private static Layout.Alignment c(int i5) {
            if (i5 != 1) {
                if (i5 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i5 != 3) {
                    if (i5 != 4) {
                        if (i5 != 5) {
                            m.h("WebvttCueParser", "Unknown textAlignment: " + i5);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float d(int i5, float f5) {
            if (i5 == 0) {
                return 1.0f - f5;
            }
            if (i5 == 1) {
                return f5 <= 0.5f ? f5 * 2.0f : (1.0f - f5) * 2.0f;
            }
            if (i5 == 2) {
                return f5;
            }
            throw new IllegalStateException(String.valueOf(i5));
        }

        private static float e(int i5) {
            if (i5 != 4) {
                return i5 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        private static int f(int i5) {
            if (i5 == 1) {
                return 0;
            }
            if (i5 == 3) {
                return 2;
            }
            if (i5 != 4) {
                return i5 != 5 ? 1 : 2;
            }
            return 0;
        }

        public J1.d a() {
            return new J1.d(g().a(), this.f1404a, this.f1405b);
        }

        public M0.a.b g() {
            float fE = this.f1411h;
            if (fE == -3.4028235E38f) {
                fE = e(this.f1407d);
            }
            int iF = this.f1412i;
            if (iF == Integer.MIN_VALUE) {
                iF = f(this.f1407d);
            }
            M0.a.b bVarR = new M0.a.b().p(c(this.f1407d)).h(b(this.f1408e, this.f1409f), this.f1409f).i(this.f1410g).k(fE).l(iF).n(Math.min(this.f1413j, d(iF, fE))).r(this.f1414k);
            CharSequence charSequence = this.f1406c;
            if (charSequence != null) {
                bVarR.o(charSequence);
            }
            return bVarR;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f1393c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f1394d = Collections.unmodifiableMap(map2);
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i5, int i6) {
        for (String str : set) {
            Map<String, Integer> map = f1393c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i5, i6, 33);
            } else {
                Map<String, Integer> map2 = f1394d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i5, i6, 33);
                }
            }
        }
    }

    private static void b(String str, SpannableStringBuilder spannableStringBuilder) {
        str.getClass();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                m.h("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    private static void c(SpannableStringBuilder spannableStringBuilder, String str, c cVar, List<b> list, List<J1.c> list2) {
        int i5 = i(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f1395c);
        int i6 = cVar.f1399b;
        int length = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            if ("rt".equals(((b) arrayList.get(i7)).f1396a.f1398a)) {
                b bVar = (b) arrayList.get(i7);
                int iG = g(i(list2, str, bVar.f1396a), i5, 1);
                int i8 = bVar.f1396a.f1399b - length;
                int i9 = bVar.f1397b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i8, i9);
                spannableStringBuilder.delete(i8, i9);
                spannableStringBuilder.setSpan(new M0.f(charSequenceSubSequence.toString(), iG), i6, i8, 33);
                length += charSequenceSubSequence.length();
                i6 = i8;
            }
        }
    }

    private static void d(String str, c cVar, List<b> list, SpannableStringBuilder spannableStringBuilder, List<J1.c> list2) {
        int i5 = cVar.f1399b;
        int length = spannableStringBuilder.length();
        String str2 = cVar.f1398a;
        str2.getClass();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i5, length, 33);
                break;
            case "c":
                a(spannableStringBuilder, cVar.f1401d, i5, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i5, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i5, length, 33);
                break;
            case "ruby":
                c(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List<d> listH = h(list2, str, cVar);
        for (int i6 = 0; i6 < listH.size(); i6++) {
            e(spannableStringBuilder, listH.get(i6).f1403b, i5, length);
        }
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, J1.c cVar, int i5, int i6) {
        if (cVar == null) {
            return;
        }
        if (cVar.i() != -1) {
            M0.g.a(spannableStringBuilder, new StyleSpan(cVar.i()), i5, i6, 33);
        }
        if (cVar.l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i5, i6, 33);
        }
        if (cVar.m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i5, i6, 33);
        }
        if (cVar.k()) {
            M0.g.a(spannableStringBuilder, new ForegroundColorSpan(cVar.c()), i5, i6, 33);
        }
        if (cVar.j()) {
            M0.g.a(spannableStringBuilder, new BackgroundColorSpan(cVar.a()), i5, i6, 33);
        }
        if (cVar.d() != null) {
            M0.g.a(spannableStringBuilder, new TypefaceSpan(cVar.d()), i5, i6, 33);
        }
        int iF = cVar.f();
        if (iF == 1) {
            M0.g.a(spannableStringBuilder, new AbsoluteSizeSpan((int) cVar.e(), true), i5, i6, 33);
        } else if (iF == 2) {
            M0.g.a(spannableStringBuilder, new RelativeSizeSpan(cVar.e()), i5, i6, 33);
        } else if (iF == 3) {
            M0.g.a(spannableStringBuilder, new RelativeSizeSpan(cVar.e() / 100.0f), i5, i6, 33);
        }
        if (cVar.b()) {
            spannableStringBuilder.setSpan(new M0.d(), i5, i6, 33);
        }
    }

    private static int f(String str, int i5) {
        int iIndexOf = str.indexOf(62, i5);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    private static int g(int i5, int i6, int i7) {
        if (i5 != -1) {
            return i5;
        }
        if (i6 != -1) {
            return i6;
        }
        if (i7 != -1) {
            return i7;
        }
        throw new IllegalArgumentException();
    }

    private static List<d> h(List<J1.c> list, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            J1.c cVar2 = list.get(i5);
            int iH = cVar2.h(str, cVar.f1398a, cVar.f1401d, cVar.f1400c);
            if (iH > 0) {
                arrayList.add(new d(iH, cVar2));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static int i(List<J1.c> list, String str, c cVar) {
        List<d> listH = h(list, str, cVar);
        for (int i5 = 0; i5 < listH.size(); i5++) {
            J1.c cVar2 = listH.get(i5).f1403b;
            if (cVar2.g() != -1) {
                return cVar2.g();
            }
        }
        return -1;
    }

    private static String j(String str) {
        String strTrim = str.trim();
        C0574a.a(!strTrim.isEmpty());
        return G.b1(strTrim, "[ \\.]")[0];
    }

    private static boolean k(String str) {
        str.getClass();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    public static M0.a l(CharSequence charSequence) {
        C0025e c0025e = new C0025e();
        c0025e.f1406c = charSequence;
        return c0025e.g().a();
    }

    public static J1.d m(v vVar, List<J1.c> list) {
        String strS = vVar.s();
        if (strS == null) {
            return null;
        }
        Pattern pattern = f1391a;
        Matcher matcher = pattern.matcher(strS);
        if (matcher.matches()) {
            return n(null, matcher, vVar, list);
        }
        String strS2 = vVar.s();
        if (strS2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strS2);
        if (matcher2.matches()) {
            return n(strS.trim(), matcher2, vVar, list);
        }
        return null;
    }

    private static J1.d n(String str, Matcher matcher, v vVar, List<J1.c> list) {
        C0025e c0025e = new C0025e();
        try {
            c0025e.f1404a = h.c((String) C0574a.e(matcher.group(1)));
            c0025e.f1405b = h.c((String) C0574a.e(matcher.group(2)));
            p((String) C0574a.e(matcher.group(3)), c0025e);
            StringBuilder sb = new StringBuilder();
            String strS = vVar.s();
            while (!TextUtils.isEmpty(strS)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strS.trim());
                strS = vVar.s();
            }
            c0025e.f1406c = q(str, sb.toString(), list);
            return c0025e.a();
        } catch (NumberFormatException unused) {
            m.h("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    static M0.a.b o(String str) {
        C0025e c0025e = new C0025e();
        p(str, c0025e);
        return c0025e.g();
    }

    private static void p(String str, C0025e c0025e) {
        Matcher matcher = f1392b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) C0574a.e(matcher.group(1));
            String str3 = (String) C0574a.e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    s(str3, c0025e);
                } else if ("align".equals(str2)) {
                    c0025e.f1407d = v(str3);
                } else if ("position".equals(str2)) {
                    u(str3, c0025e);
                } else if ("size".equals(str2)) {
                    c0025e.f1413j = h.b(str3);
                } else if ("vertical".equals(str2)) {
                    c0025e.f1414k = w(str3);
                } else {
                    m.h("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                m.h("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    static SpannedString q(String str, String str2, List<J1.c> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (i5 < str2.length()) {
            char cCharAt = str2.charAt(i5);
            if (cCharAt == '&') {
                i5++;
                int iIndexOf = str2.indexOf(59, i5);
                int iIndexOf2 = str2.indexOf(32, i5);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    b(str2.substring(i5, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i5 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i5++;
            } else {
                int iF = i5 + 1;
                if (iF < str2.length()) {
                    boolean z4 = str2.charAt(iF) == '/';
                    iF = f(str2, iF);
                    int i6 = iF - 2;
                    boolean z5 = str2.charAt(i6) == '/';
                    int i7 = i5 + (z4 ? 2 : 1);
                    if (!z5) {
                        i6 = iF - 1;
                    }
                    String strSubstring = str2.substring(i7, i6);
                    if (!strSubstring.trim().isEmpty()) {
                        String strJ = j(strSubstring);
                        if (k(strJ)) {
                            if (z4) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    d(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.f1398a.equals(strJ)) {
                                        break;
                                    }
                                }
                            } else if (!z5) {
                                arrayDeque.push(c.a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i5 = iF;
            }
        }
        while (!arrayDeque.isEmpty()) {
            d(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        d(str, c.b(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static int r(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                m.h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void s(String str, C0025e c0025e) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            c0025e.f1410g = r(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            c0025e.f1408e = h.b(str);
            c0025e.f1409f = 0;
        } else {
            c0025e.f1408e = Integer.parseInt(str);
            c0025e.f1409f = 1;
        }
    }

    private static int t(String str) {
        str.getClass();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                m.h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void u(String str, C0025e c0025e) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            c0025e.f1412i = t(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        c0025e.f1411h = h.b(str);
    }

    private static int v(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                m.h("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    private static int w(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        m.h("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }
}
