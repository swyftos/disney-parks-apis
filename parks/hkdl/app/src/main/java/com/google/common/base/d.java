package com.google.common.base;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class d implements q<Character> {

    private static final class a extends d {
        final d a;
        final d b;

        a(d dVar, d dVar2) {
            this.a = (d) p.s(dVar);
            this.b = (d) p.s(dVar2);
        }

        @Override // com.google.common.base.d, com.google.common.base.q
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.d
        public boolean m(char c) {
            return this.a.m(c) && this.b.m(c);
        }

        @Override // com.google.common.base.d
        public String toString() {
            return "CharMatcher.and(" + this.a + ", " + this.b + ")";
        }
    }

    private static final class b extends j {
        static final d b = new b();

        private b() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.d
        public d b(d dVar) {
            return (d) p.s(dVar);
        }

        @Override // com.google.common.base.d
        public int g(CharSequence charSequence) {
            return charSequence.length() == 0 ? -1 : 0;
        }

        @Override // com.google.common.base.d
        public int h(CharSequence charSequence, int i) {
            int length = charSequence.length();
            p.v(i, length);
            if (i == length) {
                return -1;
            }
            return i;
        }

        @Override // com.google.common.base.d
        public boolean m(char c) {
            return true;
        }

        @Override // com.google.common.base.d
        public boolean n(CharSequence charSequence) {
            p.s(charSequence);
            return true;
        }

        @Override // com.google.common.base.d
        public boolean o(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.d.e, com.google.common.base.d
        public d p() {
            return d.q();
        }

        @Override // com.google.common.base.d
        public String s(CharSequence charSequence) {
            p.s(charSequence);
            return "";
        }

        @Override // com.google.common.base.d
        public String v(CharSequence charSequence) {
            p.s(charSequence);
            return "";
        }
    }

    private static final class c extends d {
        private final char[] a;

        public c(CharSequence charSequence) {
            char[] charArray = charSequence.toString().toCharArray();
            this.a = charArray;
            Arrays.sort(charArray);
        }

        @Override // com.google.common.base.d, com.google.common.base.q
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.d
        public boolean m(char c) {
            return Arrays.binarySearch(this.a, c) >= 0;
        }

        @Override // com.google.common.base.d
        public String toString() {
            StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c : this.a) {
                sb.append(d.u(c));
            }
            sb.append("\")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.d$d, reason: collision with other inner class name */
    private static final class C0002d extends j {
        static final d b = new C0002d();

        C0002d() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.d
        public boolean m(char c) {
            return c <= 127;
        }
    }

    static abstract class e extends d {
        e() {
        }

        @Override // com.google.common.base.d, com.google.common.base.q
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.d
        public d p() {
            return new l(this);
        }
    }

    private static final class f extends e {
        private final char a;

        f(char c) {
            this.a = c;
        }

        @Override // com.google.common.base.d
        public d b(d dVar) {
            return dVar.m(this.a) ? this : d.q();
        }

        @Override // com.google.common.base.d
        public boolean m(char c) {
            return c == this.a;
        }

        @Override // com.google.common.base.d.e, com.google.common.base.d
        public d p() {
            return d.k(this.a);
        }

        @Override // com.google.common.base.d
        public String toString() {
            return "CharMatcher.is('" + d.u(this.a) + "')";
        }
    }

    private static final class g extends e {
        private final char a;
        private final char b;

        g(char c, char c2) {
            this.a = c;
            this.b = c2;
        }

        @Override // com.google.common.base.d
        public boolean m(char c) {
            return c == this.a || c == this.b;
        }

        @Override // com.google.common.base.d
        public String toString() {
            return "CharMatcher.anyOf(\"" + d.u(this.a) + d.u(this.b) + "\")";
        }
    }

    private static final class h extends e {
        private final char a;

        h(char c) {
            this.a = c;
        }

        @Override // com.google.common.base.d
        public d b(d dVar) {
            return dVar.m(this.a) ? super.b(dVar) : dVar;
        }

        @Override // com.google.common.base.d
        public boolean m(char c) {
            return c != this.a;
        }

        @Override // com.google.common.base.d.e, com.google.common.base.d
        public d p() {
            return d.i(this.a);
        }

        @Override // com.google.common.base.d
        public String toString() {
            return "CharMatcher.isNot('" + d.u(this.a) + "')";
        }
    }

    private static final class i extends j {
        static final d b = new i();

        private i() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.common.base.d
        public boolean m(char c) {
            if (c > 31) {
                return c >= 127 && c <= 159;
            }
            return true;
        }
    }

    static abstract class j extends e {
        private final String a;

        j(String str) {
            this.a = (String) p.s(str);
        }

        @Override // com.google.common.base.d
        public final String toString() {
            return this.a;
        }
    }

    private static class k extends d {
        final d a;

        k(d dVar) {
            this.a = (d) p.s(dVar);
        }

        @Override // com.google.common.base.d, com.google.common.base.q
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.d
        public boolean m(char c) {
            return !this.a.m(c);
        }

        @Override // com.google.common.base.d
        public boolean n(CharSequence charSequence) {
            return this.a.o(charSequence);
        }

        @Override // com.google.common.base.d
        public boolean o(CharSequence charSequence) {
            return this.a.n(charSequence);
        }

        @Override // com.google.common.base.d
        public d p() {
            return this.a;
        }

        @Override // com.google.common.base.d
        public String toString() {
            return this.a + ".negate()";
        }
    }

    private static class l extends k {
        l(d dVar) {
            super(dVar);
        }
    }

    private static final class m extends j {
        static final d b = new m();

        private m() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.d
        public d b(d dVar) {
            p.s(dVar);
            return this;
        }

        @Override // com.google.common.base.d
        public int g(CharSequence charSequence) {
            p.s(charSequence);
            return -1;
        }

        @Override // com.google.common.base.d
        public int h(CharSequence charSequence, int i) {
            p.v(i, charSequence.length());
            return -1;
        }

        @Override // com.google.common.base.d
        public boolean m(char c) {
            return false;
        }

        @Override // com.google.common.base.d
        public boolean n(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // com.google.common.base.d
        public boolean o(CharSequence charSequence) {
            p.s(charSequence);
            return true;
        }

        @Override // com.google.common.base.d.e, com.google.common.base.d
        public d p() {
            return d.c();
        }

        @Override // com.google.common.base.d
        public String s(CharSequence charSequence) {
            return charSequence.toString();
        }

        @Override // com.google.common.base.d
        public String v(CharSequence charSequence) {
            return charSequence.toString();
        }
    }

    static final class n extends j {
        static final int b = Integer.numberOfLeadingZeros(31);
        static final d c = new n();

        n() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.d
        public boolean m(char c2) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c2) >>> b) == c2;
        }
    }

    protected d() {
    }

    public static d c() {
        return b.b;
    }

    public static d d(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return q();
        }
        if (length != 1) {
            return length != 2 ? new c(charSequence) : j(charSequence.charAt(0), charSequence.charAt(1));
        }
        return i(charSequence.charAt(0));
    }

    public static d f() {
        return C0002d.b;
    }

    public static d i(char c2) {
        return new f(c2);
    }

    private static g j(char c2, char c3) {
        return new g(c2, c3);
    }

    public static d k(char c2) {
        return new h(c2);
    }

    public static d l() {
        return i.b;
    }

    public static d q() {
        return m.b;
    }

    public static d r(CharSequence charSequence) {
        return d(charSequence).p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String u(char c2) {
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

    public static d w() {
        return n.c;
    }

    public d b(d dVar) {
        return new a(this, dVar);
    }

    @Override // com.google.common.base.q
    @Deprecated
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean apply(Character ch) {
        return m(ch.charValue());
    }

    public int g(CharSequence charSequence) {
        return h(charSequence, 0);
    }

    public int h(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        p.v(i2, length);
        while (i2 < length) {
            if (m(charSequence.charAt(i2))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public abstract boolean m(char c2);

    public boolean n(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!m(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public boolean o(CharSequence charSequence) {
        return g(charSequence) == -1;
    }

    public d p() {
        return new k(this);
    }

    public String s(CharSequence charSequence) {
        String string = charSequence.toString();
        int iG = g(string);
        if (iG == -1) {
            return string;
        }
        char[] charArray = string.toCharArray();
        int i2 = 1;
        while (true) {
            iG++;
            while (iG != charArray.length) {
                if (m(charArray[iG])) {
                    i2++;
                } else {
                    charArray[iG - i2] = charArray[iG];
                    iG++;
                }
            }
            return new String(charArray, 0, iG - i2);
        }
    }

    public String t(CharSequence charSequence) {
        return p().s(charSequence);
    }

    public String toString() {
        return super.toString();
    }

    public String v(CharSequence charSequence) {
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length && m(charSequence.charAt(i2))) {
            i2++;
        }
        int i3 = length - 1;
        while (i3 > i2 && m(charSequence.charAt(i3))) {
            i3--;
        }
        return charSequence.subSequence(i2, i3 + 1).toString();
    }
}
