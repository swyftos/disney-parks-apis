package p097h4;

import p071f4.d;
import p071f4.g;

/* JADX INFO: compiled from: AutoValue_SendRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f33931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f33932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d<?> f33933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g<?, byte[]> f33934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p071f4.c f33935e;

    /* JADX INFO: compiled from: AutoValue_SendRequest.java */
    static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o f33936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f33937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d<?> f33938c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g<?, byte[]> f33939d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p071f4.c f33940e;

        b() {
        }

        @Override // h4.n.a
        public n a() {
            String str = "";
            if (this.f33936a == null) {
                str = " transportContext";
            }
            if (this.f33937b == null) {
                str = str + " transportName";
            }
            if (this.f33938c == null) {
                str = str + " event";
            }
            if (this.f33939d == null) {
                str = str + " transformer";
            }
            if (this.f33940e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f33936a, this.f33937b, this.f33938c, this.f33939d, this.f33940e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // h4.n.a
        n.a b(p071f4.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f33940e = cVar;
            return this;
        }

        @Override // h4.n.a
        n.a c(d<?> dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f33938c = dVar;
            return this;
        }

        @Override // h4.n.a
        n.a d(g<?, byte[]> gVar) {
            if (gVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f33939d = gVar;
            return this;
        }

        @Override // h4.n.a
        public n.a e(o oVar) {
            if (oVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f33936a = oVar;
            return this;
        }

        @Override // h4.n.a
        public n.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f33937b = str;
            return this;
        }
    }

    @Override // p097h4.n
    public p071f4.c b() {
        return this.f33935e;
    }

    @Override // p097h4.n
    d<?> c() {
        return this.f33933c;
    }

    @Override // p097h4.n
    g<?, byte[]> e() {
        return this.f33934d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f33931a.equals(nVar.f()) && this.f33932b.equals(nVar.g()) && this.f33933c.equals(nVar.c()) && this.f33934d.equals(nVar.e()) && this.f33935e.equals(nVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p097h4.n
    public o f() {
        return this.f33931a;
    }

    @Override // p097h4.n
    public String g() {
        return this.f33932b;
    }

    public int hashCode() {
        return this.f33935e.hashCode() ^ ((((((((this.f33931a.hashCode() ^ 1000003) * 1000003) ^ this.f33932b.hashCode()) * 1000003) ^ this.f33933c.hashCode()) * 1000003) ^ this.f33934d.hashCode()) * 1000003);
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f33931a + ", transportName=" + this.f33932b + ", event=" + this.f33933c + ", transformer=" + this.f33934d + ", encoding=" + this.f33935e + "}";
    }

    private c(o oVar, String str, d<?> dVar, g<?, byte[]> gVar, p071f4.c cVar) {
        this.f33931a = oVar;
        this.f33932b = str;
        this.f33933c = dVar;
        this.f33934d = gVar;
        this.f33935e = cVar;
    }
}
