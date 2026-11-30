package com.disney.wdpro.my_plans_ui.presentation.presenter;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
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
import com.google.common.collect.g0;
import com.google.common.collect.o;
import com.google.common.collect.q1;
import com.google.common.collect.y0;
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

/* JADX INFO: loaded from: classes10.dex */
@Singleton
public class MyPlansFilterPresenter extends MyPlansPresenter<MyPlansFilterableView> implements MyPlansFilterStorage.OnFilterSelectedChangeObserver {
    private final AuthenticationManager authenticationManager;
    private final MyPlansFilterStorage storage;

    @Inject
    public MyPlansFilterPresenter(MyPlansConfiguration myPlansConfiguration, AuthenticationManager authenticationManager, MyPlansAnalyticsManager myPlansAnalyticsManager, MyPlansFilterStorage myPlansFilterStorage, Bus bus, ItemsMapping itemsMapping, AuthEnvironment authEnvironment) {
        super(myPlansConfiguration, myPlansAnalyticsManager, bus, itemsMapping, authEnvironment);
        this.authenticationManager = authenticationManager;
        this.storage = myPlansFilterStorage;
    }

    private y0<String> getDates(Collection<w> collection) {
        return g0.q(collection).y(new k() { // from class: com.disney.wdpro.my_plans_ui.presentation.presenter.a
            public final Object apply(Object obj) {
                return ((w) obj).getId();
            }
        }).u();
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
            ArrayList arrayListI = q1.i();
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

    private y0<UIItineraryItem> getItemsGivenAType(Map.Entry<String, List<UIItineraryItem>> entry, final String str) {
        return g0.q(entry.getValue()).k(new t() { // from class: com.disney.wdpro.my_plans_ui.presentation.presenter.d
            public final boolean apply(Object obj) {
                return ((UIItineraryItem) obj).getType().equals(str);
            }
        }).u();
    }

    private y0<String> getTypes(Collection<w> collection) {
        return g0.q(collection).y(new k() { // from class: com.disney.wdpro.my_plans_ui.presentation.presenter.e
            public final Object apply(Object obj) {
                return ((w) obj).getId();
            }
        }).u();
    }

    ArrayList<u> createFiltersFrom(Map<String, List<UIItineraryItem>> map) {
        ArrayList arrayListI = q1.i();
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
        ArrayList arrayListI2 = q1.i();
        for (String str : map.keySet()) {
            arrayListI2.add(new com.disney.wdpro.support.filter.d(str, str, false));
        }
        return q1.l(new u[]{cVar, new com.disney.wdpro.support.filter.c(((BasePresenter) this).view.getDateFilterTitle(), MyPlansFilterCategory.DATE, arrayListI2)});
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

    void insertItemsFiltered(LinkedHashMap<String, List<UIItineraryItem>> linkedHashMap, o<u, w> oVar) {
        p pVarP = g0.q(oVar.b()).p(new t() { // from class: com.disney.wdpro.my_plans_ui.presentation.presenter.b
            public final boolean apply(Object obj) {
                return MyPlansFilterCategory.DATE.equals(((u) obj).getCategory());
            }
        });
        p pVarP2 = g0.q(oVar.b()).p(new t() { // from class: com.disney.wdpro.my_plans_ui.presentation.presenter.c
            public final boolean apply(Object obj) {
                return MyPlansFilterCategory.TYPE.equals(((u) obj).getCategory());
            }
        });
        Collection<w> collectionI = pVarP.d() ? oVar.get((u) pVarP.c()) : q1.i();
        Collection<w> collectionI2 = pVarP2.d() ? oVar.get((u) pVarP2.c()) : q1.i();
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
            LinkedHashMap<String, List<UIItineraryItem>> itemsByDate = getItemsByDate(linkedHashMap, pVarP.d() ? ((u) pVarP.c()).K1() : q1.i(), getDates(collectionI));
            if (collectionI2.isEmpty()) {
                ((BasePresenter) this).view.insertAllItems(itemsByDate, true);
            } else {
                ((BasePresenter) this).view.insertAllItems(getItemsByType(getTypes(collectionI2), itemsByDate), true);
            }
        }
    }

    @Override // com.disney.wdpro.my_plans_ui.model.MyPlansFilterStorage.OnFilterSelectedChangeObserver
    public void onFilterSelectedChange(o<u, w> oVar) {
        if (isViewAttached()) {
            insertItemsFiltered(((BasePresenter) this).view.getAllItems(), oVar);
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
