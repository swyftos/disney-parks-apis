package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import K8.Z;
import Ka.l;
import M8.e;
import N8.c;
import X8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2321u;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassFacilityDetailFragment;
import jp.tokyodisneyresort.portalapp.utils.M;
import kotlin.C1653a;
import kotlin.m;
import p101h8.PriorityPassAttraction;
import p101h8.PriorityPassTicket;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.U;
import p283v8.ActionCreate;
import p283v8.d;
import p283v8.v;
import p296w8.Q3;
import p311xa.C5737p;
import p311xa.C5742s;
import p311xa.H;
import p337za.G;

/* JADX INFO: compiled from: PriorityPassFacilityDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R \u0010:\u001a\b\u0012\u0004\u0012\u00020\u0012058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R.\u0010C\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00120;8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR.\u0010H\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020D0;8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010>\u001a\u0004\bF\u0010@\"\u0004\bG\u0010B¨\u0006I"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassFacilityDetailFragment;", "LM8/e;", "<init>", "()V", "LA8/b;", "coroutineActionError", "", "H", "(LA8/b;)Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lza/G;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lw8/Q3;", "f", "Lw8/Q3;", "b0", "()Lw8/Q3;", "setActionCreator", "(Lw8/Q3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "g", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "e0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)V", "sharedStore", "Lv8/d;", "h", "Lv8/d;", "A", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ls7/U;", "i", "Ls7/U;", "c0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lkotlin/Function0;", "j", "LKa/a;", "E", "()LKa/a;", "onBackButtonClick", "Lkotlin/Function1;", "LN8/c;", "k", "LKa/l;", "F", "()LKa/l;", "setOnNextStepClick", "(LKa/l;)V", "onNextStepClick", "", "l", "D", "setGetNextStepLabel", "getNextStepLabel", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PriorityPassFacilityDetailFragment extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Q3 actionCreator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PriorityPassScreenStore sharedStore;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Ka.a<G> onBackButtonClick = new Ka.a() { // from class: ia.G
        @Override // Ka.a
        public final Object invoke() {
            return PriorityPassFacilityDetailFragment.l0(this.f34463a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private l<? super c, G> onNextStepClick = new l() { // from class: ia.H
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PriorityPassFacilityDetailFragment.n0(this.f34464a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private l<? super c, String> getNextStepLabel = new l() { // from class: ia.I
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PriorityPassFacilityDetailFragment.d0(this.f34465a, (c) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d0(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, c cVar) {
        C4448t.f(cVar, "<unused var>");
        return priorityPassFacilityDetailFragment.getString(R$string.label_next_step);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(A8.b bVar, PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = priorityPassFacilityDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(Z z10) {
        m mVarA;
        ActivityC2321u activity = z10.getActivity();
        if (activity != null && (mVarA = C1653a.a(activity, R$id.nav_host_fragment)) != null) {
            mVarA.R();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(A8.b bVar, PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, Z.a build) {
        C4448t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = priorityPassFacilityDetailFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        build.f(C5742s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = priorityPassFacilityDetailFragment.getString(R$string.label_priority_pass_reselect_facility);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(Z z10, String it) {
        m mVarA;
        C4448t.f(it, "it");
        ActivityC2321u activity = z10.getActivity();
        if (activity != null && (mVarA = C1653a.a(activity, R$id.nav_host_fragment)) != null) {
            mVarA.R();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment) {
        d dVarA = priorityPassFacilityDetailFragment.A();
        Q3 q3B0 = priorityPassFacilityDetailFragment.b0();
        String strE = priorityPassFacilityDetailFragment.e0().d().e();
        if (strE == null) {
            strE = "";
        }
        d.c(dVarA, new ActionCreate[]{q3B0.m(strE)}, null, null, 6, null);
        O1.d.a(priorityPassFacilityDetailFragment).R();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment) {
        priorityPassFacilityDetailFragment.E().invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, c it) {
        List<String> listK;
        C4448t.f(it, "it");
        if (it instanceof PriorityPassAttraction) {
            String strE = priorityPassFacilityDetailFragment.e0().d().e();
            if (strE == null) {
                strE = "";
            }
            String str = strE;
            PriorityPassAttraction priorityPassAttraction = (PriorityPassAttraction) it;
            String offerId = priorityPassAttraction.getOfferId();
            List<PriorityPassTicket> listE = priorityPassFacilityDetailFragment.e0().b().e();
            if (listE != null) {
                listK = new ArrayList<>(C4423q.v(listE, 10));
                Iterator<T> it2 = listE.iterator();
                while (it2.hasNext()) {
                    listK.add(((PriorityPassTicket) it2.next()).getTicket().Fn());
                }
            } else {
                listK = C4423q.k();
            }
            List<String> list = listK;
            d dVarA = priorityPassFacilityDetailFragment.A();
            Q3 q3B0 = priorityPassFacilityDetailFragment.b0();
            Date startAt = priorityPassAttraction.getStartAt();
            Context contextRequireContext = priorityPassFacilityDetailFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            d.c(dVarA, new ActionCreate[]{q3B0.J(offerId, str, C5737p.g(startAt, contextRequireContext), list, priorityPassAttraction.getFacility().a4())}, v.FULL_SCREEN, null, 4, null);
        }
        return G.f62060a;
    }

    @Override // M8.e
    public d A() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // M8.e
    public l<c, String> D() {
        return this.getNextStepLabel;
    }

    @Override // M8.e
    public Ka.a<G> E() {
        return this.onBackButtonClick;
    }

    @Override // M8.e
    public l<c, G> F() {
        return this.onNextStepClick;
    }

    @Override // M8.e
    public boolean H(final A8.b coroutineActionError) {
        C4448t.f(coroutineActionError, "coroutineActionError");
        if (C5742s.I0(coroutineActionError.getError())) {
            Throwable error = coroutineActionError.getError();
            Context contextRequireContext = requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            M.S(C5742s.h(error, contextRequireContext, false, null, 6, null));
            return true;
        }
        if (C5742s.J0(coroutineActionError.getError())) {
            final Z zB = Z.INSTANCE.b(new l() { // from class: ia.K
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PriorityPassFacilityDetailFragment.f0(coroutineActionError, this, (Z.a) obj);
                }
            });
            zB.f0(new Ka.a() { // from class: ia.L
                @Override // Ka.a
                public final Object invoke() {
                    return PriorityPassFacilityDetailFragment.g0(zB);
                }
            });
            W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
            return true;
        }
        if (!C5742s.H0(coroutineActionError.getError()) && !C5742s.K0(coroutineActionError.getError())) {
            return false;
        }
        final Z zB2 = Z.INSTANCE.b(new l() { // from class: ia.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassFacilityDetailFragment.h0(coroutineActionError, this, (Z.a) obj);
            }
        });
        zB2.p(new l() { // from class: ia.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassFacilityDetailFragment.i0(zB2, (String) obj);
            }
        });
        W8.a.f12775a.b(new ShowDialogEvent(zB2, "OlcBlurDialogFragment"));
        return true;
    }

    public final Q3 b0() {
        Q3 q10 = this.actionCreator;
        if (q10 != null) {
            return q10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final U c0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final PriorityPassScreenStore e0() {
        PriorityPassScreenStore priorityPassScreenStore = this.sharedStore;
        if (priorityPassScreenStore != null) {
            return priorityPassScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // M8.e, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        String strG4;
        super.onActivityCreated(savedInstanceState);
        c cVarE = G().e().e();
        if (cVarE == null || (strG4 = cVarE.G4()) == null) {
            return;
        }
        c0().Y("Facility_Detail_Attraction_", strG4);
    }

    @Override // M8.e, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        H.a(this, new Ka.a() { // from class: ia.J
            @Override // Ka.a
            public final Object invoke() {
                return PriorityPassFacilityDetailFragment.m0(this.f34466a);
            }
        });
        return viewOnCreateView;
    }
}
