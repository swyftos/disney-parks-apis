package p099h6;

import p314y0.e;

/* JADX INFO: compiled from: MessagingClientEvent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f33985p = new C0339a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f33988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f33989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f33990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f33991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f33992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f33993h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f33994i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f33995j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f33996k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f33997l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f33998m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f33999n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f34000o;

    /* JADX INFO: renamed from: h6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public static final class C0339a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f34001a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f34002b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f34003c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f34004d = c.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f34005e = d.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f34006f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f34007g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f34008h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f34009i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f34010j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f34011k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private b f34012l = b.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f34013m = "";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f34014n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f34015o = "";

        C0339a() {
        }

        public a a() {
            return new a(this.f34001a, this.f34002b, this.f34003c, this.f34004d, this.f34005e, this.f34006f, this.f34007g, this.f34008h, this.f34009i, this.f34010j, this.f34011k, this.f34012l, this.f34013m, this.f34014n, this.f34015o);
        }

        public C0339a b(String str) {
            this.f34013m = str;
            return this;
        }

        public C0339a c(String str) {
            this.f34007g = str;
            return this;
        }

        public C0339a d(String str) {
            this.f34015o = str;
            return this;
        }

        public C0339a e(b bVar) {
            this.f34012l = bVar;
            return this;
        }

        public C0339a f(String str) {
            this.f34003c = str;
            return this;
        }

        public C0339a g(String str) {
            this.f34002b = str;
            return this;
        }

        public C0339a h(c cVar) {
            this.f34004d = cVar;
            return this;
        }

        public C0339a i(String str) {
            this.f34006f = str;
            return this;
        }

        public C0339a j(int i10) {
            this.f34008h = i10;
            return this;
        }

        public C0339a k(long j10) {
            this.f34001a = j10;
            return this;
        }

        public C0339a l(d dVar) {
            this.f34005e = dVar;
            return this;
        }

        public C0339a m(String str) {
            this.f34010j = str;
            return this;
        }

        public C0339a n(int i10) {
            this.f34009i = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum b implements W5.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f34020a;

        b(int i10) {
            this.f34020a = i10;
        }

        @Override // W5.c
        public int getNumber() {
            return this.f34020a;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum c implements W5.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f34026a;

        c(int i10) {
            this.f34026a = i10;
        }

        @Override // W5.c
        public int getNumber() {
            return this.f34026a;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum d implements W5.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f34032a;

        d(int i10) {
            this.f34032a = i10;
        }

        @Override // W5.c
        public int getNumber() {
            return this.f34032a;
        }
    }

    a(long j10, String str, String str2, c cVar, d dVar, String str3, String str4, int i10, int i11, String str5, long j11, b bVar, String str6, long j12, String str7) {
        this.f33986a = j10;
        this.f33987b = str;
        this.f33988c = str2;
        this.f33989d = cVar;
        this.f33990e = dVar;
        this.f33991f = str3;
        this.f33992g = str4;
        this.f33993h = i10;
        this.f33994i = i11;
        this.f33995j = str5;
        this.f33996k = j11;
        this.f33997l = bVar;
        this.f33998m = str6;
        this.f33999n = j12;
        this.f34000o = str7;
    }

    public static C0339a p() {
        return new C0339a();
    }

    @W5.d(tag = 13)
    public String a() {
        return this.f33998m;
    }

    @W5.d(tag = 11)
    public long b() {
        return this.f33996k;
    }

    @W5.d(tag = 14)
    public long c() {
        return this.f33999n;
    }

    @W5.d(tag = e.DOUBLE_FIELD_NUMBER)
    public String d() {
        return this.f33992g;
    }

    @W5.d(tag = 15)
    public String e() {
        return this.f34000o;
    }

    @W5.d(tag = 12)
    public b f() {
        return this.f33997l;
    }

    @W5.d(tag = 3)
    public String g() {
        return this.f33988c;
    }

    @W5.d(tag = 2)
    public String h() {
        return this.f33987b;
    }

    @W5.d(tag = 4)
    public c i() {
        return this.f33989d;
    }

    @W5.d(tag = e.STRING_SET_FIELD_NUMBER)
    public String j() {
        return this.f33991f;
    }

    @W5.d(tag = e.BYTES_FIELD_NUMBER)
    public int k() {
        return this.f33993h;
    }

    @W5.d(tag = 1)
    public long l() {
        return this.f33986a;
    }

    @W5.d(tag = 5)
    public d m() {
        return this.f33990e;
    }

    @W5.d(tag = 10)
    public String n() {
        return this.f33995j;
    }

    @W5.d(tag = 9)
    public int o() {
        return this.f33994i;
    }
}
