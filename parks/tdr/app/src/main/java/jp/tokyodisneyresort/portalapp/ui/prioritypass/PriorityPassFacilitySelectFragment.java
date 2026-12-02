package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import D8.LocationState;
import Ka.l;
import L8.Y;
import O7.N;
import O8.c;
import O8.k;
import U7.C1940p;
import U7.C1946s;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import i8.m;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassFacilitySelectFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p011e9.EnumC0687a;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p066w8.u;
import p070x8.C1823q3;
import p079za.G;
import w7.U;

/* JADX INFO: compiled from: PriorityPassFacilitySelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010G\u001a\u00020\u00188\u0016X\u0097\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR.\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0H8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR.\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0H8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010J\u001a\u0004\bQ\u0010L\"\u0004\bR\u0010N¨\u0006T"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassFacilitySelectFragment;", "LO8/k;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LB8/b;", "coroutineActionError", "", "L", "(LB8/b;)Z", "Le9/a;", "errorTag", "R", "(Le9/a;)V", "", "LO8/c;", "facilityList", "", "", "F", "(Ljava/util/List;)Ljava/util/Map;", "Lx8/q3;", "e", "Lx8/q3;", "h0", "()Lx8/q3;", "setActionCreator", "(Lx8/q3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "m0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)V", "sharedStore", "Lw8/d;", "g", "Lw8/d;", "C", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lw7/U;", "h", "Lw7/U;", "i0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "i", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "j0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "j", "I", "D", "()I", "emptyViewResId", "Lkotlin/Function1;", "k", "LKa/l;", "H", "()LKa/l;", "setOnClickFacility", "(LKa/l;)V", "onClickFacility", "l", "G", "setOnClickAction", "onClickAction", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PriorityPassFacilitySelectFragment extends k {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1823q3 actionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public PriorityPassScreenStore sharedStore;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int emptyViewResId = R.string.label_priority_pass_select_empty;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private l<? super c, G> onClickFacility = new l() { // from class: ja.P
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PriorityPassFacilitySelectFragment.s0(this.a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private l<? super c, G> onClickAction = new l() { // from class: ja.Q
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PriorityPassFacilitySelectFragment.r0(this.a, (c) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(B8.b bVar, PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = priorityPassFacilitySelectFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment) {
        priorityPassFacilitySelectFragment.R(EnumC0687a.TAG_DISPATCH_CONTENT_RESELECT);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(B8.b bVar, PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = priorityPassFacilitySelectFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = priorityPassFacilitySelectFragment.getString(R.string.label_priority_pass_reselect_facility);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, String it) {
        C1346t.f(it, "it");
        priorityPassFacilitySelectFragment.R(EnumC0687a.TAG_DISPATCH_CONTENT_RESELECT);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r0(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, c facilityInfo) {
        List<String> listK;
        C1346t.f(facilityInfo, "facilityInfo");
        if (facilityInfo instanceof i8.a) {
            String str = (String) priorityPassFacilitySelectFragment.m0().d().e();
            if (str == null) {
                str = "";
            }
            String str2 = str;
            i8.a aVar = (i8.a) facilityInfo;
            String strH = aVar.h();
            List list = (List) priorityPassFacilitySelectFragment.m0().b().e();
            if (list != null) {
                listK = new ArrayList<>(C1321q.v(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    listK.add(((i8.k) it.next()).g().Zm());
                }
            } else {
                listK = C1321q.k();
            }
            List<String> list2 = listK;
            d dVarC = priorityPassFacilitySelectFragment.C();
            ActionCreate actionCreateL = priorityPassFacilitySelectFragment.h0().L(facilityInfo);
            C1823q3 c1823q3H0 = priorityPassFacilitySelectFragment.h0();
            Date dateJ = aVar.j();
            Context contextRequireContext = priorityPassFacilitySelectFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            d.c(dVarC, new ActionCreate[]{actionCreateL, c1823q3H0.K(strH, str2, C1940p.g(dateJ, contextRequireContext), list2, aVar.g().a4())}, u.FULL_SCREEN, null, 4, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, c facilityInfo) {
        C1346t.f(facilityInfo, "facilityInfo");
        if ((facilityInfo instanceof i8.a) || (facilityInfo instanceof m)) {
            d.c(priorityPassFacilitySelectFragment.C(), new ActionCreate[]{priorityPassFacilitySelectFragment.h0().L(facilityInfo)}, null, null, 6, null);
            P1.d.a(priorityPassFacilitySelectFragment).L(R.id.action_priorityPassFacilitySelectFragment_to_priorityPassFacilityDetailFragment);
        }
        return G.a;
    }

    @Override // O8.k
    public d C() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // O8.k
    /* JADX INFO: renamed from: D, reason: from getter */
    public int getEmptyViewResId() {
        return this.emptyViewResId;
    }

    @Override // O8.k
    public Map<Integer, List<c>> F(List<? extends c> facilityList) {
        int i;
        C1346t.f(facilityList, "facilityList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : facilityList) {
            c cVar = (c) obj;
            if (cVar instanceof i8.a) {
                i = 1000;
            } else {
                boolean z = cVar instanceof m;
                i = 2000;
            }
            Integer numValueOf = Integer.valueOf(i);
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    @Override // O8.k
    public l<c, G> G() {
        return this.onClickAction;
    }

    @Override // O8.k
    public l<c, G> H() {
        return this.onClickFacility;
    }

    @Override // O8.k
    public boolean L(final B8.b coroutineActionError) {
        C1346t.f(coroutineActionError, "coroutineActionError");
        if (C1946s.M0(coroutineActionError.getError()) || C1946s.J0(coroutineActionError.getError())) {
            Throwable error = coroutineActionError.getError();
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.S(C1946s.h(error, contextRequireContext, false, null, 6, null));
            return true;
        }
        if (C1946s.K0(coroutineActionError.getError())) {
            Y yB = Y.INSTANCE.b(new l() { // from class: ja.S
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PriorityPassFacilitySelectFragment.n0(coroutineActionError, this, (Y.a) obj);
                }
            });
            yB.f0(new Ka.a() { // from class: ja.T
                @Override // Ka.a
                public final Object invoke() {
                    return PriorityPassFacilitySelectFragment.o0(this.a);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
            return true;
        }
        if (!C1946s.I0(coroutineActionError.getError()) && !C1946s.L0(coroutineActionError.getError())) {
            return false;
        }
        Y yB2 = Y.INSTANCE.b(new l() { // from class: ja.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassFacilitySelectFragment.p0(coroutineActionError, this, (Y.a) obj);
            }
        });
        yB2.o(new l() { // from class: ja.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassFacilitySelectFragment.q0(this.a, (String) obj);
            }
        });
        X8.a.a.b(new ShowDialogEvent(yB2, "OlcBlurDialogFragment"));
        return true;
    }

    @Override // O8.k
    public void R(EnumC0687a errorTag) {
        List<String> listK;
        C1346t.f(errorTag, "errorTag");
        d dVarC = C();
        C1823q3 c1823q3H0 = h0();
        N n = (N) m0().j().e();
        if (n == null) {
            n = N.b;
        }
        List list = (List) m0().b().e();
        if (list != null) {
            listK = new ArrayList<>(C1321q.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                listK.add(((i8.k) it.next()).g().Zm());
            }
        } else {
            listK = C1321q.k();
        }
        dVarC.b(new ActionCreate[]{c1823q3H0.J(n, listK, ((LocationState) j0().getStore().b()).getOpenState())}, u.FULL_SCREEN, errorTag.name());
    }

    public final C1823q3 h0() {
        C1823q3 c1823q3 = this.actionCreator;
        if (c1823q3 != null) {
            return c1823q3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final U i0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper j0() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationStoreWrapper");
        return null;
    }

    public final PriorityPassScreenStore m0() {
        PriorityPassScreenStore priorityPassScreenStore = this.sharedStore;
        if (priorityPassScreenStore != null) {
            return priorityPassScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // O8.k
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        i0().w1("PriorityPass_ExperienceSelect");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.b2);
    }
}
