package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class k {
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private final Map<gp.j.a, List<gp.j.a>> facetGroups = new HashMap();
    private final com.google.common.collect.o<gp.j.a, gp.j> facetCategoryMap = com.google.common.collect.o.K();

    public k(Context context, com.disney.wdpro.commons.utils.l lVar, gp.j[]... jVarArr) {
        this.context = context;
        this.glueTextUtil = lVar;
        for (gp.j[] jVarArr2 : jVarArr) {
            for (gp.j jVar : jVarArr2) {
                a(jVar);
            }
        }
    }

    public void a(gp.j jVar) {
        this.facetCategoryMap.put(jVar.getFacetCategoryType(), jVar);
    }

    public void b(gp.j.a aVar, gp.j.a... aVarArr) {
        this.facetGroups.put(aVar, q1.l(aVarArr));
    }

    public List<gp.a> c(List<FacilityFacet> list) {
        ArrayList<FacilityFacet> arrayListI = q1.i();
        ArrayList arrayListI2 = q1.i();
        arrayListI.addAll(FacilityFacet.filterByCategory(list, j(gp.j.a.ACCESSIBILITY_HEARING_VISUAL)));
        arrayListI.addAll(FacilityFacet.filterByCategory(list, j(gp.j.a.ACCESSIBILITY_MOBILITIES)));
        arrayListI.addAll(FacilityFacet.filterByCategory(list, j(gp.j.a.ACCESSIBILITY_SERVICE_ANIMALS)));
        for (FacilityFacet facilityFacet : arrayListI) {
            gp.a aVar = (gp.a) h(facilityFacet.getFacetId());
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

    public gp.j e(gp.j.a aVar) {
        Iterator it = this.facetCategoryMap.get(aVar).iterator();
        if (it.hasNext()) {
            return (gp.j) it.next();
        }
        return null;
    }

    public gp.j.a f(String str) {
        gp.j.a facetCategoryType = null;
        for (gp.j jVar : this.facetCategoryMap.values()) {
            if (this.context.getString(jVar.getValueResourceId()).equals(str)) {
                facetCategoryType = jVar.getFacetCategoryType();
            }
        }
        return facetCategoryType;
    }

    public String g(gp.j.a aVar) {
        return this.glueTextUtil.c(this.context.getString(((gp.k) e(aVar)).getDisplayStringResourceId()));
    }

    public gp.j h(String str) {
        for (gp.j jVar : this.facetCategoryMap.values()) {
            if (i(jVar).equals(str)) {
                return jVar;
            }
        }
        return null;
    }

    public String i(gp.j jVar) {
        return jVar != null ? this.context.getString(jVar.getValueResourceId()) : "";
    }

    public String j(gp.j.a aVar) {
        gp.j jVarE = e(aVar);
        return jVarE != null ? this.context.getString(jVarE.getValueResourceId()) : "";
    }

    public List<gp.j.a> k(gp.j.a aVar) {
        return this.facetGroups.containsKey(aVar) ? this.facetGroups.get(aVar) : new ArrayList();
    }
}
