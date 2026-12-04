package p050qb;

import Ua.p;
import Ua.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p053rb.a;
import p053rb.d;
import p069wb.c;

/* JADX INFO: compiled from: Cookie.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001a\u0018\u0000 &2\u00020\u0001:\u0001\u001bBQ\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u000b\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u0017\u0010\f\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R\u0017\u0010\r\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b*\u0010)¨\u0006-"}, d2 = {"Lqb/m;", "", "", "name", "value", "", "expiresAt", "domain", "path", "", "secure", "httpOnly", "persistent", "hostOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZZ)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "forObsoleteRfc2965", "m", "(Z)Ljava/lang/String;", "a", "Ljava/lang/String;", "i", "b", "n", "c", "J", "f", "()J", "d", "e", "j", "Z", "l", "()Z", "g", "h", "k", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Pattern k = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern m = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long expiresAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String domain;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String path;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean secure;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean httpOnly;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean persistent;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final boolean hostOnly;

    /* JADX INFO: renamed from: qb.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Cookie.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b \u0010!J%\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0$2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&R\u001c\u0010)\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010+\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u001c\u0010,\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u001c\u0010-\u001a\n (*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010*¨\u0006."}, d2 = {"Lqb/m$a;", "", "<init>", "()V", "", "urlHost", "domain", "", "b", "(Ljava/lang/String;Ljava/lang/String;)Z", "s", "", "pos", "limit", "", "g", "(Ljava/lang/String;II)J", "input", "invert", "a", "(Ljava/lang/String;IIZ)I", "h", "(Ljava/lang/String;)J", "f", "(Ljava/lang/String;)Ljava/lang/String;", "Lqb/v;", "url", "setCookie", "Lqb/m;", "c", "(Lqb/v;Ljava/lang/String;)Lqb/m;", "currentTimeMillis", "d", "(JLqb/v;Ljava/lang/String;)Lqb/m;", "Lqb/u;", "headers", "", "e", "(Lqb/v;Lqb/u;)Ljava/util/List;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "DAY_OF_MONTH_PATTERN", "Ljava/util/regex/Pattern;", "MONTH_PATTERN", "TIME_PATTERN", "YEAR_PATTERN", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        private final int a(String input, int pos, int limit, boolean invert) {
            while (pos < limit) {
                int i = pos + 1;
                char cCharAt = input.charAt(pos);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt <= '9' && '0' <= cCharAt) || ((cCharAt <= 'z' && 'a' <= cCharAt) || ((cCharAt <= 'Z' && 'A' <= cCharAt) || cCharAt == ':'))) == (!invert)) {
                    return pos;
                }
                pos = i;
            }
            return limit;
        }

        private final boolean b(String urlHost, String domain) {
            if (C1346t.a(urlHost, domain)) {
                return true;
            }
            return s.y(urlHost, domain, false, 2, null) && urlHost.charAt((urlHost.length() - domain.length()) - 1) == '.' && !d.i(urlHost);
        }

        private final String f(String s) {
            if (s.y(s, ".", false, 2, null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strE = a.e(s.z0(s, "."));
            if (strE != null) {
                return strE;
            }
            throw new IllegalArgumentException();
        }

        private final long g(String s, int pos, int limit) {
            int iA = a(s, pos, limit, false);
            Matcher matcher = m.n.matcher(s);
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int iG0 = -1;
            int i4 = -1;
            int i5 = -1;
            while (iA < limit) {
                int iA2 = a(s, iA + 1, limit, true);
                matcher.region(iA, iA2);
                if (i2 == -1 && matcher.usePattern(m.n).matches()) {
                    String strGroup = matcher.group(1);
                    C1346t.e(strGroup, "matcher.group(1)");
                    i2 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    C1346t.e(strGroup2, "matcher.group(2)");
                    i4 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    C1346t.e(strGroup3, "matcher.group(3)");
                    i5 = Integer.parseInt(strGroup3);
                } else if (i3 == -1 && matcher.usePattern(m.m).matches()) {
                    String strGroup4 = matcher.group(1);
                    C1346t.e(strGroup4, "matcher.group(1)");
                    i3 = Integer.parseInt(strGroup4);
                } else if (iG0 == -1 && matcher.usePattern(m.l).matches()) {
                    String strGroup5 = matcher.group(1);
                    C1346t.e(strGroup5, "matcher.group(1)");
                    Locale US = Locale.US;
                    C1346t.e(US, "US");
                    String lowerCase = strGroup5.toLowerCase(US);
                    C1346t.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = m.l.pattern();
                    C1346t.e(strPattern, "MONTH_PATTERN.pattern()");
                    iG0 = s.g0(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i == -1 && matcher.usePattern(m.k).matches()) {
                    String strGroup6 = matcher.group(1);
                    C1346t.e(strGroup6, "matcher.group(1)");
                    i = Integer.parseInt(strGroup6);
                }
                iA = a(s, iA2 + 1, limit, false);
            }
            if (70 <= i && i < 100) {
                i += 1900;
            }
            if (i >= 0 && i < 70) {
                i += 2000;
            }
            if (i < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iG0 == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i3 || i3 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i2 < 0 || i2 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i4 < 0 || i4 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i5 < 0 || i5 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(d.f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i);
            gregorianCalendar.set(2, iG0 - 1);
            gregorianCalendar.set(5, i3);
            gregorianCalendar.set(11, i2);
            gregorianCalendar.set(12, i4);
            gregorianCalendar.set(13, i5);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long h(String s) {
            try {
                long j = Long.parseLong(s);
                if (j <= 0) {
                    return Long.MIN_VALUE;
                }
                return j;
            } catch (NumberFormatException e) {
                if (new p("-?\\d+").i(s)) {
                    return s.N(s, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e;
            }
        }

        public final m c(v url, String setCookie) {
            C1346t.f(url, "url");
            C1346t.f(setCookie, "setCookie");
            return d(System.currentTimeMillis(), url, setCookie);
        }

        public final m d(long currentTimeMillis, v url, String setCookie) {
            long j;
            C1346t.f(url, "url");
            C1346t.f(setCookie, "setCookie");
            int iR = d.r(setCookie, ';', 0, 0, 6, null);
            int iR2 = d.r(setCookie, '=', 0, iR, 2, null);
            m mVar = null;
            if (iR2 == iR) {
                return null;
            }
            String strX = d.X(setCookie, 0, iR2, 1, null);
            if (strX.length() == 0 || d.y(strX) != -1) {
                return null;
            }
            String strW = d.W(setCookie, iR2 + 1, iR);
            if (d.y(strW) != -1) {
                return null;
            }
            int i = iR + 1;
            int length = setCookie.length();
            String strF = null;
            String str = null;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = true;
            long jH = -1;
            long jG = 253402300799999L;
            while (i < length) {
                int iP = d.p(setCookie, ';', i, length);
                int iP2 = d.p(setCookie, '=', i, iP);
                String strW2 = d.W(setCookie, i, iP2);
                String strW3 = iP2 < iP ? d.W(setCookie, iP2 + 1, iP) : "";
                m mVar2 = mVar;
                if (s.z(strW2, "expires", true)) {
                    try {
                        jG = g(strW3, 0, strW3.length());
                        z2 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (s.z(strW2, "max-age", true)) {
                    jH = h(strW3);
                    z2 = true;
                } else if (s.z(strW2, "domain", true)) {
                    strF = f(strW3);
                    z4 = false;
                } else if (s.z(strW2, "path", true)) {
                    str = strW3;
                } else if (s.z(strW2, "secure", true)) {
                    z3 = true;
                } else if (s.z(strW2, "httponly", true)) {
                    z = true;
                }
                i = iP + 1;
                mVar = mVar2;
            }
            m mVar3 = mVar;
            if (jH == Long.MIN_VALUE) {
                j = Long.MIN_VALUE;
            } else if (jH != -1) {
                long j2 = currentTimeMillis + (jH <= 9223372036854775L ? jH * ((long) 1000) : Long.MAX_VALUE);
                j = (j2 < currentTimeMillis || j2 > 253402300799999L) ? 253402300799999L : j2;
            } else {
                j = jG;
            }
            String host = url.getHost();
            if (strF == null) {
                strF = host;
            } else if (!b(host, strF)) {
                return mVar3;
            }
            if (host.length() != strF.length() && PublicSuffixDatabase.INSTANCE.c().c(strF) == null) {
                return mVar3;
            }
            String strSubstring = "/";
            if (str == null || !s.N(str, "/", false, 2, mVar3)) {
                String strD = url.d();
                int iL0 = s.l0(strD, '/', 0, false, 6, null);
                if (iL0 != 0) {
                    strSubstring = strD.substring(0, iL0);
                    C1346t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                str = strSubstring;
            }
            return new m(strX, strW, j, strF, str, z3, z, z2, z4, null);
        }

        public final List<m> e(v url, u headers) {
            C1346t.f(url, "url");
            C1346t.f(headers, "headers");
            List<String> listK = headers.k("Set-Cookie");
            int size = listK.size();
            ArrayList arrayList = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                m mVarC = c(url, listK.get(i));
                if (mVarC != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(mVarC);
                }
                i = i2;
            }
            if (arrayList == null) {
                return C1321q.k();
            }
            List<m> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            C1346t.e(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }

        private Companion() {
        }
    }

    public /* synthetic */ m(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, C1338k c1338k) {
        this(str, str2, j, str3, str4, z, z2, z3, z4);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    public boolean equals(Object other) {
        if (!(other instanceof m)) {
            return false;
        }
        m mVar = (m) other;
        return C1346t.a(mVar.name, this.name) && C1346t.a(mVar.value, this.value) && mVar.expiresAt == this.expiresAt && C1346t.a(mVar.domain, this.domain) && C1346t.a(mVar.path, this.path) && mVar.secure == this.secure && mVar.httpOnly == this.httpOnly && mVar.persistent == this.persistent && mVar.hostOnly == this.hostOnly;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getExpiresAt() {
        return this.expiresAt;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getHostOnly() {
        return this.hostOnly;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getHttpOnly() {
        return this.httpOnly;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return ((((((((((((((((527 + this.name.hashCode()) * 31) + this.value.hashCode()) * 31) + Long.hashCode(this.expiresAt)) * 31) + this.domain.hashCode()) * 31) + this.path.hashCode()) * 31) + Boolean.hashCode(this.secure)) * 31) + Boolean.hashCode(this.httpOnly)) * 31) + Boolean.hashCode(this.persistent)) * 31) + Boolean.hashCode(this.hostOnly);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getPersistent() {
        return this.persistent;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getSecure() {
        return this.secure;
    }

    public final String m(boolean forObsoleteRfc2965) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getName());
        sb2.append('=');
        sb2.append(getValue());
        if (getPersistent()) {
            if (getExpiresAt() == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                sb2.append(c.b(new Date(getExpiresAt())));
            }
        }
        if (!getHostOnly()) {
            sb2.append("; domain=");
            if (forObsoleteRfc2965) {
                sb2.append(".");
            }
            sb2.append(getDomain());
        }
        sb2.append("; path=");
        sb2.append(getPath());
        if (getSecure()) {
            sb2.append("; secure");
        }
        if (getHttpOnly()) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        C1346t.e(string, "toString()");
        return string;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public String toString() {
        return m(false);
    }

    private m(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.name = str;
        this.value = str2;
        this.expiresAt = j;
        this.domain = str3;
        this.path = str4;
        this.secure = z;
        this.httpOnly = z2;
        this.persistent = z3;
        this.hostOnly = z4;
    }
}
