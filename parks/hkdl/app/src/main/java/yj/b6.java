package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b6 extends ri.a {
    public final String n;
    public final boolean o;
    public final j0 p;

    public static final class a extends ri.a.AbstractC0243a<b6> {
        public String k;
        public boolean l;
        public j0 m;

        public a() {
            super(6);
            this.k = "";
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new b6(this);
        }
    }

    public b6(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
    }

    @Override // ri.a
    public final void m() {
        ri.a.INSTANCE.a().j("Tap - Target: {Last view info: " + pi.a.a.b(this.n) + "} - Unresponsive: " + this.o);
    }
}
