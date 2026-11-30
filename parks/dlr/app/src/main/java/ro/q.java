package ro;

import android.text.TextUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.google.common.collect.e0;
import com.google.common.collect.h1;
import com.google.common.collect.n1;
import com.google.common.collect.r1;
import com.google.common.collect.t2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class q extends com.disney.wdpro.support.filter.a {
    private static final long serialVersionUID = -1;
    private final w facilityType;
    private final Set<String> locationIds;
    private final Set<String> locationNames;
    private final long sequence;

    public static final class b implements com.google.common.base.t<x> {
        private final r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilters;

        b(r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> r1Var) {
            this.selectedFilters = r1Var;
        }

        private boolean e(final x xVar, com.disney.wdpro.support.filter.u uVar) {
            return CollectionsKt.any(this.selectedFilters.get(uVar), new Function1() { // from class: ro.s
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CollectionsKt.any(xVar.getFacets(), new Function1() { // from class: ro.t
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(wVar.f2().equals(((FacilityFacet) obj2).getFacetId()));
                        }
                    }));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Boolean f(x xVar, com.disney.wdpro.support.filter.u uVar) {
            return Boolean.valueOf(e(xVar, uVar));
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean apply(final x xVar) {
            return CollectionsKt.all(this.selectedFilters.keySet(), new Function1() { // from class: ro.r
                public final Object invoke(Object obj) {
                    return this.a.f(xVar, (com.disney.wdpro.support.filter.u) obj);
                }
            });
        }
    }

    public static final class c implements com.google.common.base.t<x> {
        private final yn.l facilityRepository;
        private final Set<String> locationIds;

        c(Set<String> set, yn.l lVar) {
            this.locationIds = set;
            this.facilityRepository = lVar;
        }

        private boolean b(Facility facility, Set<String> set) {
            return set.contains(facility.getAncestorThemeParkId()) || set.contains(facility.getAncestorWaterParkId()) || set.contains(facility.getAncestorEntertainmentVenueId()) || set.contains(facility.getAncestorResortId()) || set.contains(facility.getAncestorResortAreaId()) || set.contains(facility.getAncestorLandId()) || set.contains(facility.getId());
        }

        private boolean c(Set<String> set, List<Facility> list) {
            Iterator<Facility> it = list.iterator();
            while (it.hasNext()) {
                if (b(it.next(), set)) {
                    return true;
                }
            }
            return false;
        }

        private boolean d(x xVar, Set<String> set) {
            return set.contains(xVar.getAncestorThemeParkId()) || set.contains(xVar.getAncestorWaterParkId()) || set.contains(xVar.getAncestorEntertainmentVenueId()) || set.contains(xVar.getAncestorResortId()) || set.contains(xVar.getAncestorResortAreaId()) || set.contains(xVar.getAncestorLandId()) || set.contains(xVar.getId());
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(x xVar) {
            Set<String> set = this.locationIds;
            if (set == null || set.isEmpty() || d(xVar, this.locationIds)) {
                return true;
            }
            if (!xVar.P()) {
                return false;
            }
            return c(this.locationIds, this.facilityRepository.c(xVar.getId()));
        }
    }

    public boolean b() {
        return super.b() && this.locationIds.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            q qVar = (q) obj;
            if (com.google.common.base.o.a(this.locationIds, qVar.locationIds) && com.google.common.base.o.a(((com.disney.wdpro.support.filter.a) this).selectedFilters, ((com.disney.wdpro.support.filter.a) qVar).selectedFilters)) {
                return true;
            }
        }
        return false;
    }

    public Iterable<x> h(Iterable<x> iterable, yn.l lVar) {
        HashSet hashSet = new HashSet();
        boolean z = false;
        for (String str : this.locationIds) {
            z = z || str.contains(Facility.FacilityDataType.HOTELS.getType());
            hashSet.add(str);
        }
        if (z) {
            hashSet.addAll(e0.p(lVar.i(n1.j(this.locationIds))).y(new com.google.common.base.k() { // from class: ro.n
                public final Object apply(Object obj) {
                    return ((Facility) obj).getId();
                }
            }).v());
        }
        return this.locationIds.isEmpty() ? e0.p(iterable).k(new b(((com.disney.wdpro.support.filter.a) this).selectedFilters)) : e0.p(iterable).k(new c(hashSet, lVar)).k(new b(((com.disney.wdpro.support.filter.a) this).selectedFilters));
    }

    public int hashCode() {
        return ((com.disney.wdpro.support.filter.a) this).selectedFilters.size() == 0 ? com.google.common.base.o.b(new Object[]{this.locationIds}) : com.google.common.base.o.b(new Object[]{this.locationIds, ((com.disney.wdpro.support.filter.a) this).selectedFilters});
    }

    public int i() {
        return this.locationIds.size() + ((com.disney.wdpro.support.filter.a) this).selectedFilters.values().size();
    }

    public Set<String> j() {
        return this.locationIds;
    }

    public Set<String> k() {
        return this.locationNames;
    }

    public w v1() {
        return this.facilityType;
    }

    private q(a aVar) {
        super(aVar.filters);
        this.locationIds = aVar.locations;
        this.locationNames = aVar.locationsWithName;
        this.facilityType = aVar.facilityType;
        this.sequence = aVar.sequence;
    }

    public static final class a {
        private w facilityType;
        private r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> filters;
        private Set<String> locations;
        private final Set<String> locationsWithName;
        private long sequence;

        public a() {
            this.locations = t2.g();
            this.locationsWithName = t2.g();
            this.filters = com.google.common.collect.m.M();
        }

        public static /* synthetic */ boolean a(String str) {
            return !TextUtils.isEmpty(str);
        }

        public static /* synthetic */ boolean b(String str) {
            return !TextUtils.isEmpty(str);
        }

        public q h() {
            return new q(this);
        }

        public a i(Iterable<String> iterable) {
            if (iterable != null) {
                this.locations.addAll(n1.j(h1.e(iterable, new com.google.common.base.t() { // from class: ro.o
                    public final boolean apply(Object obj) {
                        return q.a.a((String) obj);
                    }
                })));
            }
            return this;
        }

        public a j(r1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> r1Var) {
            this.filters = r1Var;
            return this;
        }

        public a k(w wVar) {
            this.facilityType = wVar;
            return this;
        }

        public a l(Iterable<String> iterable) {
            if (iterable != null) {
                this.locationsWithName.addAll(n1.j(h1.e(iterable, new com.google.common.base.t() { // from class: ro.p
                    public final boolean apply(Object obj) {
                        return q.a.b((String) obj);
                    }
                })));
            }
            return this;
        }

        public a(q qVar) {
            this.filters = ((com.disney.wdpro.support.filter.a) qVar).selectedFilters;
            this.locations = qVar.locationIds;
            this.locationsWithName = qVar.locationNames;
            this.facilityType = qVar.facilityType;
        }
    }
}
