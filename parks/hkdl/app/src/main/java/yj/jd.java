package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class jd extends ri.a {
    public final String n;
    public final int o;
    public final int p;
    public final int q;

    public static final class a extends ri.a.AbstractC0243a<jd> {
        public String k;
        public int l;
        public int m;
        public int n;

        public a() {
            super(10);
            this.k = "";
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new jd(this);
        }
    }

    public jd(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
        this.q = aVar.n;
    }

    @Override // ri.a
    public final void m() {
        aj.c cVarA = ri.a.INSTANCE.a();
        StringBuilder sb = new StringBuilder("Swipe ");
        pi.a aVar = pi.a.a;
        sb.append(aVar.a(this.o));
        sb.append(" Fast - Target: {Last view info: ");
        sb.append(aVar.b(this.n));
        sb.append('}');
        cVarA.j(sb.toString());
    }
}
