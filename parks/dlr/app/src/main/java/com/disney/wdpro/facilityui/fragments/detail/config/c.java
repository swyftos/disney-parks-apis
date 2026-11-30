package com.disney.wdpro.facilityui.fragments.detail.config;

import java.util.List;
import javax.inject.Named;
import jo.CTAItemRow;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class c implements h {
    private final ho.b ctaProvider;
    protected final go.a provider;
    private final ho.b secondCtaProvider;

    public c(go.a aVar, ho.b bVar, @Named(ho.a.CTA_COMPOSITE_SECOND_ROW) ho.b bVar2) {
        this.provider = aVar;
        this.ctaProvider = bVar;
        this.secondCtaProvider = bVar2;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.h
    public go.a b() {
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
