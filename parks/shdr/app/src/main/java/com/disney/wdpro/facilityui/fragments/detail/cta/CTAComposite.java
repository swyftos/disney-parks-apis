package com.disney.wdpro.facilityui.fragments.detail.cta;

import com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel;
import com.disney.wdpro.support.views.CallToAction;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CTAComposite implements CTAProvider {
    private final CTAProvider[] ctaProviders;

    public CTAComposite(CTAProvider... cTAProviderArr) {
        this.ctaProviders = (CTAProvider[]) Preconditions.checkNotNull(cTAProviderArr);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.cta.CTAProvider
    public List<CallToAction> getCTAs(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        for (CTAProvider cTAProvider : this.ctaProviders) {
            arrayList.addAll(cTAProvider.getCTAs(finderDetailViewModel));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.cta.CTAProvider
    public List<CallToAction> getCTAs(FinderDetailViewModel finderDetailViewModel, Boolean bool) {
        ArrayList arrayList = new ArrayList();
        for (CTAProvider cTAProvider : this.ctaProviders) {
            arrayList.addAll(cTAProvider.getCTAs(finderDetailViewModel, bool));
        }
        return arrayList;
    }
}
