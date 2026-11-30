package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.support.filter.u;
import com.disney.wdpro.support.filter.w;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.e0;
import com.google.common.collect.m;
import com.google.common.collect.n1;
import com.google.common.collect.r1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Singleton
public class MyPlansFilterStorage {
    private final List<OnFilterSelectedChangeObserver> filterSelectedChangeObservers = n1.i();
    private final List<OnFiltersChangeObserver> filtersChangeObservers = n1.i();
    private final m<u, w> selectedFilterItems = m.M();
    private final ArrayList<u> filterGroups = n1.i();
    private String swid = null;

    public interface OnFilterSelectedChangeObserver {
        void onFilterSelectedChange(m<u, w> mVar);
    }

    public interface OnFiltersChangeObserver {
        void onFiltersChange(ArrayList<u> arrayList);
    }

    @Inject
    public MyPlansFilterStorage() {
    }

    private boolean checkSwid(String str) {
        if (str != null && str.equals(this.swid)) {
            return true;
        }
        this.filterGroups.clear();
        this.selectedFilterItems.clear();
        this.swid = str;
        return false;
    }

    private static boolean compareFilterGroupLists(List<u> list, List<u> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (final u uVar : list2) {
            p pVarO = e0.p(list).o(new t<u>() { // from class: com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage.1
                public boolean apply(u uVar2) {
                    return uVar2.getCategory().equals(uVar.getCategory());
                }
            });
            if (!pVarO.d()) {
                return false;
            }
            u uVar2 = (u) pVarO.c();
            if (!uVar2.m1().equals(uVar.m1()) || !compareFilterItemLists(uVar.Q1(), uVar2.Q1())) {
                return false;
            }
        }
        return true;
    }

    private static boolean compareFilterItemLists(List<w> list, List<w> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (final w wVar : list2) {
            if (!e0.p(list).o(new t<w>() { // from class: com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage.2
                public boolean apply(w wVar2) {
                    return wVar2.equals(wVar);
                }
            }).d()) {
                return false;
            }
        }
        return true;
    }

    private void notifyFilterChangeObservers() {
        Iterator<OnFiltersChangeObserver> it = this.filtersChangeObservers.iterator();
        while (it.hasNext()) {
            it.next().onFiltersChange(n1.j(this.filterGroups));
        }
    }

    private void notifyFilterSelectedChangeObservers() {
        Iterator<OnFilterSelectedChangeObserver> it = this.filterSelectedChangeObservers.iterator();
        while (it.hasNext()) {
            it.next().onFilterSelectedChange(m.N(this.selectedFilterItems));
        }
    }

    public void addOnFilterSelectedChangeObserver(OnFilterSelectedChangeObserver onFilterSelectedChangeObserver) {
        this.filterSelectedChangeObservers.add(onFilterSelectedChangeObserver);
    }

    public void addOnFiltersChangeObserver(OnFiltersChangeObserver onFiltersChangeObserver) {
        this.filtersChangeObservers.add(onFiltersChangeObserver);
    }

    public boolean changeFilterGroupsForUser(String str, List<u> list) {
        boolean zCompareFilterGroupLists;
        boolean zCheckSwid = checkSwid(str);
        if (list != null) {
            zCompareFilterGroupLists = compareFilterGroupLists(this.filterGroups, list);
            this.filterGroups.clear();
            this.filterGroups.addAll(list);
        } else {
            this.filterGroups.clear();
            zCompareFilterGroupLists = false;
        }
        if (!zCompareFilterGroupLists) {
            notifyFilterChangeObservers();
        }
        boolean z = (zCompareFilterGroupLists && zCheckSwid) ? false : true;
        if (z) {
            this.selectedFilterItems.clear();
            notifyFilterSelectedChangeObservers();
        }
        return z;
    }

    public ArrayList<u> getFilterGroups(String str) {
        checkSwid(str);
        return n1.j(this.filterGroups);
    }

    public m<u, w> getSelectedFilterItems(String str) {
        checkSwid(str);
        return m.N(this.selectedFilterItems);
    }

    public void removeOnFilterSelectedChangeObserver(OnFilterSelectedChangeObserver onFilterSelectedChangeObserver) {
        this.filterSelectedChangeObservers.remove(onFilterSelectedChangeObserver);
    }

    public void removeOnFiltersChangeObserver(OnFiltersChangeObserver onFiltersChangeObserver) {
        this.filtersChangeObservers.remove(onFiltersChangeObserver);
    }

    public void setSelectedFilterItems(r1<u, w> r1Var) {
        if (r1Var != null) {
            this.selectedFilterItems.clear();
            this.selectedFilterItems.n(r1Var);
        } else {
            this.selectedFilterItems.clear();
        }
        notifyFilterSelectedChangeObservers();
    }
}
