package dd0;

import com.google.protobuf.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class h {
    static final String A;
    private static final Pattern B;
    private static final Pattern C;
    static final Pattern D;
    private static final Pattern E;
    private static final Pattern F;
    private static h G;
    private static final Logger h = Logger.getLogger(h.class.getName());
    private static final Map<Integer, String> i;
    private static final Set<Integer> j;
    private static final Set<Integer> k;
    private static final Map<Character, Character> l;
    private static final Map<Character, Character> m;
    private static final Map<Character, Character> n;
    private static final Map<Character, Character> o;
    private static final Pattern p;
    private static final String q;
    static final Pattern r;
    private static final Pattern s;
    private static final Pattern t;
    private static final Pattern u;
    static final Pattern v;
    static final Pattern w;
    private static final Pattern x;
    private static final String y;
    private static final String z;
    private final e a;
    private final Map<Integer, List<String>> b;
    private final ed0.a c = ed0.b.b();
    private final Set<String> d = new HashSet(35);
    private final ed0.c e = new ed0.c(100);
    private final Set<String> f = new HashSet(320);
    private final Set<Integer> g = new HashSet();

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[c.values().length];
            c = iArr;
            try {
                iArr[c.PREMIUM_RATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[c.TOLL_FREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[c.MOBILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[c.FIXED_LINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[c.FIXED_LINE_OR_MOBILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[c.SHARED_COST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                c[c.VOIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                c[c.PERSONAL_NUMBER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                c[c.PAGER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                c[c.UAN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                c[c.VOICEMAIL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr2 = new int[b.values().length];
            b = iArr2;
            try {
                iArr2[b.E164.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[b.INTERNATIONAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[b.RFC3966.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[b.NATIONAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            int[] iArr3 = new int[m.a.values().length];
            a = iArr3;
            try {
                iArr3[m.a.FROM_NUMBER_WITH_PLUS_SIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[m.a.FROM_NUMBER_WITH_IDD.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[m.a.FROM_NUMBER_WITHOUT_PLUS_SIGN.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[m.a.FROM_DEFAULT_COUNTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    public enum b {
        E164,
        INTERNATIONAL,
        NATIONAL,
        RFC3966
    }

    public enum c {
        FIXED_LINE,
        MOBILE,
        FIXED_LINE_OR_MOBILE,
        TOLL_FREE,
        PREMIUM_RATE,
        SHARED_COST,
        VOIP,
        PERSONAL_NUMBER,
        PAGER,
        UAN,
        VOICEMAIL,
        UNKNOWN
    }

    public enum d {
        IS_POSSIBLE,
        IS_POSSIBLE_LOCAL_ONLY,
        INVALID_COUNTRY_CODE,
        TOO_SHORT,
        INVALID_LENGTH,
        TOO_LONG
    }

    static {
        HashMap map = new HashMap();
        map.put(54, "9");
        i = Collections.unmodifiableMap(map);
        HashSet hashSet = new HashSet();
        hashSet.add(86);
        j = Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(52);
        hashSet2.add(54);
        hashSet2.add(55);
        hashSet2.add(62);
        hashSet2.addAll(hashSet);
        k = Collections.unmodifiableSet(hashSet2);
        HashMap map2 = new HashMap();
        map2.put('0', '0');
        map2.put('1', '1');
        map2.put('2', '2');
        map2.put('3', '3');
        map2.put('4', '4');
        map2.put('5', '5');
        map2.put('6', '6');
        map2.put('7', '7');
        map2.put('8', '8');
        map2.put('9', '9');
        HashMap map3 = new HashMap(40);
        map3.put('A', '2');
        map3.put('B', '2');
        map3.put('C', '2');
        map3.put('D', '3');
        map3.put('E', '3');
        map3.put('F', '3');
        map3.put('G', '4');
        map3.put('H', '4');
        map3.put('I', '4');
        map3.put('J', '5');
        map3.put('K', '5');
        map3.put('L', '5');
        map3.put('M', '6');
        map3.put('N', '6');
        map3.put('O', '6');
        map3.put('P', '7');
        map3.put('Q', '7');
        map3.put('R', '7');
        map3.put('S', '7');
        map3.put('T', '8');
        map3.put('U', '8');
        map3.put('V', '8');
        map3.put('W', '9');
        map3.put('X', '9');
        map3.put('Y', '9');
        map3.put('Z', '9');
        Map<Character, Character> mapUnmodifiableMap = Collections.unmodifiableMap(map3);
        m = mapUnmodifiableMap;
        HashMap map4 = new HashMap(100);
        map4.putAll(mapUnmodifiableMap);
        map4.putAll(map2);
        n = Collections.unmodifiableMap(map4);
        HashMap map5 = new HashMap();
        map5.putAll(map2);
        map5.put('+', '+');
        map5.put('*', '*');
        map5.put('#', '#');
        l = Collections.unmodifiableMap(map5);
        HashMap map6 = new HashMap();
        for (Character ch : mapUnmodifiableMap.keySet()) {
            map6.put(Character.valueOf(Character.toLowerCase(ch.charValue())), ch);
            map6.put(ch, ch);
        }
        map6.putAll(map2);
        map6.put('-', '-');
        map6.put((char) 65293, '-');
        map6.put((char) 8208, '-');
        map6.put((char) 8209, '-');
        map6.put((char) 8210, '-');
        map6.put((char) 8211, '-');
        map6.put((char) 8212, '-');
        map6.put((char) 8213, '-');
        map6.put((char) 8722, '-');
        map6.put('/', '/');
        map6.put((char) 65295, '/');
        map6.put(' ', ' ');
        map6.put((char) 12288, ' ');
        map6.put((char) 8288, ' ');
        map6.put('.', '.');
        map6.put((char) 65294, '.');
        o = Collections.unmodifiableMap(map6);
        p = Pattern.compile("[\\d]+(?:[~⁓∼～][\\d]+)?");
        StringBuilder sb = new StringBuilder();
        Map<Character, Character> map7 = m;
        sb.append(Arrays.toString(map7.keySet().toArray()).replaceAll("[, \\[\\]]", ""));
        sb.append(Arrays.toString(map7.keySet().toArray()).toLowerCase().replaceAll("[, \\[\\]]", ""));
        String string = sb.toString();
        q = string;
        r = Pattern.compile("[+＋]+");
        s = Pattern.compile("[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～]+");
        t = Pattern.compile("(\\p{Nd})");
        u = Pattern.compile("[+＋\\p{Nd}]");
        v = Pattern.compile("[\\\\/] *x");
        w = Pattern.compile("[[\\P{N}&&\\P{L}]&&[^#]]+$");
        x = Pattern.compile("(?:.*?[A-Za-z]){3}.*");
        String str = "\\p{Nd}{2}|[+＋]*+(?:[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*]*\\p{Nd}){3,}[-x‐-―−ー－-／  \u00ad\u200b\u2060\u3000()（）［］.\\[\\]/~⁓∼～*" + string + "\\p{Nd}]*";
        y = str;
        String strC = c(true);
        z = strC;
        A = c(false);
        B = Pattern.compile("(?:" + strC + ")$", 66);
        C = Pattern.compile(str + "(?:" + strC + ")?", 66);
        D = Pattern.compile("(\\D+)");
        E = Pattern.compile("(\\$\\d)");
        F = Pattern.compile("\\(?\\$1\\)?");
        G = null;
    }

    h(e eVar, Map<Integer, List<String>> map) {
        this.a = eVar;
        this.b = map;
        for (Map.Entry<Integer, List<String>> entry : map.entrySet()) {
            List<String> value = entry.getValue();
            if (value.size() == 1 && "001".equals(value.get(0))) {
                this.g.add(entry.getKey());
            } else {
                this.f.addAll(value);
            }
        }
        if (this.f.remove("001")) {
            h.log(Level.WARNING, "invalid metadata (country calling code was mapped to the non-geo entity as well as specific region(s))");
        }
        this.d.addAll(map.get(1));
    }

    static StringBuilder E(StringBuilder sb) {
        if (x.matcher(sb).matches()) {
            sb.replace(0, sb.length(), H(sb, n, true));
            return sb;
        }
        sb.replace(0, sb.length(), G(sb));
        return sb;
    }

    static StringBuilder F(CharSequence charSequence, boolean z2) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            char cCharAt = charSequence.charAt(i2);
            int iDigit = Character.digit(cCharAt, 10);
            if (iDigit != -1) {
                sb.append(iDigit);
            } else if (z2) {
                sb.append(cCharAt);
            }
        }
        return sb;
    }

    public static String G(CharSequence charSequence) {
        return F(charSequence, false).toString();
    }

    private static String H(CharSequence charSequence, Map<Character, Character> map, boolean z2) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            char cCharAt = charSequence.charAt(i2);
            Character ch = map.get(Character.valueOf(Character.toUpperCase(cCharAt)));
            if (ch != null) {
                sb.append(ch);
            } else if (!z2) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    private void K(CharSequence charSequence, String str, boolean z2, boolean z3, m mVar) throws g {
        int iA;
        if (charSequence == null) {
            throw new g(g.a.NOT_A_NUMBER, "The phone number supplied was null.");
        }
        if (charSequence.length() > 250) {
            throw new g(g.a.TOO_LONG, "The string supplied was too long to parse.");
        }
        StringBuilder sb = new StringBuilder();
        String string = charSequence.toString();
        a(string, sb);
        if (!z(sb)) {
            throw new g(g.a.NOT_A_NUMBER, "The string supplied did not seem to be a phone number.");
        }
        if (z3 && !b(sb, str)) {
            throw new g(g.a.INVALID_COUNTRY_CODE, "Missing or invalid default region.");
        }
        if (z2) {
            mVar.w(string);
        }
        String strB = B(sb);
        if (strB.length() > 0) {
            mVar.r(strB);
        }
        j jVarM = m(str);
        StringBuilder sb2 = new StringBuilder();
        boolean z4 = z2;
        m mVar2 = mVar;
        try {
            iA = A(sb, jVarM, sb2, z4, mVar2);
        } catch (g e) {
            Matcher matcher = r.matcher(sb);
            if (e.a() != g.a.INVALID_COUNTRY_CODE || !matcher.lookingAt()) {
                throw new g(e.a(), e.getMessage());
            }
            iA = A(sb.substring(matcher.end()), jVarM, sb2, z4, mVar2);
            if (iA == 0) {
                jVarM = jVarM;
                sb2 = sb2;
                z4 = z4;
                mVar2 = mVar2;
                throw new g(g.a.INVALID_COUNTRY_CODE, "Could not interpret numbers after plus-sign.");
            }
        }
        if (iA != 0) {
            String strS = s(iA);
            if (!strS.equals(str)) {
                jVarM = n(iA, strS);
            }
        } else {
            sb2.append((CharSequence) E(sb));
            if (str != null) {
                mVar2.p(jVarM.a());
            } else if (z4) {
                mVar2.a();
            }
        }
        if (sb2.length() < 2) {
            throw new g(g.a.TOO_SHORT_NSN, "The string supplied is too short to be a phone number.");
        }
        if (jVarM != null) {
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder(sb2);
            D(sb4, jVarM, sb3);
            d dVarO = O(sb4, jVarM);
            if (dVarO != d.TOO_SHORT && dVarO != d.IS_POSSIBLE_LOCAL_ONLY && dVarO != d.INVALID_LENGTH) {
                if (z4 && sb3.length() > 0) {
                    mVar2.v(sb3.toString());
                }
                sb2 = sb4;
            }
        }
        int length = sb2.length();
        if (length < 2) {
            throw new g(g.a.TOO_SHORT_NSN, "The string supplied is too short to be a phone number.");
        }
        if (length > 17) {
            throw new g(g.a.TOO_LONG, "The string supplied is too long to be a phone number.");
        }
        N(sb2, mVar2);
        mVar2.t(Long.parseLong(sb2.toString()));
    }

    private boolean L(Pattern pattern, StringBuilder sb) {
        Matcher matcher = pattern.matcher(sb);
        if (!matcher.lookingAt()) {
            return false;
        }
        int iEnd = matcher.end();
        Matcher matcher2 = t.matcher(sb.substring(iEnd));
        if (matcher2.find() && G(matcher2.group(1)).equals("0")) {
            return false;
        }
        sb.delete(0, iEnd);
        return true;
    }

    static synchronized void M(h hVar) {
        G = hVar;
    }

    static void N(CharSequence charSequence, m mVar) {
        if (charSequence.length() <= 1 || charSequence.charAt(0) != '0') {
            return;
        }
        mVar.s(true);
        int i2 = 1;
        while (i2 < charSequence.length() - 1 && charSequence.charAt(i2) == '0') {
            i2++;
        }
        if (i2 != 1) {
            mVar.u(i2);
        }
    }

    private d O(CharSequence charSequence, j jVar) {
        return P(charSequence, jVar, c.UNKNOWN);
    }

    private d P(CharSequence charSequence, j jVar, c cVar) {
        l lVarP = p(jVar, cVar);
        List<Integer> listD = lVarP.d().isEmpty() ? jVar.c().d() : lVarP.d();
        List<Integer> listF = lVarP.f();
        if (cVar == c.FIXED_LINE_OR_MOBILE) {
            if (!f(p(jVar, c.FIXED_LINE))) {
                return P(charSequence, jVar, c.MOBILE);
            }
            l lVarP2 = p(jVar, c.MOBILE);
            if (f(lVarP2)) {
                ArrayList arrayList = new ArrayList(listD);
                arrayList.addAll(lVarP2.c() == 0 ? jVar.c().d() : lVarP2.d());
                Collections.sort(arrayList);
                if (listF.isEmpty()) {
                    listF = lVarP2.f();
                } else {
                    ArrayList arrayList2 = new ArrayList(listF);
                    arrayList2.addAll(lVarP2.f());
                    Collections.sort(arrayList2);
                    listF = arrayList2;
                }
                listD = arrayList;
            }
        }
        if (listD.get(0).intValue() == -1) {
            return d.INVALID_LENGTH;
        }
        int length = charSequence.length();
        if (listF.contains(Integer.valueOf(length))) {
            return d.IS_POSSIBLE_LOCAL_ONLY;
        }
        int iIntValue = listD.get(0).intValue();
        if (iIntValue == length) {
            return d.IS_POSSIBLE;
        }
        if (iIntValue > length) {
            return d.TOO_SHORT;
        }
        if (listD.get(listD.size() - 1).intValue() < length) {
            return d.TOO_LONG;
        }
        return listD.subList(1, listD.size()).contains(Integer.valueOf(length)) ? d.IS_POSSIBLE : d.INVALID_LENGTH;
    }

    private void a(String str, StringBuilder sb) {
        int iIndexOf = str.indexOf(";phone-context=");
        if (iIndexOf >= 0) {
            int i2 = iIndexOf + 15;
            if (i2 < str.length() - 1 && str.charAt(i2) == '+') {
                int iIndexOf2 = str.indexOf(59, i2);
                if (iIndexOf2 > 0) {
                    sb.append(str.substring(i2, iIndexOf2));
                } else {
                    sb.append(str.substring(i2));
                }
            }
            int iIndexOf3 = str.indexOf("tel:");
            sb.append(str.substring(iIndexOf3 >= 0 ? iIndexOf3 + 4 : 0, iIndexOf));
        } else {
            sb.append(i(str));
        }
        int iIndexOf4 = sb.indexOf(";isub=");
        if (iIndexOf4 > 0) {
            sb.delete(iIndexOf4, sb.length());
        }
    }

    private boolean b(CharSequence charSequence, String str) {
        if (y(str)) {
            return true;
        }
        return (charSequence == null || charSequence.length() == 0 || !r.matcher(charSequence).lookingAt()) ? false : true;
    }

    private static String c(boolean z2) {
        String str = (";ext=" + g(20)) + "|" + ("[  \\t,]*(?:e?xt(?:ensi(?:ó?|ó))?n?|ｅ?ｘｔｎ?|доб|anexo)[:\\.．]?[  \\t,-]*" + g(20) + "#?") + "|" + ("[  \\t,]*(?:[xｘ#＃~～]|int|ｉｎｔ)[:\\.．]?[  \\t,-]*" + g(9) + "#?") + "|" + ("[- ]+" + g(6) + "#");
        if (!z2) {
            return str;
        }
        return str + "|" + ("[  \\t]*(?:,{2}|;)[:\\.．]?[  \\t,-]*" + g(15) + "#?") + "|" + ("[  \\t]*(?:,)+[:\\.．]?[  \\t,-]*" + g(9) + "#?");
    }

    public static h d(dd0.c cVar) {
        if (cVar != null) {
            return e(new f(cVar));
        }
        throw new IllegalArgumentException("metadataLoader could not be null.");
    }

    private static h e(e eVar) {
        if (eVar != null) {
            return new h(eVar, dd0.b.a());
        }
        throw new IllegalArgumentException("metadataSource could not be null.");
    }

    private static boolean f(l lVar) {
        return (lVar.c() == 1 && lVar.b(0) == -1) ? false : true;
    }

    private static String g(int i2) {
        return "(\\p{Nd}{1," + i2 + "})";
    }

    static CharSequence i(CharSequence charSequence) {
        Matcher matcher = u.matcher(charSequence);
        if (!matcher.find()) {
            return "";
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(matcher.start(), charSequence.length());
        Matcher matcher2 = w.matcher(charSequenceSubSequence);
        if (matcher2.find()) {
            charSequenceSubSequence = charSequenceSubSequence.subSequence(0, matcher2.start());
        }
        Matcher matcher3 = v.matcher(charSequenceSubSequence);
        return matcher3.find() ? charSequenceSubSequence.subSequence(0, matcher3.start()) : charSequenceSubSequence;
    }

    private int j(String str) {
        j jVarM = m(str);
        if (jVarM != null) {
            return jVarM.a();
        }
        throw new IllegalArgumentException("Invalid region code: " + str);
    }

    public static synchronized h k() {
        try {
            if (G == null) {
                M(d(dd0.d.a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return G;
    }

    private j n(int i2, String str) {
        return "001".equals(str) ? l(i2) : m(str);
    }

    private c r(String str, j jVar) {
        if (!v(str, jVar.c())) {
            return c.UNKNOWN;
        }
        if (v(str, jVar.m())) {
            return c.PREMIUM_RATE;
        }
        if (v(str, jVar.p())) {
            return c.TOLL_FREE;
        }
        if (v(str, jVar.o())) {
            return c.SHARED_COST;
        }
        if (v(str, jVar.s())) {
            return c.VOIP;
        }
        if (v(str, jVar.l())) {
            return c.PERSONAL_NUMBER;
        }
        if (v(str, jVar.k())) {
            return c.PAGER;
        }
        if (v(str, jVar.q())) {
            return c.UAN;
        }
        if (v(str, jVar.r())) {
            return c.VOICEMAIL;
        }
        if (!v(str, jVar.b())) {
            return (jVar.n() || !v(str, jVar.g())) ? c.UNKNOWN : c.MOBILE;
        }
        if (!jVar.n() && !v(str, jVar.g())) {
            return c.FIXED_LINE;
        }
        return c.FIXED_LINE_OR_MOBILE;
    }

    private String u(m mVar, List<String> list) {
        String strO = o(mVar);
        for (String str : list) {
            j jVarM = m(str);
            if (jVarM.t()) {
                if (this.e.a(jVarM.f()).matcher(strO).lookingAt()) {
                    return str;
                }
            } else if (r(strO, jVarM) != c.UNKNOWN) {
                return str;
            }
        }
        return null;
    }

    private boolean y(String str) {
        return str != null && this.f.contains(str);
    }

    static boolean z(CharSequence charSequence) {
        if (charSequence.length() < 2) {
            return false;
        }
        return C.matcher(charSequence).matches();
    }

    int A(CharSequence charSequence, j jVar, StringBuilder sb, boolean z2, m mVar) throws g {
        if (charSequence.length() == 0) {
            return 0;
        }
        StringBuilder sb2 = new StringBuilder(charSequence);
        m.a aVarC = C(sb2, jVar != null ? jVar.d() : "NonMatch");
        if (z2) {
            mVar.q(aVarC);
        }
        if (aVarC != m.a.FROM_DEFAULT_COUNTRY) {
            if (sb2.length() <= 2) {
                throw new g(g.a.TOO_SHORT_AFTER_IDD, "Phone number had an IDD, but after this was not long enough to be a viable phone number.");
            }
            int iH = h(sb2, sb);
            if (iH == 0) {
                throw new g(g.a.INVALID_COUNTRY_CODE, "Country calling code supplied was not recognised.");
            }
            mVar.p(iH);
            return iH;
        }
        if (jVar != null) {
            int iA = jVar.a();
            String strValueOf = String.valueOf(iA);
            String string = sb2.toString();
            if (string.startsWith(strValueOf)) {
                StringBuilder sb3 = new StringBuilder(string.substring(strValueOf.length()));
                l lVarC = jVar.c();
                D(sb3, jVar, null);
                if ((!this.c.a(sb2, lVarC, false) && this.c.a(sb3, lVarC, false)) || O(sb2, jVar) == d.TOO_LONG) {
                    sb.append((CharSequence) sb3);
                    if (z2) {
                        mVar.q(m.a.FROM_NUMBER_WITHOUT_PLUS_SIGN);
                    }
                    mVar.p(iA);
                    return iA;
                }
            }
        }
        mVar.p(0);
        return 0;
    }

    String B(StringBuilder sb) {
        Matcher matcher = B.matcher(sb);
        if (!matcher.find() || !z(sb.substring(0, matcher.start()))) {
            return "";
        }
        int iGroupCount = matcher.groupCount();
        for (int i2 = 1; i2 <= iGroupCount; i2++) {
            if (matcher.group(i2) != null) {
                String strGroup = matcher.group(i2);
                sb.delete(matcher.start(), sb.length());
                return strGroup;
            }
        }
        return "";
    }

    m.a C(StringBuilder sb, String str) {
        if (sb.length() == 0) {
            return m.a.FROM_DEFAULT_COUNTRY;
        }
        Matcher matcher = r.matcher(sb);
        if (matcher.lookingAt()) {
            sb.delete(0, matcher.end());
            E(sb);
            return m.a.FROM_NUMBER_WITH_PLUS_SIGN;
        }
        Pattern patternA = this.e.a(str);
        E(sb);
        return L(patternA, sb) ? m.a.FROM_NUMBER_WITH_IDD : m.a.FROM_DEFAULT_COUNTRY;
    }

    boolean D(StringBuilder sb, j jVar, StringBuilder sb2) {
        int length = sb.length();
        String strH = jVar.h();
        if (length != 0 && strH.length() != 0) {
            Matcher matcher = this.e.a(strH).matcher(sb);
            if (matcher.lookingAt()) {
                l lVarC = jVar.c();
                boolean zA = this.c.a(sb, lVarC, false);
                int iGroupCount = matcher.groupCount();
                String strI = jVar.i();
                if (strI == null || strI.length() == 0 || matcher.group(iGroupCount) == null) {
                    if (zA && !this.c.a(sb.substring(matcher.end()), lVarC, false)) {
                        return false;
                    }
                    if (sb2 != null && iGroupCount > 0 && matcher.group(iGroupCount) != null) {
                        sb2.append(matcher.group(1));
                    }
                    sb.delete(0, matcher.end());
                    return true;
                }
                StringBuilder sb3 = new StringBuilder(sb);
                sb3.replace(0, length, matcher.replaceFirst(strI));
                if (zA && !this.c.a(sb3.toString(), lVarC, false)) {
                    return false;
                }
                if (sb2 != null && iGroupCount > 1) {
                    sb2.append(matcher.group(1));
                }
                sb.replace(0, sb.length(), sb3.toString());
                return true;
            }
        }
        return false;
    }

    public m I(CharSequence charSequence, String str) throws g {
        m mVar = new m();
        J(charSequence, str, mVar);
        return mVar;
    }

    public void J(CharSequence charSequence, String str, m mVar) throws g {
        K(charSequence, str, false, true, mVar);
    }

    int h(StringBuilder sb, StringBuilder sb2) {
        if (sb.length() != 0 && sb.charAt(0) != '0') {
            int length = sb.length();
            for (int i2 = 1; i2 <= 3 && i2 <= length; i2++) {
                int i3 = Integer.parseInt(sb.substring(0, i2));
                if (this.b.containsKey(Integer.valueOf(i3))) {
                    sb2.append(sb.substring(i2));
                    return i3;
                }
            }
        }
        return 0;
    }

    j l(int i2) {
        if (this.b.containsKey(Integer.valueOf(i2))) {
            return this.a.b(i2);
        }
        return null;
    }

    j m(String str) {
        if (y(str)) {
            return this.a.a(str);
        }
        return null;
    }

    public String o(m mVar) {
        StringBuilder sb = new StringBuilder();
        if (mVar.o() && mVar.g() > 0) {
            char[] cArr = new char[mVar.g()];
            Arrays.fill(cArr, '0');
            sb.append(new String(cArr));
        }
        sb.append(mVar.f());
        return sb.toString();
    }

    l p(j jVar, c cVar) {
        switch (a.c[cVar.ordinal()]) {
            case 1:
                return jVar.m();
            case 2:
                return jVar.p();
            case 3:
                return jVar.g();
            case 4:
            case 5:
                return jVar.b();
            case 6:
                return jVar.o();
            case 7:
                return jVar.s();
            case Field.PACKED_FIELD_NUMBER /* 8 */:
                return jVar.l();
            case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                return jVar.k();
            case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                return jVar.q();
            case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                return jVar.r();
            default:
                return jVar.c();
        }
    }

    public c q(m mVar) {
        j jVarN = n(mVar.c(), t(mVar));
        return jVarN == null ? c.UNKNOWN : r(o(mVar), jVarN);
    }

    public String s(int i2) {
        List<String> list = this.b.get(Integer.valueOf(i2));
        return list == null ? "ZZ" : list.get(0);
    }

    public String t(m mVar) {
        int iC = mVar.c();
        List<String> list = this.b.get(Integer.valueOf(iC));
        if (list != null) {
            return list.size() == 1 ? list.get(0) : u(mVar, list);
        }
        h.log(Level.INFO, "Missing/invalid country_code (" + iC + ")");
        return null;
    }

    boolean v(String str, l lVar) {
        int length = str.length();
        List<Integer> listD = lVar.d();
        if (listD.size() <= 0 || listD.contains(Integer.valueOf(length))) {
            return this.c.a(str, lVar, false);
        }
        return false;
    }

    public boolean w(m mVar) {
        return x(mVar, t(mVar));
    }

    public boolean x(m mVar, String str) {
        int iC = mVar.c();
        j jVarN = n(iC, str);
        return jVarN != null && ("001".equals(str) || iC == j(str)) && r(o(mVar), jVarN) != c.UNKNOWN;
    }
}
