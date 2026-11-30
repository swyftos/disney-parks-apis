package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.facility.model.Address;
import com.disney.wdpro.facility.model.Category;
import com.disney.wdpro.facility.model.CategoryFilters;
import com.disney.wdpro.facility.model.CategoryFiltersGroup;
import com.disney.wdpro.facility.model.CategoryFiltersOption;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.SAYTItem;
import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.SearchItem;
import com.disney.wdpro.facility.model.SearchItemResultsData;
import com.disney.wdpro.facility.model.SearchItemType;
import com.disney.wdpro.facility.model.SelectionRequest;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.model.finderfilter.DynamicLocationFilterItem;
import com.disney.wdpro.facilityui.model.finderfilter.FilterSelections;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.model.finderfilter.FiltersQueryEvent;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFilterCategory;
import com.google.common.collect.d2;
import com.google.common.collect.n1;
import com.google.common.collect.r1;
import com.google.common.collect.x0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import javax.inject.Inject;
import ro.CategoryFacilities;
import ro.SearchFinderItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class e0 implements n {
    public static final long RESULT_WINDOW = 500;
    private static yn.l facilityRepository;
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;
    private final yn.c charactersRepository;
    private final Context context;
    private final yn.k facilityCategoryRepository;
    private final y0 facilityConfig;
    private final un.h facilitySearchApiClient;
    private final k facilityTypeContainer;
    private final ro.y finderItemSorter;
    private final yn.w glueTextRepository;
    private final LiveConfigurations liveConfigurations;
    private final com.disney.wdpro.commons.monitor.l locationManagerMonitor;
    private final yn.z mealPeriodRepository;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private final List<ro.a0> properties;
    private final yn.c0 schedulesRepository;
    private final com.disney.wdpro.commons.x time;
    private final Vendomatic vendomatic;
    private final yn.m waitTimesApiClient;

    @Inject
    public e0(Context context, com.disney.wdpro.commons.x xVar, yn.l lVar, yn.c0 c0Var, yn.c cVar, yn.z zVar, yn.m mVar, un.h hVar, List<ro.a0> list, k kVar, ro.y yVar, y0 y0Var, Vendomatic vendomatic, com.disney.wdpro.commons.monitor.l lVar2, yn.k kVar2, com.disney.wdpro.commons.n nVar, com.disney.wdpro.httpclient.authentication.f fVar, yn.w wVar, LiveConfigurations liveConfigurations) {
        this.context = context;
        this.time = xVar;
        facilityRepository = lVar;
        this.schedulesRepository = c0Var;
        this.charactersRepository = cVar;
        this.mealPeriodRepository = zVar;
        this.waitTimesApiClient = mVar;
        this.facilitySearchApiClient = hVar;
        this.properties = list;
        this.facilityTypeContainer = kVar;
        this.finderItemSorter = yVar;
        this.facilityConfig = y0Var;
        this.vendomatic = vendomatic;
        this.locationManagerMonitor = lVar2;
        this.facilityCategoryRepository = kVar2;
        this.parkAppConfiguration = nVar;
        this.authenticationManager = fVar;
        this.glueTextRepository = wVar;
        this.liveConfigurations = liveConfigurations;
    }

    public static /* synthetic */ boolean C(SAYTItem sAYTItem) {
        return sAYTItem.getType() == null;
    }

    public static /* synthetic */ com.disney.wdpro.support.filter.w D(String str, CategoryFiltersOption categoryFiltersOption) {
        return new com.disney.wdpro.facilityui.model.finderfilter.d(str, categoryFiltersOption);
    }

    public static /* synthetic */ boolean E(ro.x xVar) {
        return xVar.getType() != null;
    }

    public static /* synthetic */ boolean F(CategoryFiltersGroup categoryFiltersGroup) {
        return !com.disney.wdpro.commons.utils.d.a(categoryFiltersGroup.getOptions());
    }

    public static /* synthetic */ int G(Schedule schedule, Schedule schedule2) {
        if (schedule != null && schedule2 != null) {
            return Long.compare(schedule.getStartDate(), schedule2.getStartDate());
        }
        if (schedule == null && schedule2 == null) {
            return 0;
        }
        return schedule == null ? -1 : 1;
    }

    public static /* synthetic */ int I(MealPeriod mealPeriod, MealPeriod mealPeriod2) {
        String startTime = mealPeriod.getStartTime();
        String startTime2 = mealPeriod2.getStartTime();
        if (com.google.common.base.y.b(startTime) || com.google.common.base.y.b(startTime2)) {
            return 0;
        }
        return startTime.compareTo(startTime2);
    }

    public static /* synthetic */ boolean J(Set set, ro.x xVar) {
        return xVar != null && set.contains(xVar.getType());
    }

    public static /* synthetic */ boolean K(SearchItem searchItem) {
        return searchItem.getType() == null || searchItem.getType() != SearchItemType.DEEPLINK_CONTAINER;
    }

    private FilterSelections L() {
        FilterSelections filterSelections = new FilterSelections();
        com.disney.wdpro.commons.utils.x.q(this.context, FilterSelections.g(), filterSelections, FilterSelections.class);
        return filterSelections;
    }

    private List<com.disney.wdpro.support.filter.w> M(List<CategoryFiltersOption> list, final String str) {
        Stream<CategoryFiltersOption> stream = list.stream();
        final com.google.common.base.t tVarJ = com.google.common.base.u.j();
        Objects.requireNonNull(tVarJ);
        return (List) stream.filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.s
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return tVarJ.apply((CategoryFiltersOption) obj);
            }
        }).map(new Function() { // from class: com.disney.wdpro.facilityui.manager.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return e0.D(str, (CategoryFiltersOption) obj);
            }
        }).collect(Collectors.toList());
    }

    public static List<ro.x> N(Iterable<ro.x> iterable, ro.q qVar) {
        if (iterable == null) {
            return Collections.EMPTY_LIST;
        }
        return qVar == null ? com.google.common.collect.v0.q(iterable) : com.google.common.collect.v0.q(qVar.h(iterable, facilityRepository));
    }

    private FilterState O(CategoryListItem categoryListItem, List<com.disney.wdpro.support.filter.c> list, FilterSelections filterSelections) {
        r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> r1VarR = R(list, filterSelections);
        lo.c cVar = new lo.c(r1VarR, true);
        return new FilterState(categoryListItem, cVar.d() != null ? new com.google.common.collect.v0.a().k(cVar.d()).m() : null, r1VarR, new ro.q.a().i(cVar.e()).j(cVar.c()).l(cVar.f()).h(), categoryListItem.getName(), true);
    }

    private List<com.disney.wdpro.support.filter.c> Q(CategoryFilters categoryFilters) {
        Stream stream = categoryFilters.getFacetFilters().stream();
        final com.google.common.base.t tVarJ = com.google.common.base.u.j();
        Objects.requireNonNull(tVarJ);
        return (List) stream.filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.p
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return tVarJ.apply((CategoryFiltersGroup) obj);
            }
        }).filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.q
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return e0.F((CategoryFiltersGroup) obj);
            }
        }).map(new Function() { // from class: com.disney.wdpro.facilityui.manager.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.V((CategoryFiltersGroup) obj);
            }
        }).collect(Collectors.toList());
    }

    private r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> R(List<com.disney.wdpro.support.filter.c> list, FilterSelections filterSelections) {
        com.google.common.collect.m mVarM = com.google.common.collect.m.M();
        Map<String, Boolean> mapF = filterSelections.f();
        Map<String, Boolean> mapD = filterSelections.d();
        Map<String, Boolean> mapC = filterSelections.c();
        for (com.disney.wdpro.support.filter.c cVar : list) {
            for (com.disney.wdpro.support.filter.w wVar : cVar.Q1()) {
                if ((mapF.containsKey(wVar.getId()) && mapF.get(wVar.getId()).booleanValue()) || ((mapD.containsKey(wVar.getId()) && mapD.get(wVar.getId()).booleanValue()) || ((wVar instanceof com.disney.wdpro.facilityui.model.finderfilter.d) && mapC.containsKey(wVar.f2()) && mapC.get(wVar.f2()).booleanValue()))) {
                    mVarM.put(cVar, wVar);
                }
            }
        }
        return mVarM;
    }

    private com.disney.wdpro.support.filter.c S(CategoryFilters categoryFilters) {
        ArrayList arrayList = new ArrayList();
        String groupName = ((CategoryFiltersGroup) categoryFilters.getLocationFilters().get(0)).getGroupName();
        ArrayList arrayListI = n1.i();
        for (int i = 0; i < categoryFilters.getLocationFilters().size(); i++) {
            CategoryFiltersGroup categoryFiltersGroup = (CategoryFiltersGroup) categoryFilters.getLocationFilters().get(i);
            if (categoryFilters.getVisibleLocationFilters() > 0 && categoryFilters.getVisibleLocationFilters() < categoryFilters.getLocationFilters().size() && i < categoryFilters.getVisibleLocationFilters()) {
                arrayListI.add(categoryFiltersGroup.getGroupName());
            }
            for (CategoryFiltersOption categoryFiltersOption : categoryFiltersGroup.getOptions()) {
                arrayList.add(new DynamicLocationFilterItem(categoryFiltersOption.getFacetId(), categoryFiltersOption.getValue(), categoryFiltersGroup.getGroupName()));
            }
        }
        return new com.disney.wdpro.support.filter.c(groupName, ro.j.a.LOCATION, arrayList, arrayListI);
    }

    private List<Schedule> U(Facility.FacilityDataType... facilityDataTypeArr) {
        List<Schedule> listI = facilityDataTypeArr.length > 1 ? n1.i() : null;
        for (Facility.FacilityDataType facilityDataType : facilityDataTypeArr) {
            Collection<? extends Schedule> collectionF = this.schedulesRepository.f(facilityDataType);
            if (listI == null) {
                listI = collectionF;
            } else {
                listI.addAll(collectionF);
            }
        }
        return listI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.disney.wdpro.support.filter.c V(CategoryFiltersGroup categoryFiltersGroup) {
        return new com.disney.wdpro.support.filter.c(categoryFiltersGroup.getGroupName(), new FinderFilterCategory(categoryFiltersGroup.getGroupName(), categoryFiltersGroup.getGroupId(), true), M(categoryFiltersGroup.getOptions(), categoryFiltersGroup.getGroupName()));
    }

    private List<Facility> W(List<Facility.FacilityDataType> list, List<String> list2) {
        return j.d(facilityRepository.a((Facility.FacilityDataType[]) list.toArray(new Facility.FacilityDataType[list.size()])), list2);
    }

    private List<ro.x> X(final Set<Facility.FacilityDataType> set, ro.q qVar) {
        List<String> listE = new com.disney.wdpro.facilityui.event.i(a0(), this.time).e();
        List<Facility> listI = n1.i();
        if (!listE.isEmpty()) {
            listI = facilityRepository.m(listE);
        }
        return (List) StreamSupport.stream(qVar.h(B(listI), facilityRepository).spliterator(), false).filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.u
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return e0.J(set, (ro.x) obj);
            }
        }).collect(Collectors.toList());
    }

    private FiltersQueryEvent Z(CategoryListItem categoryListItem) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        CategoryFilters categoryFiltersN = facilityRepository.n(categoryListItem.getId());
        if (categoryFiltersN == null) {
            return null;
        }
        if (!com.disney.wdpro.commons.utils.d.a(categoryFiltersN.getLocationFilters())) {
            com.disney.wdpro.support.filter.c cVarS = S(categoryFiltersN);
            if (cVarS.P0().isEmpty()) {
                arrayList2.add(cVarS.m1());
            }
            arrayList.add(cVarS);
        }
        arrayList.addAll(Q(categoryFiltersN));
        return new FiltersQueryEvent(arrayList, arrayList2, categoryFiltersN.getFeaturedFilters());
    }

    private com.disney.wdpro.dash.g<WaitTimeInfo> a0() {
        try {
            return this.waitTimesApiClient.a();
        } catch (IOException unused) {
            return new com.disney.wdpro.dash.h();
        }
    }

    private List<Schedule> b0(List<Schedule> list) {
        return list != null ? d2.from(new Comparator() { // from class: com.disney.wdpro.facilityui.manager.v
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e0.G((Schedule) obj, (Schedule) obj2);
            }
        }).sortedCopy(list) : list;
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public void A(List<String> list, List<String> list2, List<String> list3) {
        Map<String, Boolean> map;
        Map<String, Boolean> mapC;
        synchronized (this) {
            try {
                FilterSelections filterSelections = (FilterSelections) com.google.common.base.p.b(com.disney.wdpro.commons.utils.x.j(this.context, FilterSelections.g(), (String) null, FilterSelections.h())).g(new FilterSelections());
                HashMap map2 = new HashMap();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    map2.put(it.next(), Boolean.TRUE);
                }
                if (list2.isEmpty() && list3.isEmpty()) {
                    map = filterSelections.d();
                    mapC = filterSelections.c();
                } else {
                    map = new HashMap<>();
                    HashMap map3 = new HashMap();
                    Iterator<String> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        map.put(it2.next(), Boolean.TRUE);
                    }
                    Iterator<String> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        map3.put(it3.next(), Boolean.TRUE);
                    }
                    mapC = map3;
                }
                com.disney.wdpro.commons.utils.x.q(this.context, FilterSelections.g(), new FilterSelections(map2, map, mapC), FilterSelections.h());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public List<ro.x> B(List<Facility> list) {
        if (list == null) {
            return null;
        }
        return n1.j(j.e(list, this.facilityTypeContainer));
    }

    protected com.disney.wdpro.facilityui.fragments.detail.p P(ro.x xVar) {
        boolean z;
        List<MealPeriod> list;
        List list2;
        String str;
        boolean z2;
        List<MealPeriod> list3;
        Address address;
        ro.w.a type = xVar.v1().getType();
        String id = xVar.getId();
        List<ro.x> listB = B(facilityRepository.c(id));
        List<Schedule> listB0 = b0(this.schedulesRepository.g(id));
        long time = com.disney.wdpro.commons.x.v().getTime();
        Iterator<Schedule> it = listB0.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Schedule next = it.next();
            if (next.getStartDate() <= time && next.getEndDate() >= time) {
                z = true;
                break;
            }
        }
        List<MealPeriod> listT = Collections.EMPTY_LIST;
        String href = null;
        if (xVar instanceof ro.v) {
            Facility facilityK = ((ro.v) xVar).k();
            List prices = facilityK.getPrices();
            List<MealPeriod> discounts = facilityK.getDiscounts() != null ? facilityK.getDiscounts() : listT;
            List<MealPeriod> policies = facilityK.getPolicies() != null ? facilityK.getPolicies() : listT;
            Address address2 = facilityK.getAddress();
            boolean zIsPrePaid = facilityK.isPrePaid();
            if (facilityK.getDeepLinks() != null && facilityK.getDeepLinks().getPlayAppDetail() != null) {
                href = facilityK.getDeepLinks().getPlayAppDetail().getHref();
            }
            str = href;
            list3 = policies;
            list2 = prices;
            list = discounts;
            address = address2;
            z2 = zIsPrePaid;
        } else {
            list = listT;
            list2 = null;
            str = null;
            z2 = false;
            list3 = list;
            address = null;
        }
        if (type == ro.w.a.DINING) {
            listT = T(id);
        }
        return new com.disney.wdpro.facilityui.fragments.detail.p(xVar, listB, listB0, listT, z2, xVar.getFacets(), com.disney.wdpro.facilityui.util.d0.b(this.properties), list3, list, address, z, list2, str, this.vendomatic);
    }

    protected List<MealPeriod> T(String str) {
        return d2.from(new Comparator() { // from class: com.disney.wdpro.facilityui.manager.o
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e0.I((MealPeriod) obj, (MealPeriod) obj2);
            }
        }).sortedCopy(this.mealPeriodRepository.c(str, this.time.i()));
    }

    public com.disney.wdpro.dash.g<Facility> Y(String str) {
        try {
            return facilityRepository.h(str);
        } catch (Exception unused) {
            return new com.disney.wdpro.dash.h();
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public com.disney.wdpro.facilityui.event.g a(String str, Object obj) {
        return new com.disney.wdpro.facilityui.event.g(b0(this.schedulesRepository.g(str)), obj);
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public Future<List<ro.x>> b(Facility.FacilityDataType facilityDataType) {
        return com.google.common.util.concurrent.i.e(B(facilityRepository.a((Facility.FacilityDataType[]) Collections.singletonList(facilityDataType).toArray(new Facility.FacilityDataType[1]))));
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public Future<CategoryFacilities> c(CategoryListItem categoryListItem, ro.q qVar) {
        List<ro.x> list;
        List<ro.x> listB;
        List<ro.x> listN;
        List<ro.x> listX;
        Category categoryB = this.facilityCategoryRepository.b(categoryListItem.getId());
        if (categoryB == null) {
            return com.google.common.util.concurrent.i.d(new IllegalArgumentException("Trying to fetch non existing category.id = " + categoryListItem.getId()));
        }
        List entityTypes = categoryB.getEntityTypes();
        List<ro.x> listI = n1.i();
        List<ro.x> listI2 = n1.i();
        if (categoryListItem.getClientPopulated() == CategoryListItem.ClientPopulated.WAIT_TIMES) {
            listX = X(new HashSet(entityTypes), qVar);
            listN = listX;
        } else {
            if (com.disney.wdpro.commons.utils.d.a(categoryB.getCommonFacilities())) {
                if (!com.disney.wdpro.commons.utils.d.a(categoryB.getListFacilities())) {
                    listI = B(j.a(facilityRepository, categoryB.getListFacilities()));
                }
                if (!com.disney.wdpro.commons.utils.d.a(categoryB.getMapFacilities())) {
                    listI2 = B(j.a(facilityRepository, categoryB.getMapFacilities()));
                }
                list = listI2;
                listB = listI;
            } else {
                listB = B(j.a(facilityRepository, categoryB.getCommonFacilities()));
                list = listB;
            }
            if (com.disney.wdpro.commons.utils.d.a(entityTypes)) {
                entityTypes = com.google.common.collect.e0.p(listB).e(list).k(new com.google.common.base.t() { // from class: com.disney.wdpro.facilityui.manager.c0
                    public final boolean apply(Object obj) {
                        return e0.E((ro.x) obj);
                    }
                }).y(new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.manager.d0
                    public final Object apply(Object obj) {
                        return ((ro.x) obj).getType();
                    }
                }).v().a();
            }
            List<ro.x> listN2 = N(listB, qVar);
            listN = N(list, qVar);
            listX = listN2;
        }
        return com.google.common.util.concurrent.i.e(new CategoryFacilities(categoryListItem, entityTypes, listX, listN));
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public n.a d(List<String> list) {
        n.a aVar = new n.a();
        aVar.setResult(facilityRepository.m(list));
        return aVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public void e(String str, String str2, String str3, int i) {
        try {
            this.facilitySearchApiClient.d(new SelectionRequest(this.authenticationManager.getUserSwid(), str, str2, str3, i));
        } catch (IOException unused) {
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public SAYTItemResultsData f(String str) throws IOException {
        SAYTItemResultsData sAYTItemResultsDataA = this.facilitySearchApiClient.a(this.parkAppConfiguration.h(), str);
        List<SAYTItem> items = sAYTItemResultsDataA.getItems();
        ArrayList arrayListI = n1.i();
        x0 x0VarA = com.google.common.collect.e0.p(facilityRepository.m((List) items.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.w
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return e0.C((SAYTItem) obj);
            }
        }).map(new Function() { // from class: com.disney.wdpro.facilityui.manager.x
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((SAYTItem) obj).getId();
            }
        }).collect(Collectors.toList()))).A(new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.manager.y
            public final Object apply(Object obj) {
                return ((Facility) obj).getId();
            }
        });
        for (SAYTItem sAYTItem : items) {
            if (sAYTItem.getType() == null) {
                Facility facility = (Facility) x0VarA.get(sAYTItem.getId());
                if (facility != null) {
                    arrayListI.add(new SAYTItem(facility.getId(), facility.getIcon() != null ? facility.getIcon() : ro.v.DEFAULT_HEX_ICON, sAYTItem.getEmphasizedTitle()));
                }
            } else {
                arrayListI.add(sAYTItem);
            }
        }
        return new SAYTItemResultsData(arrayListI, sAYTItemResultsDataA.getSearchId());
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public Future<ro.v> g(String str) {
        Facility facilityFindWithId = facilityRepository.findWithId(str);
        if (facilityFindWithId == null) {
            return com.google.common.util.concurrent.i.d(new Exception(String.format("findWithId(%s) returned null", str)));
        }
        List facets = facilityFindWithId.getFacets();
        if (facets == null) {
            facets = facilityRepository.j(str);
        }
        return com.google.common.util.concurrent.i.e(new ro.v(facilityFindWithId, (List<FacilityFacet>) facets, this.facilityTypeContainer.d(facilityFindWithId)));
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public Future<FilterState> h(CategoryListItem categoryListItem) {
        FilterSelections filterSelectionsL = (FilterSelections) com.google.common.base.p.b(com.disney.wdpro.commons.utils.x.j(this.context, FilterSelections.g(), (String) null, FilterSelections.h())).g(new FilterSelections());
        if (com.disney.wdpro.commons.x.v().getTime() - filterSelectionsL.getLastUpdatedTime() >= FilterSelections.i(this.liveConfigurations)) {
            filterSelectionsL = L();
        }
        FiltersQueryEvent filtersQueryEventZ = Z(categoryListItem);
        return com.google.common.util.concurrent.i.e(O(categoryListItem, filtersQueryEventZ != null ? filtersQueryEventZ.b() : n1.i(), filterSelectionsL));
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public com.disney.wdpro.facilityui.util.m0 i() {
        return new com.disney.wdpro.facilityui.util.m0(new com.disney.wdpro.commons.livedata.e(new com.disney.wdpro.facilityui.util.g0(a0()), 500L), this.time);
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public n.e j(String str) {
        n.e eVar = new n.e();
        Facility facilityFindWithId = facilityRepository.findWithId(str);
        if (facilityFindWithId != null) {
            eVar.setResult(facilityFindWithId);
        }
        return eVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public n.c k(String... strArr) {
        n.c cVar = new n.c();
        cVar.setResult(B(facilityRepository.l(strArr)));
        return cVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public com.disney.wdpro.facilityui.util.f l(ro.q qVar, List<ro.a0> list, ro.w wVar) {
        return new com.disney.wdpro.facilityui.util.f(new com.disney.wdpro.facilityui.util.g0(this.charactersRepository.a()), list, wVar, this.time, this.context, qVar);
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public com.disney.wdpro.facilityui.event.g m(String str, Facility.FacilityDataType... facilityDataTypeArr) {
        return new com.disney.wdpro.facilityui.event.g(U(facilityDataTypeArr), str);
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public n.d n(String str) {
        n.d dVar = new n.d();
        Facility facilityFindWithId = facilityRepository.findWithId(str);
        if (facilityFindWithId == null) {
            dVar.setException(new Exception(String.format("findWithId(%s) returned null", str)));
            return dVar;
        }
        List facets = facilityFindWithId.getFacets();
        if (facets == null) {
            facets = facilityRepository.j(str);
        }
        dVar.setResult(new ro.v(facilityFindWithId, (List<FacilityFacet>) facets, this.facilityTypeContainer.d(facilityFindWithId)));
        return dVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public Future<FiltersQueryEvent> o(CategoryListItem categoryListItem) {
        FiltersQueryEvent filtersQueryEventZ = Z(categoryListItem);
        if (filtersQueryEventZ != null) {
            return com.google.common.util.concurrent.i.e(filtersQueryEventZ);
        }
        return com.google.common.util.concurrent.i.d(new Exception("No filter document found for category = " + categoryListItem.getName()));
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public n.c p(List<Facility.FacilityDataType> list, String... strArr) {
        n.c cVar = new n.c();
        cVar.setResult(B(W(list, n1.l(strArr))));
        return cVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public com.disney.wdpro.facilityui.util.m0 q(CategoryListItem categoryListItem, ro.q qVar) {
        com.disney.wdpro.dash.g<WaitTimeInfo> gVarA0 = a0();
        return new com.disney.wdpro.facilityui.util.m0(new com.disney.wdpro.facilityui.util.g0(gVarA0), this.time, facilityRepository, this.facilityTypeContainer, qVar, (List) Optional.ofNullable(this.facilityCategoryRepository.b(categoryListItem.getId()).getEntityTypes()).orElse(Collections.EMPTY_LIST));
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public com.disney.wdpro.facilityui.event.g r(String str) {
        return a(str, this);
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public com.disney.wdpro.facilityui.util.g0 s(String str) {
        return new com.disney.wdpro.facilityui.util.g0(Y(str));
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public com.disney.wdpro.facilityui.event.g t(Facility.FacilityDataType... facilityDataTypeArr) {
        return new com.disney.wdpro.facilityui.event.g(b0(U(facilityDataTypeArr)));
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public Future<List<Facility>> u(Facility.FacilityDataType facilityDataType, String str) {
        return com.google.common.util.concurrent.i.e(W(Collections.singletonList(facilityDataType), Collections.singletonList(str)));
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public n.c v(String str) {
        String str2;
        SearchItemResultsData searchItemResultsDataC;
        try {
            Location locationC = this.locationManagerMonitor.c(true);
            try {
                if (locationC != null) {
                    str2 = str;
                    searchItemResultsDataC = this.facilitySearchApiClient.b(this.parkAppConfiguration.h(), str2, locationC.getLatitude(), locationC.getLongitude());
                } else {
                    str2 = str;
                    searchItemResultsDataC = this.facilitySearchApiClient.c(this.parkAppConfiguration.h(), str2);
                }
                List<SearchItem> items = searchItemResultsDataC.getItems();
                x0 x0VarA = com.google.common.collect.e0.p(B(facilityRepository.b((List) items.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.z
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return e0.K((SearchItem) obj);
                    }
                }).map(new Function() { // from class: com.disney.wdpro.facilityui.manager.a0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((SearchItem) obj).getId();
                    }
                }).collect(Collectors.toList()), false))).k(com.google.common.base.u.j()).A(new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.manager.b0
                    public final Object apply(Object obj) {
                        return ((ro.x) obj).getId();
                    }
                });
                ArrayList arrayListI = n1.i();
                for (SearchItem searchItem : items) {
                    if (searchItem.getType() == null || searchItem.getType() != SearchItemType.DEEPLINK_CONTAINER) {
                        ro.x xVar = (ro.x) x0VarA.get(searchItem.getId());
                        if (xVar != null) {
                            arrayListI.add(xVar);
                        }
                    } else if (!com.google.common.base.y.b(searchItem.getDeepLinkUrl())) {
                        arrayListI.add(new SearchFinderItem(searchItem));
                    }
                }
                n.c cVar = new n.c(searchItemResultsDataC.getSearchId());
                cVar.c(str2);
                cVar.setResult(arrayListI);
                return cVar;
            } catch (IOException unused) {
                n.c cVar2 = new n.c();
                cVar2.c(str2);
                cVar2.setResult(false);
                return cVar2;
            }
        } catch (IOException unused2) {
            str2 = str;
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public com.disney.wdpro.facilityui.util.f w(String str, List<ro.a0> list) {
        return new com.disney.wdpro.facilityui.util.f(new com.disney.wdpro.facilityui.util.g0(this.charactersRepository.b(str)), list, ro.e.CHARACTERS, this.time, this.context, null);
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public n.b x(ro.x xVar) {
        n.b bVar = new n.b();
        if (!(xVar instanceof ro.d)) {
            bVar.setResult(P(xVar));
            return bVar;
        }
        List list = Collections.EMPTY_LIST;
        bVar.setResult(new com.disney.wdpro.facilityui.fragments.detail.p(xVar, list, list, list, false, list, com.disney.wdpro.facilityui.util.d0.b(this.properties), list, list, null, true, null, null, this.vendomatic));
        return bVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public Future<List<CategoryListItem>> y() {
        return com.google.common.util.concurrent.i.e(this.facilityCategoryRepository.c());
    }

    @Override // com.disney.wdpro.facilityui.manager.n
    public com.disney.wdpro.facilityui.util.g0 z() {
        return new com.disney.wdpro.facilityui.util.g0(this.glueTextRepository.b());
    }
}
