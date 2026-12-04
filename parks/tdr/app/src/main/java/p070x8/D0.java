package p070x8;

import A8.EnumC0288u;
import D8.C0313o;
import O7.N;
import O7.l;
import O7.m;
import T7.f;
import U7.C1952v;
import io.realm.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p020h9.FacilityFilterPredicator;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;
import p079za.q;

/* JADX INFO: compiled from: FilterActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JK\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\r0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b \u0010\u001fJ\u0019\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\u0004\b!\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lx8/D0;", "", "LT7/f;", "facilityLogic", "<init>", "(LT7/f;)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "filterGroups", "LO7/l;", "categories", "LO7/N;", "parkType", "Lza/q;", "h", "(Ljava/util/List;Ljava/util/List;LO7/N;)Ljava/util/List;", "category", "i", "(Ljava/util/List;LO7/l;LO7/N;)Ljava/util/List;", "Lta/h;", "tab", "Lkotlin/Function0;", "Lw8/h;", "LD8/o;", "j", "(LO7/N;Lta/h;)LKa/a;", "Lh9/b;", "facilityFilterPredicator", "p", "(Lh9/b;)LKa/a;", "l", "()LKa/a;", "f", "n", "a", "LT7/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class D0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        final /* synthetic */ l a;

        public a(l lVar) {
            this.a = lVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Integer.valueOf(C1952v.k((FacilityFilterGroup) t, this.a)), Integer.valueOf(C1952v.k((FacilityFilterGroup) t2, this.a)));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((FacilityFilter) t).N9()), Long.valueOf(((FacilityFilter) t2).N9()));
        }
    }

    public D0(f facilityLogic) {
        C1346t.f(facilityLogic, "facilityLogic");
        this.facilityLogic = facilityLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h g() {
        return new h(new C0313o(null, null, null, null, null, null, 0, 127, null), EnumC0288u.CLEAR);
    }

    private final List<q<l, List<FacilityFilterGroup>>> h(List<? extends FacilityFilterGroup> filterGroups, List<? extends l> categories, N parkType) {
        ArrayList arrayList = new ArrayList(C1321q.v(categories, 10));
        for (l lVar : categories) {
            arrayList.add(new q(lVar, i(filterGroups, lVar, parkType)));
        }
        return arrayList;
    }

    private final List<FacilityFilterGroup> i(List<? extends FacilityFilterGroup> filterGroups, l category, N parkType) {
        m mVarAn;
        List<FacilityFilterGroup> listT0 = C1321q.T0(filterGroups, new a(category));
        ArrayList arrayList = new ArrayList();
        for (FacilityFilterGroup facilityFilterGroup : listT0) {
            W filters = facilityFilterGroup.getFilters();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : filters) {
                FacilityFilter facilityFilter = (FacilityFilter) obj;
                if (facilityFilter.bn().contains(category) && ((mVarAn = facilityFilter.an()) == null || (mVarAn == m.b && parkType == N.c))) {
                    arrayList2.add(obj);
                }
            }
            FacilityFilterGroup facilityFilterGroupAn = null;
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                FacilityFilter[] facilityFilterArr = (FacilityFilter[]) C1321q.T0(arrayList2, new b()).toArray(new FacilityFilter[0]);
                facilityFilterGroupAn = FacilityFilterGroup.an(facilityFilterGroup, (String) null, (String) null, (String) null, new W(Arrays.copyOf(facilityFilterArr, facilityFilterArr.length)), 7, (Object) null);
            }
            if (facilityFilterGroupAn != null) {
                arrayList.add(facilityFilterGroupAn);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h k(D0 d0, p058ta.h hVar, N n) {
        return new h(new C0313o(null, d0.h(d0.facilityLogic.w(), hVar.g(), n), hVar, null, null, f.q(d0.facilityLogic, hVar.g(), (N) null, 2, (Object) null), 0, 89, null), EnumC0288u.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h m() {
        return new h(new C0313o(null, null, null, null, null, null, 0, 127, null), EnumC0288u.OK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h o() {
        return new h(new C0313o(null, null, null, null, null, null, 0, 127, null), EnumC0288u.RESET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h q(FacilityFilterPredicator facilityFilterPredicator) {
        return new h(new C0313o(null, null, null, null, facilityFilterPredicator, null, 0, 111, null), EnumC0288u.UPDATE);
    }

    public final Ka.a<h<C0313o>> f() {
        return new Ka.a() { // from class: x8.z0
            @Override // Ka.a
            public final Object invoke() {
                return D0.g();
            }
        };
    }

    public final Ka.a<h<C0313o>> j(final N parkType, final p058ta.h tab) {
        C1346t.f(parkType, "parkType");
        C1346t.f(tab, "tab");
        return new Ka.a() { // from class: x8.y0
            @Override // Ka.a
            public final Object invoke() {
                return D0.k(this.a, tab, parkType);
            }
        };
    }

    public final Ka.a<h<C0313o>> l() {
        return new Ka.a() { // from class: x8.A0
            @Override // Ka.a
            public final Object invoke() {
                return D0.m();
            }
        };
    }

    public final Ka.a<h<C0313o>> n() {
        return new Ka.a() { // from class: x8.C0
            @Override // Ka.a
            public final Object invoke() {
                return D0.o();
            }
        };
    }

    public final Ka.a<h<C0313o>> p(final FacilityFilterPredicator facilityFilterPredicator) {
        C1346t.f(facilityFilterPredicator, "facilityFilterPredicator");
        return new Ka.a() { // from class: x8.B0
            @Override // Ka.a
            public final Object invoke() {
                return D0.q(facilityFilterPredicator);
            }
        };
    }
}
