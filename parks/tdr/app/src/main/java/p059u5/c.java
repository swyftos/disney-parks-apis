package p059u5;

/* JADX INFO: compiled from: CharMatcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class c implements n<Character> {

    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class a extends c {
        a() {
        }

        @Override // p059u5.n
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.b(ch);
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class b extends a {
        private final char a;

        b(char c) {
            this.a = c;
        }

        @Override // p059u5.c
        public boolean e(char c) {
            return c == this.a;
        }

        public String toString() {
            return "CharMatcher.is('" + c.g(this.a) + "')";
        }
    }

    /* JADX INFO: renamed from: u5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class AbstractC0106c extends a {
        private final String a;

        AbstractC0106c(String str) {
            this.a = (String) m.j(str);
        }

        public final String toString() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class d extends AbstractC0106c {
        static final c b = new d();

        private d() {
            super("CharMatcher.none()");
        }

        @Override // p059u5.c
        public int c(CharSequence charSequence, int i) {
            m.l(i, charSequence.length());
            return -1;
        }

        @Override // p059u5.c
        public boolean e(char c) {
            return false;
        }
    }

    protected c() {
    }

    public static c d(char c) {
        return new b(c);
    }

    public static c f() {
        return d.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    public boolean b(Character ch) {
        return e(ch.charValue());
    }

    public int c(CharSequence charSequence, int i) {
        int length = charSequence.length();
        m.l(i, length);
        while (i < length) {
            if (e(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public abstract boolean e(char c);
}
