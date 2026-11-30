package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ke extends ti.a {

    @NotNull
    public final String n;

    public static final class a extends ti.a.AbstractC0313a<ke> {

        @NotNull
        public String k;

        public a() {
            super(8);
            this.k = ResidentOffersDataFactory.EMPTY_STRING;
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new ke(this);
        }
    }

    public ke(a aVar) {
        super(aVar);
        this.n = aVar.k;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("Long press - Target: {Last view info: " + ri.a.a.b(this.n) + '}');
    }
}
