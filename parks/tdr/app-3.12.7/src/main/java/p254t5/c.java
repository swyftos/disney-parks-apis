package p254t5;

/* JADX INFO: compiled from: CharMatcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class c implements n<Character> {

    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class a extends c {
        a() {
        }

        @Override // p254t5.n
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.b(ch);
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f51842a;

        b(char c10) {
            this.f51842a = c10;
        }

        @Override // p254t5.c
        public boolean e(char c10) {
            return c10 == this.f51842a;
        }

        public String toString() {
            return "CharMatcher.is('" + c.g(this.f51842a) + "')";
        }
    }

    /* JADX INFO: renamed from: t5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class AbstractC0497c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f51843a;

        AbstractC0497c(String str) {
            this.f51843a = (String) m.j(str);
        }

        public final String toString() {
            return this.f51843a;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class d extends AbstractC0497c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final c f51844b = new d();

        private d() {
            super("CharMatcher.none()");
        }

        @Override // p254t5.c
        public int c(CharSequence charSequence, int i10) {
            m.l(i10, charSequence.length());
            return -1;
        }

        @Override // p254t5.c
        public boolean e(char c10) {
            return false;
        }
    }

    protected c() {
    }

    public static c d(char c10) {
        return new b(c10);
    }

    public static c f() {
        return d.f51844b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    public boolean b(Character ch) {
        return e(ch.charValue());
    }

    public int c(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        m.l(i10, length);
        while (i10 < length) {
            if (e(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public abstract boolean e(char c10);
}
