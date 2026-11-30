package ak;

/* JADX INFO: loaded from: classes13.dex */
public final class y2 extends ti.a {

    public static final class a extends ti.a.AbstractC0313a<y2> {
        public boolean k;

        public a() {
            super(-2);
            this.k = true;
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new y2(this);
        }
    }

    public y2(a aVar) {
        super(aVar);
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("Heap session start");
    }
}
