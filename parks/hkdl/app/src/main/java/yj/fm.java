package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class fm extends ri.a {
    public final String n;
    public final String o;

    public static final class a extends ri.a.AbstractC0243a<fm> {
        public String k;
        public String l;

        public a() {
            super(18);
            this.k = "";
            this.l = "";
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new fm(this);
        }
    }

    public fm(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
    }

    @Override // ri.a
    public final void m() {
        ri.a.INSTANCE.a().j("Dynamic variable - Key: " + this.o + " - Value: " + this.n);
    }
}
