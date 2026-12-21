package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import K8.C0989u;
import K8.Z;
import Ka.l;
import L7.N;
import N8.c;
import N8.k;
import X8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessFacilitySelectFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import p050d9.EnumC3285a;
import p088g8.PremierAccessEntertainment;
import p088g8.PremierAccessTicket;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p283v8.ActionCreate;
import p283v8.v;
import p296w8.O3;
import p311xa.A0;
import p311xa.C5742s;
import p337za.G;

/* JADX INFO: compiled from: PremierAccessFacilitySelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u00105\u001a\u00020-8\u0016@\u0016X\u0097.¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b4\u0010\u0003\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010B\u001a\u00020\u001a8\u0016X\u0097\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR.\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR.\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010E\u001a\u0004\bL\u0010G\"\u0004\bM\u0010I¨\u0006O"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessFacilitySelectFragment;", "LN8/k;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "LA8/b;", "coroutineActionError", "", "J", "(LA8/b;)Z", "Ld9/a;", "errorTag", "Q", "(Ld9/a;)V", "", "LN8/c;", "facilityList", "", "", "E", "(Ljava/util/List;)Ljava/util/Map;", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "t0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "sharedStore", "Lw8/O3;", "f", "Lw8/O3;", "q0", "()Lw8/O3;", "setActionCreator", "(Lw8/O3;)V", "actionCreator", "Lv8/d;", "g", "Lv8/d;", "C", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "getDispatcher$annotations", "dispatcher", "Ls7/U;", "h", "Ls7/U;", "s0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "i", "I", "D", "()I", "emptyViewResId", "Lkotlin/Function1;", "j", "LKa/l;", "G", "()LKa/l;", "setOnClickFacility", "(LKa/l;)V", "onClickFacility", "k", "F", "setOnClickAction", "onClickAction", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PremierAccessFacilitySelectFragment extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PremierAccessScreenStore sharedStore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public O3 actionCreator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int emptyViewResId = R$string.label_premier_access_select_empty;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private l<? super N8.c, G> onClickFacility = new l() { // from class: ha.t0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PremierAccessFacilitySelectFragment.H0(this.f34256a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private l<? super N8.c, G> onClickAction = new l() { // from class: ha.u0
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PremierAccessFacilitySelectFragment.E0(this.f34259a, (c) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, String it) {
        C4448t.f(it, "it");
        premierAccessFacilitySelectFragment.Q(EnumC3285a.TAG_DISPATCH_CONTENT_RESELECT);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, boolean z10) {
        if (z10) {
            O1.d.a(premierAccessFacilitySelectFragment).L(R$id.action_premierAccessFacilitySelectFragment_to_premierAccessSelectDurationFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, boolean z10) {
        if (z10) {
            O1.d.a(premierAccessFacilitySelectFragment).L(R$id.action_premierAccessFacilitySelectFragment_to_premierAccessTimeSelectFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, boolean z10) {
        p088g8.d dVarE = premierAccessFacilitySelectFragment.t0().e().e();
        if (dVarE == null) {
            return G.f62060a;
        }
        if (!z10) {
            return G.f62060a;
        }
        List<PremierAccessTicket> listE = premierAccessFacilitySelectFragment.t0().t1().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        if (!listE.isEmpty()) {
            O1.d.a(premierAccessFacilitySelectFragment).L(R$id.action_premierAccessFacilitySelectFragment_to_premierAccessTicketConfirmFragment);
        } else if (dVarE instanceof PremierAccessEntertainment) {
            p283v8.d dVarC = premierAccessFacilitySelectFragment.C();
            O3 o3Q0 = premierAccessFacilitySelectFragment.q0();
            String strA4 = dVarE.getFacility().a4();
            List<PremierAccessTicket> listE2 = premierAccessFacilitySelectFragment.t0().b().e();
            if (listE2 == null) {
                listE2 = C4423q.k();
            }
            Integer numE = premierAccessFacilitySelectFragment.t0().p1().e();
            dVarC.b(new ActionCreate[]{o3Q0.d0(strA4, listE2, numE != null ? numE.intValue() : 0)}, v.FULL_SCREEN, "TAG_DISPATCH_AVAILABLE_PERFORMANCE");
        } else {
            p283v8.d dVarC2 = premierAccessFacilitySelectFragment.C();
            O3 o3Q1 = premierAccessFacilitySelectFragment.q0();
            String strA5 = dVarE.getFacility().a4();
            List<PremierAccessTicket> listE3 = premierAccessFacilitySelectFragment.t0().b().e();
            if (listE3 == null) {
                listE3 = C4423q.k();
            }
            dVarC2.b(new ActionCreate[]{o3Q1.c0(strA5, listE3)}, v.FULL_SCREEN, "TAG_DISPATCH_CONTENT_OFFER");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(final PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, N8.c facilityInfo) {
        C4448t.f(facilityInfo, "facilityInfo");
        C0989u.b bVar = facilityInfo instanceof PremierAccessEntertainment ? C0989u.b.PREMIER_ACCESS_SHOW : C0989u.b.PREMIER_ACCESS;
        final p088g8.d dVar = facilityInfo instanceof p088g8.d ? (p088g8.d) facilityInfo : null;
        if (dVar != null) {
            C0989u c0989uA = C0989u.INSTANCE.a(bVar, dVar.getCaution());
            c0989uA.W(new Ka.a() { // from class: ha.v0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessFacilitySelectFragment.F0(this.f34263a, dVar);
                }
            });
            c0989uA.Y(new Ka.a() { // from class: ha.w0
                @Override // Ka.a
                public final Object invoke() {
                    return PremierAccessFacilitySelectFragment.G0(this.f34267a);
                }
            });
            c0989uA.L(premierAccessFacilitySelectFragment.getChildFragmentManager(), "OlcBlurDialogFragment");
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, p088g8.d dVar) {
        List<PremierAccessTicket> listE = premierAccessFacilitySelectFragment.t0().b().e();
        if (listE == null) {
            listE = C4423q.k();
        }
        p283v8.d.c(premierAccessFacilitySelectFragment.C(), new ActionCreate[]{premierAccessFacilitySelectFragment.q0().p0(dVar), premierAccessFacilitySelectFragment.q0().L(listE, dVar.a())}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment) {
        premierAccessFacilitySelectFragment.Q(EnumC3285a.TAG_DISPATCH_CONTENT_RESELECT);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, N8.c selectedFacility) {
        C4448t.f(selectedFacility, "selectedFacility");
        p088g8.d dVar = selectedFacility instanceof p088g8.d ? (p088g8.d) selectedFacility : null;
        if (dVar != null) {
            p283v8.d.c(premierAccessFacilitySelectFragment.C(), new ActionCreate[]{premierAccessFacilitySelectFragment.q0().p0(dVar)}, null, null, 6, null);
            O1.d.a(premierAccessFacilitySelectFragment).L(R$id.action_premierAccessFacilitySelectFragment_to_premierAccessFacilityDetailFragment);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(A8.b bVar, PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilitySelectFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = premierAccessFacilitySelectFragment.getString(R$string.label_premier_access_reselect_facility);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w0(PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, String it) {
        C4448t.f(it, "it");
        premierAccessFacilitySelectFragment.Q(EnumC3285a.TAG_DISPATCH_CONTENT_RESELECT);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(A8.b bVar, PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilitySelectFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessFacilitySelectFragment.getString(R$string.label_premier_access_reselect_begin);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(Z z10, String it) {
        C4448t.f(it, "it");
        O1.d.a(z10).L(R$id.action_premierAccessFacilitySelectFragment_to_premierAccessTicketSelectFragment);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z0(A8.b bVar, PremierAccessFacilitySelectFragment premierAccessFacilitySelectFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessFacilitySelectFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = premierAccessFacilitySelectFragment.getString(R$string.label_premier_access_reselect_facility_for_show_and_parade);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.SECONDARY);
        return G.f62060a;
    }

    @Override // N8.k
    public p283v8.d C() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // N8.k
    /* JADX INFO: renamed from: D, reason: from getter */
    public int getEmptyViewResId() {
        return this.emptyViewResId;
    }

    @Override // N8.k
    public Map<Integer, List<N8.c>> E(List<? extends N8.c> facilityList) {
        C4448t.f(facilityList, "facilityList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : facilityList) {
            Integer numValueOf = Integer.valueOf(((N8.c) obj).getAvailable() ? 1000 : 2000);
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        return linkedHashMap;
    }

    @Override // N8.k
    public l<N8.c, G> F() {
        return this.onClickAction;
    }

    @Override // N8.k
    public l<N8.c, G> G() {
        return this.onClickFacility;
    }

    @Override // N8.k
    public boolean J(final A8.b coroutineActionError) {
        C4448t.f(coroutineActionError, "coroutineActionError");
        if (C5742s.x0(coroutineActionError.getError())) {
            Throwable error = coroutineActionError.getError();
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.S(C5742s.h(error, contextRequireContext, false, null, 6, null));
            return true;
        }
        if (C5742s.E0(coroutineActionError.getError())) {
            Z zB = Z.INSTANCE.b(new l() { // from class: ha.x0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilitySelectFragment.u0(coroutineActionError, this, (Z.a) obj);
                }
            });
            zB.p(new l() { // from class: ha.y0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilitySelectFragment.w0(this.f34274a, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
            return true;
        }
        if (C5742s.C0(coroutineActionError.getError())) {
            final Z zB2 = Z.INSTANCE.b(new l() { // from class: ha.z0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilitySelectFragment.x0(coroutineActionError, this, (Z.a) obj);
                }
            });
            zB2.p(new l() { // from class: ha.o0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessFacilitySelectFragment.y0(zB2, (String) obj);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB2, "OlcBlurDialogFragment"));
            return true;
        }
        if (!C5742s.D0(coroutineActionError.getError())) {
            return false;
        }
        Z zB3 = Z.INSTANCE.b(new l() { // from class: ha.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilitySelectFragment.z0(coroutineActionError, this, (Z.a) obj);
            }
        });
        zB3.p(new l() { // from class: ha.q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilitySelectFragment.A0(this.f34247a, (String) obj);
            }
        });
        zB3.L(getChildFragmentManager(), "OlcBlurDialogFragment");
        return true;
    }

    @Override // N8.k
    public void Q(EnumC3285a errorTag) {
        List listK;
        C4448t.f(errorTag, "errorTag");
        p283v8.d dVarC = C();
        O3 o3Q0 = q0();
        N nE = t0().j().e();
        if (nE == null) {
            nE = N.TDL;
        }
        jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVarE = t0().c().e();
        List<PremierAccessTicket> listE = t0().b().e();
        if (listE != null) {
            listK = new ArrayList(C4423q.v(listE, 10));
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                listK.add(((PremierAccessTicket) it.next()).getTicket().Fn());
            }
        } else {
            listK = C4423q.k();
        }
        dVarC.b(new ActionCreate[]{O3.h0(o3Q0, nE, bVarE, listK, 0, 8, null)}, v.FULL_SCREEN, errorTag.name());
    }

    @Override // N8.k, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<Boolean> liveDataY = A0.y(t0().n());
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataY, viewLifecycleOwner, new l() { // from class: ha.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilitySelectFragment.C0(this.f34238a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = A0.y(t0().t1());
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataY2, viewLifecycleOwner2, new l() { // from class: ha.r0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilitySelectFragment.D0(this.f34250a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY3 = A0.y(t0().B1());
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataY3, viewLifecycleOwner3, new l() { // from class: ha.s0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessFacilitySelectFragment.B0(this.f34252a, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // N8.k, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        U.x1(s0(), "DisneyPremierAccess_ExperienceSelect", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PREMIER_ACCESS_SELECT_FACILITY);
    }

    public final O3 q0() {
        O3 o10 = this.actionCreator;
        if (o10 != null) {
            return o10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final U s0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final PremierAccessScreenStore t0() {
        PremierAccessScreenStore premierAccessScreenStore = this.sharedStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }
}
