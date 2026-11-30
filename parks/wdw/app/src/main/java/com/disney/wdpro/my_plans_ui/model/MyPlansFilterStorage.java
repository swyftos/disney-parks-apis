package com.disney.wdpro.my_plans_ui.model;

import com.disney.wdpro.support.filter.u;
import com.disney.wdpro.support.filter.w;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.o;
import com.google.common.collect.q1;
import com.google.common.collect.u1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes10.dex */
@Singleton
public class MyPlansFilterStorage {
    private final List<OnFilterSelectedChangeObserver> filterSelectedChangeObservers = q1.i();
    private final List<OnFiltersChangeObserver> filtersChangeObservers = q1.i();
    private final o<u, w> selectedFilterItems = o.K();
    private final ArrayList<u> filterGroups = q1.i();
    private String swid = null;

    public interface OnFilterSelectedChangeObserver {
        void onFilterSelectedChange(o<u, w> oVar);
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
            p pVarP = g0.q(list).p(new t<u>() { // from class: com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage.1
                public boolean apply(u uVar2) {
                    return uVar2.getCategory().equals(uVar.getCategory());
                }
            });
            if (!pVarP.d()) {
                return false;
            }
            u uVar2 = (u) pVarP.c();
            if (!uVar2.h1().equals(uVar.h1()) || !compareFilterItemLists(uVar.K1(), uVar2.K1())) {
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
            if (!g0.q(list).p(new t<w>() { // from class: com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage.2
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
            it.next().onFiltersChange(q1.j(this.filterGroups));
        }
    }

    private void notifyFilterSelectedChangeObservers() {
        Iterator<OnFilterSelectedChangeObserver> it = this.filterSelectedChangeObservers.iterator();
        while (it.hasNext()) {
            it.next().onFilterSelectedChange(o.L(this.selectedFilterItems));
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
        return q1.j(this.filterGroups);
    }

    public o<u, w> getSelectedFilterItems(String str) {
        checkSwid(str);
        return o.L(this.selectedFilterItems);
    }

    public void removeOnFilterSelectedChangeObserver(OnFilterSelectedChangeObserver onFilterSelectedChangeObserver) {
        this.filterSelectedChangeObservers.remove(onFilterSelectedChangeObserver);
    }

    public void removeOnFiltersChangeObserver(OnFiltersChangeObserver onFiltersChangeObserver) {
        this.filtersChangeObservers.remove(onFiltersChangeObserver);
    }

    public void setSelectedFilterItems(u1<u, w> u1Var) {
        if (u1Var != null) {
            this.selectedFilterItems.clear();
            this.selectedFilterItems.n(u1Var);
        } else {
            this.selectedFilterItems.clear();
        }
        notifyFilterSelectedChangeObservers();
    }
}
