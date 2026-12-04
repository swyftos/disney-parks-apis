package p029k6;

/* JADX INFO: compiled from: MessagingClientEvent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class a {
    private static final a p = new C0090a().a();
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

    /* JADX INFO: renamed from: k6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public static final class C0090a {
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

        C0090a() {
        }

        public a a() {
            return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
        }

        public C0090a b(String str) {
            this.m = str;
            return this;
        }

        public C0090a c(String str) {
            this.g = str;
            return this;
        }

        public C0090a d(String str) {
            this.o = str;
            return this;
        }

        public C0090a e(b bVar) {
            this.l = bVar;
            return this;
        }

        public C0090a f(String str) {
            this.c = str;
            return this;
        }

        public C0090a g(String str) {
            this.b = str;
            return this;
        }

        public C0090a h(c cVar) {
            this.d = cVar;
            return this;
        }

        public C0090a i(String str) {
            this.f = str;
            return this;
        }

        public C0090a j(int i) {
            this.h = i;
            return this;
        }

        public C0090a k(long j) {
            this.a = j;
            return this;
        }

        public C0090a l(d dVar) {
            this.e = dVar;
            return this;
        }

        public C0090a m(String str) {
            this.j = str;
            return this;
        }

        public C0090a n(int i) {
            this.i = i;
            return this;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum b implements Z5.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

        private final int a;

        b(int i) {
            this.a = i;
        }

        @Override // Z5.c
        public int getNumber() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum c implements Z5.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int a;

        c(int i) {
            this.a = i;
        }

        @Override // Z5.c
        public int getNumber() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum d implements Z5.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int a;

        d(int i) {
            this.a = i;
        }

        @Override // Z5.c
        public int getNumber() {
            return this.a;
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

    public static C0090a p() {
        return new C0090a();
    }

    @Z5.d(tag = 13)
    public String a() {
        return this.m;
    }

    @Z5.d(tag = 11)
    public long b() {
        return this.k;
    }

    @Z5.d(tag = 14)
    public long c() {
        return this.n;
    }

    @Z5.d(tag = 7)
    public String d() {
        return this.g;
    }

    @Z5.d(tag = 15)
    public String e() {
        return this.o;
    }

    @Z5.d(tag = 12)
    public b f() {
        return this.l;
    }

    @Z5.d(tag = 3)
    public String g() {
        return this.c;
    }

    @Z5.d(tag = 2)
    public String h() {
        return this.b;
    }

    @Z5.d(tag = 4)
    public c i() {
        return this.d;
    }

    @Z5.d(tag = 6)
    public String j() {
        return this.f;
    }

    @Z5.d(tag = 8)
    public int k() {
        return this.h;
    }

    @Z5.d(tag = 1)
    public long l() {
        return this.a;
    }

    @Z5.d(tag = 5)
    public d m() {
        return this.e;
    }

    @Z5.d(tag = 10)
    public String n() {
        return this.j;
    }

    @Z5.d(tag = 9)
    public int o() {
        return this.i;
    }
}
