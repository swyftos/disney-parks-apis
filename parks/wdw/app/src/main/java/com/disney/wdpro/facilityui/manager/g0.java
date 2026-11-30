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
import com.disney.wdpro.facility.model.FacilityPrice;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.SAYTItem;
import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.SearchItem;
import com.disney.wdpro.facility.model.SearchItemResultsData;
import com.disney.wdpro.facility.model.SearchItemType;
import com.disney.wdpro.facility.model.SelectionRequest;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.model.finderfilter.DynamicLocationFilterItem;
import com.disney.wdpro.facilityui.model.finderfilter.FilterSelections;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.model.finderfilter.FiltersQueryEvent;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFilterCategory;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.collect.g2;
import com.google.common.collect.q1;
import com.google.common.collect.u1;
import gp.CategoryFacilities;
import gp.SearchFinderItem;
import java.io.IOException;
import java.util.ArrayList;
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

/* JADX INFO: loaded from: classes3.dex */
public class g0 implements p {
    public static final long RESULT_WINDOW = 500;
    private static oo.m facilityRepository;
    private final AuthenticationManager authenticationManager;
    private final oo.d charactersRepository;
    private final Context context;
    private final oo.l facilityCategoryRepository;
    private final com.disney.wdpro.facilityui.fragments.y0 facilityConfig;
    private final ko.h facilitySearchApiClient;
    private final m facilityTypeContainer;
    private final gp.y finderItemSorter;
    private final oo.x glueTextRepository;
    private final LiveConfigurations liveConfigurations;
    private final com.disney.wdpro.commons.monitor.l locationManagerMonitor;
    private final oo.a0 mealPeriodRepository;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private final List<gp.b0> properties;
    private final oo.e0 schedulesRepository;
    private final com.disney.wdpro.commons.x time;
    private final Vendomatic vendomatic;
    private final oo.n waitTimesApiClient;

    @Inject
    public g0(Context context, com.disney.wdpro.commons.x xVar, oo.m mVar, oo.e0 e0Var, oo.d dVar, oo.a0 a0Var, oo.n nVar, ko.h hVar, List<gp.b0> list, m mVar2, gp.y yVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, Vendomatic vendomatic, com.disney.wdpro.commons.monitor.l lVar, oo.l lVar2, com.disney.wdpro.commons.n nVar2, AuthenticationManager authenticationManager, oo.x xVar2, LiveConfigurations liveConfigurations) {
        this.context = context;
        this.time = xVar;
        facilityRepository = mVar;
        this.schedulesRepository = e0Var;
        this.charactersRepository = dVar;
        this.mealPeriodRepository = a0Var;
        this.waitTimesApiClient = nVar;
        this.facilitySearchApiClient = hVar;
        this.properties = list;
        this.facilityTypeContainer = mVar2;
        this.finderItemSorter = yVar;
        this.facilityConfig = y0Var;
        this.vendomatic = vendomatic;
        this.locationManagerMonitor = lVar;
        this.facilityCategoryRepository = lVar2;
        this.parkAppConfiguration = nVar2;
        this.authenticationManager = authenticationManager;
        this.glueTextRepository = xVar2;
        this.liveConfigurations = liveConfigurations;
    }

    public static /* synthetic */ com.disney.wdpro.support.filter.w D(String str, CategoryFiltersOption categoryFiltersOption) {
        return new com.disney.wdpro.facilityui.model.finderfilter.d(str, categoryFiltersOption);
    }

    public static /* synthetic */ boolean E(gp.x xVar) {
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

    public static /* synthetic */ boolean J(Set set, gp.x xVar) {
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
        return (List) stream.filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.u
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return tVarJ.apply((CategoryFiltersOption) obj);
            }
        }).map(new Function() { // from class: com.disney.wdpro.facilityui.manager.v
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return g0.D(str, (CategoryFiltersOption) obj);
            }
        }).collect(Collectors.toList());
    }

    public static List<gp.x> N(Iterable<gp.x> iterable, gp.q qVar) {
        if (iterable == null) {
            return Collections.EMPTY_LIST;
        }
        return qVar == null ? com.google.common.collect.y0.r(iterable) : com.google.common.collect.y0.r(qVar.h(iterable, facilityRepository));
    }

    private FilterState O(CategoryListItem categoryListItem, List<com.disney.wdpro.support.filter.c> list, FilterSelections filterSelections) {
        u1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> u1VarR = R(list, filterSelections);
        ap.c cVar = new ap.c(u1VarR, true);
        return new FilterState(categoryListItem, cVar.d() != null ? new com.google.common.collect.y0.a().k(cVar.d()).m() : null, u1VarR, new gp.q.a().i(cVar.e()).j(cVar.c()).l(cVar.f()).h(), categoryListItem.getName(), true);
    }

    private List<com.disney.wdpro.support.filter.c> Q(CategoryFilters categoryFilters) {
        Stream<CategoryFiltersGroup> stream = categoryFilters.getFacetFilters().stream();
        final com.google.common.base.t tVarJ = com.google.common.base.u.j();
        Objects.requireNonNull(tVarJ);
        return (List) stream.filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.r
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return tVarJ.apply((CategoryFiltersGroup) obj);
            }
        }).filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.s
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return g0.F((CategoryFiltersGroup) obj);
            }
        }).map(new Function() { // from class: com.disney.wdpro.facilityui.manager.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.V((CategoryFiltersGroup) obj);
            }
        }).collect(Collectors.toList());
    }

    private u1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> R(List<com.disney.wdpro.support.filter.c> list, FilterSelections filterSelections) {
        com.google.common.collect.o oVarK = com.google.common.collect.o.K();
        Map<String, Boolean> mapF = filterSelections.f();
        Map<String, Boolean> mapD = filterSelections.d();
        Map<String, Boolean> mapC = filterSelections.c();
        for (com.disney.wdpro.support.filter.c cVar : list) {
            for (com.disney.wdpro.support.filter.w wVar : cVar.K1()) {
                if ((mapF.containsKey(wVar.getId()) && mapF.get(wVar.getId()).booleanValue()) || ((mapD.containsKey(wVar.getId()) && mapD.get(wVar.getId()).booleanValue()) || ((wVar instanceof com.disney.wdpro.facilityui.model.finderfilter.d) && mapC.containsKey(wVar.Z1()) && mapC.get(wVar.Z1()).booleanValue()))) {
                    oVarK.put(cVar, wVar);
                }
            }
        }
        return oVarK;
    }

    private com.disney.wdpro.support.filter.c S(CategoryFilters categoryFilters) {
        ArrayList arrayList = new ArrayList();
        String groupName = categoryFilters.getLocationFilters().get(0).getGroupName();
        ArrayList arrayListI = q1.i();
        for (int i = 0; i < categoryFilters.getLocationFilters().size(); i++) {
            CategoryFiltersGroup categoryFiltersGroup = categoryFilters.getLocationFilters().get(i);
            if (categoryFilters.getVisibleLocationFilters() > 0 && categoryFilters.getVisibleLocationFilters() < categoryFilters.getLocationFilters().size() && i < categoryFilters.getVisibleLocationFilters()) {
                arrayListI.add(categoryFiltersGroup.getGroupName());
            }
            for (CategoryFiltersOption categoryFiltersOption : categoryFiltersGroup.getOptions()) {
                arrayList.add(new DynamicLocationFilterItem(categoryFiltersOption.getFacetId(), categoryFiltersOption.getValue(), categoryFiltersGroup.getGroupName()));
            }
        }
        return new com.disney.wdpro.support.filter.c(groupName, gp.j.a.LOCATION, arrayList, arrayListI);
    }

    private List<Schedule> U(Facility.FacilityDataType... facilityDataTypeArr) {
        List<Schedule> listI = facilityDataTypeArr.length > 1 ? q1.i() : null;
        for (Facility.FacilityDataType facilityDataType : facilityDataTypeArr) {
            List<Schedule> listF = this.schedulesRepository.f(facilityDataType);
            if (listI == null) {
                listI = listF;
            } else {
                listI.addAll(listF);
            }
        }
        return listI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.disney.wdpro.support.filter.c V(CategoryFiltersGroup categoryFiltersGroup) {
        return new com.disney.wdpro.support.filter.c(categoryFiltersGroup.getGroupName(), new FinderFilterCategory(categoryFiltersGroup.getGroupName(), categoryFiltersGroup.getGroupId(), true), M(categoryFiltersGroup.getOptions(), categoryFiltersGroup.getGroupName()));
    }

    private List<Facility> W(List<Facility.FacilityDataType> list, List<String> list2) {
        return l.d(facilityRepository.a((Facility.FacilityDataType[]) list.toArray(new Facility.FacilityDataType[list.size()])), list2);
    }

    private List<gp.x> X(final Set<Facility.FacilityDataType> set, gp.q qVar) {
        List<String> listE = new com.disney.wdpro.facilityui.event.i(a0(), this.time).e();
        List<Facility> listI = q1.i();
        if (!listE.isEmpty()) {
            listI = facilityRepository.n(listE);
        }
        return (List) StreamSupport.stream(qVar.h(C(listI), facilityRepository).spliterator(), false).filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.w
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return g0.J(set, (gp.x) obj);
            }
        }).collect(Collectors.toList());
    }

    private FiltersQueryEvent Z(CategoryListItem categoryListItem) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        CategoryFilters categoryFiltersP = facilityRepository.p(categoryListItem.getId());
        if (categoryFiltersP == null) {
            return null;
        }
        if (!com.disney.wdpro.commons.utils.d.a(categoryFiltersP.getLocationFilters())) {
            com.disney.wdpro.support.filter.c cVarS = S(categoryFiltersP);
            if (cVarS.N0().isEmpty()) {
                arrayList2.add(cVarS.h1());
            }
            arrayList.add(cVarS);
        }
        arrayList.addAll(Q(categoryFiltersP));
        return new FiltersQueryEvent(arrayList, arrayList2, categoryFiltersP.getFeaturedFilters());
    }

    public static /* synthetic */ boolean a(SAYTItem sAYTItem) {
        return sAYTItem.getType() == null;
    }

    private com.disney.wdpro.dash.g<WaitTimeInfo> a0() {
        try {
            return this.waitTimesApiClient.a();
        } catch (IOException unused) {
            return new com.disney.wdpro.dash.h();
        }
    }

    private List<Schedule> b0(List<Schedule> list) {
        return list != null ? g2.from(new Comparator() { // from class: com.disney.wdpro.facilityui.manager.x
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return g0.G((Schedule) obj, (Schedule) obj2);
            }
        }).sortedCopy(list) : list;
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public com.disney.wdpro.facilityui.util.j0 A() {
        return new com.disney.wdpro.facilityui.util.j0(this.glueTextRepository.b());
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public void B(List<String> list, List<String> list2, List<String> list3) {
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

    @Override // com.disney.wdpro.facilityui.manager.p
    public List<gp.x> C(List<Facility> list) {
        if (list == null) {
            return null;
        }
        return q1.j(l.e(list, this.facilityTypeContainer));
    }

    protected com.disney.wdpro.facilityui.fragments.detail.p P(gp.x xVar) {
        boolean z;
        List list;
        List<FacilityPrice> list2;
        String str;
        boolean z2;
        List list3;
        Address address;
        gp.w.a type = xVar.getBuildingFacilityType().getType();
        String id = xVar.getId();
        List<gp.x> listC = C(facilityRepository.d(id));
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
        if (xVar instanceof gp.v) {
            Facility facilityK = ((gp.v) xVar).k();
            List<FacilityPrice> prices = facilityK.getPrices();
            List discounts = facilityK.getDiscounts() != null ? facilityK.getDiscounts() : listT;
            List policies = facilityK.getPolicies() != null ? facilityK.getPolicies() : listT;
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
        if (type == gp.w.a.DINING) {
            listT = T(id);
        }
        return new com.disney.wdpro.facilityui.fragments.detail.p(xVar, listC, listB0, listT, z2, xVar.getFacets(), com.disney.wdpro.facilityui.util.g0.b(this.properties), list3, list, address, z, list2, str, this.vendomatic);
    }

    protected List<MealPeriod> T(String str) {
        return g2.from(new Comparator() { // from class: com.disney.wdpro.facilityui.manager.q
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return g0.I((MealPeriod) obj, (MealPeriod) obj2);
            }
        }).sortedCopy(this.mealPeriodRepository.c(str, this.time.i()));
    }

    public com.disney.wdpro.dash.g<Facility> Y(String str) {
        try {
            return facilityRepository.i(str);
        } catch (Exception unused) {
            return new com.disney.wdpro.dash.h();
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public p.e b(String str) {
        p.e eVar = new p.e();
        Facility facilityFindWithId = facilityRepository.findWithId(str);
        if (facilityFindWithId != null) {
            eVar.setResult(facilityFindWithId);
        }
        return eVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public com.disney.wdpro.facilityui.util.p0 c(CategoryListItem categoryListItem, gp.q qVar) {
        com.disney.wdpro.dash.g<WaitTimeInfo> gVarA0 = a0();
        return new com.disney.wdpro.facilityui.util.p0(new com.disney.wdpro.facilityui.util.j0(gVarA0), this.time, facilityRepository, this.facilityTypeContainer, qVar, (List) Optional.ofNullable(this.facilityCategoryRepository.b(categoryListItem.getId()).getEntityTypes()).orElse(Collections.EMPTY_LIST));
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public com.disney.wdpro.facilityui.event.g d(String str, Object obj) {
        return new com.disney.wdpro.facilityui.event.g(b0(this.schedulesRepository.g(str)), obj);
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public Future<List<gp.x>> e(Facility.FacilityDataType facilityDataType) {
        return com.google.common.util.concurrent.i.e(C(facilityRepository.a((Facility.FacilityDataType[]) Collections.singletonList(facilityDataType).toArray(new Facility.FacilityDataType[1]))));
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public p.a f(List<String> list) {
        p.a aVar = new p.a();
        aVar.setResult(facilityRepository.n(list));
        return aVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public void g(String str, String str2, String str3, int i) {
        try {
            this.facilitySearchApiClient.e(new SelectionRequest(this.authenticationManager.getUserSwid(), str, str2, str3, i));
        } catch (IOException unused) {
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public SAYTItemResultsData h(String str) throws IOException {
        SAYTItemResultsData sAYTItemResultsDataA = this.facilitySearchApiClient.a(this.parkAppConfiguration.h(), str);
        List<SAYTItem> items = sAYTItemResultsDataA.getItems();
        ArrayList arrayListI = q1.i();
        com.google.common.collect.a1 a1VarA = com.google.common.collect.g0.q(facilityRepository.n((List) items.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.y
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return g0.a((SAYTItem) obj);
            }
        }).map(new Function() { // from class: com.disney.wdpro.facilityui.manager.z
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((SAYTItem) obj).getId();
            }
        }).collect(Collectors.toList()))).A(new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.manager.a0
            public final Object apply(Object obj) {
                return ((Facility) obj).getId();
            }
        });
        for (SAYTItem sAYTItem : items) {
            if (sAYTItem.getType() == null) {
                Facility facility = (Facility) a1VarA.get(sAYTItem.getId());
                if (facility != null) {
                    arrayListI.add(new SAYTItem(facility.getId(), facility.getIcon() != null ? facility.getIcon() : gp.v.DEFAULT_HEX_ICON, sAYTItem.getEmphasizedTitle()));
                }
            } else {
                arrayListI.add(sAYTItem);
            }
        }
        return new SAYTItemResultsData(arrayListI, sAYTItemResultsDataA.getSearchId());
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public com.disney.wdpro.facilityui.util.f i(gp.q qVar, List<gp.b0> list, gp.w wVar) {
        return new com.disney.wdpro.facilityui.util.f(new com.disney.wdpro.facilityui.util.j0(this.charactersRepository.a()), list, wVar, this.time, this.context, qVar);
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public Future<gp.v> j(String str) {
        Facility facilityFindWithId = facilityRepository.findWithId(str);
        if (facilityFindWithId == null) {
            return com.google.common.util.concurrent.i.d(new Exception(String.format("findWithId(%s) returned null", str)));
        }
        List<FacilityFacet> facets = facilityFindWithId.getFacets();
        if (facets == null) {
            facets = facilityRepository.k(str);
        }
        return com.google.common.util.concurrent.i.e(new gp.v(facilityFindWithId, facets, this.facilityTypeContainer.d(facilityFindWithId)));
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public Future<FilterState> k(CategoryListItem categoryListItem) {
        FilterSelections filterSelectionsL = (FilterSelections) com.google.common.base.p.b(com.disney.wdpro.commons.utils.x.j(this.context, FilterSelections.g(), (String) null, FilterSelections.h())).g(new FilterSelections());
        if (com.disney.wdpro.commons.x.v().getTime() - filterSelectionsL.getLastUpdatedTime() >= FilterSelections.i(this.liveConfigurations)) {
            filterSelectionsL = L();
        }
        FiltersQueryEvent filtersQueryEventZ = Z(categoryListItem);
        return com.google.common.util.concurrent.i.e(O(categoryListItem, filtersQueryEventZ != null ? filtersQueryEventZ.b() : q1.i(), filterSelectionsL));
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public com.disney.wdpro.facilityui.util.p0 l() {
        return new com.disney.wdpro.facilityui.util.p0(new com.disney.wdpro.commons.livedata.e(new com.disney.wdpro.facilityui.util.j0(a0()), 500L), this.time);
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public p.b m(gp.x xVar) {
        p.b bVar = new p.b();
        if (!(xVar instanceof gp.d)) {
            bVar.setResult(P(xVar));
            return bVar;
        }
        List list = Collections.EMPTY_LIST;
        bVar.setResult(new com.disney.wdpro.facilityui.fragments.detail.p(xVar, list, list, list, false, list, com.disney.wdpro.facilityui.util.g0.b(this.properties), list, list, null, true, null, null, this.vendomatic));
        return bVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public p.c n(String... strArr) {
        p.c cVar = new p.c();
        cVar.setResult(C(facilityRepository.m(strArr)));
        return cVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public com.disney.wdpro.facilityui.event.g o(String str, Facility.FacilityDataType... facilityDataTypeArr) {
        return new com.disney.wdpro.facilityui.event.g(U(facilityDataTypeArr), str);
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public p.d p(String str) {
        p.d dVar = new p.d();
        Facility facilityFindWithId = facilityRepository.findWithId(str);
        if (facilityFindWithId == null) {
            dVar.setException(new Exception(String.format("findWithId(%s) returned null", str)));
            return dVar;
        }
        List<FacilityFacet> facets = facilityFindWithId.getFacets();
        if (facets == null) {
            facets = facilityRepository.k(str);
        }
        dVar.setResult(new gp.v(facilityFindWithId, facets, this.facilityTypeContainer.d(facilityFindWithId)));
        return dVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public Future<FiltersQueryEvent> q(CategoryListItem categoryListItem) {
        FiltersQueryEvent filtersQueryEventZ = Z(categoryListItem);
        if (filtersQueryEventZ != null) {
            return com.google.common.util.concurrent.i.e(filtersQueryEventZ);
        }
        return com.google.common.util.concurrent.i.d(new Exception("No filter document found for category = " + categoryListItem.getName()));
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public p.c r(List<Facility.FacilityDataType> list, String... strArr) {
        p.c cVar = new p.c();
        cVar.setResult(C(W(list, q1.l(strArr))));
        return cVar;
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public Future<CategoryFacilities> s(CategoryListItem categoryListItem, gp.q qVar) {
        List<gp.x> list;
        List<gp.x> listC;
        List<gp.x> listN;
        List<gp.x> listX;
        Category categoryB = this.facilityCategoryRepository.b(categoryListItem.getId());
        if (categoryB == null) {
            return com.google.common.util.concurrent.i.d(new IllegalArgumentException("Trying to fetch non existing category.id = " + categoryListItem.getId()));
        }
        List entityTypes = categoryB.getEntityTypes();
        List<gp.x> listI = q1.i();
        List<gp.x> listI2 = q1.i();
        if (categoryListItem.getClientPopulated() == CategoryListItem.ClientPopulated.WAIT_TIMES) {
            listX = X(new HashSet(entityTypes), qVar);
            listN = listX;
        } else {
            if (com.disney.wdpro.commons.utils.d.a(categoryB.getCommonFacilities())) {
                if (!com.disney.wdpro.commons.utils.d.a(categoryB.getListFacilities())) {
                    listI = C(l.a(facilityRepository, categoryB.getListFacilities()));
                }
                if (!com.disney.wdpro.commons.utils.d.a(categoryB.getMapFacilities())) {
                    listI2 = C(l.a(facilityRepository, categoryB.getMapFacilities()));
                }
                list = listI2;
                listC = listI;
            } else {
                listC = C(l.a(facilityRepository, categoryB.getCommonFacilities()));
                list = listC;
            }
            if (com.disney.wdpro.commons.utils.d.a(entityTypes)) {
                entityTypes = com.google.common.collect.g0.q(listC).e(list).k(new com.google.common.base.t() { // from class: com.disney.wdpro.facilityui.manager.e0
                    public final boolean apply(Object obj) {
                        return g0.E((gp.x) obj);
                    }
                }).y(new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.manager.f0
                    public final Object apply(Object obj) {
                        return ((gp.x) obj).getType();
                    }
                }).w().a();
            }
            List<gp.x> listN2 = N(listC, qVar);
            listN = N(list, qVar);
            listX = listN2;
        }
        return com.google.common.util.concurrent.i.e(new CategoryFacilities(categoryListItem, entityTypes, listX, listN));
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public com.disney.wdpro.facilityui.event.g t(String str) {
        return d(str, this);
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public com.disney.wdpro.facilityui.util.j0 u(String str) {
        return new com.disney.wdpro.facilityui.util.j0(Y(str));
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public com.disney.wdpro.facilityui.event.g v(Facility.FacilityDataType... facilityDataTypeArr) {
        return new com.disney.wdpro.facilityui.event.g(b0(U(facilityDataTypeArr)));
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public Future<List<Facility>> w(Facility.FacilityDataType facilityDataType, String str) {
        return com.google.common.util.concurrent.i.e(W(Collections.singletonList(facilityDataType), Collections.singletonList(str)));
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public p.c x(String str) {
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
                com.google.common.collect.a1 a1VarA = com.google.common.collect.g0.q(C(facilityRepository.c((List) items.stream().filter(new Predicate() { // from class: com.disney.wdpro.facilityui.manager.b0
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return g0.K((SearchItem) obj);
                    }
                }).map(new Function() { // from class: com.disney.wdpro.facilityui.manager.c0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((SearchItem) obj).getId();
                    }
                }).collect(Collectors.toList()), false))).k(com.google.common.base.u.j()).A(new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.manager.d0
                    public final Object apply(Object obj) {
                        return ((gp.x) obj).getId();
                    }
                });
                ArrayList arrayListI = q1.i();
                for (SearchItem searchItem : items) {
                    if (searchItem.getType() == null || searchItem.getType() != SearchItemType.DEEPLINK_CONTAINER) {
                        gp.x xVar = (gp.x) a1VarA.get(searchItem.getId());
                        if (xVar != null) {
                            arrayListI.add(xVar);
                        }
                    } else if (!com.google.common.base.y.b(searchItem.getDeepLinkUrl())) {
                        arrayListI.add(new SearchFinderItem(searchItem));
                    }
                }
                p.c cVar = new p.c(searchItemResultsDataC.getSearchId());
                cVar.c(str2);
                cVar.setResult(arrayListI);
                return cVar;
            } catch (IOException unused) {
                p.c cVar2 = new p.c();
                cVar2.c(str2);
                cVar2.setResult(false);
                return cVar2;
            }
        } catch (IOException unused2) {
            str2 = str;
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public com.disney.wdpro.facilityui.util.f y(String str, List<gp.b0> list) {
        return new com.disney.wdpro.facilityui.util.f(new com.disney.wdpro.facilityui.util.j0(this.charactersRepository.b(str)), list, gp.e.CHARACTERS, this.time, this.context, null);
    }

    @Override // com.disney.wdpro.facilityui.manager.p
    public Future<List<CategoryListItem>> z() {
        return com.google.common.util.concurrent.i.e(this.facilityCategoryRepository.c());
    }
}
