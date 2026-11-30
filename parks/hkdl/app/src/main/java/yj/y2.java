package yj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class y2 extends ri.a {

    public static final class a extends ri.a.AbstractC0243a<y2> {
        public boolean k;

        public a() {
            super(-2);
            this.k = true;
        }

        @Override // ri.a.AbstractC0243a
        public final ri.a a() {
            return new y2(this);
        }
    }

    public y2(a aVar) {
        super(aVar);
    }

    @Override // ri.a
    public final void m() {
        ri.a.INSTANCE.a().j("Heap session start");
    }
}
