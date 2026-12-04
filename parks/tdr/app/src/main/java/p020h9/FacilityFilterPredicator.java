package p020h9;

import O7.l;
import P7.a;
import U7.C1952v;
import io.realm.W;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.q;

/* JADX INFO: renamed from: h9.b, reason: from toString */
/* JADX INFO: compiled from: FacilityFilterPredicator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012 \b\u0002\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R,\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R#\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0$8\u0006¢\u0006\f\n\u0004\b\u0015\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lh9/b;", "", "", "Lza/q;", "LO7/l;", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "filterGroupPairs", "<init>", "(Ljava/util/List;)V", "LP7/a;", "facility", "category", "filterGroups", "", "e", "(LP7/a;LO7/l;Ljava/util/List;)Z", "g", "(LP7/a;Ljava/util/List;)Z", "filterGroup", "f", "(LP7/a;Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;)Z", "b", "()Ljava/util/List;", "c", "(LO7/l;)Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "Lkotlin/Function1;", "LKa/l;", "d", "()LKa/l;", "predicate", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class FacilityFilterPredicator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List<q<l, List<FacilityFilterGroup>>> filterGroupPairs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Ka.l<a, Boolean> predicate;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityFilterPredicator() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final boolean e(a facility, l category, List<? extends FacilityFilterGroup> filterGroups) {
        if (C1952v.c(facility) != category) {
            return false;
        }
        return g(facility, filterGroups);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0069 A[RETURN] */
    private final boolean f(a facility, FacilityFilterGroup filterGroup) {
        W filters = facility.getFilters();
        ArrayList arrayList = new ArrayList(C1321q.v(filters, 10));
        Iterator it = filters.iterator();
        while (it.hasNext()) {
            arrayList.add(((RealmString) it.next()).Zm());
        }
        W filters2 = filterGroup.getFilters();
        ArrayList arrayList2 = new ArrayList(C1321q.v(filters2, 10));
        Iterator it2 = filters2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((FacilityFilter) it2.next()).en());
        }
        for (Object obj : arrayList) {
            if (arrayList2.contains((String) obj)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001d A[RETURN] */
    private final boolean g(a facility, List<? extends FacilityFilterGroup> filterGroups) {
        for (Object obj : filterGroups) {
            if (!f(facility, (FacilityFilterGroup) obj)) {
                if (obj == null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0038 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0039 A[RETURN] */
    public static final boolean h(FacilityFilterPredicator facilityFilterPredicator, a facility) {
        C1346t.f(facility, "facility");
        if (facilityFilterPredicator.filterGroupPairs.isEmpty()) {
            return true;
        }
        for (Object obj : facilityFilterPredicator.filterGroupPairs) {
            q qVar = (q) obj;
            if (facilityFilterPredicator.e(facility, (l) qVar.a(), (List) qVar.b())) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final List<l> b() {
        List<q<l, List<FacilityFilterGroup>>> list = this.filterGroupPairs;
        ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((l) ((q) it.next()).a());
        }
        return arrayList;
    }

    public final List<FacilityFilterGroup> c(l category) {
        Object next;
        List<FacilityFilterGroup> list;
        C1346t.f(category, "category");
        Iterator<T> it = this.filterGroupPairs.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (category != ((l) ((q) next).a()));
        q qVar = (q) next;
        return (qVar == null || (list = (List) qVar.b()) == null) ? C1321q.k() : list;
    }

    public final Ka.l<a, Boolean> d() {
        return this.predicate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FacilityFilterPredicator) && C1346t.a(this.filterGroupPairs, ((FacilityFilterPredicator) other).filterGroupPairs);
    }

    public int hashCode() {
        return this.filterGroupPairs.hashCode();
    }

    public String toString() {
        return "FacilityFilterPredicator(filterGroupPairs=" + this.filterGroupPairs + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityFilterPredicator(List<? extends q<? extends l, ? extends List<? extends FacilityFilterGroup>>> filterGroupPairs) {
        C1346t.f(filterGroupPairs, "filterGroupPairs");
        this.filterGroupPairs = filterGroupPairs;
        this.predicate = new Ka.l() { // from class: h9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FacilityFilterPredicator.h(this.a, (P7.a) obj));
            }
        };
    }

    public /* synthetic */ FacilityFilterPredicator(List list, int i, C1338k c1338k) {
        this((i & 1) != 0 ? C1321q.k() : list);
    }
}
