package C8;

import A8.EnumC0293z;
import D8.C0315q;
import U7.C1939o0;
import U7.C1952v;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.main.list.PerTabSortTypes;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ListModeReducer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ+\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J_\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u001126\u0010\u0015\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f0\u00140\u0013\"\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f0\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"LC8/i;", "Lw8/r;", "LD8/q;", "<init>", "()V", "state", "", "LP7/a;", "facilities", "f", "(LD8/q;Ljava/util/List;)Ljava/util/List;", "c", "Lp7/a;", "Lw8/i;", "action", "e", "(LD8/q;Lp7/a;)LD8/q;", "", "error", "", "Lkotlin/Function0;", "actions", "", "errorTag", "d", "(LD8/q;Ljava/lang/Throwable;[LKa/a;Ljava/lang/String;)LD8/q;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class i extends p066w8.r<C0315q> {

    /* JADX INFO: compiled from: ListModeReducer.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p058ta.g.values().length];
            try {
                iArr[p058ta.g.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p058ta.g.f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p058ta.g.h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p058ta.g.i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    private final List<P7.a> c(C0315q state, List<? extends P7.a> facilities) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : facilities) {
            P7.a aVar = (P7.a) obj;
            if (aVar.K6() == state.getSelectedPark() && state.getSelectedTab().g().contains(C1952v.c(aVar)) && state.getFacilityFilterPredicator().d().invoke(aVar).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<P7.a> f(C0315q state, List<? extends P7.a> facilities) {
        int i = a.a[state.getSelectedSortTypes().c(state.getSelectedTab()).ordinal()];
        if (i == 1) {
            return C1939o0.X(facilities, null, 1, null);
        }
        if (i == 2) {
            return C1939o0.F(facilities);
        }
        if (i == 3) {
            return C1939o0.T(facilities);
        }
        if (i == 4) {
            return C1939o0.Q(facilities, state.getLatLng().a, state.getLatLng().b);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p066w8.r
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0315q a(C0315q state, Throwable error, Ka.a<? extends p7.a<C0315q, p066w8.i>>[] actions, String errorTag) {
        C1346t.f(state, "state");
        C1346t.f(error, "error");
        C1346t.f(actions, "actions");
        C1346t.f(errorTag, "errorTag");
        String message = error.getMessage();
        if (message != null) {
            Log.e("ListModeReducer", message);
        }
        return state;
    }

    @Override // p066w8.r
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C0315q b(C0315q state, p7.a<C0315q, p066w8.i> action) {
        C1346t.f(state, "state");
        C1346t.f(action, "action");
        p066w8.i iVar = (p066w8.i) action.a;
        if (iVar == EnumC0293z.UPDATE_NECESSARY_VALUES) {
            state.s(((C0315q) action.b).getSelectedPark());
            state.m(((C0315q) action.b).c());
            state.u(((C0315q) action.b).getSelectedTab());
            state.p(((C0315q) action.b).getLatLng());
            return state;
        }
        if (iVar == EnumC0293z.UPDATE_ALL_FACILITIES) {
            state.l(((C0315q) action.b).b());
            return state;
        }
        if (iVar == EnumC0293z.UPDATE_LOCATION_PARK) {
            state.q(((C0315q) action.b).getLocationPark());
            return state;
        }
        if (iVar == EnumC0293z.UPDATE_PARK) {
            state.s(((C0315q) action.b).getSelectedPark());
            return state;
        }
        if (iVar == EnumC0293z.UPDATE_FACILITIES) {
            state.n(f(state, c(state, state.b())));
            return state;
        }
        if (iVar == EnumC0293z.REFRESH_FACILITIES) {
            state.r(((C0315q) action.b).getRequestStatus());
            state.m(((C0315q) action.b).c());
            state.l(((C0315q) action.b).b());
            state.p(((C0315q) action.b).getLatLng());
            return state;
        }
        if (iVar != EnumC0293z.UPDATE_SORT_TYPE) {
            if (iVar == EnumC0293z.UPDATE_FACILITY_FILTER_PREDICATOR) {
                state.o(((C0315q) action.b).getFacilityFilterPredicator());
                state.n(f(state, c(state, state.b())));
            }
            return state;
        }
        PerTabSortTypes perTabSortTypesB = PerTabSortTypes.b(state.getSelectedSortTypes(), null, null, null, null, null, 31, null);
        p058ta.h selectedTab = state.getSelectedTab();
        perTabSortTypesB.d(selectedTab, ((C0315q) action.b).getSelectedSortTypes().c(selectedTab));
        state.t(perTabSortTypesB);
        return state;
    }
}
