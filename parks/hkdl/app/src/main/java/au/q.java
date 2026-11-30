package au;

import android.text.TextUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.google.common.collect.r0;
import com.google.common.collect.u0;
import com.google.common.collect.u1;
import com.google.common.collect.w0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class q extends e80.a {
    private static final long serialVersionUID = -1;
    private final w facilityType;
    private final Set<String> locationIds;
    private final Set<String> locationNames;
    private final long sequence;

    public static final class b implements com.google.common.base.q<x> {
        private final w0<e80.r, e80.s> selectedFilters;

        b(w0<e80.r, e80.s> w0Var) {
            this.selectedFilters = w0Var;
        }

        private boolean e(final x xVar, e80.r rVar) {
            return CollectionsKt.any(this.selectedFilters.get(rVar), new Function1() { // from class: au.s
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(CollectionsKt.any(xVar.getFacets(), new Function1() { // from class: au.t
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(sVar.n2().equals(((FacilityFacet) obj2).getFacetId()));
                        }
                    }));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Boolean f(x xVar, e80.r rVar) {
            return Boolean.valueOf(e(xVar, rVar));
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean apply(final x xVar) {
            return CollectionsKt.all(this.selectedFilters.keySet(), new Function1() { // from class: au.r
                public final Object invoke(Object obj) {
                    return this.a.f(xVar, (e80.r) obj);
                }
            });
        }
    }

    public static final class c implements com.google.common.base.q<x> {
        private final js.m facilityRepository;
        private final Set<String> locationIds;

        c(Set<String> set, js.m mVar) {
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
            if (!xVar.m0()) {
                return false;
            }
            return c(this.locationIds, this.facilityRepository.c(xVar.getId()));
        }
    }

    public w F1() {
        return this.facilityType;
    }

    public boolean a() {
        return super.a() && this.locationIds.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            q qVar = (q) obj;
            if (com.google.common.base.l.a(this.locationIds, qVar.locationIds) && com.google.common.base.l.a(((e80.a) this).selectedFilters, ((e80.a) qVar).selectedFilters)) {
                return true;
            }
        }
        return false;
    }

    public Iterable<x> g(Iterable<x> iterable, js.m mVar) {
        HashSet hashSet = new HashSet();
        boolean z = false;
        for (String str : this.locationIds) {
            z = z || str.contains(Facility.FacilityDataType.HOTELS.getType());
            hashSet.add(str);
        }
        if (z) {
            hashSet.addAll(com.google.common.collect.x.m(mVar.h(u0.i(this.locationIds))).r(new com.google.common.base.h() { // from class: au.n
                public final Object apply(Object obj) {
                    return ((Facility) obj).getId();
                }
            }).p());
        }
        return this.locationIds.isEmpty() ? com.google.common.collect.x.m(iterable).i(new b(((e80.a) this).selectedFilters)) : com.google.common.collect.x.m(iterable).i(new c(hashSet, mVar)).i(new b(((e80.a) this).selectedFilters));
    }

    public int h() {
        return this.locationIds.size() + ((e80.a) this).selectedFilters.values().size();
    }

    public int hashCode() {
        return ((e80.a) this).selectedFilters.size() == 0 ? com.google.common.base.l.b(new Object[]{this.locationIds}) : com.google.common.base.l.b(new Object[]{this.locationIds, ((e80.a) this).selectedFilters});
    }

    public Set<String> i() {
        return this.locationIds;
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
        private w0<e80.r, e80.s> filters;
        private Set<String> locations;
        private final Set<String> locationsWithName;
        private long sequence;

        public a() {
            this.locations = u1.f();
            this.locationsWithName = u1.f();
            this.filters = com.google.common.collect.k.L();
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
                this.locations.addAll(u0.i(r0.e(iterable, new com.google.common.base.q() { // from class: au.o
                    public final boolean apply(Object obj) {
                        return q.a.a((String) obj);
                    }
                })));
            }
            return this;
        }

        public a j(w0<e80.r, e80.s> w0Var) {
            this.filters = w0Var;
            return this;
        }

        public a k(w wVar) {
            this.facilityType = wVar;
            return this;
        }

        public a l(Iterable<String> iterable) {
            if (iterable != null) {
                this.locationsWithName.addAll(u0.i(r0.e(iterable, new com.google.common.base.q() { // from class: au.p
                    public final boolean apply(Object obj) {
                        return q.a.b((String) obj);
                    }
                })));
            }
            return this;
        }

        public a(q qVar) {
            this.filters = ((e80.a) qVar).selectedFilters;
            this.locations = qVar.locationIds;
            this.locationsWithName = qVar.locationNames;
            this.facilityType = qVar.facilityType;
        }
    }
}
