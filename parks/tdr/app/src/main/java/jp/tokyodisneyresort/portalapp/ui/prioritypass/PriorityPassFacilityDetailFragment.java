package jp.tokyodisneyresort.portalapp.ui.prioritypass;

import Ka.l;
import L8.Y;
import N8.e;
import O1.m;
import O8.c;
import U7.C1940p;
import U7.C1946s;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.u;
import i8.k;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PriorityPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.prioritypass.PriorityPassFacilityDetailFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.d;
import p070x8.C1823q3;
import p079za.G;
import w7.U;

/* JADX INFO: compiled from: PriorityPassFacilityDetailFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R \u0010:\u001a\b\u0012\u0004\u0012\u00020\u0012058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R.\u0010C\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00120;8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR.\u0010H\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020D0;8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010>\u001a\u0004\bF\u0010@\"\u0004\bG\u0010B¨\u0006I"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/prioritypass/PriorityPassFacilityDetailFragment;", "LN8/e;", "<init>", "()V", "LB8/b;", "coroutineActionError", "", "J", "(LB8/b;)Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lza/G;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx8/q3;", "f", "Lx8/q3;", "b0", "()Lx8/q3;", "setActionCreator", "(Lx8/q3;)V", "actionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "g", "Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "e0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PriorityPassScreenStore;)V", "sharedStore", "Lw8/d;", "h", "Lw8/d;", "B", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lw7/U;", "i", "Lw7/U;", "c0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function0;", "j", "LKa/a;", "F", "()LKa/a;", "onBackButtonClick", "Lkotlin/Function1;", "LO8/c;", "k", "LKa/l;", "G", "()LKa/l;", "setOnNextStepClick", "(LKa/l;)V", "onNextStepClick", "", "l", "D", "setGetNextStepLabel", "getNextStepLabel", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PriorityPassFacilityDetailFragment extends e {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public C1823q3 actionCreator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @o7.a
    public PriorityPassScreenStore sharedStore;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Ka.a<G> onBackButtonClick = new Ka.a() { // from class: ja.G
        @Override // Ka.a
        public final Object invoke() {
            return PriorityPassFacilityDetailFragment.j0(this.a);
        }
    };

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private l<? super c, G> onNextStepClick = new l() { // from class: ja.H
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PriorityPassFacilityDetailFragment.n0(this.a, (c) obj);
        }
    };

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private l<? super c, String> getNextStepLabel = new l() { // from class: ja.I
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return PriorityPassFacilityDetailFragment.d0(this.a, (c) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d0(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, c cVar) {
        C1346t.f(cVar, "<unused var>");
        return priorityPassFacilityDetailFragment.getString(R.string.label_next_step);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f0(B8.b bVar, PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = priorityPassFacilityDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(Y y) {
        m mVarA;
        u activity = y.getActivity();
        if (activity != null && (mVarA = O1.a.a(activity, R.id.nav_host_fragment)) != null) {
            mVarA.R();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h0(B8.b bVar, PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = priorityPassFacilityDetailFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        build.c(false);
        build.d(false);
        String string = priorityPassFacilityDetailFragment.getString(R.string.label_priority_pass_reselect_facility);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(Y y, String it) {
        m mVarA;
        C1346t.f(it, "it");
        u activity = y.getActivity();
        if (activity != null && (mVarA = O1.a.a(activity, R.id.nav_host_fragment)) != null) {
            mVarA.R();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment) {
        d dVarB = priorityPassFacilityDetailFragment.B();
        C1823q3 c1823q3B0 = priorityPassFacilityDetailFragment.b0();
        String str = (String) priorityPassFacilityDetailFragment.e0().d().e();
        if (str == null) {
            str = "";
        }
        d.c(dVarB, new ActionCreate[]{c1823q3B0.p(str)}, null, null, 6, null);
        P1.d.a(priorityPassFacilityDetailFragment).R();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment) {
        priorityPassFacilityDetailFragment.F().invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(PriorityPassFacilityDetailFragment priorityPassFacilityDetailFragment, c it) {
        List<String> listK;
        C1346t.f(it, "it");
        if (it instanceof i8.a) {
            String str = (String) priorityPassFacilityDetailFragment.e0().d().e();
            if (str == null) {
                str = "";
            }
            String str2 = str;
            i8.a aVar = (i8.a) it;
            String strH = aVar.h();
            List list = (List) priorityPassFacilityDetailFragment.e0().b().e();
            if (list != null) {
                listK = new ArrayList<>(C1321q.v(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    listK.add(((k) it2.next()).g().Zm());
                }
            } else {
                listK = C1321q.k();
            }
            List<String> list2 = listK;
            d dVarB = priorityPassFacilityDetailFragment.B();
            C1823q3 c1823q3B0 = priorityPassFacilityDetailFragment.b0();
            Date dateJ = aVar.j();
            Context contextRequireContext = priorityPassFacilityDetailFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            d.c(dVarB, new ActionCreate[]{c1823q3B0.K(strH, str2, C1940p.g(dateJ, contextRequireContext), list2, aVar.g().a4())}, p066w8.u.FULL_SCREEN, null, 4, null);
        }
        return G.a;
    }

    @Override // N8.e
    public d B() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // N8.e
    public l<c, String> D() {
        return this.getNextStepLabel;
    }

    @Override // N8.e
    public Ka.a<G> F() {
        return this.onBackButtonClick;
    }

    @Override // N8.e
    public l<c, G> G() {
        return this.onNextStepClick;
    }

    @Override // N8.e
    public boolean J(final B8.b coroutineActionError) {
        C1346t.f(coroutineActionError, "coroutineActionError");
        if (C1946s.J0(coroutineActionError.getError())) {
            Throwable error = coroutineActionError.getError();
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.S(C1946s.h(error, contextRequireContext, false, null, 6, null));
            return true;
        }
        if (C1946s.K0(coroutineActionError.getError())) {
            final Y yB = Y.INSTANCE.b(new l() { // from class: ja.K
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PriorityPassFacilityDetailFragment.f0(coroutineActionError, this, (Y.a) obj);
                }
            });
            yB.f0(new Ka.a() { // from class: ja.L
                @Override // Ka.a
                public final Object invoke() {
                    return PriorityPassFacilityDetailFragment.g0(yB);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
            return true;
        }
        if (!C1946s.I0(coroutineActionError.getError()) && !C1946s.L0(coroutineActionError.getError())) {
            return false;
        }
        final Y yB2 = Y.INSTANCE.b(new l() { // from class: ja.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassFacilityDetailFragment.h0(coroutineActionError, this, (Y.a) obj);
            }
        });
        yB2.o(new l() { // from class: ja.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PriorityPassFacilityDetailFragment.i0(yB2, (String) obj);
            }
        });
        X8.a.a.b(new ShowDialogEvent(yB2, "OlcBlurDialogFragment"));
        return true;
    }

    public final C1823q3 b0() {
        C1823q3 c1823q3 = this.actionCreator;
        if (c1823q3 != null) {
            return c1823q3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final U c0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final PriorityPassScreenStore e0() {
        PriorityPassScreenStore priorityPassScreenStore = this.sharedStore;
        if (priorityPassScreenStore != null) {
            return priorityPassScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // N8.e
    public void onActivityCreated(Bundle savedInstanceState) {
        String strG4;
        super.onActivityCreated(savedInstanceState);
        c cVar = (c) H().e().e();
        if (cVar == null || (strG4 = cVar.G4()) == null) {
            return;
        }
        c0().Y("Facility_Detail_Attraction_", strG4);
    }

    @Override // N8.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        U7.G.a(this, new Ka.a() { // from class: ja.J
            @Override // Ka.a
            public final Object invoke() {
                return PriorityPassFacilityDetailFragment.m0(this.a);
            }
        });
        return viewOnCreateView;
    }
}
