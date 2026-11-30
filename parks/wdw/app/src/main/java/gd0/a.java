package gd0;

/* JADX INFO: loaded from: classes35.dex */
public final class a {
    private static final a p = new C0037a().a();
    private final long a;
    private final String b;
    private final String c;
    private final c d;
    private final d e;
    private final String f;
    private final String g;
    private final int h;
    private final int i;
    private final String j;
    private final long k;
    private final b l;
    private final String m;
    private final long n;
    private final String o;

    /* JADX INFO: renamed from: gd0.a$a, reason: collision with other inner class name */
    public static final class C0037a {
        private long a = 0;
        private String b = "";
        private String c = "";
        private c d = c.UNKNOWN;
        private d e = d.UNKNOWN_OS;
        private String f = "";
        private String g = "";
        private int h = 0;
        private int i = 0;
        private String j = "";
        private long k = 0;
        private b l = b.UNKNOWN_EVENT;
        private String m = "";
        private long n = 0;
        private String o = "";

        C0037a() {
        }

        public a a() {
            return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
        }

        public C0037a b(String str) {
            this.m = str;
            return this;
        }

        public C0037a c(String str) {
            this.g = str;
            return this;
        }

        public C0037a d(String str) {
            this.o = str;
            return this;
        }

        public C0037a e(b bVar) {
            this.l = bVar;
            return this;
        }

        public C0037a f(String str) {
            this.c = str;
            return this;
        }

        public C0037a g(String str) {
            this.b = str;
            return this;
        }

        public C0037a h(c cVar) {
            this.d = cVar;
            return this;
        }

        public C0037a i(String str) {
            this.f = str;
            return this;
        }

        public C0037a j(int i) {
            this.h = i;
            return this;
        }

        public C0037a k(long j) {
            this.a = j;
            return this;
        }

        public C0037a l(d dVar) {
            this.e = dVar;
            return this;
        }

        public C0037a m(String str) {
            this.j = str;
            return this;
        }

        public C0037a n(int i) {
            this.i = i;
            return this;
        }
    }

    public enum b implements vc0.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

        private final int number_;

        b(int i) {
            this.number_ = i;
        }

        @Override // vc0.c
        public int getNumber() {
            return this.number_;
        }
    }

    public enum c implements vc0.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int number_;

        c(int i) {
            this.number_ = i;
        }

        @Override // vc0.c
        public int getNumber() {
            return this.number_;
        }
    }

    public enum d implements vc0.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int number_;

        d(int i) {
            this.number_ = i;
        }

        @Override // vc0.c
        public int getNumber() {
            return this.number_;
        }
    }

    a(long j, String str, String str2, c cVar, d dVar, String str3, String str4, int i, int i2, String str5, long j2, b bVar, String str6, long j3, String str7) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = cVar;
        this.e = dVar;
        this.f = str3;
        this.g = str4;
        this.h = i;
        this.i = i2;
        this.j = str5;
        this.k = j2;
        this.l = bVar;
        this.m = str6;
        this.n = j3;
        this.o = str7;
    }

    public static C0037a p() {
        return new C0037a();
    }

    @vc0.d(tag = 13)
    public String a() {
        return this.m;
    }

    @vc0.d(tag = 11)
    public long b() {
        return this.k;
    }

    @vc0.d(tag = 14)
    public long c() {
        return this.n;
    }

    @vc0.d(tag = 7)
    public String d() {
        return this.g;
    }

    @vc0.d(tag = 15)
    public String e() {
        return this.o;
    }

    @vc0.d(tag = 12)
    public b f() {
        return this.l;
    }

    @vc0.d(tag = 3)
    public String g() {
        return this.c;
    }

    @vc0.d(tag = 2)
    public String h() {
        return this.b;
    }

    @vc0.d(tag = 4)
    public c i() {
        return this.d;
    }

    @vc0.d(tag = 6)
    public String j() {
        return this.f;
    }

    @vc0.d(tag = 8)
    public int k() {
        return this.h;
    }

    @vc0.d(tag = 1)
    public long l() {
        return this.a;
    }

    @vc0.d(tag = 5)
    public d m() {
        return this.e;
    }

    @vc0.d(tag = 10)
    public String n() {
        return this.j;
    }

    @vc0.d(tag = 9)
    public int o() {
        return this.i;
    }
}
