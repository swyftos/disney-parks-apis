package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class fb extends ri.a {
    public final String n;

    public static final class a extends ri.a.AbstractC0243a<fb> {
        public String k;

        public a() {
            super(30);
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new fb(this);
        }
    }

    public fb(a aVar) {
        super(aVar);
        this.n = aVar.k;
    }

    @Override // ri.a
    public final void m() {
        ri.a.INSTANCE.a().j("ActivityEvent - name " + this.n);
    }
}
