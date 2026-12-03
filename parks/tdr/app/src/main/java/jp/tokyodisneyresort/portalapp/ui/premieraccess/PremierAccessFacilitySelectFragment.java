package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import Ka.l;
import L8.C0379u;
import L8.Y;
import O7.N;
import O8.c;
import O8.k;
import U7.C1946s;
import U7.C1960z0;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import h8.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessFacilitySelectFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p011e9.EnumC0687a;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1802o3;
import p079za.G;
import w7.U;

/* JADX INFO: compiled from: PremierAccessFacilitySelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u00105\u001a\u00020-8\u0016@\u0016X\u0097.¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b4\u0010\u0003\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010B\u001a\u00020\u001a8\u0016X\u0097\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR.\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR.\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010E\u001a\u0004\bL\u0010G\"\u0004\bM\u0010I¨\u0006O"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessFacilitySelectFragment;", "LO8/k;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "LB8/b;", "coroutineActionError", "", "L", "(LB8/b;)Z", "Le9/a;", "errorTag", "R", "(Le9/a;)V", "", "LO8/c;", "facilityList", "", "", "F", "(Ljava/util/List;)Ljava/util/Map;", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "s0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lx8/o3;", "f", "Lx8/o3;", "q0", "()Lx8/o3;", "setActionCreator", "(Lx8/o3;)V", "actionCreator", "Lw8/d;", "g", "Lw8/d;", "C", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Lw7/U;", "h", "Lw7/U;", "r0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "i", "I", "D", "()I", "emptyViewResId", "Lkotlin/Function1;", "j", "LKa/l;", "H", "()LKa/l;", "setOnClickFacility", "(LKa/l;)V", "onClickFacility", "k", "G", "setOnClickAction", "onClickAction", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessFacilitySelectFragment extends k {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public C1802o3 actionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int emptyViewResId = R.string.label_premier_access_select_empty;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private l<? super O8.c, G> onClickFacility = new l() { // from class: ia.s0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PremierAccessFacilitySelectFragment.I0(this.a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private l<? super O8.c, G> onClickAction = new l() { // from class: ia.t0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PremierAccessFacilitySelectFragment.F0(this.a, (c) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(B8.b bVar, PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilitySelectFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = premierAccessFacilitySelectFragment.getString(R.string.label_premier_access_reselect_facility_for_show_and_parade);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, String it) {
        C1346t.f(it, "it");
        premierAccessFacilitySelectFragment.R(EnumC0687a.TAG_DISPATCH_CONTENT_RESELECT);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, boolean z) {
        if (z) {
            P1.d.a(premierAccessFacilitySelectFragment).L(R.id.action_premierAccessFacilitySelectFragment_to_premierAccessSelectDurationFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, boolean z) {
        if (z) {
            P1.d.a(premierAccessFacilitySelectFragment).L(R.id.action_premierAccessFacilitySelectFragment_to_premierAccessTimeSelectFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, boolean z) {
        h8.d dVar = (h8.d) premierAccessFacilitySelectFragment.s0().e().e();
        if (dVar == null) {
            return G.a;
        }
        if (!z) {
            return G.a;
        }
        List listK = (List) premierAccessFacilitySelectFragment.s0().t1().e();
        if (listK == null) {
            listK = C1321q.k();
        }
        if (!listK.isEmpty()) {
            P1.d.a(premierAccessFacilitySelectFragment).L(R.id.action_premierAccessFacilitySelectFragment_to_premierAccessTicketConfirmFragment);
        } else if (dVar instanceof h8.b) {
            p066w8.d dVarC = premierAccessFacilitySelectFragment.C();
            C1802o3 c1802o3Q0 = premierAccessFacilitySelectFragment.q0();
            String strA4 = dVar.L4().a4();
            List<n> listK2 = (List) premierAccessFacilitySelectFragment.s0().b().e();
            if (listK2 == null) {
                listK2 = C1321q.k();
            }
            Integer num = (Integer) premierAccessFacilitySelectFragment.s0().p1().e();
            dVarC.b(new ActionCreate[]{c1802o3Q0.e0(strA4, listK2, num != null ? num.intValue() : 0)}, u.FULL_SCREEN, "TAG_DISPATCH_AVAILABLE_PERFORMANCE");
        } else {
            p066w8.d dVarC2 = premierAccessFacilitySelectFragment.C();
            C1802o3 c1802o3Q1 = premierAccessFacilitySelectFragment.q0();
            String strA5 = dVar.L4().a4();
            List<n> listK3 = (List) premierAccessFacilitySelectFragment.s0().b().e();
            if (listK3 == null) {
                listK3 = C1321q.k();
            }
            dVarC2.b(new ActionCreate[]{c1802o3Q1.d0(strA5, listK3)}, u.FULL_SCREEN, "TAG_DISPATCH_CONTENT_OFFER");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(final PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, O8.c facilityInfo) {
        C1346t.f(facilityInfo, "facilityInfo");
        C0379u.b bVar = facilityInfo instanceof h8.b ? C0379u.b.PREMIER_ACCESS_SHOW : C0379u.b.PREMIER_ACCESS;
        final h8.d dVar = facilityInfo instanceof h8.d ? (h8.d) facilityInfo : null;
        if (dVar != null) {
            C0379u c0379uA = C0379u.INSTANCE.a(bVar, dVar.c4());
            c0379uA.Y(new Ka.a() { // from class: ia.u0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessFacilitySelectFragment.G0(this.a, dVar);
                }
            });
            c0379uA.Z(new Ka.a() { // from class: ia.v0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessFacilitySelectFragment.H0(this.a);
                }
            });
            c0379uA.N(premierAccessFacilitySelectFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, h8.d dVar) {
        List<n> listK = (List) premierAccessFacilitySelectFragment.s0().b().e();
        if (listK == null) {
            listK = C1321q.k();
        }
        p066w8.d.c(premierAccessFacilitySelectFragment.C(), new ActionCreate[]{premierAccessFacilitySelectFragment.q0().q0(dVar), premierAccessFacilitySelectFragment.q0().M(listK, dVar.a())}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment) {
        premierAccessFacilitySelectFragment.R(EnumC0687a.TAG_DISPATCH_CONTENT_RESELECT);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, O8.c selectedFacility) {
        C1346t.f(selectedFacility, "selectedFacility");
        h8.d dVar = selectedFacility instanceof h8.d ? (h8.d) selectedFacility : null;
        if (dVar != null) {
            p066w8.d.c(premierAccessFacilitySelectFragment.C(), new ActionCreate[]{premierAccessFacilitySelectFragment.q0().q0(dVar)}, null, null, 6, null);
            P1.d.a(premierAccessFacilitySelectFragment).L(R.id.action_premierAccessFacilitySelectFragment_to_premierAccessFacilityDetailFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(B8.b bVar, PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilitySelectFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = premierAccessFacilitySelectFragment.getString(R.string.label_premier_access_reselect_facility);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, String it) {
        C1346t.f(it, "it");
        premierAccessFacilitySelectFragment.R(EnumC0687a.TAG_DISPATCH_CONTENT_RESELECT);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(B8.b bVar, PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilitySelectFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessFacilitySelectFragment.getString(R.string.label_premier_access_reselect_begin);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(Y y, String it) {
        C1346t.f(it, "it");
        P1.d.a(y).L(R.id.action_premierAccessFacilitySelectFragment_to_premierAccessTicketSelectFragment);
        return G.a;
    }

    @Override // O8.k
    public p066w8.d C() {
        p066w8.d dVar = this.dispatcher;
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
    public Map<Integer, List<O8.c>> F(List<? extends O8.c> facilityList) {
        C1346t.f(facilityList, "facilityList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : facilityList) {
            Integer numValueOf = Integer.valueOf(((O8.c) obj).D4() ? 1000 : 2000);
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
    public l<O8.c, G> G() {
        return this.onClickAction;
    }

    @Override // O8.k
    public l<O8.c, G> H() {
        return this.onClickFacility;
    }

    @Override // O8.k
    public boolean L(final B8.b coroutineActionError) {
        C1346t.f(coroutineActionError, "coroutineActionError");
        if (C1946s.y0(coroutineActionError.getError())) {
            Throwable error = coroutineActionError.getError();
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.S(C1946s.h(error, contextRequireContext, false, null, 6, null));
            return true;
        }
        if (C1946s.F0(coroutineActionError.getError())) {
            Y yB = Y.INSTANCE.b(new l() { // from class: ia.w0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilitySelectFragment.u0(coroutineActionError, this, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: ia.x0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilitySelectFragment.v0(this.a, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
            return true;
        }
        if (C1946s.D0(coroutineActionError.getError())) {
            final Y yB2 = Y.INSTANCE.b(new l() { // from class: ia.y0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilitySelectFragment.x0(coroutineActionError, this, (Y.a) obj);
                }
            });
            yB2.o(new l() { // from class: ia.n0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilitySelectFragment.y0(yB2, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB2, "OlcBlurDialogFragment"));
            return true;
        }
        if (!C1946s.E0(coroutineActionError.getError())) {
            return false;
        }
        Y yB3 = Y.INSTANCE.b(new l() { // from class: ia.o0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilitySelectFragment.A0(coroutineActionError, this, (Y.a) obj);
            }
        });
        yB3.o(new l() { // from class: ia.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilitySelectFragment.B0(this.a, (String) obj);
            }
        });
        yB3.N(getChildFragmentManager(), "OlcBlurDialogFragment");
        return true;
    }

    @Override // O8.k
    public void R(EnumC0687a errorTag) {
        List listK;
        C1346t.f(errorTag, "errorTag");
        p066w8.d dVarC = C();
        C1802o3 c1802o3Q0 = q0();
        N n = (N) s0().j().e();
        if (n == null) {
            n = N.b;
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar = (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) s0().c().e();
        List list = (List) s0().b().e();
        if (list != null) {
            listK = new ArrayList(C1321q.v(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                listK.add(((n) it.next()).g().Zm());
            }
        } else {
            listK = C1321q.k();
        }
        dVarC.b(new ActionCreate[]{C1802o3.i0(c1802o3Q0, n, bVar, listK, 0, 8, null)}, u.FULL_SCREEN, errorTag.name());
    }

    @Override // O8.k
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<Boolean> liveDataY = C1960z0.y(s0().n());
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner, new l() { // from class: ia.m0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilitySelectFragment.D0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = C1960z0.y(s0().t1());
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY2, viewLifecycleOwner2, new l() { // from class: ia.q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilitySelectFragment.E0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY3 = C1960z0.y(s0().B1());
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY3, viewLifecycleOwner3, new l() { // from class: ia.r0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilitySelectFragment.C0(this.a, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // O8.k
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        r0().w1("DisneyPremierAccess_ExperienceSelect");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.O1);
    }

    public final C1802o3 q0() {
        C1802o3 c1802o3 = this.actionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final U r0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore s0() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }
}
