package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class i0 extends j0 {
    @Inject
    public i0(Context context, gp.j.a aVar) {
        super(context, aVar);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.j0
    /* JADX INFO: renamed from: a */
    public void onBindViewHolder(j0.a aVar, final yo.t tVar) {
        aVar.header.setText(tVar.b(this.categoryType));
        List<FacilityFacet> listA = tVar.a(this.categoryType);
        Iterable iterableE = com.google.common.collect.k1.e(listA, new com.google.common.base.t() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.g0
            public final boolean apply(Object obj) {
                return tVar.getFinderDetailViewModel().i(gp.j.a.ALL_AGES).equals(((FacilityFacet) obj).getFacetId());
            }
        });
        if (iterableE.iterator().hasNext()) {
            listA = com.google.common.collect.q1.j(iterableE);
        }
        aVar.value.setText(com.disney.wdpro.facilityui.adapters.d.p(com.google.common.collect.k1.t(listA, new h0())));
    }
}
