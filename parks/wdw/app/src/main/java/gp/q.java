package gp;

import android.text.TextUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.google.common.collect.g0;
import com.google.common.collect.k1;
import com.google.common.collect.q1;
import com.google.common.collect.u1;
import com.google.common.collect.w2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class q extends com.disney.wdpro.support.filter.a {
    private static final long serialVersionUID = -1;
    private final w facilityType;
    private final Set<String> locationIds;
    private final Set<String> locationNames;
    private final long sequence;

    public static final class b implements com.google.common.base.t<x> {
        private final u1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> selectedFilters;

        b(u1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> u1Var) {
            this.selectedFilters = u1Var;
        }

        private boolean e(final x xVar, com.disney.wdpro.support.filter.u uVar) {
            return CollectionsKt.any(this.selectedFilters.get(uVar), new Function1() { // from class: gp.s
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CollectionsKt.any(xVar.getFacets(), new Function1() { // from class: gp.t
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(wVar.Z1().equals(((FacilityFacet) obj2).getFacetId()));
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
            return CollectionsKt.all(this.selectedFilters.keySet(), new Function1() { // from class: gp.r
                public final Object invoke(Object obj) {
                    return this.a.f(xVar, (com.disney.wdpro.support.filter.u) obj);
                }
            });
        }
    }

    public static final class c implements com.google.common.base.t<x> {
        private final oo.m facilityRepository;
        private final Set<String> locationIds;

        c(Set<String> set, oo.m mVar) {
            this.locationIds = set;
            this.facilityRepository = mVar;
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
            if (!xVar.hasPOIs()) {
                return false;
            }
            return c(this.locationIds, this.facilityRepository.d(xVar.getId()));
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

    public w getFacilityType() {
        return this.facilityType;
    }

    public Iterable<x> h(Iterable<x> iterable, oo.m mVar) {
        HashSet hashSet = new HashSet();
        boolean z = false;
        for (String str : this.locationIds) {
            z = z || str.contains(Facility.FacilityDataType.HOTELS.getType());
            hashSet.add(str);
        }
        if (z) {
            hashSet.addAll(g0.q(mVar.j(q1.j(this.locationIds))).y(new com.google.common.base.k() { // from class: gp.n
                public final Object apply(Object obj) {
                    return ((Facility) obj).getId();
                }
            }).w());
        }
        return this.locationIds.isEmpty() ? g0.q(iterable).k(new b(((com.disney.wdpro.support.filter.a) this).selectedFilters)) : g0.q(iterable).k(new c(hashSet, mVar)).k(new b(((com.disney.wdpro.support.filter.a) this).selectedFilters));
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

    private q(a aVar) {
        super(aVar.filters);
        this.locationIds = aVar.locations;
        this.locationNames = aVar.locationsWithName;
        this.facilityType = aVar.facilityType;
        this.sequence = aVar.sequence;
    }

    public static final class a {
        private w facilityType;
        private u1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> filters;
        private Set<String> locations;
        private final Set<String> locationsWithName;
        private long sequence;

        public a() {
            this.locations = w2.g();
            this.locationsWithName = w2.g();
            this.filters = com.google.common.collect.o.K();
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
                this.locations.addAll(q1.j(k1.e(iterable, new com.google.common.base.t() { // from class: gp.o
                    public final boolean apply(Object obj) {
                        return q.a.a((String) obj);
                    }
                })));
            }
            return this;
        }

        public a j(u1<com.disney.wdpro.support.filter.u, com.disney.wdpro.support.filter.w> u1Var) {
            this.filters = u1Var;
            return this;
        }

        public a k(w wVar) {
            this.facilityType = wVar;
            return this;
        }

        public a l(Iterable<String> iterable) {
            if (iterable != null) {
                this.locationsWithName.addAll(q1.j(k1.e(iterable, new com.google.common.base.t() { // from class: gp.p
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
