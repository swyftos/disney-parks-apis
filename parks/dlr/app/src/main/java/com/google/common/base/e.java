package com.google.common.base;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class e implements t<Character> {

    private static final class a extends e {
        final e a;
        final e b;

        a(e eVar, e eVar2) {
            this.a = (e) s.s(eVar);
            this.b = (e) s.s(eVar2);
        }

        @Override // com.google.common.base.e, com.google.common.base.t
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            return this.a.n(c) && this.b.n(c);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.and(" + this.a + ", " + this.b + ")";
        }
    }

    private static final class b extends k {
        static final e b = new b();

        private b() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.e
        public e b(e eVar) {
            return (e) s.s(eVar);
        }

        @Override // com.google.common.base.e
        public int h(CharSequence charSequence) {
            return charSequence.length() == 0 ? -1 : 0;
        }

        @Override // com.google.common.base.e
        public int i(CharSequence charSequence, int i) {
            int length = charSequence.length();
            s.v(i, length);
            if (i == length) {
                return -1;
            }
            return i;
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            return true;
        }

        @Override // com.google.common.base.e
        public boolean o(CharSequence charSequence) {
            s.s(charSequence);
            return true;
        }

        @Override // com.google.common.base.e
        public boolean p(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.e.AbstractC0002e, com.google.common.base.e
        public e q() {
            return e.r();
        }

        @Override // com.google.common.base.e
        public String u(CharSequence charSequence) {
            s.s(charSequence);
            return "";
        }
    }

    private static final class c extends e {
        private final char[] a;

        public c(CharSequence charSequence) {
            char[] charArray = charSequence.toString().toCharArray();
            this.a = charArray;
            Arrays.sort(charArray);
        }

        @Override // com.google.common.base.e, com.google.common.base.t
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            return Arrays.binarySearch(this.a, c) >= 0;
        }

        @Override // com.google.common.base.e
        public String toString() {
            StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c : this.a) {
                sb.append(e.t(c));
            }
            sb.append("\")");
            return sb.toString();
        }
    }

    private static final class d extends k {
        static final e b = new d();

        d() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            return c <= 127;
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.e$e, reason: collision with other inner class name */
    static abstract class AbstractC0002e extends e {
        AbstractC0002e() {
        }

        @Override // com.google.common.base.e, com.google.common.base.t
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.e
        public e q() {
            return new m(this);
        }
    }

    private static final class f extends AbstractC0002e {
        private final char a;
        private final char b;

        f(char c, char c2) {
            s.d(c2 >= c);
            this.a = c;
            this.b = c2;
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            return this.a <= c && c <= this.b;
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.inRange('" + e.t(this.a) + "', '" + e.t(this.b) + "')";
        }
    }

    private static final class g extends AbstractC0002e {
        private final char a;

        g(char c) {
            this.a = c;
        }

        @Override // com.google.common.base.e
        public e b(e eVar) {
            return eVar.n(this.a) ? this : e.r();
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            return c == this.a;
        }

        @Override // com.google.common.base.e.AbstractC0002e, com.google.common.base.e
        public e q() {
            return e.l(this.a);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.is('" + e.t(this.a) + "')";
        }
    }

    private static final class h extends AbstractC0002e {
        private final char a;
        private final char b;

        h(char c, char c2) {
            this.a = c;
            this.b = c2;
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            return c == this.a || c == this.b;
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.anyOf(\"" + e.t(this.a) + e.t(this.b) + "\")";
        }
    }

    private static final class i extends AbstractC0002e {
        private final char a;

        i(char c) {
            this.a = c;
        }

        @Override // com.google.common.base.e
        public e b(e eVar) {
            return eVar.n(this.a) ? super.b(eVar) : eVar;
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            return c != this.a;
        }

        @Override // com.google.common.base.e.AbstractC0002e, com.google.common.base.e
        public e q() {
            return e.j(this.a);
        }

        @Override // com.google.common.base.e
        public String toString() {
            return "CharMatcher.isNot('" + e.t(this.a) + "')";
        }
    }

    private static final class j extends k {
        static final e b = new j();

        private j() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            if (c > 31) {
                return c >= 127 && c <= 159;
            }
            return true;
        }
    }

    static abstract class k extends AbstractC0002e {
        private final String a;

        k(String str) {
            this.a = (String) s.s(str);
        }

        @Override // com.google.common.base.e
        public final String toString() {
            return this.a;
        }
    }

    private static class l extends e {
        final e a;

        l(e eVar) {
            this.a = (e) s.s(eVar);
        }

        @Override // com.google.common.base.e, com.google.common.base.t
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            return !this.a.n(c);
        }

        @Override // com.google.common.base.e
        public boolean o(CharSequence charSequence) {
            return this.a.p(charSequence);
        }

        @Override // com.google.common.base.e
        public boolean p(CharSequence charSequence) {
            return this.a.o(charSequence);
        }

        @Override // com.google.common.base.e
        public e q() {
            return this.a;
        }

        @Override // com.google.common.base.e
        public String toString() {
            return this.a + ".negate()";
        }
    }

    private static class m extends l {
        m(e eVar) {
            super(eVar);
        }
    }

    private static final class n extends k {
        static final e b = new n();

        private n() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.e
        public e b(e eVar) {
            s.s(eVar);
            return this;
        }

        @Override // com.google.common.base.e
        public int h(CharSequence charSequence) {
            s.s(charSequence);
            return -1;
        }

        @Override // com.google.common.base.e
        public int i(CharSequence charSequence, int i) {
            s.v(i, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.e
        public boolean n(char c) {
            return false;
        }

        @Override // com.google.common.base.e
        public boolean o(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.e
        public boolean p(CharSequence charSequence) {
            s.s(charSequence);
            return true;
        }

        @Override // com.google.common.base.e.AbstractC0002e, com.google.common.base.e
        public e q() {
            return e.c();
        }

        @Override // com.google.common.base.e
        public String u(CharSequence charSequence) {
            return charSequence.toString();
        }
    }

    static final class o extends k {
        static final int b = Integer.numberOfLeadingZeros(31);
        static final e c = new o();

        o() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.e
        public boolean n(char c2) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c2) >>> b) == c2;
        }
    }

    protected e() {
    }

    public static e c() {
        return b.b;
    }

    public static e d(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return r();
        }
        if (length != 1) {
            return length != 2 ? new c(charSequence) : k(charSequence.charAt(0), charSequence.charAt(1));
        }
        return j(charSequence.charAt(0));
    }

    public static e f() {
        return d.b;
    }

    public static e g(char c2, char c3) {
        return new f(c2, c3);
    }

    public static e j(char c2) {
        return new g(c2);
    }

    private static h k(char c2, char c3) {
        return new h(c2, c3);
    }

    public static e l(char c2) {
        return new i(c2);
    }

    public static e m() {
        return j.b;
    }

    public static e r() {
        return n.b;
    }

    public static e s(CharSequence charSequence) {
        return d(charSequence).q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String t(char c2) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(c2 & 15);
            c2 = (char) (c2 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static e v() {
        return o.c;
    }

    public e b(e eVar) {
        return new a(this, eVar);
    }

    @Override // com.google.common.base.t
    @Deprecated
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean apply(Character ch) {
        return n(ch.charValue());
    }

    public int h(CharSequence charSequence) {
        return i(charSequence, 0);
    }

    public int i(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        s.v(i2, length);
        while (i2 < length) {
            if (n(charSequence.charAt(i2))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public abstract boolean n(char c2);

    public boolean o(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!n(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public boolean p(CharSequence charSequence) {
        return h(charSequence) == -1;
    }

    public e q() {
        return new l(this);
    }

    public String toString() {
        return super.toString();
    }

    public String u(CharSequence charSequence) {
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length && n(charSequence.charAt(i2))) {
            i2++;
        }
        int i3 = length - 1;
        while (i3 > i2 && n(charSequence.charAt(i3))) {
            i3--;
        }
        return charSequence.subSequence(i2, i3 + 1).toString();
    }
}
