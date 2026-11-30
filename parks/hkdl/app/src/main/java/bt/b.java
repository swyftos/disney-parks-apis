package bt;

import ft.CTAItemRow;
import java.util.List;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public abstract class b implements g {
    private final dt.b ctaProvider;
    protected final ct.a provider;
    private final dt.b secondCtaProvider;

    public b(ct.a aVar, dt.b bVar, @Named("CTACompositeSecondRow") dt.b bVar2) {
        this.provider = aVar;
        this.ctaProvider = bVar;
        this.secondCtaProvider = bVar2;
    }

    @Override // bt.g
    public ct.a b() {
        return this.provider;
    }

    protected void c(List<com.disney.wdpro.commons.adapter.g> list, zs.n nVar) {
        if (!bp.d.a(this.secondCtaProvider.a(nVar))) {
            list.add(new CTAItemRow(nVar, this.secondCtaProvider));
        }
        if (bp.d.a(this.ctaProvider.a(nVar))) {
            return;
        }
        list.add(new CTAItemRow(nVar, this.ctaProvider));
    }
}
