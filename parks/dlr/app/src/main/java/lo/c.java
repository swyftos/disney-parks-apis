package lo;

import com.disney.wdpro.support.filter.u;
import com.disney.wdpro.support.filter.w;
import com.google.common.base.s;
import com.google.common.collect.m;
import com.google.common.collect.n1;
import com.google.common.collect.r1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ro.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class c {
    private r1<u, w> filterSets;
    private List<w> locationFilterItems;
    private final List<String> locationIds = new ArrayList();
    private final List<String> locationNames = new ArrayList();
    private boolean omitLocations;

    public c(r1<u, w> r1Var, boolean z) {
        this.omitLocations = true;
        s.s(r1Var);
        this.filterSets = m.N(r1Var);
        this.omitLocations = z;
        if (a(j.a.LOCATION)) {
            i();
        }
        if (a(j.a.HEIGHT)) {
            h();
        }
    }

    private u b(com.disney.wdpro.support.filter.e eVar) {
        for (u uVar : this.filterSets.keySet()) {
            if (uVar.getCategory().equals(eVar)) {
                return uVar;
            }
        }
        return null;
    }

    private void h() {
        j.a aVar = j.a.HEIGHT;
        u uVarB = b(aVar);
        if (uVarB != null) {
            List listQ1 = uVarB.Q1();
            List<w> listG = g(aVar);
            this.filterSets.d(aVar);
            boolean z = false;
            for (int size = listQ1.size() - 1; size >= 0; size--) {
                w wVar = (w) listQ1.get(size);
                if (listG.contains(wVar)) {
                    z = true;
                }
                if (!listG.contains(wVar) && z) {
                    listG.add(wVar);
                }
            }
            w wVar2 = (w) listQ1.get(listQ1.size() - 1);
            if (!listG.contains(wVar2)) {
                listG.add(wVar2);
            }
            this.filterSets.c(uVarB, listG);
        }
    }

    private void i() {
        for (w wVar : g(j.a.LOCATION)) {
            this.locationIds.add(wVar.getId());
            this.locationNames.add(wVar.getValue());
        }
        if (this.omitLocations) {
            this.locationFilterItems = j(j.a.LOCATION);
        }
    }

    private List<w> j(com.disney.wdpro.support.filter.e eVar) {
        ArrayList arrayList = new ArrayList();
        m mVarM = m.M();
        for (u uVar : this.filterSets.keySet()) {
            if (uVar.getCategory().equals(eVar)) {
                arrayList.addAll(this.filterSets.get(uVar));
            } else {
                mVarM.c(uVar, this.filterSets.get(uVar));
            }
        }
        this.filterSets = mVarM;
        return arrayList;
    }

    public boolean a(com.disney.wdpro.support.filter.e eVar) {
        Iterator it = this.filterSets.keySet().iterator();
        while (it.hasNext()) {
            if (((u) it.next()).getCategory().equals(eVar)) {
                return true;
            }
        }
        return false;
    }

    public r1<u, w> c() {
        return this.filterSets;
    }

    public List<w> d() {
        return this.locationFilterItems;
    }

    public List<String> e() {
        return this.locationIds;
    }

    public Iterable<String> f() {
        return this.locationNames;
    }

    public List<w> g(com.disney.wdpro.support.filter.e eVar) {
        u uVarB = b(eVar);
        return uVarB != null ? n1.j(this.filterSets.get(uVarB)) : n1.i();
    }
}
