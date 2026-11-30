package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f4 extends ri.a {
    public final String n;

    public static final class a extends ri.a.AbstractC0243a<f4> {
        public String k;

        public a() {
            super(22);
            this.k = "";
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new f4(this);
        }
    }

    public f4(a aVar) {
        super(aVar);
        this.n = aVar.k;
    }

    @Override // ri.a
    public final void m() {
        ri.a.INSTANCE.a().j("User identifier hashed sent " + this.n);
    }
}
