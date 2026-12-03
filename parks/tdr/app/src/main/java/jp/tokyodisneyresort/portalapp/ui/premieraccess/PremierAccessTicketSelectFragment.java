package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import P8.t;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessTicketSelectFragment;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p058ta.f;
import p066w8.ActionCreate;
import p070x8.C1802o3;
import p079za.G;
import w7.U;

/* JADX INFO: compiled from: PremierAccessTicketSelectFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0017\u001a\u00020\u000f8\u0016@\u0016X\u0097.¢\u0006\u0018\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/PremierAccessTicketSelectFragment;", "LP8/t;", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lw8/d;", "n", "Lw8/d;", "S", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "getDispatcher$annotations", "dispatcher", "Lx8/o3;", "o", "Lx8/o3;", "A0", "()Lx8/o3;", "setSharedActionCreator", "(Lx8/o3;)V", "sharedActionCreator", "Lw7/U;", "p", "Lw7/U;", "y0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lkotlin/Function0;", "q", "LKa/a;", "X", "()LKa/a;", "setOnNextStepClick", "(LKa/a;)V", "onNextStepClick", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class PremierAccessTicketSelectFragment extends t {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @o7.a
    public C1802o3 sharedActionCreator;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Ka.a<G> onNextStepClick = new Ka.a() { // from class: ia.E1
        @Override // Ka.a
        public final Object invoke() {
            return PremierAccessTicketSelectFragment.B0(this.a);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(PremierAccessTicketSelectFragment premierAccessTicketSelectFragment) {
        List<? extends p8.a> list = (List) premierAccessTicketSelectFragment.Z().b().e();
        if (list != null) {
            p066w8.d.c(premierAccessTicketSelectFragment.S(), new ActionCreate[]{premierAccessTicketSelectFragment.A0().o0(list)}, null, null, 6, null);
        }
        if (premierAccessTicketSelectFragment.getCategoryType() == jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b.k) {
            P1.d.a(premierAccessTicketSelectFragment).L(R.id.action_premierAccessTicketSelectFragment_to_premierAccessSelectChildSeatFragment);
        } else {
            P1.d.a(premierAccessTicketSelectFragment).L(R.id.action_premierAccessTicketSelectFragment_to_premierAccessFacilitySelectFragment);
        }
        return G.a;
    }

    public final C1802o3 A0() {
        C1802o3 c1802o3 = this.sharedActionCreator;
        if (c1802o3 != null) {
            return c1802o3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    @Override // P8.t
    public p066w8.d S() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    @Override // P8.t
    public Ka.a<G> X() {
        return this.onNextStepClick;
    }

    public void onAttach(Context context) {
        C1346t.f(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get("KEY_CATEGORY_TYPE") : null;
        u0(obj instanceof jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b ? (jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) obj : null);
        v0(f.PREMIER_ACCESS);
    }

    @Override // P8.t
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        y0().w1("DisneyPremierAccess_TicketSelect");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.N1);
    }

    public final U y0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }
}
