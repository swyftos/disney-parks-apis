package com.disney.wdpro.httpclient;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class j0 implements Comparable<j0> {
    public static final j0 EMPTY;
    private static final char[] HEX_DIGITS;

    private static abstract class a extends j0 {
        private volatile String host;
        private volatile int port;

        @Override // com.disney.wdpro.httpclient.j0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(j0 j0Var) {
            return super.compareTo(j0Var);
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String j() {
            List<String> listL = l();
            int size = listL.size();
            if (size == 0) {
                return null;
            }
            return listL.get(size - 1);
        }

        private a() {
            super();
            this.host = "NOT CACHED";
            this.port = -2;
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
            if (!"NOT CACHED".equals(this.decoded)) {
                return this.decoded;
            }
            String strD = j0.d(this.encoded);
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
            String str4 = j0.g(str, null) + "=" + j0.g(str2, null);
            f fVar = this.query;
            if (fVar == null) {
                this.query = f.c(str4);
                return this;
            }
            String strD = fVar.d();
            if (strD == null || strD.length() == 0) {
                this.query = f.c(str4);
                return this;
            }
            this.query = f.c(strD + str3 + str4);
            return this;
        }

        private boolean h() {
            if (this.scheme != null) {
                return true;
            }
            f fVar = this.authority;
            return (fVar == null || fVar == f.NULL) ? false : true;
        }

        public c a(String str) {
            return j(g.c(this.path, str));
        }

        public c b(String str) {
            return j(g.b(this.path, str));
        }

        public c c(String str, String str2) {
            return d(str, str2, "&");
        }

        c e(f fVar) {
            this.opaquePart = null;
            this.authority = fVar;
            return this;
        }

        public j0 f() {
            if (this.opaquePart != null) {
                if (this.scheme != null) {
                    return new e(this.scheme, this.opaquePart, this.fragment);
                }
                throw new UnsupportedOperationException("An opaque URI must have a scheme.");
            }
            g gVarH = this.path;
            if (gVarH == null || gVarH == g.NULL) {
                gVarH = g.EMPTY;
            } else if (h()) {
                gVarH = g.h(gVarH);
            }
            return new d(this.scheme, this.authority, gVarH, this.query, this.fragment);
        }

        c g(f fVar) {
            this.fragment = fVar;
            return this;
        }

        c i(f fVar) {
            this.opaquePart = fVar;
            return this;
        }

        c j(g gVar) {
            this.opaquePart = null;
            this.path = gVar;
            return this;
        }

        c k(f fVar) {
            this.opaquePart = null;
            this.query = fVar;
            return this;
        }

        public c l(String str) {
            this.scheme = str;
            return this;
        }

        public String toString() {
            return f().toString();
        }
    }

    private static class d extends a {
        private final f authority;
        private final f fragment;
        private final g path;
        private final f query;
        private final String scheme;
        private volatile String uriString;

        private void q(StringBuilder sb) {
            String strD = this.authority.d();
            if (strD != null) {
                sb.append("//");
                sb.append(strD);
            }
            String strF = this.path.f();
            if (strF != null) {
                sb.append(strF);
            }
            if (this.query.e()) {
                return;
            }
            sb.append('?');
            sb.append(this.query.d());
        }

        private String r() {
            StringBuilder sb = new StringBuilder();
            String str = this.scheme;
            if (str != null) {
                sb.append(str);
                sb.append(':');
            }
            q(sb);
            if (!this.fragment.e()) {
                sb.append('#');
                sb.append(this.fragment.d());
            }
            return sb.toString();
        }

        @Override // com.disney.wdpro.httpclient.j0
        public c b() {
            return new c().l(this.scheme).e(this.authority).j(this.path).k(this.query).g(this.fragment);
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String h() {
            return this.query.d();
        }

        @Override // com.disney.wdpro.httpclient.j0
        public List<String> l() {
            return this.path.g();
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String m() {
            return this.query.a();
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String toString() {
            if (!"NOT CACHED".equals(this.uriString)) {
                return this.uriString;
            }
            String strR = r();
            this.uriString = strR;
            return strR;
        }

        private d(String str, f fVar, g gVar, f fVar2, f fVar3) {
            super();
            this.uriString = "NOT CACHED";
            this.scheme = str;
            this.authority = f.f(fVar);
            this.path = gVar == null ? g.NULL : gVar;
            this.query = f.f(fVar2);
            this.fragment = f.f(fVar3);
        }
    }

    private static class e extends j0 {
        private volatile String cachedString;
        private final f fragment;
        private final String scheme;
        private final f ssp;

        @Override // com.disney.wdpro.httpclient.j0
        public c b() {
            return new c().l(this.scheme).i(this.ssp).g(this.fragment);
        }

        @Override // com.disney.wdpro.httpclient.j0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(j0 j0Var) {
            return super.compareTo(j0Var);
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String h() {
            return null;
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String j() {
            return null;
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String m() {
            return null;
        }

        public String q() {
            return this.ssp.d();
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String toString() {
            if (!"NOT CACHED".equals(this.scheme)) {
                return this.cachedString;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.scheme);
            sb.append(':');
            sb.append(q());
            if (!this.fragment.e()) {
                sb.append('#');
                sb.append(this.fragment.d());
            }
            String string = sb.toString();
            this.cachedString = string;
            return string;
        }

        private e(String str, f fVar, f fVar2) {
            super();
            this.cachedString = "NOT CACHED";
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

            @Override // com.disney.wdpro.httpclient.j0.f
            boolean e() {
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
            return b(str, "NOT CACHED");
        }

        static f f(f fVar) {
            return fVar == null ? NULL : fVar;
        }

        String d() {
            if (!"NOT CACHED".equals(this.encoded)) {
                return this.encoded;
            }
            String strF = j0.f(this.decoded);
            this.encoded = strF;
            return strF;
        }

        boolean e() {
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
            return c(gVar, j0.f(str));
        }

        static g c(g gVar, String str) {
            String str2;
            if (gVar == null) {
                return e("/" + str);
            }
            String strF = gVar.f();
            if (strF == null) {
                strF = "";
            }
            int length = strF.length();
            if (length == 0) {
                str2 = "/" + str;
            } else if (strF.charAt(length - 1) == '/') {
                str2 = strF + str;
            } else {
                str2 = strF + "/" + str;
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
            return d(str, "NOT CACHED");
        }

        static g h(g gVar) {
            String str;
            String str2 = "NOT CACHED";
            boolean zEquals = "NOT CACHED".equals(gVar.encoded);
            String str3 = !zEquals ? gVar.encoded : gVar.decoded;
            if (str3 == null || str3.length() == 0 || str3.startsWith("/")) {
                return gVar;
            }
            if (zEquals) {
                str = "NOT CACHED";
            } else {
                str = "/" + gVar.encoded;
            }
            if (!"NOT CACHED".equals(gVar.decoded)) {
                str2 = "/" + gVar.decoded;
            }
            return new g(str, str2);
        }

        String f() {
            if (!"NOT CACHED".equals(this.encoded)) {
                return this.encoded;
            }
            String strG = j0.g(this.decoded, "/");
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
                    iVar.a(j0.d(strF.substring(i, iIndexOf)));
                }
                i = iIndexOf + 1;
            }
            if (i < strF.length()) {
                iVar.a(j0.d(strF.substring(i)));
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

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String get(int i) {
            if (i < this.size) {
                return this.segments[i];
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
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
        private f authority;
        private volatile int cachedFsi;
        private volatile int cachedSsi;
        private f fragment;
        private g path;
        private f query;
        private volatile String scheme;
        private f ssp;
        private final String uriString;

        private String A() {
            int iQ = q();
            if (iQ == -1) {
                return null;
            }
            return this.uriString.substring(iQ + 1);
        }

        private String B() {
            int i;
            String str = this.uriString;
            int iR = r();
            if (iR <= -1 || ((i = iR + 1) != str.length() && str.charAt(i) == '/')) {
                return C(str, iR);
            }
            return null;
        }

        static String C(String str, int i) {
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

        private String D() {
            int iIndexOf = this.uriString.indexOf(63, r());
            if (iIndexOf == -1) {
                return null;
            }
            int iQ = q();
            if (iQ == -1) {
                return this.uriString.substring(iIndexOf + 1);
            }
            if (iQ < iIndexOf) {
                return null;
            }
            return this.uriString.substring(iIndexOf + 1, iQ);
        }

        private String E() {
            int iR = r();
            if (iR == -1) {
                return null;
            }
            return this.uriString.substring(0, iR);
        }

        private String F() {
            int iR = r();
            int iQ = q();
            return iQ == -1 ? this.uriString.substring(iR + 1) : this.uriString.substring(iR + 1, iQ);
        }

        private int q() {
            if (this.cachedFsi != -2) {
                return this.cachedFsi;
            }
            int iIndexOf = this.uriString.indexOf(35, r());
            this.cachedFsi = iIndexOf;
            return iIndexOf;
        }

        private int r() {
            if (this.cachedSsi != -2) {
                return this.cachedSsi;
            }
            int iIndexOf = this.uriString.indexOf(58);
            this.cachedSsi = iIndexOf;
            return iIndexOf;
        }

        private f s() {
            f fVar = this.authority;
            if (fVar != null) {
                return fVar;
            }
            f fVarC = f.c(z(this.uriString, r()));
            this.authority = fVarC;
            return fVarC;
        }

        private f t() {
            f fVar = this.fragment;
            if (fVar != null) {
                return fVar;
            }
            f fVarC = f.c(A());
            this.fragment = fVarC;
            return fVarC;
        }

        private g u() {
            g gVar = this.path;
            if (gVar != null) {
                return gVar;
            }
            g gVarE = g.e(B());
            this.path = gVarE;
            return gVarE;
        }

        private f v() {
            f fVar = this.query;
            if (fVar != null) {
                return fVar;
            }
            f fVarC = f.c(D());
            this.query = fVarC;
            return fVarC;
        }

        private f x() {
            f fVar = this.ssp;
            if (fVar != null) {
                return fVar;
            }
            f fVarC = f.c(F());
            this.ssp = fVarC;
            return fVarC;
        }

        static String z(String str, int i) {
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

        @Override // com.disney.wdpro.httpclient.j0
        public c b() {
            return y() ? new c().l(w()).e(s()).j(u()).k(v()).g(t()) : new c().l(w()).i(x()).g(t());
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String h() {
            return v().d();
        }

        @Override // com.disney.wdpro.httpclient.j0
        public List<String> l() {
            return u().g();
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String m() {
            return v().a();
        }

        @Override // com.disney.wdpro.httpclient.j0
        public String toString() {
            return this.uriString;
        }

        public String w() {
            if (!"NOT CACHED".equals(this.scheme)) {
                return this.scheme;
            }
            String strE = E();
            this.scheme = strE;
            return strE;
        }

        public boolean y() {
            int iR = r();
            if (iR == -1) {
                return true;
            }
            int i = iR + 1;
            return this.uriString.length() != i && this.uriString.charAt(i) == '/';
        }

        private j(String str) {
            super();
            this.cachedSsi = -2;
            this.cachedFsi = -2;
            this.scheme = "NOT CACHED";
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
        return e(str, false, com.google.common.base.e.c, false);
    }

    public static String e(String str, boolean z, Charset charset, boolean z2) {
        int iN;
        int iN2;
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
                    if (i3 < str.length() && (iN = n(str.charAt(i2 + 1))) != -1 && (iN2 = n(str.charAt(i3))) != -1) {
                        byteArrayOutputStream.write((byte) ((iN << 4) + iN2));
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
            while (i3 < length && o(str.charAt(i3), str2)) {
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
            while (i2 < length && !o(str.charAt(i2), str2)) {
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

    private static int n(char c2) {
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

    private static boolean o(char c2, String str) {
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

    public static j0 p(String str) {
        return new j(str);
    }

    public abstract c b();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(j0 j0Var) {
        return toString().compareTo(j0Var.toString());
    }

    public boolean equals(Object obj) {
        if (obj instanceof j0) {
            return toString().equals(((j0) obj).toString());
        }
        return false;
    }

    public abstract String h();

    public int hashCode() {
        return toString().hashCode();
    }

    public abstract String j();

    public abstract List<String> l();

    public abstract String m();

    public abstract String toString();

    private j0() {
    }
}
