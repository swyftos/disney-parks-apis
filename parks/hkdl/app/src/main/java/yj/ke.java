package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ke extends ri.a {
    public final String n;

    public static final class a extends ri.a.AbstractC0243a<ke> {
        public String k;

        public a() {
            super(8);
            this.k = "";
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new ke(this);
        }
    }

    public ke(a aVar) {
        super(aVar);
        this.n = aVar.k;
    }

    @Override // ri.a
    public final void m() {
        ri.a.INSTANCE.a().j("Long press - Target: {Last view info: " + pi.a.a.b(this.n) + '}');
    }
}
