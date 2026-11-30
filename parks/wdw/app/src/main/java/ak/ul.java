package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ul extends ti.a {
    public final long n;

    @NotNull
    public final String o;

    public static final class a extends ti.a.AbstractC0313a<ul> {
        public long k;

        @NotNull
        public String l;

        public a() {
            super(19);
            this.l = ResidentOffersDataFactory.EMPTY_STRING;
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new ul(this);
        }
    }

    public ul(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("Dynamic variable - Key: " + this.o + " - Value: " + this.n);
    }
}
