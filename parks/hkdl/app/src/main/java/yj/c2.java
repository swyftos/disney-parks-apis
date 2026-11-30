package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c2 extends ri.a {
    public final String n;

    public static final class a extends ri.a.AbstractC0243a<c2> {
        public String k;

        public a() {
            super(28);
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new c2(this);
        }
    }

    public c2(a aVar) {
        super(aVar);
        this.n = aVar.k;
    }

    @Override // ri.a
    public final void m() {
        ri.a.INSTANCE.a().j("EtrSessionEvent - " + this.n);
    }
}
