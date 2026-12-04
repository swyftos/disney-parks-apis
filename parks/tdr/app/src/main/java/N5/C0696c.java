package N5;

/* JADX INFO: renamed from: N5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0696c extends A.a {
    private final int a;
    private final String b;
    private final int c;
    private final int d;
    private final long e;
    private final long f;
    private final long g;
    private final String h;

    /* JADX INFO: renamed from: N5.c$b */
    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
    static final class b extends A.a.AbstractC0012a {
        private Integer a;
        private String b;
        private Integer c;
        private Integer d;
        private Long e;
        private Long f;
        private Long g;
        private String h;

        b() {
        }

        @Override // N5.A.a.AbstractC0012a
        public A.a a() {
            String str = "";
            if (this.a == null) {
                str = " pid";
            }
            if (this.b == null) {
                str = str + " processName";
            }
            if (this.c == null) {
                str = str + " reasonCode";
            }
            if (this.d == null) {
                str = str + " importance";
            }
            if (this.e == null) {
                str = str + " pss";
            }
            if (this.f == null) {
                str = str + " rss";
            }
            if (this.g == null) {
                str = str + " timestamp";
            }
            if (str.isEmpty()) {
                return new C0696c(this.a.intValue(), this.b, this.c.intValue(), this.d.intValue(), this.e.longValue(), this.f.longValue(), this.g.longValue(), this.h);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.a.AbstractC0012a
        public A.a.AbstractC0012a b(int i) {
            this.d = Integer.valueOf(i);
            return this;
        }

        @Override // N5.A.a.AbstractC0012a
        public A.a.AbstractC0012a c(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }

        @Override // N5.A.a.AbstractC0012a
        public A.a.AbstractC0012a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.b = str;
            return this;
        }

        @Override // N5.A.a.AbstractC0012a
        public A.a.AbstractC0012a e(long j) {
            this.e = Long.valueOf(j);
            return this;
        }

        @Override // N5.A.a.AbstractC0012a
        public A.a.AbstractC0012a f(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // N5.A.a.AbstractC0012a
        public A.a.AbstractC0012a g(long j) {
            this.f = Long.valueOf(j);
            return this;
        }

        @Override // N5.A.a.AbstractC0012a
        public A.a.AbstractC0012a h(long j) {
            this.g = Long.valueOf(j);
            return this;
        }

        @Override // N5.A.a.AbstractC0012a
        public A.a.AbstractC0012a i(String str) {
            this.h = str;
            return this;
        }
    }

    @Override // N5.A.a
    public int b() {
        return this.d;
    }

    @Override // N5.A.a
    public int c() {
        return this.a;
    }

    @Override // N5.A.a
    public String d() {
        return this.b;
    }

    @Override // N5.A.a
    public long e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.a) {
            A.a aVar = (A.a) obj;
            if (this.a == aVar.c() && this.b.equals(aVar.d()) && this.c == aVar.f() && this.d == aVar.b() && this.e == aVar.e() && this.f == aVar.g() && this.g == aVar.h() && ((str = this.h) != null ? str.equals(aVar.i()) : aVar.i() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // N5.A.a
    public int f() {
        return this.c;
    }

    @Override // N5.A.a
    public long g() {
        return this.f;
    }

    @Override // N5.A.a
    public long h() {
        return this.g;
    }

    public int hashCode() {
        int iHashCode = (((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j = this.e;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.g;
        int i3 = (i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        String str = this.h;
        return (str == null ? 0 : str.hashCode()) ^ i3;
    }

    @Override // N5.A.a
    public String i() {
        return this.h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.a + ", processName=" + this.b + ", reasonCode=" + this.c + ", importance=" + this.d + ", pss=" + this.e + ", rss=" + this.f + ", timestamp=" + this.g + ", traceFile=" + this.h + "}";
    }

    private C0696c(int i, String str, int i2, int i3, long j, long j2, long j3, String str2) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = str2;
    }
}
