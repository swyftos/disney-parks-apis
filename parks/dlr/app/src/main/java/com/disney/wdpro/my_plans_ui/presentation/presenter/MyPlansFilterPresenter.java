package com.disney.wdpro.my_plans_ui.presentation.presenter;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.MyPlansFilterCategory;
import com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansAnalyticsManager;
import com.disney.wdpro.my_plans_ui.presentation.view.MyPlansFilterableView;
import com.disney.wdpro.my_plans_ui.util.ItemsMapping;
import com.disney.wdpro.profile_ui.mvp.BasePresenter;
import com.disney.wdpro.support.filter.u;
import com.disney.wdpro.support.filter.w;
import com.google.common.base.k;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.collect.e0;
import com.google.common.collect.m;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Singleton
public class MyPlansFilterPresenter extends MyPlansPresenter<MyPlansFilterableView> implements MyPlansFilterStorage.OnFilterSelectedChangeObserver {
    private final f authenticationManager;
    private final MyPlansFilterStorage storage;

    @Inject
    public MyPlansFilterPresenter(MyPlansConfiguration myPlansConfiguration, f fVar, MyPlansAnalyticsManager myPlansAnalyticsManager, MyPlansFilterStorage myPlansFilterStorage, Bus bus, ItemsMapping itemsMapping, com.disney.wdpro.httpclient.authentication.b bVar) {
        super(myPlansConfiguration, myPlansAnalyticsManager, bus, itemsMapping, bVar);
        this.authenticationManager = fVar;
        this.storage = myPlansFilterStorage;
    }

    private v0<String> getDates(Collection<w> collection) {
        return e0.p(collection).y(new k() { // from class: com.disney.wdpro.my_plans_ui.presentation.presenter.a
            public final Object apply(Object obj) {
                return ((w) obj).getId();
            }
        }).t();
    }

    private LinkedHashMap<String, List<UIItineraryItem>> getItemsByDate(LinkedHashMap<String, List<UIItineraryItem>> linkedHashMap, List<w> list, List<String> list2) {
        LinkedHashMap<String, List<UIItineraryItem>> linkedHashMap2 = new LinkedHashMap<>();
        for (w wVar : list) {
            for (String str : list2) {
                if (wVar.getId().equals(str)) {
                    linkedHashMap2.put(str, linkedHashMap.get(str));
                }
            }
        }
        return linkedHashMap2;
    }

    private LinkedHashMap<String, List<UIItineraryItem>> getItemsByType(List<String> list, HashMap<String, List<UIItineraryItem>> map) {
        LinkedHashMap<String, List<UIItineraryItem>> linkedHashMap = new LinkedHashMap<>();
        for (Map.Entry<String, List<UIItineraryItem>> entry : map.entrySet()) {
            ArrayList arrayListI = n1.i();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                arrayListI.addAll(getItemsGivenAType(entry, it.next()));
            }
            if (!arrayListI.isEmpty()) {
                linkedHashMap.put(entry.getKey(), arrayListI);
            }
        }
        return linkedHashMap;
    }

    private v0<UIItineraryItem> getItemsGivenAType(Map.Entry<String, List<UIItineraryItem>> entry, final String str) {
        return e0.p(entry.getValue()).k(new t() { // from class: com.disney.wdpro.my_plans_ui.presentation.presenter.d
            public final boolean apply(Object obj) {
                return ((UIItineraryItem) obj).getType().equals(str);
            }
        }).t();
    }

    private v0<String> getTypes(Collection<w> collection) {
        return e0.p(collection).y(new k() { // from class: com.disney.wdpro.my_plans_ui.presentation.presenter.e
            public final Object apply(Object obj) {
                return ((w) obj).getId();
            }
        }).t();
    }

    ArrayList<u> createFiltersFrom(Map<String, List<UIItineraryItem>> map) {
        ArrayList arrayListI = n1.i();
        LinkedHashSet<String> typeFilterExclusions = ((BasePresenter) this).view.getTypeFilterExclusions();
        Iterator<List<UIItineraryItem>> it = map.values().iterator();
        while (it.hasNext()) {
            for (UIItineraryItem uIItineraryItem : it.next()) {
                if (typeFilterExclusions == null || !typeFilterExclusions.contains(uIItineraryItem.getType())) {
                    com.disney.wdpro.support.filter.d dVar = new com.disney.wdpro.support.filter.d(uIItineraryItem.getType(), ((BasePresenter) this).view.getItemName(uIItineraryItem.getType(), false), false);
                    if (!arrayListI.contains(dVar)) {
                        arrayListI.add(dVar);
                    }
                }
            }
        }
        u cVar = new com.disney.wdpro.support.filter.c(((BasePresenter) this).view.getTypeFilterTitle(), MyPlansFilterCategory.TYPE, arrayListI);
        ArrayList arrayListI2 = n1.i();
        for (String str : map.keySet()) {
            arrayListI2.add(new com.disney.wdpro.support.filter.d(str, str, false));
        }
        return n1.l(new u[]{cVar, new com.disney.wdpro.support.filter.c(((BasePresenter) this).view.getDateFilterTitle(), MyPlansFilterCategory.DATE, arrayListI2)});
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.presenter.MyPlansPresenter
    protected void doInsertItems(LinkedHashMap<String, List<UIItineraryItem>> linkedHashMap) {
        super.doInsertItems(linkedHashMap);
        if (this.storage.changeFilterGroupsForUser(this.authenticationManager.getUserSwid(), createFiltersFrom(linkedHashMap))) {
            return;
        }
        ((BasePresenter) this).view.showFilterToggle();
        insertItemsFiltered(linkedHashMap, this.storage.getSelectedFilterItems(this.authenticationManager.getUserSwid()));
    }

    void insertItemsFiltered(LinkedHashMap<String, List<UIItineraryItem>> linkedHashMap, m<u, w> mVar) {
        p pVarO = e0.p(mVar.b()).o(new t() { // from class: com.disney.wdpro.my_plans_ui.presentation.presenter.b
            public final boolean apply(Object obj) {
                return MyPlansFilterCategory.DATE.equals(((u) obj).getCategory());
            }
        });
        p pVarO2 = e0.p(mVar.b()).o(new t() { // from class: com.disney.wdpro.my_plans_ui.presentation.presenter.c
            public final boolean apply(Object obj) {
                return MyPlansFilterCategory.TYPE.equals(((u) obj).getCategory());
            }
        });
        Collection<w> collectionI = pVarO.d() ? mVar.get((u) pVarO.c()) : n1.i();
        Collection<w> collectionI2 = pVarO2.d() ? mVar.get((u) pVarO2.c()) : n1.i();
        if (collectionI.isEmpty() && collectionI2.isEmpty()) {
            ((BasePresenter) this).view.insertAllItems(linkedHashMap, false);
            return;
        }
        if (collectionI.isEmpty()) {
            if (collectionI2.isEmpty()) {
                return;
            }
            ((BasePresenter) this).view.insertAllItems(getItemsByType(getTypes(collectionI2), linkedHashMap), true);
        } else {
            LinkedHashMap<String, List<UIItineraryItem>> itemsByDate = getItemsByDate(linkedHashMap, pVarO.d() ? ((u) pVarO.c()).Q1() : n1.i(), getDates(collectionI));
            if (collectionI2.isEmpty()) {
                ((BasePresenter) this).view.insertAllItems(itemsByDate, true);
            } else {
                ((BasePresenter) this).view.insertAllItems(getItemsByType(getTypes(collectionI2), itemsByDate), true);
            }
        }
    }

    @Override // com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage.OnFilterSelectedChangeObserver
    public void onFilterSelectedChange(m<u, w> mVar) {
        if (isViewAttached()) {
            insertItemsFiltered(((BasePresenter) this).view.getAllItems(), mVar);
        }
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.presenter.MyPlansPresenter
    @Subscribe
    public void onItemsMapped(ItemsMapping.ItemsEvent itemsEvent) {
        super.onItemsMapped(itemsEvent);
    }

    @Override // com.disney.wdpro.my_plans_ui.presentation.presenter.MyPlansPresenter
    @Subscribe
    public void onMyPlansEvent(MyPlansManager.MyPlansEvent myPlansEvent) {
        super.onMyPlansEvent(myPlansEvent);
        if (myPlansEvent.isSuccess() && isViewAttached()) {
            ((BasePresenter) this).view.hideFilterToggle();
        }
    }

    public void register() {
        super.register();
        this.storage.addOnFilterSelectedChangeObserver(this);
    }

    public void unregister() {
        super.unregister();
        this.storage.removeOnFilterSelectedChangeObserver(this);
    }
}
