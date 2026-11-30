package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class fm extends ti.a {

    @NotNull
    public final String n;

    @NotNull
    public final String o;

    public static final class a extends ti.a.AbstractC0313a<fm> {

        @NotNull
        public String k;

        @NotNull
        public String l;

        public a() {
            super(18);
            this.k = ResidentOffersDataFactory.EMPTY_STRING;
            this.l = ResidentOffersDataFactory.EMPTY_STRING;
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new fm(this);
        }
    }

    public fm(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("Dynamic variable - Key: " + this.o + " - Value: " + this.n);
    }
}
