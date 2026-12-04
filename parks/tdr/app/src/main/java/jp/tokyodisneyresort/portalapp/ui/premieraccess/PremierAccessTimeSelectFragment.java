package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import Ka.l;
import L8.Y;
import O1.m;
import Q8.ContentTimeAvailableEntry;
import Q8.s;
import U7.C1946s;
import U7.C1960z0;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.LiveData;
import h8.n;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.PremierAccessScreenStore;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTimeSelectFragment;
import jp.tokyodisneyresort.portalapp.utils.K;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.C1802o3;
import p079za.G;
import w7.U;

/* JADX INFO: compiled from: PremierAccessTimeSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u00104\u001a\u00020,8\u0016@\u0016X\u0097.¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u0010\u0004\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R \u0010B\u001a\b\u0012\u0004\u0012\u00020\u00070=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR \u0010E\u001a\b\u0012\u0004\u0012\u00020\u00070=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010A¨\u0006F"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessTimeSelectFragment;", "LQ8/s;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/a;", "<init>", "()V", "", "errorTag", "Lza/G;", "B0", "(Ljava/lang/String;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Ljava/util/Date;", "targetDate", "Lw8/b;", "N", "(Ljava/util/Date;)Lw8/b;", "LB8/b;", "actionError", "", "a0", "(LB8/b;)Z", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "k", "Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "y0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;", "setActivityStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PremierAccessScreenStore;)V", "activityStore", "Lx8/o3;", "l", "Lx8/o3;", "x0", "()Lx8/o3;", "setActivityCreator", "(Lx8/o3;)V", "activityCreator", "Lw8/d;", "m", "Lw8/d;", "R", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Lw7/U;", "n", "Lw7/U;", "A0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function0;", "o", "LKa/a;", "V", "()LKa/a;", "onNextStepClick", "p", "S", "onBack", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessTimeSelectFragment extends s implements jp.tokyodisneyresort.portalapp.ui.premieraccess.a {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @o7.a
    public PremierAccessScreenStore activityStore;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @o7.a
    public C1802o3 activityCreator;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Ka.a<G> onNextStepClick = new Ka.a() { // from class: ia.H1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessTimeSelectFragment.H0(this.a);
        }
    };

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Ka.a<G> onBack = new Ka.a() { // from class: ia.I1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessTimeSelectFragment.G0(this.a);
        }
    };

    /* JADX INFO: compiled from: Handler.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            List list = (List) PremierAccessTimeSelectFragment.this.y0().u1().e();
            P1.d.a(PremierAccessTimeSelectFragment.this).L((list == null || list.isEmpty()) ? R.id.action_premierAccessTimeSelectFragment_to_premierAccessConfirmFragment : R.id.action_premierAccessTimeSelectFragment_to_premierAccessConflictFragment);
            p066w8.d.c(PremierAccessTimeSelectFragment.this.R(), new ActionCreate[]{PremierAccessTimeSelectFragment.this.x0().Q()}, null, null, 6, null);
        }
    }

    private final void B0(String errorTag) {
        ContentTimeAvailableEntry contentTimeAvailableEntry = (ContentTimeAvailableEntry) Y().H().e();
        if (!C1346t.a(errorTag, "tag_dispatch_request_content_time_and_offer_for_time_entry") || contentTimeAvailableEntry == null) {
            return;
        }
        contentTimeAvailableEntry.c(false);
        Z().F(contentTimeAvailableEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C0(B8.b bVar, PremierAccessTimeSelectFragment premierAccessTimeSelectFragment, Y.a build) {
        C1346t.f(build, "$this$build");
        Throwable error = bVar.getError();
        Context contextRequireContext = premierAccessTimeSelectFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        build.f(C1946s.h(error, contextRequireContext, false, null, 6, null));
        String string = premierAccessTimeSelectFragment.getString(R.string.label_premier_access_reselect_begin);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.SECONDARY);
        build.e(false);
        build.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(Y y, String it) {
        C1346t.f(it, "it");
        P1.d.a(y).L(R.id.action_premierAccessTimeSelectFragment_to_premierAccessTicketSelectFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment, boolean z) {
        if (!z) {
            return G.a;
        }
        new Handler(Looper.getMainLooper()).postDelayed(premierAccessTimeSelectFragment.new a(), premierAccessTimeSelectFragment.getResources().getInteger(android.R.integer.config_longAnimTime));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
        premierAccessTimeSelectFragment.F0(P1.d.a(premierAccessTimeSelectFragment), premierAccessTimeSelectFragment.x0(), premierAccessTimeSelectFragment.y0(), premierAccessTimeSelectFragment.R(), R.id.premierAccessTimeSelectFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
        P1.d.a(premierAccessTimeSelectFragment).L(R.id.action_premierAccessTimeSelectFragment_to_premierAccessPurchaseAgreementFragment);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(PremierAccessTimeSelectFragment premierAccessTimeSelectFragment) {
        premierAccessTimeSelectFragment.S().invoke();
        return G.a;
    }

    public final U A0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public void F0(m mVar, C1802o3 c1802o3, PremierAccessScreenStore premierAccessScreenStore, p066w8.d dVar, int i) {
        jp.tokyodisneyresort.portalapp.ui.premieraccess.a.C0153a.a(this, mVar, c1802o3, premierAccessScreenStore, dVar, i);
    }

    @Override // Q8.s
    public ActionCreate N(Date targetDate) {
        P7.a aVarL4;
        h8.d dVar = (h8.d) y0().e().e();
        String strA4 = (dVar == null || (aVarL4 = dVar.L4()) == null) ? null : aVarL4.a4();
        Collection collection = (Collection) y0().t1().e();
        List<n> list = (collection == null || collection.isEmpty()) ? (List) y0().b().e() : (List) y0().x1().e();
        String str = (String) y0().d().e();
        if (strA4 == null || list == null || targetDate == null) {
            return null;
        }
        return x0().j0(strA4, list, targetDate, str);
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
        if (C1946s.y0(actionError.getError())) {
            Throwable error = actionError.getError();
            Context contextRequireContext = requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            K.S(C1946s.h(error, contextRequireContext, false, null, 6, null));
            return true;
        }
        if (!C1946s.F0(actionError.getError())) {
            if (!C1946s.D0(actionError.getError())) {
                return false;
            }
            final Y yB = Y.INSTANCE.b(new l() { // from class: ia.K1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTimeSelectFragment.C0(actionError, this, (Y.a) obj);
                }
            });
            yB.o(new l() { // from class: ia.L1
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return PremierAccessTimeSelectFragment.D0(yB, (String) obj);
                }
            });
            X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
            return true;
        }
        B0(actionError.getErrorTag());
        Throwable error2 = actionError.getError();
        Context contextRequireContext2 = requireContext();
        C1346t.e(contextRequireContext2, "requireContext(...)");
        String strH = C1946s.h(error2, contextRequireContext2, false, null, 6, null);
        String string = getString(R.string.label_premier_access_reselect_time);
        C1346t.e(string, "getString(...)");
        s.K(this, strH, string, Y.b.SECONDARY, null, 8, null);
        return true;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<Boolean> liveDataY = C1960z0.y(y0().u1());
        androidx.lifecycle.m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataY, viewLifecycleOwner, new l() { // from class: ia.J1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return PremierAccessTimeSelectFragment.E0(this.a, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // Q8.s
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        U7.G.a(this, new Ka.a() { // from class: ia.G1
            @Override // Ka.a
            public final Object invoke() {
                return PremierAccessTimeSelectFragment.I0(this.a);
            }
        });
        Q().x.setTitle(getString(R.string.label_premier_access_time_title));
        A0().w1("DisneyPremierAccess_TimeSelect");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.Q1);
    }

    public final C1802o3 x0() {
        C1802o3 c1802o3 = this.activityCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("activityCreator");
        return null;
    }

    public final PremierAccessScreenStore y0() {
        PremierAccessScreenStore premierAccessScreenStore = this.activityStore;
        if (premierAccessScreenStore != null) {
            return premierAccessScreenStore;
        }
        C1346t.w("activityStore");
        return null;
    }
}
