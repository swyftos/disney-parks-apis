package com.disney.wdpro.httpclient;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class k0 implements Comparable<k0> {
    private static final String DEFAULT_ENCODING = "UTF-8";
    public static final k0 EMPTY;
    private static final char[] HEX_DIGITS;
    private static final String LOG = "k0";
    private static final String NOT_CACHED = "NOT CACHED";
    private static final int NOT_CALCULATED = -2;
    private static final int NOT_FOUND = -1;
    private static final String NOT_HIERARCHICAL = "This isn't a hierarchical URI.";
    private static final int NULL_TYPE_ID = 0;

    private static abstract class a extends k0 {
        private volatile String host;
        private volatile int port;
        private f userInfo;

        @Override // com.disney.wdpro.httpclient.k0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(k0 k0Var) {
            return super.compareTo(k0Var);
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String i() {
            List<String> listJ = j();
            int size = listJ.size();
            if (size == 0) {
                return null;
            }
            return listJ.get(size - 1);
        }

        private a() {
            super();
            this.host = k0.NOT_CACHED;
            this.port = k0.NOT_CALCULATED;
        }
    }

    static abstract class b {
        volatile String decoded;
        volatile String encoded;

        b(String str, String str2) {
            this.encoded = str;
            this.decoded = str2;
        }

        final String a() {
            if (!k0.NOT_CACHED.equals(this.decoded)) {
                return this.decoded;
            }
            String strD = k0.d(this.encoded);
            this.decoded = strD;
            return strD;
        }
    }

    public static final class c {
        private f authority;
        private f fragment;
        private f opaquePart;
        private g path;
        private f query;
        private String scheme;

        private c d(String str, String str2, String str3) {
            this.opaquePart = null;
            String str4 = k0.g(str, null) + AnalyticsContextData.EQUALS_SYMBOL + k0.g(str2, null);
            f fVar = this.query;
            if (fVar == null) {
                this.query = f.d(str4);
                return this;
            }
            String strE = fVar.e();
            if (strE == null || strE.length() == 0) {
                this.query = f.d(str4);
                return this;
            }
            this.query = f.d(strE + str3 + str4);
            return this;
        }

        private boolean j() {
            if (this.scheme != null) {
                return true;
            }
            f fVar = this.authority;
            return (fVar == null || fVar == f.NULL) ? false : true;
        }

        public c a(String str) {
            return l(g.c(this.path, str));
        }

        public c b(String str) {
            return l(g.b(this.path, str));
        }

        public c c(String str, String str2) {
            return d(str, str2, "&");
        }

        c e(f fVar) {
            this.opaquePart = null;
            this.authority = fVar;
            return this;
        }

        public c f(String str) {
            return e(f.c(str));
        }

        public k0 g() {
            if (this.opaquePart != null) {
                if (this.scheme != null) {
                    return new e(this.scheme, this.opaquePart, this.fragment);
                }
                throw new UnsupportedOperationException("An opaque URI must have a scheme.");
            }
            g gVarH = this.path;
            if (gVarH == null || gVarH == g.NULL) {
                gVarH = g.EMPTY;
            } else if (j()) {
                gVarH = g.h(gVarH);
            }
            return new d(this.scheme, this.authority, gVarH, this.query, this.fragment);
        }

        public c h(String str) {
            return l(g.e(str));
        }

        c i(f fVar) {
            this.fragment = fVar;
            return this;
        }

        c k(f fVar) {
            this.opaquePart = fVar;
            return this;
        }

        c l(g gVar) {
            this.opaquePart = null;
            this.path = gVar;
            return this;
        }

        c m(f fVar) {
            this.opaquePart = null;
            this.query = fVar;
            return this;
        }

        public c n(String str) {
            this.scheme = str;
            return this;
        }

        public String toString() {
            return g().toString();
        }
    }

    private static class d extends a {
        static final int TYPE_ID = 3;
        private final f authority;
        private final f fragment;
        private final g path;
        private final f query;
        private final String scheme;
        private f ssp;
        private volatile String uriString;

        private void t(StringBuilder sb) {
            String strE = this.authority.e();
            if (strE != null) {
                sb.append("//");
                sb.append(strE);
            }
            String strF = this.path.f();
            if (strF != null) {
                sb.append(strF);
            }
            if (this.query.f()) {
                return;
            }
            sb.append('?');
            sb.append(this.query.e());
        }

        private String u() {
            StringBuilder sb = new StringBuilder();
            String str = this.scheme;
            if (str != null) {
                sb.append(str);
                sb.append(AbstractJsonLexerKt.COLON);
            }
            t(sb);
            if (!this.fragment.f()) {
                sb.append('#');
                sb.append(this.fragment.e());
            }
            return sb.toString();
        }

        @Override // com.disney.wdpro.httpclient.k0
        public c a() {
            return new c().n(this.scheme).e(this.authority).l(this.path).m(this.query).i(this.fragment);
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String h() {
            return this.query.e();
        }

        @Override // com.disney.wdpro.httpclient.k0
        public List<String> j() {
            return this.path.g();
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String k() {
            return this.query.a();
        }

        @Override // com.disney.wdpro.httpclient.k0
        public boolean q() {
            return true;
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String toString() {
            if (!k0.NOT_CACHED.equals(this.uriString)) {
                return this.uriString;
            }
            String strU = u();
            this.uriString = strU;
            return strU;
        }

        private d(String str, f fVar, g gVar, f fVar2, f fVar3) {
            super();
            this.uriString = k0.NOT_CACHED;
            this.scheme = str;
            this.authority = f.g(fVar);
            this.path = gVar == null ? g.NULL : gVar;
            this.query = f.g(fVar2);
            this.fragment = f.g(fVar3);
        }
    }

    private static class e extends k0 {
        static final int TYPE_ID = 2;
        private volatile String cachedString;
        private final f fragment;
        private final String scheme;
        private final f ssp;

        @Override // com.disney.wdpro.httpclient.k0
        public c a() {
            return new c().n(this.scheme).k(this.ssp).i(this.fragment);
        }

        @Override // com.disney.wdpro.httpclient.k0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(k0 k0Var) {
            return super.compareTo(k0Var);
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String h() {
            return null;
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String i() {
            return null;
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String k() {
            return null;
        }

        @Override // com.disney.wdpro.httpclient.k0
        public boolean q() {
            return false;
        }

        public String t() {
            return this.ssp.e();
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String toString() {
            if (!k0.NOT_CACHED.equals(this.scheme)) {
                return this.cachedString;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.scheme);
            sb.append(AbstractJsonLexerKt.COLON);
            sb.append(t());
            if (!this.fragment.f()) {
                sb.append('#');
                sb.append(this.fragment.e());
            }
            String string = sb.toString();
            this.cachedString = string;
            return string;
        }

        private e(String str, f fVar, f fVar2) {
            super();
            this.cachedString = k0.NOT_CACHED;
            this.scheme = str;
            this.ssp = fVar;
            this.fragment = fVar2 == null ? f.NULL : fVar2;
        }
    }

    static class f extends b {
        static final f NULL = new a(null);
        static final f EMPTY = new a("");

        private static class a extends f {
            public a(String str) {
                super(str, str);
            }

            @Override // com.disney.wdpro.httpclient.k0.f
            boolean f() {
                return true;
            }
        }

        static f b(String str, String str2) {
            if (str == null) {
                return NULL;
            }
            if (str.length() == 0) {
                return EMPTY;
            }
            if (str2 == null) {
                return NULL;
            }
            return str2.length() == 0 ? EMPTY : new f(str, str2);
        }

        static f c(String str) {
            return b(k0.NOT_CACHED, str);
        }

        static f d(String str) {
            return b(str, k0.NOT_CACHED);
        }

        static f g(f fVar) {
            return fVar == null ? NULL : fVar;
        }

        String e() {
            if (!k0.NOT_CACHED.equals(this.encoded)) {
                return this.encoded;
            }
            String strF = k0.f(this.decoded);
            this.encoded = strF;
            return strF;
        }

        boolean f() {
            return false;
        }

        private f(String str, String str2) {
            super(str, str2);
        }
    }

    static class g extends b {
        private h pathSegments;
        static final g NULL = new g(null, null);
        static final g EMPTY = new g("", "");

        private g(String str, String str2) {
            super(str, str2);
        }

        static g b(g gVar, String str) {
            return c(gVar, k0.f(str));
        }

        static g c(g gVar, String str) {
            String str2;
            if (gVar == null) {
                return e(StringUtils.SLASH_SYMBOL + str);
            }
            String strF = gVar.f();
            if (strF == null) {
                strF = "";
            }
            int length = strF.length();
            if (length == 0) {
                str2 = StringUtils.SLASH_SYMBOL + str;
            } else if (strF.charAt(length - 1) == '/') {
                str2 = strF + str;
            } else {
                str2 = strF + StringUtils.SLASH_SYMBOL + str;
            }
            return e(str2);
        }

        static g d(String str, String str2) {
            if (str == null) {
                return NULL;
            }
            return str.length() == 0 ? EMPTY : new g(str, str2);
        }

        static g e(String str) {
            return d(str, k0.NOT_CACHED);
        }

        static g h(g gVar) {
            String str;
            String str2 = gVar.encoded;
            String str3 = k0.NOT_CACHED;
            boolean zEquals = k0.NOT_CACHED.equals(str2);
            String str4 = !zEquals ? gVar.encoded : gVar.decoded;
            if (str4 == null || str4.length() == 0 || str4.startsWith(StringUtils.SLASH_SYMBOL)) {
                return gVar;
            }
            if (zEquals) {
                str = k0.NOT_CACHED;
            } else {
                str = StringUtils.SLASH_SYMBOL + gVar.encoded;
            }
            if (!k0.NOT_CACHED.equals(gVar.decoded)) {
                str3 = StringUtils.SLASH_SYMBOL + gVar.decoded;
            }
            return new g(str, str3);
        }

        String f() {
            if (!k0.NOT_CACHED.equals(this.encoded)) {
                return this.encoded;
            }
            String strG = k0.g(this.decoded, StringUtils.SLASH_SYMBOL);
            this.encoded = strG;
            return strG;
        }

        h g() {
            h hVar = this.pathSegments;
            if (hVar != null) {
                return hVar;
            }
            String strF = f();
            if (strF == null) {
                h hVar2 = h.EMPTY;
                this.pathSegments = hVar2;
                return hVar2;
            }
            i iVar = new i();
            int i = 0;
            while (true) {
                int iIndexOf = strF.indexOf(47, i);
                if (iIndexOf <= -1) {
                    break;
                }
                if (i < iIndexOf) {
                    iVar.a(k0.d(strF.substring(i, iIndexOf)));
                }
                i = iIndexOf + 1;
            }
            if (i < strF.length()) {
                iVar.a(k0.d(strF.substring(i)));
            }
            h hVarB = iVar.b();
            this.pathSegments = hVarB;
            return hVarB;
        }
    }

    static class h extends AbstractList<String> implements RandomAccess {
        static final h EMPTY = new h(null, 0);
        final String[] segments;
        final int size;

        h(String[] strArr, int i) {
            this.segments = strArr;
            this.size = i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }

        @Override // java.util.AbstractList, java.util.List
        public String get(int i) {
            if (i < this.size) {
                return this.segments[i];
            }
            throw new IndexOutOfBoundsException();
        }
    }

    static class i {
        String[] segments;
        int size = 0;

        i() {
        }

        void a(String str) {
            String[] strArr = this.segments;
            if (strArr == null) {
                this.segments = new String[4];
            } else if (this.size + 1 == strArr.length) {
                String[] strArr2 = new String[strArr.length * 2];
                System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                this.segments = strArr2;
            }
            String[] strArr3 = this.segments;
            int i = this.size;
            this.size = i + 1;
            strArr3[i] = str;
        }

        h b() {
            if (this.segments == null) {
                return h.EMPTY;
            }
            try {
                return new h(this.segments, this.size);
            } finally {
                this.segments = null;
            }
        }
    }

    private static class j extends a {
        static final int TYPE_ID = 1;
        private f authority;
        private volatile int cachedFsi;
        private volatile int cachedSsi;
        private f fragment;
        private g path;
        private f query;
        private volatile String scheme;
        private f ssp;
        private final String uriString;

        private f A() {
            f fVar = this.ssp;
            if (fVar != null) {
                return fVar;
            }
            f fVarD = f.d(H());
            this.ssp = fVarD;
            return fVarD;
        }

        static String B(String str, int i) {
            int length = str.length();
            int i2 = i + 2;
            if (length <= i2 || str.charAt(i + 1) != '/' || str.charAt(i2) != '/') {
                return null;
            }
            int i3 = i + 3;
            int i4 = i3;
            while (i4 < length) {
                char cCharAt = str.charAt(i4);
                if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?') {
                    break;
                }
                i4++;
            }
            return str.substring(i3, i4);
        }

        private String C() {
            int iT = t();
            if (iT == -1) {
                return null;
            }
            return this.uriString.substring(iT + 1);
        }

        private String D() {
            int i;
            String str = this.uriString;
            int iU = u();
            if (iU <= -1 || ((i = iU + 1) != str.length() && str.charAt(i) == '/')) {
                return E(str, iU);
            }
            return null;
        }

        static String E(String str, int i) {
            int i2;
            int length = str.length();
            int i3 = i + 2;
            if (length > i3 && str.charAt(i + 1) == '/' && str.charAt(i3) == '/') {
                i2 = i + 3;
                while (i2 < length) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == '#') {
                        return "";
                    }
                    if (cCharAt == '/') {
                        break;
                    }
                    if (cCharAt == '?') {
                        return "";
                    }
                    i2++;
                }
            } else {
                i2 = i + 1;
            }
            int i4 = i2;
            while (i4 < length) {
                char cCharAt2 = str.charAt(i4);
                if (cCharAt2 == '#' || cCharAt2 == '?') {
                    break;
                }
                i4++;
            }
            return str.substring(i2, i4);
        }

        private String F() {
            int iIndexOf = this.uriString.indexOf(63, u());
            if (iIndexOf == -1) {
                return null;
            }
            int iT = t();
            if (iT == -1) {
                return this.uriString.substring(iIndexOf + 1);
            }
            if (iT < iIndexOf) {
                return null;
            }
            return this.uriString.substring(iIndexOf + 1, iT);
        }

        private String G() {
            int iU = u();
            if (iU == -1) {
                return null;
            }
            return this.uriString.substring(0, iU);
        }

        private String H() {
            int iU = u();
            int iT = t();
            return iT == -1 ? this.uriString.substring(iU + 1) : this.uriString.substring(iU + 1, iT);
        }

        private int t() {
            if (this.cachedFsi != k0.NOT_CALCULATED) {
                return this.cachedFsi;
            }
            int iIndexOf = this.uriString.indexOf(35, u());
            this.cachedFsi = iIndexOf;
            return iIndexOf;
        }

        private int u() {
            if (this.cachedSsi != k0.NOT_CALCULATED) {
                return this.cachedSsi;
            }
            int iIndexOf = this.uriString.indexOf(58);
            this.cachedSsi = iIndexOf;
            return iIndexOf;
        }

        private f v() {
            f fVar = this.authority;
            if (fVar != null) {
                return fVar;
            }
            f fVarD = f.d(B(this.uriString, u()));
            this.authority = fVarD;
            return fVarD;
        }

        private f w() {
            f fVar = this.fragment;
            if (fVar != null) {
                return fVar;
            }
            f fVarD = f.d(C());
            this.fragment = fVarD;
            return fVarD;
        }

        private g x() {
            g gVar = this.path;
            if (gVar != null) {
                return gVar;
            }
            g gVarE = g.e(D());
            this.path = gVarE;
            return gVarE;
        }

        private f y() {
            f fVar = this.query;
            if (fVar != null) {
                return fVar;
            }
            f fVarD = f.d(F());
            this.query = fVarD;
            return fVarD;
        }

        @Override // com.disney.wdpro.httpclient.k0
        public c a() {
            return q() ? new c().n(z()).e(v()).l(x()).m(y()).i(w()) : new c().n(z()).k(A()).i(w());
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String h() {
            return y().e();
        }

        @Override // com.disney.wdpro.httpclient.k0
        public List<String> j() {
            return x().g();
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String k() {
            return y().a();
        }

        @Override // com.disney.wdpro.httpclient.k0
        public boolean q() {
            int iU = u();
            if (iU == -1) {
                return true;
            }
            int i = iU + 1;
            return this.uriString.length() != i && this.uriString.charAt(i) == '/';
        }

        @Override // com.disney.wdpro.httpclient.k0
        public String toString() {
            return this.uriString;
        }

        public String z() {
            if (!k0.NOT_CACHED.equals(this.scheme)) {
                return this.scheme;
            }
            String strG = G();
            this.scheme = strG;
            return strG;
        }

        private j(String str) {
            super();
            this.cachedSsi = k0.NOT_CALCULATED;
            this.cachedFsi = k0.NOT_CALCULATED;
            this.scheme = k0.NOT_CACHED;
            if (str == null) {
                throw new NullPointerException("uriString");
            }
            this.uriString = str;
        }
    }

    static {
        f fVar = f.NULL;
        EMPTY = new d(null, fVar, g.EMPTY, fVar, fVar);
        HEX_DIGITS = "0123456789ABCDEF".toCharArray();
    }

    public static String d(String str) {
        if (str == null) {
            return null;
        }
        return e(str, false, com.google.common.base.f.c, false);
    }

    public static String e(String str, boolean z, Charset charset, boolean z2) {
        int iO;
        int iO2;
        if (str.indexOf(37) == -1 && (!z || str.indexOf(43) == -1)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '%') {
                do {
                    int i3 = i2 + 2;
                    if (i3 < str.length() && (iO = o(str.charAt(i2 + 1))) != -1 && (iO2 = o(str.charAt(i3))) != -1) {
                        byteArrayOutputStream.write((byte) ((iO << 4) + iO2));
                    } else {
                        if (z2) {
                            throw new IllegalArgumentException("Invalid % sequence at " + i2 + ": " + str);
                        }
                        byte[] bytes = "�".getBytes(charset);
                        byteArrayOutputStream.write(bytes, 0, bytes.length);
                    }
                    i2 += 3;
                    if (i2 >= str.length()) {
                        break;
                    }
                } while (str.charAt(i2) == '%');
                sb.append(new String(byteArrayOutputStream.toByteArray(), charset));
                byteArrayOutputStream.reset();
            } else {
                if (z && cCharAt == '+') {
                    cCharAt = ' ';
                }
                sb.append(cCharAt);
                i2++;
            }
        }
        return sb.toString();
    }

    public static String f(String str) {
        return g(str, null);
    }

    public static String g(String str, String str2) {
        StringBuilder sb = null;
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2;
            while (i3 < length && p(str.charAt(i3), str2)) {
                i3++;
            }
            if (i3 == length) {
                if (i2 != 0) {
                    sb.append((CharSequence) str, i2, length);
                    return sb.toString();
                }
                return str;
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            if (i3 > i2) {
                sb.append((CharSequence) str, i2, i3);
            }
            i2 = i3 + 1;
            while (i2 < length && !p(str.charAt(i2), str2)) {
                i2++;
            }
            try {
                byte[] bytes = str.substring(i3, i2).getBytes("UTF-8");
                int length2 = bytes.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    sb.append('%');
                    char[] cArr = HEX_DIGITS;
                    sb.append(cArr[(bytes[i4] & 240) >> 4]);
                    sb.append(cArr[bytes[i4] & 15]);
                }
            } catch (UnsupportedEncodingException e2) {
                throw new AssertionError(e2);
            }
        }
        if (sb != null) {
            return sb.toString();
        }
        return str;
    }

    private static int o(char c2) {
        if ('0' <= c2 && c2 <= '9') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 <= 'f') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 > 'F') {
            return -1;
        }
        return c2 - '7';
    }

    private static boolean p(char c2, String str) {
        if (c2 >= 'A' && c2 <= 'Z') {
            return true;
        }
        if (c2 >= 'a' && c2 <= 'z') {
            return true;
        }
        if ((c2 < '0' || c2 > '9') && "_-!.~'()*".indexOf(c2) == -1) {
            return (str == null || str.indexOf(c2) == -1) ? false : true;
        }
        return true;
    }

    public static k0 s(String str) {
        return new j(str);
    }

    public abstract c a();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(k0 k0Var) {
        return toString().compareTo(k0Var.toString());
    }

    public boolean equals(Object obj) {
        if (obj instanceof k0) {
            return toString().equals(((k0) obj).toString());
        }
        return false;
    }

    public abstract String h();

    public int hashCode() {
        return toString().hashCode();
    }

    public abstract String i();

    public abstract List<String> j();

    public abstract String k();

    public String l(String str) {
        if (r()) {
            throw new UnsupportedOperationException(NOT_HIERARCHICAL);
        }
        if (str == null) {
            throw new NullPointerException("key");
        }
        String strH = h();
        if (strH == null) {
            return null;
        }
        String strG = g(str, null);
        int length = strH.length();
        int i2 = 0;
        while (true) {
            int iIndexOf = strH.indexOf(38, i2);
            int i3 = iIndexOf != -1 ? iIndexOf : length;
            int iIndexOf2 = strH.indexOf(61, i2);
            if (iIndexOf2 > i3 || iIndexOf2 == -1) {
                iIndexOf2 = i3;
            }
            if (iIndexOf2 - i2 == strG.length() && strH.regionMatches(i2, strG, 0, strG.length())) {
                return iIndexOf2 == i3 ? "" : e(strH.substring(iIndexOf2 + 1, i3), true, com.google.common.base.f.c, false);
            }
            if (iIndexOf == -1) {
                return null;
            }
            i2 = iIndexOf + 1;
        }
    }

    public abstract boolean q();

    public boolean r() {
        return !q();
    }

    public abstract String toString();

    private k0() {
    }
}
