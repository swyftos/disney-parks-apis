package at;

import android.content.Context;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class g0 extends h0 {
    @Inject
    public g0(Context context, au.j.a aVar) {
        super(context, aVar);
    }

    @Override // at.h0, com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c */
    public void onBindViewHolder(h0.a aVar, final ft.t tVar) {
        aVar.header.setText(tVar.b(this.categoryType));
        List<FacilityFacet> listA = tVar.a(this.categoryType);
        Iterable iterableE = com.google.common.collect.r0.e(listA, new com.google.common.base.q() { // from class: at.e0
            public final boolean apply(Object obj) {
                return tVar.getFinderDetailViewModel().i(au.j.a.ALL_AGES).equals(((FacilityFacet) obj).getFacetId());
            }
        });
        if (iterableE.iterator().hasNext()) {
            listA = com.google.common.collect.u0.i(iterableE);
        }
        aVar.value.setText(ns.d.p(com.google.common.collect.r0.r(listA, new f0())));
    }
}
