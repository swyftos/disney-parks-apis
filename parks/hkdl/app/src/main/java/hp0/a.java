package hp0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a {
    private C0027a a = new C0027a();
    private C0027a b = new C0027a();

    /* JADX INFO: renamed from: hp0.a$a, reason: collision with other inner class name */
    public class C0027a {
        private String a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;

        public C0027a() {
        }

        private String g(String str) {
            return str == null ? this.a : str;
        }

        public String a() {
            return g(this.c);
        }

        public String b() {
            return g(this.b);
        }

        public String c() {
            return g(this.g);
        }

        public String d() {
            return g(this.e);
        }

        public String e() {
            return g(this.f);
        }

        public String f() {
            return g(this.d);
        }
    }

    public C0027a a() {
        return this.b;
    }

    public C0027a b() {
        return this.a;
    }
}
