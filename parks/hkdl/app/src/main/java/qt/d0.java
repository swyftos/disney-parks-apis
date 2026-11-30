package qt;

import android.content.Context;
import android.location.Location;
import au.CategoryFacilities;
import au.SearchFinderItem;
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
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.model.finderfilter.DynamicLocationFilterItem;
import com.disney.wdpro.facilityui.model.finderfilter.FilterSelections;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.model.finderfilter.FiltersQueryEvent;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFilterCategory;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.common.collect.i1;
import com.google.common.collect.w0;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class d0 implements m {
    private static js.m facilityRepository;
    private final AuthenticationManager authenticationManager;
    private final js.d charactersRepository;
    private final Context context;
    private final js.l facilityCategoryRepository;
    private final y0 facilityConfig;
    private final gs.h facilitySearchApiClient;
    private final j facilityTypeContainer;
    private final au.y finderItemSorter;
    private final js.x glueTextRepository;
    private final LiveConfigurations liveConfigurations;
    private final com.disney.wdpro.commons.monitor.l locationManagerMonitor;
    private final js.a0 mealPeriodRepository;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private final List<au.a0> properties;
    private final js.d0 schedulesRepository;
    private final com.disney.wdpro.commons.x time;
    private final Vendomatic vendomatic;
    private final js.n waitTimesApiClient;

    @Inject
    public d0(Context context, com.disney.wdpro.commons.x xVar, js.m mVar, js.d0 d0Var, js.d dVar, js.a0 a0Var, js.n nVar, gs.h hVar, List<au.a0> list, j jVar, au.y yVar, y0 y0Var, Vendomatic vendomatic, com.disney.wdpro.commons.monitor.l lVar, js.l lVar2, com.disney.wdpro.commons.n nVar2, AuthenticationManager authenticationManager, js.x xVar2, LiveConfigurations liveConfigurations) {
        this.context = context;
        this.time = xVar;
        facilityRepository = mVar;
        this.schedulesRepository = d0Var;
        this.charactersRepository = dVar;
        this.mealPeriodRepository = a0Var;
        this.waitTimesApiClient = nVar;
        this.facilitySearchApiClient = hVar;
        this.properties = list;
        this.facilityTypeContainer = jVar;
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

    public static /* synthetic */ boolean A(SAYTItem sAYTItem) {
        return sAYTItem.getType() == null;
    }

    public static /* synthetic */ e80.s B(String str, CategoryFiltersOption categoryFiltersOption) {
        return new com.disney.wdpro.facilityui.model.finderfilter.d(str, categoryFiltersOption);
    }

    public static /* synthetic */ boolean C(au.x xVar) {
        return xVar.getType() != null;
    }

    public static /* synthetic */ boolean D(CategoryFiltersGroup categoryFiltersGroup) {
        return !bp.d.a(categoryFiltersGroup.getOptions());
    }

    public static /* synthetic */ int E(Schedule schedule, Schedule schedule2) {
        if (schedule != null && schedule2 != null) {
            return Long.compare(schedule.getStartDate(), schedule2.getStartDate());
        }
        if (schedule == null && schedule2 == null) {
            return 0;
        }
        return schedule == null ? -1 : 1;
    }

    public static /* synthetic */ int G(MealPeriod mealPeriod, MealPeriod mealPeriod2) {
        String startTime = mealPeriod.getStartTime();
        String startTime2 = mealPeriod2.getStartTime();
        if (com.google.common.base.v.b(startTime) || com.google.common.base.v.b(startTime2)) {
            return 0;
        }
        return startTime.compareTo(startTime2);
    }

    public static /* synthetic */ boolean H(Set set, au.x xVar) {
        return xVar != null && set.contains(xVar.getType());
    }

    public static /* synthetic */ boolean I(SearchItem searchItem) {
        return searchItem.getType() == null || searchItem.getType() != SearchItemType.DEEPLINK_CONTAINER;
    }

    private FilterSelections J() {
        FilterSelections filterSelections = new FilterSelections();
        bp.x.q(this.context, FilterSelections.g(), filterSelections, FilterSelections.class);
        return filterSelections;
    }

    private List<e80.s> K(List<CategoryFiltersOption> list, final String str) {
        Stream<CategoryFiltersOption> stream = list.stream();
        final com.google.common.base.q qVarH = com.google.common.base.r.h();
        Objects.requireNonNull(qVarH);
        return (List) stream.filter(new Predicate() { // from class: qt.y
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return qVarH.apply((CategoryFiltersOption) obj);
            }
        }).map(new Function() { // from class: qt.z
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return d0.B(str, (CategoryFiltersOption) obj);
            }
        }).collect(Collectors.toList());
    }

    public static List<au.x> L(Iterable<au.x> iterable, au.q qVar) {
        if (iterable == null) {
            return Collections.EMPTY_LIST;
        }
        return qVar == null ? com.google.common.collect.j0.p(iterable) : com.google.common.collect.j0.p(qVar.g(iterable, facilityRepository));
    }

    private FilterState M(CategoryListItem categoryListItem, List<e80.c> list, FilterSelections filterSelections) {
        w0<e80.r, e80.s> w0VarP = P(list, filterSelections);
        kt.c cVar = new kt.c(w0VarP, true);
        return new FilterState(categoryListItem, cVar.d() != null ? new com.google.common.collect.j0.a().k(cVar.d()).m() : null, w0VarP, new au.q.a().i(cVar.e()).j(cVar.c()).l(cVar.f()).h(), categoryListItem.getName(), true);
    }

    private List<e80.c> O(CategoryFilters categoryFilters) {
        Stream<CategoryFiltersGroup> stream = categoryFilters.getFacetFilters().stream();
        final com.google.common.base.q qVarH = com.google.common.base.r.h();
        Objects.requireNonNull(qVarH);
        return (List) stream.filter(new Predicate() { // from class: qt.v
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return qVarH.apply((CategoryFiltersGroup) obj);
            }
        }).filter(new Predicate() { // from class: qt.w
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return d0.D((CategoryFiltersGroup) obj);
            }
        }).map(new Function() { // from class: qt.x
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.T((CategoryFiltersGroup) obj);
            }
        }).collect(Collectors.toList());
    }

    private w0<e80.r, e80.s> P(List<e80.c> list, FilterSelections filterSelections) {
        com.google.common.collect.k kVarL = com.google.common.collect.k.L();
        Map<String, Boolean> mapF = filterSelections.f();
        Map<String, Boolean> mapD = filterSelections.d();
        Map<String, Boolean> mapC = filterSelections.c();
        for (e80.c cVar : list) {
            for (e80.s sVar : cVar.W1()) {
                if ((mapF.containsKey(sVar.getId()) && mapF.get(sVar.getId()).booleanValue()) || ((mapD.containsKey(sVar.getId()) && mapD.get(sVar.getId()).booleanValue()) || ((sVar instanceof com.disney.wdpro.facilityui.model.finderfilter.d) && mapC.containsKey(sVar.n2()) && mapC.get(sVar.n2()).booleanValue()))) {
                    kVarL.put(cVar, sVar);
                }
            }
        }
        return kVarL;
    }

    private e80.c Q(CategoryFilters categoryFilters) {
        ArrayList arrayList = new ArrayList();
        String groupName = categoryFilters.getLocationFilters().get(0).getGroupName();
        ArrayList arrayListH = com.google.common.collect.u0.h();
        for (int i = 0; i < categoryFilters.getLocationFilters().size(); i++) {
            CategoryFiltersGroup categoryFiltersGroup = categoryFilters.getLocationFilters().get(i);
            if (categoryFilters.getVisibleLocationFilters() > 0 && categoryFilters.getVisibleLocationFilters() < categoryFilters.getLocationFilters().size() && i < categoryFilters.getVisibleLocationFilters()) {
                arrayListH.add(categoryFiltersGroup.getGroupName());
            }
            for (CategoryFiltersOption categoryFiltersOption : categoryFiltersGroup.getOptions()) {
                arrayList.add(new DynamicLocationFilterItem(categoryFiltersOption.getFacetId(), categoryFiltersOption.getValue(), categoryFiltersGroup.getGroupName()));
            }
        }
        return new e80.c(groupName, au.j.a.LOCATION, arrayList, arrayListH);
    }

    private List<Schedule> S(Facility.FacilityDataType... facilityDataTypeArr) {
        List<Schedule> listH = facilityDataTypeArr.length > 1 ? com.google.common.collect.u0.h() : null;
        for (Facility.FacilityDataType facilityDataType : facilityDataTypeArr) {
            List<Schedule> listG = this.schedulesRepository.g(facilityDataType);
            if (listH == null) {
                listH = listG;
            } else {
                listH.addAll(listG);
            }
        }
        return listH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ e80.c T(CategoryFiltersGroup categoryFiltersGroup) {
        return new e80.c(categoryFiltersGroup.getGroupName(), new FinderFilterCategory(categoryFiltersGroup.getGroupName(), categoryFiltersGroup.getGroupId(), true), K(categoryFiltersGroup.getOptions(), categoryFiltersGroup.getGroupName()));
    }

    private List<au.x> U(final Set<Facility.FacilityDataType> set, au.q qVar) {
        List<String> listE = new ws.i(X(), this.time).e();
        List<Facility> listH = com.google.common.collect.u0.h();
        if (!listE.isEmpty()) {
            listH = facilityRepository.l(listE);
        }
        return (List) StreamSupport.stream(qVar.g(z(listH), facilityRepository).spliterator(), false).filter(new Predicate() { // from class: qt.t
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return d0.H(set, (au.x) obj);
            }
        }).collect(Collectors.toList());
    }

    private FiltersQueryEvent W(CategoryListItem categoryListItem) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        CategoryFilters categoryFiltersM = facilityRepository.m(categoryListItem.getId());
        if (categoryFiltersM == null) {
            return null;
        }
        if (!bp.d.a(categoryFiltersM.getLocationFilters())) {
            e80.c cVarQ = Q(categoryFiltersM);
            if (cVarQ.f1().isEmpty()) {
                arrayList2.add(cVarQ.w1());
            }
            arrayList.add(cVarQ);
        }
        arrayList.addAll(O(categoryFiltersM));
        return new FiltersQueryEvent(arrayList, arrayList2, categoryFiltersM.getFeaturedFilters());
    }

    private dp.g<WaitTimeInfo> X() {
        try {
            return this.waitTimesApiClient.a();
        } catch (IOException unused) {
            return new dp.h();
        }
    }

    private List<Schedule> Y(List<Schedule> list) {
        return list != null ? i1.b(new Comparator() { // from class: qt.u
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return d0.E((Schedule) obj, (Schedule) obj2);
            }
        }).j(list) : list;
    }

    protected zs.m N(au.x xVar) {
        boolean z;
        List list;
        List<FacilityPrice> list2;
        String str;
        boolean z2;
        List list3;
        Address address;
        au.w.a type = xVar.F1().getType();
        String id = xVar.getId();
        List<au.x> listZ = z(facilityRepository.c(id));
        List<Schedule> listY = Y(this.schedulesRepository.h(id));
        long time = com.disney.wdpro.commons.x.n().getTime();
        Iterator<Schedule> it = listY.iterator();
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
        List<MealPeriod> listR = Collections.EMPTY_LIST;
        String href = null;
        if (xVar instanceof au.v) {
            Facility facilityJ = ((au.v) xVar).j();
            List<FacilityPrice> prices = facilityJ.getPrices();
            List discounts = facilityJ.getDiscounts() != null ? facilityJ.getDiscounts() : listR;
            List policies = facilityJ.getPolicies() != null ? facilityJ.getPolicies() : listR;
            Address address2 = facilityJ.getAddress();
            boolean zIsPrePaid = facilityJ.isPrePaid();
            if (facilityJ.getDeepLinks() != null && facilityJ.getDeepLinks().getPlayAppDetail() != null) {
                href = facilityJ.getDeepLinks().getPlayAppDetail().getHref();
            }
            str = href;
            list3 = policies;
            list2 = prices;
            list = discounts;
            address = address2;
            z2 = zIsPrePaid;
        } else {
            list = listR;
            list2 = null;
            str = null;
            z2 = false;
            list3 = list;
            address = null;
        }
        if (type == au.w.a.DINING) {
            listR = R(id);
        }
        return new zs.m(xVar, listZ, listY, listR, z2, xVar.getFacets(), gu.f0.b(this.properties), list3, list, address, z, list2, str, this.vendomatic);
    }

    protected List<MealPeriod> R(String str) {
        return i1.b(new Comparator() { // from class: qt.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return d0.G((MealPeriod) obj, (MealPeriod) obj2);
            }
        }).j(this.mealPeriodRepository.b(str, this.time.h()));
    }

    public dp.g<Facility> V(String str) {
        try {
            return facilityRepository.g(str);
        } catch (Exception unused) {
            return new dp.h();
        }
    }

    @Override // qt.m
    public ws.g a(String str, Object obj) {
        return new ws.g(Y(this.schedulesRepository.h(str)), obj);
    }

    @Override // qt.m
    public Future<List<au.x>> b(Facility.FacilityDataType facilityDataType) {
        return com.google.common.util.concurrent.i.d(z(facilityRepository.a((Facility.FacilityDataType[]) Collections.singletonList(facilityDataType).toArray(new Facility.FacilityDataType[1]))));
    }

    @Override // qt.m
    public m.a c(List<String> list) {
        m.a aVar = new m.a();
        aVar.setResult(facilityRepository.l(list));
        return aVar;
    }

    @Override // qt.m
    public void d(String str, String str2, String str3, int i) {
        try {
            this.facilitySearchApiClient.d(new SelectionRequest(this.authenticationManager.getUserSwid(), str, str2, str3, i));
        } catch (IOException unused) {
        }
    }

    @Override // qt.m
    public SAYTItemResultsData e(String str) throws IOException {
        SAYTItemResultsData sAYTItemResultsDataA = this.facilitySearchApiClient.a(this.parkAppConfiguration.h(), str);
        List<SAYTItem> items = sAYTItemResultsDataA.getItems();
        ArrayList arrayListH = com.google.common.collect.u0.h();
        com.google.common.collect.l0 l0VarT = com.google.common.collect.x.m(facilityRepository.l((List) items.stream().filter(new Predicate() { // from class: qt.a0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return d0.A((SAYTItem) obj);
            }
        }).map(new Function() { // from class: qt.b0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((SAYTItem) obj).getId();
            }
        }).collect(Collectors.toList()))).t(new com.google.common.base.h() { // from class: qt.c0
            public final Object apply(Object obj) {
                return ((Facility) obj).getId();
            }
        });
        for (SAYTItem sAYTItem : items) {
            if (sAYTItem.getType() == null) {
                Facility facility = (Facility) l0VarT.get(sAYTItem.getId());
                if (facility != null) {
                    arrayListH.add(new SAYTItem(facility.getId(), facility.getIcon() != null ? facility.getIcon() : "e302", sAYTItem.getEmphasizedTitle()));
                }
            } else {
                arrayListH.add(sAYTItem);
            }
        }
        return new SAYTItemResultsData(arrayListH, sAYTItemResultsDataA.getSearchId());
    }

    @Override // qt.m
    public Future<au.v> f(String str) {
        Facility facilityFindWithId = facilityRepository.findWithId(str);
        if (facilityFindWithId == null) {
            return com.google.common.util.concurrent.i.c(new Exception(String.format("findWithId(%s) returned null", str)));
        }
        List<FacilityFacet> facets = facilityFindWithId.getFacets();
        if (facets == null) {
            facets = facilityRepository.i(str);
        }
        return com.google.common.util.concurrent.i.d(new au.v(facilityFindWithId, facets, this.facilityTypeContainer.d(facilityFindWithId)));
    }

    @Override // qt.m
    public Future<CategoryFacilities> g(CategoryListItem categoryListItem, au.q qVar) {
        List<au.x> list;
        List<au.x> listZ;
        List<au.x> listL;
        List<au.x> listU;
        Category categoryB = this.facilityCategoryRepository.b(categoryListItem.getId());
        if (categoryB == null) {
            return com.google.common.util.concurrent.i.c(new IllegalArgumentException("Trying to fetch non existing category.id = " + categoryListItem.getId()));
        }
        List entityTypes = categoryB.getEntityTypes();
        List<au.x> listH = com.google.common.collect.u0.h();
        List<au.x> listH2 = com.google.common.collect.u0.h();
        if (categoryListItem.getClientPopulated() == CategoryListItem.ClientPopulated.WAIT_TIMES) {
            listU = U(new HashSet(entityTypes), qVar);
            listL = listU;
        } else {
            if (bp.d.a(categoryB.getCommonFacilities())) {
                if (!bp.d.a(categoryB.getListFacilities())) {
                    listH = z(i.a(facilityRepository, categoryB.getListFacilities()));
                }
                if (!bp.d.a(categoryB.getMapFacilities())) {
                    listH2 = z(i.a(facilityRepository, categoryB.getMapFacilities()));
                }
                list = listH2;
                listZ = listH;
            } else {
                listZ = z(i.a(facilityRepository, categoryB.getCommonFacilities()));
                list = listZ;
            }
            if (bp.d.a(entityTypes)) {
                entityTypes = com.google.common.collect.x.m(listZ).d(list).i(new com.google.common.base.q() { // from class: qt.r
                    public final boolean apply(Object obj) {
                        return d0.C((au.x) obj);
                    }
                }).r(new com.google.common.base.h() { // from class: qt.s
                    public final Object apply(Object obj) {
                        return ((au.x) obj).getType();
                    }
                }).p().a();
            }
            List<au.x> listL2 = L(listZ, qVar);
            listL = L(list, qVar);
            listU = listL2;
        }
        return com.google.common.util.concurrent.i.d(new CategoryFacilities(categoryListItem, entityTypes, listU, listL));
    }

    @Override // qt.m
    public Future<FilterState> h(CategoryListItem categoryListItem) {
        FilterSelections filterSelectionsJ = (FilterSelections) com.google.common.base.m.b(bp.x.j(this.context, FilterSelections.g(), null, FilterSelections.h())).f(new FilterSelections());
        if (com.disney.wdpro.commons.x.n().getTime() - filterSelectionsJ.getLastUpdatedTime() >= FilterSelections.i(this.liveConfigurations)) {
            filterSelectionsJ = J();
        }
        FiltersQueryEvent filtersQueryEventW = W(categoryListItem);
        return com.google.common.util.concurrent.i.d(M(categoryListItem, filtersQueryEventW != null ? filtersQueryEventW.b() : com.google.common.collect.u0.h(), filterSelectionsJ));
    }

    @Override // qt.m
    public gu.o0 i() {
        return new gu.o0(new to.e(new gu.i0(X()), 500L), this.time);
    }

    @Override // qt.m
    public m.e j(String str) {
        m.e eVar = new m.e();
        Facility facilityFindWithId = facilityRepository.findWithId(str);
        if (facilityFindWithId != null) {
            eVar.setResult(facilityFindWithId);
        }
        return eVar;
    }

    @Override // qt.m
    public m.c k(String... strArr) {
        m.c cVar = new m.c();
        cVar.setResult(z(facilityRepository.k(strArr)));
        return cVar;
    }

    @Override // qt.m
    public m.b l(au.x xVar) {
        m.b bVar = new m.b();
        if (!(xVar instanceof au.d)) {
            bVar.setResult(N(xVar));
            return bVar;
        }
        List list = Collections.EMPTY_LIST;
        bVar.setResult(new zs.m(xVar, list, list, list, false, list, gu.f0.b(this.properties), list, list, null, true, null, null, this.vendomatic));
        return bVar;
    }

    @Override // qt.m
    public ws.g m(String str, Facility.FacilityDataType... facilityDataTypeArr) {
        return new ws.g(S(facilityDataTypeArr), str);
    }

    @Override // qt.m
    public m.d n(String str) {
        m.d dVar = new m.d();
        Facility facilityFindWithId = facilityRepository.findWithId(str);
        if (facilityFindWithId == null) {
            dVar.setException(new Exception(String.format("findWithId(%s) returned null", str)));
            return dVar;
        }
        List<FacilityFacet> facets = facilityFindWithId.getFacets();
        if (facets == null) {
            facets = facilityRepository.i(str);
        }
        dVar.setResult(new au.v(facilityFindWithId, facets, this.facilityTypeContainer.d(facilityFindWithId)));
        return dVar;
    }

    @Override // qt.m
    public Future<FiltersQueryEvent> o(CategoryListItem categoryListItem) {
        FiltersQueryEvent filtersQueryEventW = W(categoryListItem);
        if (filtersQueryEventW != null) {
            return com.google.common.util.concurrent.i.d(filtersQueryEventW);
        }
        return com.google.common.util.concurrent.i.c(new Exception("No filter document found for category = " + categoryListItem.getName()));
    }

    @Override // qt.m
    public ws.g p(String str) {
        return a(str, this);
    }

    @Override // qt.m
    public gu.i0 q(String str) {
        return new gu.i0(V(str));
    }

    @Override // qt.m
    public gu.o0 r(CategoryListItem categoryListItem, au.q qVar) {
        dp.g<WaitTimeInfo> gVarX = X();
        return new gu.o0(new gu.i0(gVarX), this.time, facilityRepository, this.facilityTypeContainer, qVar, (List) Optional.ofNullable(this.facilityCategoryRepository.b(categoryListItem.getId()).getEntityTypes()).orElse(Collections.EMPTY_LIST));
    }

    @Override // qt.m
    public ws.g s(Facility.FacilityDataType... facilityDataTypeArr) {
        return new ws.g(Y(S(facilityDataTypeArr)));
    }

    @Override // qt.m
    public gu.f t(au.q qVar, List<au.a0> list, au.w wVar) {
        return new gu.f(new gu.i0(this.charactersRepository.a()), list, wVar, this.time, this.context, qVar);
    }

    @Override // qt.m
    public m.c u(String str) {
        String str2;
        SearchItemResultsData searchItemResultsDataC;
        try {
            Location locationB = this.locationManagerMonitor.b(true);
            try {
                if (locationB != null) {
                    str2 = str;
                    searchItemResultsDataC = this.facilitySearchApiClient.b(this.parkAppConfiguration.h(), str2, locationB.getLatitude(), locationB.getLongitude());
                } else {
                    str2 = str;
                    searchItemResultsDataC = this.facilitySearchApiClient.c(this.parkAppConfiguration.h(), str2);
                }
                List<SearchItem> items = searchItemResultsDataC.getItems();
                com.google.common.collect.l0 l0VarT = com.google.common.collect.x.m(z(facilityRepository.b((List) items.stream().filter(new Predicate() { // from class: qt.o
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return d0.I((SearchItem) obj);
                    }
                }).map(new Function() { // from class: qt.p
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((SearchItem) obj).getId();
                    }
                }).collect(Collectors.toList()), false))).i(com.google.common.base.r.h()).t(new com.google.common.base.h() { // from class: qt.q
                    public final Object apply(Object obj) {
                        return ((au.x) obj).getId();
                    }
                });
                ArrayList arrayListH = com.google.common.collect.u0.h();
                for (SearchItem searchItem : items) {
                    if (searchItem.getType() == null || searchItem.getType() != SearchItemType.DEEPLINK_CONTAINER) {
                        au.x xVar = (au.x) l0VarT.get(searchItem.getId());
                        if (xVar != null) {
                            arrayListH.add(xVar);
                        }
                    } else if (!com.google.common.base.v.b(searchItem.getDeepLinkUrl())) {
                        arrayListH.add(new SearchFinderItem(searchItem));
                    }
                }
                m.c cVar = new m.c(searchItemResultsDataC.getSearchId());
                cVar.c(str2);
                cVar.setResult(arrayListH);
                return cVar;
            } catch (IOException unused) {
                m.c cVar2 = new m.c();
                cVar2.c(str2);
                cVar2.setResult(false);
                return cVar2;
            }
        } catch (IOException unused2) {
            str2 = str;
        }
    }

    @Override // qt.m
    public gu.f v(String str, List<au.a0> list) {
        return new gu.f(new gu.i0(this.charactersRepository.b(str)), list, au.e.CHARACTERS, this.time, this.context, null);
    }

    @Override // qt.m
    public Future<List<CategoryListItem>> w() {
        return com.google.common.util.concurrent.i.d(this.facilityCategoryRepository.c());
    }

    @Override // qt.m
    public gu.i0 x() {
        return new gu.i0(this.glueTextRepository.b());
    }

    @Override // qt.m
    public void y(List<String> list, List<String> list2, List<String> list3) {
        Map<String, Boolean> map;
        Map<String, Boolean> mapC;
        synchronized (this) {
            try {
                FilterSelections filterSelections = (FilterSelections) com.google.common.base.m.b(bp.x.j(this.context, FilterSelections.g(), null, FilterSelections.h())).f(new FilterSelections());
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
                bp.x.q(this.context, FilterSelections.g(), new FilterSelections(map2, map, mapC), FilterSelections.h());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // qt.m
    public List<au.x> z(List<Facility> list) {
        if (list == null) {
            return null;
        }
        return com.google.common.collect.u0.i(i.d(list, this.facilityTypeContainer));
    }
}
