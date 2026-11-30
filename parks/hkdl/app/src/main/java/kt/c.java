package kt;

import au.j;
import com.google.common.base.p;
import com.google.common.collect.k;
import com.google.common.collect.u0;
import com.google.common.collect.w0;
import e80.r;
import e80.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class c {
    private w0<r, s> filterSets;
    private List<s> locationFilterItems;
    private final List<String> locationIds = new ArrayList();
    private final List<String> locationNames = new ArrayList();
    private boolean omitLocations;

    public c(w0<r, s> w0Var, boolean z) {
        this.omitLocations = true;
        p.s(w0Var);
        this.filterSets = k.M(w0Var);
        this.omitLocations = z;
        if (a(j.a.LOCATION)) {
            i();
        }
        if (a(j.a.HEIGHT)) {
            h();
        }
    }

    private r b(e80.d dVar) {
        for (r rVar : this.filterSets.keySet()) {
            if (rVar.f0().equals(dVar)) {
                return rVar;
            }
        }
        return null;
    }

    private void h() {
        j.a aVar = j.a.HEIGHT;
        r rVarB = b(aVar);
        if (rVarB != null) {
            List listW1 = rVarB.W1();
            List<s> listG = g(aVar);
            this.filterSets.d(aVar);
            boolean z = false;
            for (int size = listW1.size() - 1; size >= 0; size--) {
                s sVar = (s) listW1.get(size);
                if (listG.contains(sVar)) {
                    z = true;
                }
                if (!listG.contains(sVar) && z) {
                    listG.add(sVar);
                }
            }
            s sVar2 = (s) listW1.get(listW1.size() - 1);
            if (!listG.contains(sVar2)) {
                listG.add(sVar2);
            }
            this.filterSets.c(rVarB, listG);
        }
    }

    private void i() {
        for (s sVar : g(j.a.LOCATION)) {
            this.locationIds.add(sVar.getId());
            this.locationNames.add(sVar.getValue());
        }
        if (this.omitLocations) {
            this.locationFilterItems = j(j.a.LOCATION);
        }
    }

    private List<s> j(e80.d dVar) {
        ArrayList arrayList = new ArrayList();
        k kVarL = k.L();
        for (r rVar : this.filterSets.keySet()) {
            if (rVar.f0().equals(dVar)) {
                arrayList.addAll(this.filterSets.get(rVar));
            } else {
                kVarL.c(rVar, this.filterSets.get(rVar));
            }
        }
        this.filterSets = kVarL;
        return arrayList;
    }

    public boolean a(e80.d dVar) {
        Iterator it = this.filterSets.keySet().iterator();
        while (it.hasNext()) {
            if (((r) it.next()).f0().equals(dVar)) {
                return true;
            }
        }
        return false;
    }

    public w0<r, s> c() {
        return this.filterSets;
    }

    public List<s> d() {
        return this.locationFilterItems;
    }

    public List<String> e() {
        return this.locationIds;
    }

    public Iterable<String> f() {
        return this.locationNames;
    }

    public List<s> g(e80.d dVar) {
        r rVarB = b(dVar);
        return rVarB != null ? u0.i(this.filterSets.get(rVarB)) : u0.h();
    }
}
