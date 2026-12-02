package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import Ka.l;
import L8.C0379u;
import L8.Y;
import Q8.ContentTimeAvailableEntry;
import Q8.ContentTimeRangeEntry;
import Q8.s;
import U7.C1946s;
import U7.C1960z0;
import U7.r;
import U7.v;
import U7.w;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.RefactoredFastPassScreenStore;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.StandbyPassTimeSelectFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p011e9.e0;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.u;
import p070x8.C1847v3;
import p079za.G;
import w7.U;

/* JADX INFO: compiled from: StandbyPassTimeSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R \u0010>\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R \u0010A\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=¨\u0006B"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/StandbyPassTimeSelectFragment;", "LQ8/s;", "<init>", "()V", "", "errorTag", "Lza/G;", "E0", "(Ljava/lang/String;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ljava/util/Date;", "targetDate", "Lw8/b;", "N", "(Ljava/util/Date;)Lw8/b;", "LB8/b;", "actionError", "", "a0", "(LB8/b;)Z", "Lx8/v3;", "k", "Lx8/v3;", "B0", "()Lx8/v3;", "setActivityActionCreator", "(Lx8/v3;)V", "activityActionCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "l", "Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "C0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;", "setActivityStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/RefactoredFastPassScreenStore;)V", "activityStore", "Lw8/d;", "m", "Lw8/d;", "R", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Lw7/U;", "n", "Lw7/U;", "D0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function0;", "o", "LKa/a;", "V", "()LKa/a;", "onNextStepClick", "p", "S", "onBack", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class StandbyPassTimeSelectFragment extends s {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @o7.a
    public C1847v3 activityActionCreator;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @o7.a
    public RefactoredFastPassScreenStore activityStore;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Ka.a<G> onNextStepClick = new Ka.a() { // from class: e9.r0
        @Override // Ka.a
        public final Object invoke() {
            return StandbyPassTimeSelectFragment.I0(this.a);
        }
    };

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Ka.a<G> onBack = new Ka.a() { // from class: e9.s0
        @Override // Ka.a
        public final Object invoke() {
            return StandbyPassTimeSelectFragment.H0(this.a);
        }
    };

    private final void E0(String errorTag) {
        ContentTimeAvailableEntry contentTimeAvailableEntry = (ContentTimeAvailableEntry) Y().H().e();
        if (!C1346t.a(errorTag, "tag_dispatch_request_content_time_and_offer_for_time_entry")) {
            p066w8.d.c(R(), new ActionCreate[]{B0().M(), B0().f()}, null, null, 6, null);
        } else if (contentTimeAvailableEntry != null) {
            contentTimeAvailableEntry.c(false);
            Z().F(contentTimeAvailableEntry);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, String it) {
        C1346t.f(it, "it");
        standbyPassTimeSelectFragment.S().invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(B8.b bVar, StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, String it) {
        ActionCreate actionCreateO;
        C1346t.f(it, "it");
        if (!C1346t.a(bVar.getErrorTag(), "tag_dispatch_request_content_time_and_offer_for_time_entry") && (actionCreateO = s.O(standbyPassTimeSelectFragment, null, 1, null)) != null) {
            p066w8.d.c(standbyPassTimeSelectFragment.R(), new ActionCreate[]{actionCreateO}, u.FULL_SCREEN, null, 4, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
        String str = (String) standbyPassTimeSelectFragment.C0().d().e();
        if (str != null) {
            p066w8.d.c(standbyPassTimeSelectFragment.R(), new ActionCreate[]{standbyPassTimeSelectFragment.B0().J(str, (b) standbyPassTimeSelectFragment.C0().c().e())}, null, null, 6, null);
        }
        p066w8.d.c(standbyPassTimeSelectFragment.R(), new ActionCreate[]{standbyPassTimeSelectFragment.B0().M()}, null, null, 6, null);
        P1.d.a(standbyPassTimeSelectFragment).R();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
        P7.a aVarL4;
        v vVar = (v) standbyPassTimeSelectFragment.C0().e().e();
        String strA4 = (vVar == null || (aVarL4 = vVar.L4()) == null) ? null : aVarL4.a4();
        List<r> list = (List) standbyPassTimeSelectFragment.C0().b().e();
        ContentTimeRangeEntry contentTimeRangeEntry = (ContentTimeRangeEntry) standbyPassTimeSelectFragment.Y().I().e();
        b bVar = (b) standbyPassTimeSelectFragment.C0().c().e();
        if (strA4 != null && list != null && contentTimeRangeEntry != null && bVar != null) {
            p066w8.d.c(standbyPassTimeSelectFragment.R(), new ActionCreate[]{standbyPassTimeSelectFragment.B0().U(strA4, list, contentTimeRangeEntry.getStartDate(), contentTimeRangeEntry.getEndDate(), null, b.INSTANCE.a(bVar))}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(final StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, boolean z) {
        String strC4;
        FragmentManager supportFragmentManager;
        List listK = (List) standbyPassTimeSelectFragment.C0().K0().e();
        if (listK == null) {
            listK = C1321q.k();
        }
        if (listK.isEmpty()) {
            final w wVar = (w) standbyPassTimeSelectFragment.C0().Q0().e();
            C0379u.Companion companion = C0379u.INSTANCE;
            C0379u.b bVar = C0379u.b.STANDBY_PASS_SHOP_RESTAURANT;
            O8.c cVar = (O8.c) standbyPassTimeSelectFragment.X().e().e();
            if (cVar == null || (strC4 = cVar.c4()) == null) {
                strC4 = "";
            }
            C0379u c0379uA = companion.a(bVar, strC4);
            c0379uA.Y(new Ka.a() { // from class: e9.t0
                @Override // Ka.a
                public final Object invoke() {
                    return StandbyPassTimeSelectFragment.K0(wVar, standbyPassTimeSelectFragment);
                }
            });
            c0379uA.Z(new Ka.a() { // from class: e9.u0
                @Override // Ka.a
                public final Object invoke() {
                    return StandbyPassTimeSelectFragment.L0(this.a);
                }
            });
            androidx.fragment.app.u activity = standbyPassTimeSelectFragment.getActivity();
            if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                c0379uA.N(supportFragmentManager, "OlcBlurDialogFragment");
            }
        } else {
            p066w8.d.c(standbyPassTimeSelectFragment.R(), new ActionCreate[]{standbyPassTimeSelectFragment.B0().X(e0.STAND_BY_PASS_REQUEST)}, null, null, 6, null);
            P1.d.a(standbyPassTimeSelectFragment).L(R.id.action_refactoredStandbyPassTimeSelectFragment_to_refactoredStandbyPassTicketReSelectFragment);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(w wVar, StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
        if (wVar != null) {
            p066w8.d.c(standbyPassTimeSelectFragment.R(), new ActionCreate[]{standbyPassTimeSelectFragment.B0().K(wVar.f(), wVar.b()), standbyPassTimeSelectFragment.B0().W(true)}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
        String str = (String) standbyPassTimeSelectFragment.C0().d().e();
        if (str != null) {
            p066w8.d.c(standbyPassTimeSelectFragment.R(), new ActionCreate[]{standbyPassTimeSelectFragment.B0().J(str, (b) standbyPassTimeSelectFragment.C0().c().e())}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment) {
        standbyPassTimeSelectFragment.S().invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O0(StandbyPassTimeSelectFragment standbyPassTimeSelectFragment, boolean z) {
        List<String> listK;
        if (!z) {
            return G.a;
        }
        List<r> listK2 = (List) standbyPassTimeSelectFragment.C0().b().e();
        if (listK2 == null) {
            listK2 = C1321q.k();
        }
        w wVar = (w) standbyPassTimeSelectFragment.C0().Q0().e();
        if (wVar == null || (listK = wVar.a()) == null) {
            listK = C1321q.k();
        }
        p066w8.d.c(standbyPassTimeSelectFragment.R(), new ActionCreate[]{standbyPassTimeSelectFragment.B0().L(listK2, listK)}, null, null, 6, null);
        return G.a;
    }

    public final C1847v3 B0() {
        C1847v3 c1847v3 = this.activityActionCreator;
        if (c1847v3 != null) {
            return c1847v3;
        }
        C1346t.w("activityActionCreator");
        return null;
    }

    public final RefactoredFastPassScreenStore C0() {
        RefactoredFastPassScreenStore refactoredFastPassScreenStore = this.activityStore;
        if (refactoredFastPassScreenStore != null) {
            return refactoredFastPassScreenStore;
        }
        C1346t.w("activityStore");
        return null;
    }

    public final U D0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    @Override // Q8.s
    public ActionCreate N(Date targetDate) {
        P7.a aVarL4;
        v vVar = (v) C0().e().e();
        String strA4 = (vVar == null || (aVarL4 = vVar.L4()) == null) ? null : aVarL4.a4();
        List list = (List) C0().b().e();
        b bVar = (b) C0().c().e();
        if (strA4 == null || list == null || bVar == null) {
            return null;
        }
        return B0().T(strA4, list.size(), targetDate, b.INSTANCE.a(bVar));
    }

    @Override // Q8.s
    public p066w8.d R() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // Q8.s
    public Ka.a<G> S() {
        return this.onBack;
    }

    @Override // Q8.s
    public Ka.a<G> V() {
        return this.onNextStepClick;
    }

    @Override // Q8.s
    public boolean a0(final B8.b actionError) {
        C1346t.f(actionError, "actionError");
        if (C1946s.i1(actionError.getError())) {
            Throwable error = actionError.getError();
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            String strH = C1946s.h(error, contextRequireContext, false, null, 6, null);
            String string = getString(R.string.label_standby_pass_reselect_facility);
            C1346t.e(string, "getString(...)");
            J(strH, string, Y.b.SECONDARY, new l() { // from class: e9.v0
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return StandbyPassTimeSelectFragment.F0(this.a, (String) obj);
                }
            });
            return true;
        }
        if (!C1946s.j1(actionError.getError())) {
            if (!C1946s.g1(actionError.getError()) && !C1946s.h1(actionError.getError())) {
                return false;
            }
            Throwable error2 = actionError.getError();
            Context contextRequireContext2 = requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.S(C1946s.h(error2, contextRequireContext2, false, null, 6, null));
            return true;
        }
        E0(actionError.getErrorTag());
        Throwable error3 = actionError.getError();
        Context contextRequireContext3 = requireContext();
        C1346t.e(contextRequireContext3, "requireContext(...)");
        String strH2 = C1946s.h(error3, contextRequireContext3, false, null, 6, null);
        String string2 = getString(R.string.label_standby_pass_reselect_time);
        C1346t.e(string2, "getString(...)");
        J(strH2, string2, Y.b.SECONDARY, new l() { // from class: e9.w0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTimeSelectFragment.G0(actionError, this, (String) obj);
            }
        });
        return true;
    }

    @Override // Q8.s
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        U7.G.a(this, new Ka.a() { // from class: e9.o0
            @Override // Ka.a
            public final Object invoke() {
                return StandbyPassTimeSelectFragment.M0(this.a);
            }
        });
        Q().x.setTitle(getString(R.string.label_standby_pass_time_title));
        LiveData<Boolean> liveDataY = C1960z0.y(C0().Q0());
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner, new l() { // from class: e9.p0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTimeSelectFragment.O0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        LiveData<Boolean> liveDataY2 = C1960z0.y(C0().K0());
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY2, viewLifecycleOwner2, new l() { // from class: e9.q0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return StandbyPassTimeSelectFragment.J0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        D0().w1("StandbyPass_TimeSelect");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.F1);
    }
}
