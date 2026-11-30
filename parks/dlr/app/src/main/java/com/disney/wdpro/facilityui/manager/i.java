package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class i {
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private final Map<ro.j.a, List<ro.j.a>> facetGroups = new HashMap();
    private final com.google.common.collect.m<ro.j.a, ro.j> facetCategoryMap = com.google.common.collect.m.M();

    public i(Context context, com.disney.wdpro.commons.utils.l lVar, ro.j[]... jVarArr) {
        this.context = context;
        this.glueTextUtil = lVar;
        for (ro.j[] jVarArr2 : jVarArr) {
            for (ro.j jVar : jVarArr2) {
                a(jVar);
            }
        }
    }

    public void a(ro.j jVar) {
        this.facetCategoryMap.put(jVar.getFacetCategoryType(), jVar);
    }

    public void b(ro.j.a aVar, ro.j.a... aVarArr) {
        this.facetGroups.put(aVar, n1.l(aVarArr));
    }

    public List<ro.a> c(List<FacilityFacet> list) {
        ArrayList<FacilityFacet> arrayListI = n1.i();
        ArrayList arrayListI2 = n1.i();
        arrayListI.addAll(FacilityFacet.filterByCategory(list, j(ro.j.a.ACCESSIBILITY_HEARING_VISUAL)));
        arrayListI.addAll(FacilityFacet.filterByCategory(list, j(ro.j.a.ACCESSIBILITY_MOBILITIES)));
        arrayListI.addAll(FacilityFacet.filterByCategory(list, j(ro.j.a.ACCESSIBILITY_SERVICE_ANIMALS)));
        for (FacilityFacet facilityFacet : arrayListI) {
            ro.a aVar = (ro.a) h(facilityFacet.getFacetId());
            if (aVar != null) {
                aVar.setDisplayString(facilityFacet.getValue());
                arrayListI2.add(aVar);
            }
        }
        return arrayListI2;
    }

    public Context d() {
        return this.context;
    }

    public ro.j e(ro.j.a aVar) {
        Iterator it = this.facetCategoryMap.get(aVar).iterator();
        if (it.hasNext()) {
            return (ro.j) it.next();
        }
        return null;
    }

    public ro.j.a f(String str) {
        ro.j.a facetCategoryType = null;
        for (ro.j jVar : this.facetCategoryMap.values()) {
            if (this.context.getString(jVar.getValueResourceId()).equals(str)) {
                facetCategoryType = jVar.getFacetCategoryType();
            }
        }
        return facetCategoryType;
    }

    public String g(ro.j.a aVar) {
        return this.glueTextUtil.c(this.context.getString(((ro.k) e(aVar)).getDisplayStringResourceId()));
    }

    public ro.j h(String str) {
        for (ro.j jVar : this.facetCategoryMap.values()) {
            if (i(jVar).equals(str)) {
                return jVar;
            }
        }
        return null;
    }

    public String i(ro.j jVar) {
        return jVar != null ? this.context.getString(jVar.getValueResourceId()) : "";
    }

    public String j(ro.j.a aVar) {
        ro.j jVarE = e(aVar);
        return jVarE != null ? this.context.getString(jVarE.getValueResourceId()) : "";
    }

    public List<ro.j.a> k(ro.j.a aVar) {
        return this.facetGroups.containsKey(aVar) ? this.facetGroups.get(aVar) : new ArrayList();
    }
}
