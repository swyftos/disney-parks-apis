package qt;

import android.content.Context;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class h {
    private final Context context;
    private final bp.l glueTextUtil;
    private final Map<au.j.a, List<au.j.a>> facetGroups = new HashMap();
    private final com.google.common.collect.k<au.j.a, au.j> facetCategoryMap = com.google.common.collect.k.L();

    public h(Context context, bp.l lVar, au.j[]... jVarArr) {
        this.context = context;
        this.glueTextUtil = lVar;
        for (au.j[] jVarArr2 : jVarArr) {
            for (au.j jVar : jVarArr2) {
                a(jVar);
            }
        }
    }

    public void a(au.j jVar) {
        this.facetCategoryMap.put(jVar.getCategoryType(), jVar);
    }

    public void b(au.j.a aVar, au.j.a... aVarArr) {
        this.facetGroups.put(aVar, com.google.common.collect.u0.k(aVarArr));
    }

    public List<au.a> c(List<FacilityFacet> list) {
        ArrayList<FacilityFacet> arrayListH = com.google.common.collect.u0.h();
        ArrayList arrayListH2 = com.google.common.collect.u0.h();
        arrayListH.addAll(FacilityFacet.filterByCategory(list, j(au.j.a.ACCESSIBILITY_HEARING_VISUAL)));
        arrayListH.addAll(FacilityFacet.filterByCategory(list, j(au.j.a.ACCESSIBILITY_MOBILITIES)));
        arrayListH.addAll(FacilityFacet.filterByCategory(list, j(au.j.a.ACCESSIBILITY_SERVICE_ANIMALS)));
        for (FacilityFacet facilityFacet : arrayListH) {
            au.a aVar = (au.a) h(facilityFacet.getFacetId());
            if (aVar != null) {
                aVar.setDisplayString(facilityFacet.getValue());
                arrayListH2.add(aVar);
            }
        }
        return arrayListH2;
    }

    public Context d() {
        return this.context;
    }

    public au.j e(au.j.a aVar) {
        Iterator it = this.facetCategoryMap.J(aVar).iterator();
        if (it.hasNext()) {
            return (au.j) it.next();
        }
        return null;
    }

    public au.j.a f(String str) {
        au.j.a categoryType = null;
        for (au.j jVar : this.facetCategoryMap.values()) {
            if (this.context.getString(jVar.getValueResourceId()).equals(str)) {
                categoryType = jVar.getCategoryType();
            }
        }
        return categoryType;
    }

    public String g(au.j.a aVar) {
        return this.glueTextUtil.c(this.context.getString(((au.k) e(aVar)).getDisplayStringResourceId()));
    }

    public au.j h(String str) {
        for (au.j jVar : this.facetCategoryMap.values()) {
            if (i(jVar).equals(str)) {
                return jVar;
            }
        }
        return null;
    }

    public String i(au.j jVar) {
        return jVar != null ? this.context.getString(jVar.getValueResourceId()) : "";
    }

    public String j(au.j.a aVar) {
        au.j jVarE = e(aVar);
        return jVarE != null ? this.context.getString(jVarE.getValueResourceId()) : "";
    }

    public List<au.j.a> k(au.j.a aVar) {
        return this.facetGroups.containsKey(aVar) ? this.facetGroups.get(aVar) : new ArrayList();
    }
}
