package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import K8.Z;
import Ka.l;
import L7.N;
import N8.c;
import N8.k;
import X8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassFacilitySelectFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import p050d9.EnumC3285a;
import p101h8.PriorityPassAttraction;
import p101h8.PriorityPassTicket;
import p101h8.UnavailablePriorityPassAttraction;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p283v8.ActionCreate;
import p283v8.d;
import p283v8.v;
import p296w8.Q3;
import p311xa.C5737p;
import p311xa.C5742s;
import p337za.G;

/* JADX INFO: compiled from: PriorityPassFacilitySelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010G\u001a\u00020\u00188\u0016X\u0097\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR.\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0H8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR.\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0H8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010J\u001a\u0004\bQ\u0010L\"\u0004\bR\u0010N¨\u0006T"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassFacilitySelectFragment;", "LN8/k;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LA8/b;", "coroutineActionError", "", "J", "(LA8/b;)Z", "Ld9/a;", "errorTag", "Q", "(Ld9/a;)V", "", "LN8/c;", "facilityList", "", "", "E", "(Ljava/util/List;)Ljava/util/Map;", "Lw8/Q3;", "e", "Lw8/Q3;", "h0", "()Lw8/Q3;", "setActionCreator", "(Lw8/Q3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "f", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "m0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)V", "sharedStore", "Lv8/d;", "g", "Lv8/d;", "C", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ls7/U;", "h", "Ls7/U;", "i0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "i", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "l0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationStoreWrapper", "j", "I", "D", "()I", "emptyViewResId", "Lkotlin/Function1;", "k", "LKa/l;", "G", "()LKa/l;", "setOnClickFacility", "(LKa/l;)V", "onClickFacility", "l", "F", "setOnClickAction", "onClickAction", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PriorityPassFacilitySelectFragment extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Q3 actionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PriorityPassScreenStore sharedStore;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final int emptyViewResId = R$string.label_priority_pass_select_empty;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private l<? super c, G> onClickFacility = new l() { // from class: ia.P
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PriorityPassFacilitySelectFragment.t0(this.f34473a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private l<? super c, G> onClickAction = new l() { // from class: ia.Q
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PriorityPassFacilitySelectFragment.s0(this.f34474a, (c) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(A8.b bVar, PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = priorityPassFacilitySelectFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment) {
        priorityPassFacilitySelectFragment.Q(EnumC3285a.TAG_DISPATCH_CONTENT_RESELECT);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0(A8.b bVar, PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = priorityPassFacilitySelectFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = priorityPassFacilitySelectFragment.getString(R$string.label_priority_pass_reselect_facility);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, String it) {
        C4448t.f(it, "it");
        priorityPassFacilitySelectFragment.Q(EnumC3285a.TAG_DISPATCH_CONTENT_RESELECT);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, c facilityInfo) {
        List<String> listK;
        C4448t.f(facilityInfo, "facilityInfo");
        if (facilityInfo instanceof PriorityPassAttraction) {
            String strE = priorityPassFacilitySelectFragment.m0().d().e();
            if (strE == null) {
                strE = "";
            }
            String str = strE;
            PriorityPassAttraction priorityPassAttraction = (PriorityPassAttraction) facilityInfo;
            String offerId = priorityPassAttraction.getOfferId();
            List<PriorityPassTicket> listE = priorityPassFacilitySelectFragment.m0().b().e();
            if (listE != null) {
                listK = new ArrayList<>(C4423q.v(listE, 10));
                Iterator<T> it = listE.iterator();
                while (it.hasNext()) {
                    listK.add(((PriorityPassTicket) it.next()).getTicket().Fn());
                }
            } else {
                listK = C4423q.k();
            }
            List<String> list = listK;
            d dVarC = priorityPassFacilitySelectFragment.C();
            ActionCreate actionCreateK = priorityPassFacilitySelectFragment.h0().K(facilityInfo);
            Q3 q3H0 = priorityPassFacilitySelectFragment.h0();
            Date startAt = priorityPassAttraction.getStartAt();
            Context contextRequireContext = priorityPassFacilitySelectFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            d.c(dVarC, new ActionCreate[]{actionCreateK, q3H0.J(offerId, str, C5737p.g(startAt, contextRequireContext), list, priorityPassAttraction.getFacility().a4())}, v.FULL_SCREEN, null, 4, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t0(PriorityPassFacilitySelectFragment priorityPassFacilitySelectFragment, c facilityInfo) {
        C4448t.f(facilityInfo, "facilityInfo");
        if ((facilityInfo instanceof PriorityPassAttraction) || (facilityInfo instanceof UnavailablePriorityPassAttraction)) {
            d.c(priorityPassFacilitySelectFragment.C(), new ActionCreate[]{priorityPassFacilitySelectFragment.h0().K(facilityInfo)}, null, null, 6, null);
            O1.d.a(priorityPassFacilitySelectFragment).L(R$id.action_priorityPassFacilitySelectFragment_to_priorityPassFacilityDetailFragment);
        }
        return G.f62060a;
    }

    @Override // N8.k
    public d C() {
        d dVar = this.dispatcher;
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
    public Map<Integer, List<c>> E(List<? extends c> facilityList) {
        int i10;
        C4448t.f(facilityList, "facilityList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : facilityList) {
            c cVar = (c) obj;
            if (cVar instanceof PriorityPassAttraction) {
                i10 = 1000;
            } else {
                boolean z10 = cVar instanceof UnavailablePriorityPassAttraction;
                i10 = 2000;
            }
            Integer numValueOf = Integer.valueOf(i10);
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
    public l<c, G> F() {
        return this.onClickAction;
    }

    @Override // N8.k
    public l<c, G> G() {
        return this.onClickFacility;
    }

    @Override // N8.k
    public boolean J(final A8.b coroutineActionError) {
        C4448t.f(coroutineActionError, "coroutineActionError");
        if (C5742s.L0(coroutineActionError.getError()) || C5742s.I0(coroutineActionError.getError())) {
            Throwable error = coroutineActionError.getError();
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.S(C5742s.h(error, contextRequireContext, false, null, 6, null));
            return true;
        }
        if (C5742s.J0(coroutineActionError.getError())) {
            Z zB = Z.INSTANCE.b(new l() { // from class: ia.S
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PriorityPassFacilitySelectFragment.n0(coroutineActionError, this, (Z.a) obj);
                }
            });
            zB.f0(new Ka.a() { // from class: ia.T
                @Override // Ka.a
                public final Object invoke() {
                    return PriorityPassFacilitySelectFragment.o0(this.f34477a);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
            return true;
        }
        if (!C5742s.H0(coroutineActionError.getError()) && !C5742s.K0(coroutineActionError.getError())) {
            return false;
        }
        Z zB2 = Z.INSTANCE.b(new l() { // from class: ia.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassFacilitySelectFragment.p0(coroutineActionError, this, (Z.a) obj);
            }
        });
        zB2.p(new l() { // from class: ia.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassFacilitySelectFragment.q0(this.f34480a, (String) obj);
            }
        });
        W8.a.f12775a.b(new ShowDialogEvent(zB2, "OlcBlurDialogFragment"));
        return true;
    }

    @Override // N8.k
    public void Q(EnumC3285a errorTag) {
        List<String> listK;
        C4448t.f(errorTag, "errorTag");
        d dVarC = C();
        Q3 q3H0 = h0();
        N nE = m0().j().e();
        if (nE == null) {
            nE = N.TDL;
        }
        List<PriorityPassTicket> listE = m0().b().e();
        if (listE != null) {
            listK = new ArrayList<>(C4423q.v(listE, 10));
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                listK.add(((PriorityPassTicket) it.next()).getTicket().Fn());
            }
        } else {
            listK = C4423q.k();
        }
        dVarC.b(new ActionCreate[]{q3H0.I(nE, listK, l0().getStore().b().getOpenState())}, v.FULL_SCREEN, errorTag.name());
    }

    public final Q3 h0() {
        Q3 q10 = this.actionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final U i0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper l0() {
        LocationStoreWrapper locationStoreWrapper = this.locationStoreWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationStoreWrapper");
        return null;
    }

    public final PriorityPassScreenStore m0() {
        PriorityPassScreenStore priorityPassScreenStore = this.sharedStore;
        if (priorityPassScreenStore != null) {
            return priorityPassScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // N8.k, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        U.x1(i0(), "PriorityPass_ExperienceSelect", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PRIORITY_PASS_SELECT_ATTRACTION);
    }
}
