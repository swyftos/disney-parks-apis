package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class b6 extends ti.a {

    @NotNull
    public final String n;
    public final boolean o;

    @Nullable
    public final j0 p;

    public static final class a extends ti.a.AbstractC0313a<b6> {

        @NotNull
        public String k;
        public boolean l;

        @Nullable
        public j0 m;

        public a() {
            super(6);
            this.k = ResidentOffersDataFactory.EMPTY_STRING;
        }

        @Override // ti.a.AbstractC0313a
        public final ti.a a() {
            return new b6(this);
        }
    }

    public b6(a aVar) {
        super(aVar);
        this.n = aVar.k;
        this.o = aVar.l;
        this.p = aVar.m;
    }

    @Override // ti.a
    public final void m() {
        ti.a.INSTANCE.a().j("Tap - Target: {Last view info: " + ri.a.a.b(this.n) + "} - Unresponsive: " + this.o);
    }
}
