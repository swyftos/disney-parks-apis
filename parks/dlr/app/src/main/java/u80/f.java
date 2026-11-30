package u80;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
final class f extends l {
    private final long a;
    private final Integer b;
    private final long c;
    private final byte[] d;
    private final String e;
    private final long f;
    private final o g;

    static final class b extends l.a {
        private Long a;
        private Integer b;
        private Long c;
        private byte[] d;
        private String e;
        private Long f;
        private o g;

        b() {
        }

        @Override // u80.l.a
        public l a() {
            String str = "";
            if (this.a == null) {
                str = " eventTimeMs";
            }
            if (this.c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.a.longValue(), this.b, this.c.longValue(), this.d, this.e, this.f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // u80.l.a
        public l.a b(Integer num) {
            this.b = num;
            return this;
        }

        @Override // u80.l.a
        public l.a c(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // u80.l.a
        public l.a d(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // u80.l.a
        public l.a e(o oVar) {
            this.g = oVar;
            return this;
        }

        @Override // u80.l.a
        l.a f(byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @Override // u80.l.a
        l.a g(String str) {
            this.e = str;
            return this;
        }

        @Override // u80.l.a
        public l.a h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }
    }

    @Override // u80.l
    public Integer b() {
        return this.b;
    }

    @Override // u80.l
    public long c() {
        return this.a;
    }

    @Override // u80.l
    public long d() {
        return this.c;
    }

    @Override // u80.l
    public o e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        o oVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.a == lVar.c() && ((num = this.b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.c == lVar.d()) {
                if (Arrays.equals(this.d, lVar instanceof f ? ((f) lVar).d : lVar.f()) && ((str = this.e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f == lVar.h() && ((oVar = this.g) != null ? oVar.equals(lVar.e()) : lVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // u80.l
    public byte[] f() {
        return this.d;
    }

    @Override // u80.l
    public String g() {
        return this.e;
    }

    @Override // u80.l
    public long h() {
        return this.f;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j2 = this.c;
        int iHashCode2 = (((((i ^ iHashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f;
        int i2 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        o oVar = this.g;
        return i2 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }

    private f(long j, Integer num, long j2, byte[] bArr, String str, long j3, o oVar) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = oVar;
    }
}
