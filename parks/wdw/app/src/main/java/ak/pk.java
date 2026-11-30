package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class pk extends ti.a {

    @NotNull
    public final String n;
    public final int o;
    public final int p;
    public final int q;

    public static final class a extends ti.a.AbstractC0313a<pk> {

        @NotNull
        public String k;
        public int l;
        public int m;
        public int n;

        public a() {
            super(9);
            this.k = ResidentOffersDataFactory.EMPTY_STRING;
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new pk(this);
        }
    }

    public pk(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
        this.q = aVar.n;
    }

    @Override // ti.a
    public final void m() {
        cj.c cVarA = ti.a.INSTANCE.a();
        StringBuilder sb = new StringBuilder("Swipe ");
        ri.a aVar = ri.a.a;
        sb.append(aVar.a(this.o));
        sb.append(" Slow - Target: {Last view info: ");
        sb.append(aVar.b(this.n));
        sb.append('}');
        cVarA.j(sb.toString());
    }
}
