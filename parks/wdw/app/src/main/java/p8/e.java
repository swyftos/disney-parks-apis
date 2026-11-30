package p8;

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
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.base.s;
import h6.c0;
import h6.q0;
import h6.t;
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

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    public static final Pattern a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");
    private static final Pattern b = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map<String, Integer> c;
    private static final Map<String, Integer> d;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {
        private static final Comparator<b> c = new Comparator() { // from class: p8.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((e.b) obj).a.b, ((e.b) obj2).a.b);
            }
        };
        private final c a;
        private final int b;

        private b(c cVar, int i) {
            this.a = cVar;
            this.b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {
        public final String a;
        public final int b;
        public final String c;
        public final Set<String> d;

        private c(String str, int i, String str2, Set<String> set) {
            this.b = i;
            this.a = str;
            this.c = str2;
            this.d = set;
        }

        public static c a(String str, int i) {
            String str2;
            String strTrim = str.trim();
            s.d(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrS1 = q0.s1(strTrim, "\\.");
            String str3 = strArrS1[0];
            HashSet hashSet = new HashSet();
            for (int i2 = 1; i2 < strArrS1.length; i2++) {
                hashSet.add(strArrS1[i2]);
            }
            return new c(str3, i, str2, hashSet);
        }

        public static c b() {
            return new c(ResidentOffersDataFactory.EMPTY_STRING, 0, ResidentOffersDataFactory.EMPTY_STRING, Collections.EMPTY_SET);
        }
    }

    private static final class d implements Comparable<d> {
        public final int a;
        public final p8.c b;

        public d(int i, p8.c cVar) {
            this.a = i;
            this.b = cVar;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Integer.compare(this.a, dVar.a);
        }
    }

    /* JADX INFO: renamed from: p8.e$e, reason: collision with other inner class name */
    private static final class C0281e {
        public CharSequence c;
        public long a = 0;
        public long b = 0;
        public int d = 2;
        public float e = -3.4028235E38f;
        public int f = 1;
        public int g = 0;
        public float h = -3.4028235E38f;
        public int i = Integer.MIN_VALUE;
        public float j = 1.0f;
        public int k = Integer.MIN_VALUE;

        private static float b(float f, int i) {
            if (f != -3.4028235E38f && i == 0 && (f < 0.0f || f > 1.0f)) {
                return 1.0f;
            }
            if (f != -3.4028235E38f) {
                return f;
            }
            return i == 0 ? 1.0f : -3.4028235E38f;
        }

        private static Layout.Alignment c(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            t.h("WebvttCueParser", "Unknown textAlignment: " + i);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float d(int i, float f) {
            if (i == 0) {
                return 1.0f - f;
            }
            if (i == 1) {
                return f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
            }
            if (i == 2) {
                return f;
            }
            throw new IllegalStateException(String.valueOf(i));
        }

        private static float e(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        private static int f(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 3) {
                return 2;
            }
            if (i != 4) {
                return i != 5 ? 1 : 2;
            }
            return 0;
        }

        public p8.d a() {
            return new p8.d(g().a(), this.a, this.b);
        }

        public g6.a.b g() {
            float fE = this.h;
            if (fE == -3.4028235E38f) {
                fE = e(this.d);
            }
            int iF = this.i;
            if (iF == Integer.MIN_VALUE) {
                iF = f(this.d);
            }
            g6.a.b bVarR = new g6.a.b().p(c(this.d)).h(b(this.e, this.f), this.f).i(this.g).k(fE).l(iF).n(Math.min(this.j, d(iF, fE))).r(this.k);
            CharSequence charSequence = this.c;
            if (charSequence != null) {
                bVarR.o(charSequence);
            }
            return bVarR;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH)));
        map.put("lime", Integer.valueOf(Color.rgb(0, ApduCommand.APDU_DATA_MAX_LENGTH, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH)));
        map.put("red", Integer.valueOf(Color.rgb(ApduCommand.APDU_DATA_MAX_LENGTH, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(ApduCommand.APDU_DATA_MAX_LENGTH, 0, ApduCommand.APDU_DATA_MAX_LENGTH)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, ApduCommand.APDU_DATA_MAX_LENGTH)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, ApduCommand.APDU_DATA_MAX_LENGTH, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(ApduCommand.APDU_DATA_MAX_LENGTH, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(ApduCommand.APDU_DATA_MAX_LENGTH, ApduCommand.APDU_DATA_MAX_LENGTH, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(ApduCommand.APDU_DATA_MAX_LENGTH, 0, ApduCommand.APDU_DATA_MAX_LENGTH)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, ApduCommand.APDU_DATA_MAX_LENGTH)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        d = Collections.unmodifiableMap(map2);
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i, int i2) {
        for (String str : set) {
            Map<String, Integer> map = c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i, i2, 33);
            } else {
                Map<String, Integer> map2 = d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i, i2, 33);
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
                t.h("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    private static void c(SpannableStringBuilder spannableStringBuilder, String str, c cVar, List<b> list, List<p8.c> list2) {
        int iJ = j(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.c);
        int i = cVar.b;
        int length = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if ("rt".equals(((b) arrayList.get(i2)).a.a)) {
                b bVar = (b) arrayList.get(i2);
                int iH = h(j(list2, str, bVar.a), iJ, 1);
                int i3 = bVar.a.b - length;
                int i4 = bVar.b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i3, i4);
                spannableStringBuilder.delete(i3, i4);
                spannableStringBuilder.setSpan(new g6.g(charSequenceSubSequence.toString(), iH), i, i3, 33);
                length += charSequenceSubSequence.length();
                i = i3;
            }
        }
    }

    private static void d(String str, c cVar, List<b> list, SpannableStringBuilder spannableStringBuilder, List<p8.c> list2) {
        int i = cVar.b;
        int length = spannableStringBuilder.length();
        String str2 = cVar.a;
        str2.getClass();
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case "c":
                a(spannableStringBuilder, cVar.d, i, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case "v":
                f(spannableStringBuilder, cVar.c, i, length);
                break;
            case "ruby":
                c(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List<d> listI = i(list2, str, cVar);
        for (int i2 = 0; i2 < listI.size(); i2++) {
            e(spannableStringBuilder, listI.get(i2).b, i, length);
        }
    }

    private static void e(SpannableStringBuilder spannableStringBuilder, p8.c cVar, int i, int i2) {
        if (cVar == null) {
            return;
        }
        if (cVar.i() != -1) {
            g6.h.b(spannableStringBuilder, new StyleSpan(cVar.i()), i, i2, 33);
        }
        if (cVar.l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (cVar.m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (cVar.k()) {
            g6.h.b(spannableStringBuilder, new ForegroundColorSpan(cVar.c()), i, i2, 33);
        }
        if (cVar.j()) {
            g6.h.b(spannableStringBuilder, new BackgroundColorSpan(cVar.a()), i, i2, 33);
        }
        if (cVar.d() != null) {
            g6.h.b(spannableStringBuilder, new TypefaceSpan(cVar.d()), i, i2, 33);
        }
        int iF = cVar.f();
        if (iF == 1) {
            g6.h.b(spannableStringBuilder, new AbsoluteSizeSpan((int) cVar.e(), true), i, i2, 33);
        } else if (iF == 2) {
            g6.h.b(spannableStringBuilder, new RelativeSizeSpan(cVar.e()), i, i2, 33);
        } else if (iF == 3) {
            g6.h.b(spannableStringBuilder, new RelativeSizeSpan(cVar.e() / 100.0f), i, i2, 33);
        }
        if (cVar.b()) {
            spannableStringBuilder.setSpan(new g6.e(), i, i2, 33);
        }
    }

    private static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        spannableStringBuilder.setSpan(new g6.j(str), i, i2, 33);
    }

    private static int g(String str, int i) {
        int iIndexOf = str.indexOf(62, i);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    private static int h(int i, int i2, int i3) {
        if (i != -1) {
            return i;
        }
        if (i2 != -1) {
            return i2;
        }
        if (i3 != -1) {
            return i3;
        }
        throw new IllegalArgumentException();
    }

    private static List<d> i(List<p8.c> list, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            p8.c cVar2 = list.get(i);
            int iH = cVar2.h(str, cVar.a, cVar.d, cVar.c);
            if (iH > 0) {
                arrayList.add(new d(iH, cVar2));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static int j(List<p8.c> list, String str, c cVar) {
        List<d> listI = i(list, str, cVar);
        for (int i = 0; i < listI.size(); i++) {
            p8.c cVar2 = listI.get(i).b;
            if (cVar2.g() != -1) {
                return cVar2.g();
            }
        }
        return -1;
    }

    private static String k(String str) {
        String strTrim = str.trim();
        s.d(!strTrim.isEmpty());
        return q0.t1(strTrim, "[ \\.]")[0];
    }

    private static boolean l(String str) {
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

    public static g6.a m(CharSequence charSequence) {
        C0281e c0281e = new C0281e();
        c0281e.c = charSequence;
        return c0281e.g().a();
    }

    public static p8.d n(c0 c0Var, List<p8.c> list) {
        String strB = c0Var.B();
        if (strB == null) {
            return null;
        }
        Pattern pattern = a;
        Matcher matcher = pattern.matcher(strB);
        if (matcher.matches()) {
            return o(null, matcher, c0Var, list);
        }
        String strB2 = c0Var.B();
        if (strB2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strB2);
        if (matcher2.matches()) {
            return o(strB.trim(), matcher2, c0Var, list);
        }
        return null;
    }

    private static p8.d o(String str, Matcher matcher, c0 c0Var, List<p8.c> list) {
        C0281e c0281e = new C0281e();
        try {
            c0281e.a = h.d((String) s.s(matcher.group(1)));
            c0281e.b = h.d((String) s.s(matcher.group(2)));
            q((String) s.s(matcher.group(3)), c0281e);
            StringBuilder sb = new StringBuilder();
            String strB = c0Var.B();
            while (!TextUtils.isEmpty(strB)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strB.trim());
                strB = c0Var.B();
            }
            c0281e.c = r(str, sb.toString(), list);
            return c0281e.a();
        } catch (IllegalArgumentException unused) {
            t.h("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    static g6.a.b p(String str) {
        C0281e c0281e = new C0281e();
        q(str, c0281e);
        return c0281e.g();
    }

    private static void q(String str, C0281e c0281e) {
        Matcher matcher = b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) s.s(matcher.group(1));
            String str3 = (String) s.s(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    t(str3, c0281e);
                } else if ("align".equals(str2)) {
                    c0281e.d = w(str3);
                } else if ("position".equals(str2)) {
                    v(str3, c0281e);
                } else if ("size".equals(str2)) {
                    c0281e.j = h.c(str3);
                } else if ("vertical".equals(str2)) {
                    c0281e.k = x(str3);
                } else {
                    t.h("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                t.h("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    static SpannedString r(String str, String str2, List<p8.c> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            char cCharAt = str2.charAt(i);
            if (cCharAt == '&') {
                i++;
                int iIndexOf = str2.indexOf(59, i);
                int iIndexOf2 = str2.indexOf(32, i);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    b(str2.substring(i, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i++;
            } else {
                int iG = i + 1;
                if (iG < str2.length()) {
                    boolean z = str2.charAt(iG) == '/';
                    iG = g(str2, iG);
                    int i2 = iG - 2;
                    boolean z2 = str2.charAt(i2) == '/';
                    int i3 = i + (z ? 2 : 1);
                    if (!z2) {
                        i2 = iG - 1;
                    }
                    String strSubstring = str2.substring(i3, i2);
                    if (!strSubstring.trim().isEmpty()) {
                        String strK = k(strSubstring);
                        if (l(strK)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    d(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.a.equals(strK)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(c.a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = iG;
            }
        }
        while (!arrayDeque.isEmpty()) {
            d(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        d(str, c.b(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static int s(String str) {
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
                t.h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void t(String str, C0281e c0281e) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            c0281e.g = s(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            c0281e.e = h.c(str);
            c0281e.f = 0;
        } else {
            c0281e.e = Integer.parseInt(str);
            c0281e.f = 1;
        }
    }

    private static int u(String str) {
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
                t.h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void v(String str, C0281e c0281e) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            c0281e.i = u(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        c0281e.h = h.c(str);
    }

    private static int w(String str) {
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
                t.h("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    private static int x(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        t.h("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }
}
