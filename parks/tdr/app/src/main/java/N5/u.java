package N5;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class u extends A.e.AbstractC0026e {
    private final int a;
    private final String b;
    private final String c;
    private final boolean d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
    static final class b extends A.e.AbstractC0026e.a {
        private Integer a;
        private String b;
        private String c;
        private Boolean d;

        b() {
        }

        @Override // N5.A.e.AbstractC0026e.a
        public A.e.AbstractC0026e a() {
            String str = "";
            if (this.a == null) {
                str = " platform";
            }
            if (this.b == null) {
                str = str + " version";
            }
            if (this.c == null) {
                str = str + " buildVersion";
            }
            if (this.d == null) {
                str = str + " jailbroken";
            }
            if (str.isEmpty()) {
                return new u(this.a.intValue(), this.b, this.c, this.d.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.A.e.AbstractC0026e.a
        public A.e.AbstractC0026e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.c = str;
            return this;
        }

        @Override // N5.A.e.AbstractC0026e.a
        public A.e.AbstractC0026e.a c(boolean z) {
            this.d = Boolean.valueOf(z);
            return this;
        }

        @Override // N5.A.e.AbstractC0026e.a
        public A.e.AbstractC0026e.a d(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }

        @Override // N5.A.e.AbstractC0026e.a
        public A.e.AbstractC0026e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.b = str;
            return this;
        }
    }

    @Override // N5.A.e.AbstractC0026e
    public String b() {
        return this.c;
    }

    @Override // N5.A.e.AbstractC0026e
    public int c() {
        return this.a;
    }

    @Override // N5.A.e.AbstractC0026e
    public String d() {
        return this.b;
    }

    @Override // N5.A.e.AbstractC0026e
    public boolean e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A.e.AbstractC0026e) {
            A.e.AbstractC0026e abstractC0026e = (A.e.AbstractC0026e) obj;
            if (this.a == abstractC0026e.c() && this.b.equals(abstractC0026e.d()) && this.c.equals(abstractC0026e.b()) && this.d == abstractC0026e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.d ? 1231 : 1237) ^ ((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.a + ", version=" + this.b + ", buildVersion=" + this.c + ", jailbroken=" + this.d + "}";
    }

    private u(int i, String str, String str2, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
    }
}
