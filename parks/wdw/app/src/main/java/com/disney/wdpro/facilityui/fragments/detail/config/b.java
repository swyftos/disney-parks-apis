package com.disney.wdpro.facilityui.fragments.detail.config;

import java.util.List;
import javax.inject.Named;
import yo.CTAItemRow;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements g {
    private final wo.b ctaProvider;
    protected final vo.a provider;
    private final wo.b secondCtaProvider;

    public b(vo.a aVar, wo.b bVar, @Named(wo.a.CTA_COMPOSITE_SECOND_ROW) wo.b bVar2) {
        this.provider = aVar;
        this.ctaProvider = bVar;
        this.secondCtaProvider = bVar2;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.g
    public vo.a b() {
        return this.provider;
    }

    protected void c(List<com.disney.wdpro.commons.adapter.g> list, com.disney.wdpro.facilityui.fragments.detail.q qVar) {
        if (!com.disney.wdpro.commons.utils.d.a(this.secondCtaProvider.a(qVar))) {
            list.add(new CTAItemRow(qVar, this.secondCtaProvider));
        }
        if (com.disney.wdpro.commons.utils.d.a(this.ctaProvider.a(qVar))) {
            return;
        }
        list.add(new CTAItemRow(qVar, this.ctaProvider));
    }
}
