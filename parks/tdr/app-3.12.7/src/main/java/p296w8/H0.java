package p296w8;

import C8.C0756o;
import L7.EnumC1451l;
import L7.EnumC1453m;
import L7.N;
import Q7.f;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import p089g9.FacilityFilterPredicator;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p246sa.h;
import p283v8.i;
import p311xa.C5750w;
import p335z8.EnumC5816u;
import p337za.q;

/* JADX INFO: compiled from: FilterActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JK\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\r0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b \u0010\u001fJ\u0019\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b!\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lw8/H0;", "", "LQ7/f;", "facilityLogic", "<init>", "(LQ7/f;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "filterGroups", "LL7/l;", "categories", "LL7/N;", "parkType", "Lza/q;", "h", "(Ljava/util/List;Ljava/util/List;LL7/N;)Ljava/util/List;", "category", "i", "(Ljava/util/List;LL7/l;LL7/N;)Ljava/util/List;", "Lsa/h;", "tab", "Lkotlin/Function0;", "Lv8/i;", "LC8/o;", "j", "(LL7/N;Lsa/h;)LKa/a;", "Lg9/b;", "facilityFilterPredicator", "p", "(Lg9/b;)LKa/a;", "l", "()LKa/a;", "f", "n", "a", "LQ7/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EnumC1451l f58167a;

        public a(EnumC1451l enumC1451l) {
            this.f58167a = enumC1451l;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Integer.valueOf(C5750w.k((FacilityFilterGroup) t10, this.f58167a)), Integer.valueOf(C5750w.k((FacilityFilterGroup) t11, this.f58167a)));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((FacilityFilter) t10).U9()), Long.valueOf(((FacilityFilter) t11).U9()));
        }
    }

    public H0(f facilityLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        this.facilityLogic = facilityLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i g() {
        return new i(new C0756o(null, null, null, null, null, null, 0, 127, null), EnumC5816u.CLEAR);
    }

    private final List<q<EnumC1451l, List<FacilityFilterGroup>>> h(List<? extends FacilityFilterGroup> filterGroups, List<? extends EnumC1451l> categories, N parkType) {
        ArrayList arrayList = new ArrayList(C4423q.v(categories, 10));
        for (EnumC1451l enumC1451l : categories) {
            arrayList.add(new q(enumC1451l, i(filterGroups, enumC1451l, parkType)));
        }
        return arrayList;
    }

    private final List<FacilityFilterGroup> i(List<? extends FacilityFilterGroup> filterGroups, EnumC1451l category, N parkType) {
        EnumC1453m enumC1453mGn;
        List<FacilityFilterGroup> listT0 = C4423q.T0(filterGroups, new a(category));
        ArrayList arrayList = new ArrayList();
        for (FacilityFilterGroup facilityFilterGroup : listT0) {
            W<FacilityFilter> filters = facilityFilterGroup.getFilters();
            ArrayList arrayList2 = new ArrayList();
            for (FacilityFilter facilityFilter : filters) {
                FacilityFilter facilityFilter2 = facilityFilter;
                if (facilityFilter2.Hn().contains(category) && ((enumC1453mGn = facilityFilter2.Gn()) == null || (enumC1453mGn == EnumC1453m.ONLY && parkType == N.TDS))) {
                    arrayList2.add(facilityFilter);
                }
            }
            FacilityFilterGroup facilityFilterGroupGn = null;
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                FacilityFilter[] facilityFilterArr = (FacilityFilter[]) C4423q.T0(arrayList2, new b()).toArray(new FacilityFilter[0]);
                facilityFilterGroupGn = FacilityFilterGroup.Gn(facilityFilterGroup, null, null, null, new W(Arrays.copyOf(facilityFilterArr, facilityFilterArr.length)), 7, null);
            }
            if (facilityFilterGroupGn != null) {
                arrayList.add(facilityFilterGroupGn);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i k(H0 h10, h hVar, N n10) {
        return new i(new C0756o(null, h10.h(h10.facilityLogic.y(), hVar.g(), n10), hVar, null, null, f.s(h10.facilityLogic, hVar.g(), null, 2, null), 0, 89, null), EnumC5816u.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i m() {
        return new i(new C0756o(null, null, null, null, null, null, 0, 127, null), EnumC5816u.OK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i o() {
        return new i(new C0756o(null, null, null, null, null, null, 0, 127, null), EnumC5816u.RESET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i q(FacilityFilterPredicator facilityFilterPredicator) {
        return new i(new C0756o(null, null, null, null, facilityFilterPredicator, null, 0, 111, null), EnumC5816u.UPDATE);
    }

    public final Ka.a<i<C0756o>> f() {
        return new Ka.a() { // from class: w8.D0
            @Override // Ka.a
            public final Object invoke() {
                return H0.g();
            }
        };
    }

    public final Ka.a<i<C0756o>> j(final N parkType, final h tab) {
        C4448t.f(parkType, "parkType");
        C4448t.f(tab, "tab");
        return new Ka.a() { // from class: w8.C0
            @Override // Ka.a
            public final Object invoke() {
                return H0.k(this.f58034a, tab, parkType);
            }
        };
    }

    public final Ka.a<i<C0756o>> l() {
        return new Ka.a() { // from class: w8.E0
            @Override // Ka.a
            public final Object invoke() {
                return H0.m();
            }
        };
    }

    public final Ka.a<i<C0756o>> n() {
        return new Ka.a() { // from class: w8.G0
            @Override // Ka.a
            public final Object invoke() {
                return H0.o();
            }
        };
    }

    public final Ka.a<i<C0756o>> p(final FacilityFilterPredicator facilityFilterPredicator) {
        C4448t.f(facilityFilterPredicator, "facilityFilterPredicator");
        return new Ka.a() { // from class: w8.F0
            @Override // Ka.a
            public final Object invoke() {
                return H0.q(facilityFilterPredicator);
            }
        };
    }
}
